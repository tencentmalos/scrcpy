package com.genymobile.scrcpy.control;

import com.genymobile.scrcpy.Options;
import com.genymobile.scrcpy.util.Ln;

/**
 * Handles control messages in place of the Android input injection, for devices that are not operated by touching a screen.
 * <p>
 * An implementation is optional and compiled in from outside of this repository. Without one, nothing changes.
 */
public interface ControlInterceptor {

    interface Factory {
        /**
         * @return an interceptor for this session, or {@code null} to keep the default behavior
         */
        ControlInterceptor create(Options options);
    }

    String FACTORY_CLASS = "com.genymobile.scrcpy.ext.ControlInterceptorFactory";

    /**
     * Called from the thread that receives the control messages, in order.
     *
     * @return {@code true} if the message must not be handled any further
     */
    boolean intercept(ControlMessage msg);

    /**
     * Called once, after the last message.
     */
    void close();

    static ControlInterceptor create(Options options) {
        try {
            Factory factory = (Factory) Class.forName(FACTORY_CLASS).getDeclaredConstructor().newInstance();
            return factory.create(options);
        } catch (ClassNotFoundException e) {
            return null; // the usual case
        } catch (ReflectiveOperationException | RuntimeException e) {
            Ln.e("Could not create the control interceptor", e);
            return null;
        }
    }
}
