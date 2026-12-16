// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.image;

import magick.MagickImage;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.awt.image.BufferedImageOp;
import com.twelvemonkeys.lang.SystemUtil;

final class MagickAccelerator
{
    private static final boolean DEBUG;
    private static final boolean USE_MAGICK;
    private static final int RESAMPLE_OP = 0;
    private static Class[] nativeOp;
    
    private static boolean useMagick() {
        try {
            final boolean classAvailable = SystemUtil.isClassAvailable("magick.MagickImage");
            if (MagickAccelerator.DEBUG && !classAvailable) {
                System.err.print("ImageMagick bindings not available.");
            }
            final boolean b = classAvailable && !"FALSE".equalsIgnoreCase(System.getProperty("com.twelvemonkeys.image.accel"));
            if (MagickAccelerator.DEBUG) {
                System.err.println(b ? "Will use ImageMagick bindings to accelerate image resampling operations." : "Will not use ImageMagick to accelerate image resampling operations.");
            }
            return b;
        }
        catch (final Throwable obj) {
            System.err.println("Could not enable ImageMagick bindings: " + obj);
            return false;
        }
    }
    
    private static int getNativeOpIndex(final Class clazz) {
        for (int i = 0; i < MagickAccelerator.nativeOp.length; ++i) {
            if (clazz == MagickAccelerator.nativeOp[i]) {
                return i;
            }
        }
        return -1;
    }
    
    public static BufferedImage filter(final BufferedImageOp bufferedImageOp, final BufferedImage bufferedImage, final BufferedImage bufferedImage2) {
        if (!MagickAccelerator.USE_MAGICK) {
            return null;
        }
        Image resampleMagick = null;
        switch (getNativeOpIndex(bufferedImageOp.getClass())) {
            case 0: {
                final ResampleOp resampleOp = (ResampleOp)bufferedImageOp;
                resampleMagick = resampleMagick(bufferedImage, resampleOp.width, resampleOp.height, resampleOp.filterType);
                if (bufferedImage2 != null) {
                    ImageUtil.drawOnto(bufferedImage2, resampleMagick);
                    resampleMagick = bufferedImage2;
                    break;
                }
                break;
            }
        }
        return (BufferedImage)resampleMagick;
    }
    
    private static BufferedImage resampleMagick(final BufferedImage bufferedImage, final int n, final int n2, final int filter) {
        MagickImage magick = null;
        MagickImage zoomImage = null;
        try {
            magick = MagickUtil.toMagick(bufferedImage);
            long currentTimeMillis = 0L;
            if (MagickAccelerator.DEBUG) {
                currentTimeMillis = System.currentTimeMillis();
            }
            magick.setFilter(filter);
            zoomImage = magick.zoomImage(n, n2);
            if (MagickAccelerator.DEBUG) {
                System.out.println("Filtered: " + (System.currentTimeMillis() - currentTimeMillis) + " ms");
            }
            return MagickUtil.toBuffered(zoomImage);
        }
        catch (final Exception ex) {
            if (ex instanceof RuntimeException) {
                throw (RuntimeException)ex;
            }
            throw new ImageConversionException(ex.getMessage(), ex);
        }
        finally {
            if (magick != null) {
                magick.destroyImages();
            }
            if (zoomImage != null) {
                zoomImage.destroyImages();
            }
        }
    }
    
    static {
        DEBUG = Magick.DEBUG;
        USE_MAGICK = useMagick();
        MagickAccelerator.nativeOp = new Class[1];
        try {
            MagickAccelerator.nativeOp[0] = Class.forName("com.twelvemonkeys.image.ResampleOp");
        }
        catch (final ClassNotFoundException obj) {
            System.err.println("Could not find class: " + obj);
        }
    }
}
