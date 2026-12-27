package com.genymobile.scrcpy.video;

import com.genymobile.scrcpy.Options;
import com.genymobile.scrcpy.util.Ln;

/**
 * Provides the video of a session in place of the sources of scrcpy, for devices whose display is not one upright picture.
 * <p>
 * An implementation is optional and compiled in from outside of this repository. Without one, nothing changes.
 */
public interface CaptureProvider {

    String PROVIDER_CLASS = "com.genymobile.scrcpy.ext.CaptureProviderImpl";

    /**
     * @return the capture for this session, or {@code null} to keep the default behavior
     */
    SurfaceCapture create(VirtualDisplayListener listener, Options options);

    static SurfaceCapture find(VirtualDisplayListener listener, Options options) {
        try {
            CaptureProvider provider = (CaptureProvider) Class.forName(PROVIDER_CLASS).getDeclaredConstructor().newInstance();
            return provider.create(listener, options);
        } catch (ClassNotFoundException e) {
            return null; // the usual case
        } catch (ReflectiveOperationException | RuntimeException e) {
            Ln.e("Could not create the capture", e);
            return null;
        }
    }
}
