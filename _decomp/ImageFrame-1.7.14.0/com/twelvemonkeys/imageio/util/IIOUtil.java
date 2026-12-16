// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.util;

import com.twelvemonkeys.lang.Validate;
import java.util.TreeSet;
import javax.imageio.ImageIO;
import java.util.Iterator;
import javax.imageio.spi.IIOServiceProvider;
import javax.imageio.spi.ServiceRegistry;
import java.awt.image.BufferedImage;
import java.awt.Rectangle;
import com.twelvemonkeys.image.ImageUtil;
import javax.imageio.IIOParam;
import java.awt.Image;
import java.io.BufferedOutputStream;
import java.io.OutputStream;
import javax.imageio.stream.ImageOutputStream;
import java.io.BufferedInputStream;
import java.io.InputStream;
import javax.imageio.stream.ImageInputStream;

public final class IIOUtil
{
    private IIOUtil() {
    }
    
    public static InputStream createStreamAdapter(final ImageInputStream imageInputStream) {
        return new BufferedInputStream(new IIOInputStreamAdapter(imageInputStream));
    }
    
    public static InputStream createStreamAdapter(final ImageInputStream imageInputStream, final long n) {
        return new BufferedInputStream(new IIOInputStreamAdapter(imageInputStream, n));
    }
    
    public static OutputStream createStreamAdapter(final ImageOutputStream imageOutputStream) {
        return new BufferedOutputStream(new IIOOutputStreamAdapter(imageOutputStream));
    }
    
    public static Image fakeSubsampling(final Image image, final IIOParam iioParam) {
        if (image == null) {
            return null;
        }
        if (iioParam != null) {
            final int sourceXSubsampling = iioParam.getSourceXSubsampling();
            final int sourceYSubsampling = iioParam.getSourceYSubsampling();
            if (sourceXSubsampling > 1 || sourceYSubsampling > 1) {
                return image.getScaledInstance((ImageUtil.getWidth(image) + sourceXSubsampling - 1) / sourceXSubsampling, (ImageUtil.getHeight(image) + sourceYSubsampling - 1) / sourceYSubsampling, 2);
            }
        }
        return image;
    }
    
    public static Rectangle getSourceRegion(final IIOParam iioParam, final int width, final int height) {
        Rectangle intersection = new Rectangle(width, height);
        if (iioParam != null) {
            final Rectangle sourceRegion = iioParam.getSourceRegion();
            if (sourceRegion != null) {
                intersection = intersection.intersection(sourceRegion);
            }
            final int subsamplingXOffset = iioParam.getSubsamplingXOffset();
            final int subsamplingYOffset = iioParam.getSubsamplingYOffset();
            final Rectangle rectangle = intersection;
            rectangle.x += subsamplingXOffset;
            final Rectangle rectangle2 = intersection;
            rectangle2.y += subsamplingYOffset;
            final Rectangle rectangle3 = intersection;
            rectangle3.width -= subsamplingXOffset;
            final Rectangle rectangle4 = intersection;
            rectangle4.height -= subsamplingYOffset;
        }
        return intersection;
    }
    
    public static BufferedImage fakeAOI(final BufferedImage bufferedImage, final Rectangle rectangle) {
        if (bufferedImage == null) {
            return null;
        }
        if (rectangle != null && (rectangle.x != 0 || rectangle.y != 0 || rectangle.width != bufferedImage.getWidth() || rectangle.height != bufferedImage.getHeight())) {
            return bufferedImage.getSubimage(rectangle.x, rectangle.y, rectangle.width, rectangle.height);
        }
        return bufferedImage;
    }
    
    public static <T> void deregisterProvider(final ServiceRegistry serviceRegistry, final IIOServiceProvider obj, final Class<T> category) {
        serviceRegistry.deregisterServiceProvider(category.cast(obj), category);
    }
    
    public static <T> T lookupProviderByName(final ServiceRegistry serviceRegistry, final String anObject, final Class<T> category) {
        final Iterator<T> serviceProviders = serviceRegistry.getServiceProviders(category, true);
        while (serviceProviders.hasNext()) {
            final T next = serviceProviders.next();
            if (next.getClass().getName().equals(anObject)) {
                return next;
            }
        }
        return null;
    }
    
    public static String[] getNormalizedReaderFormatNames() {
        return normalizeNames(ImageIO.getReaderFormatNames());
    }
    
    public static String[] getNormalizedWriterFormatNames() {
        return normalizeNames(ImageIO.getWriterFormatNames());
    }
    
    private static String[] normalizeNames(final String[] array) {
        final TreeSet set = new TreeSet();
        for (int length = array.length, i = 0; i < length; ++i) {
            set.add(array[i].toUpperCase());
        }
        return (String[])set.toArray(new String[0]);
    }
    
    public static void subsampleRow(final byte[] array, final int n, final int n2, final byte[] array2, final int n3, final int n4, final int n5, final int n6) {
        if (n6 == 1) {
            return;
        }
        Validate.isTrue(n6 > 1, "samplePeriod must be > 1");
        Validate.isTrue(n5 > 0 && n5 <= 8 && (n5 == 1 || n5 % 2 == 0), "bitsPerSample must be > 0 and <= 8 and a power of 2");
        Validate.isTrue(n4 > 0, "samplesPerPixel must be > 0");
        Validate.isTrue(n4 * n5 <= 8 || n4 * n5 % 8 == 0, "samplesPerPixel * bitsPerSample must be < 8 or a multiple of 8 ");
        if (n5 * n4 % 8 == 0) {
            for (int n7 = n5 * n4 / 8, i = 0; i < n2 * n7; i += n6 * n7) {
                System.arraycopy(array, n + i, array2, n3 + i / n6, n7);
            }
        }
        else {
            final int n8 = n5 * n4;
            final int n9 = (1 << n8) - 1;
            for (int j = 0; j < n2; j += n6) {
                final int n10 = (n3 + j / n6) * n8 / 8;
                final int n11 = (n + j) * n8 / 8;
                final int n12 = 8 - n8 - j * n8 % 8;
                final int n13 = n9 << n12;
                final int n14 = 8 - n8 - j * n8 / n6 % 8;
                array2[n10] = (byte)((array2[n10] & ~(n9 << n14)) | (array[n11] & n13) >> n12 << n14);
            }
        }
    }
    
    public static void subsampleRow(final short[] array, final int n, final int n2, final short[] array2, final int n3, final int n4, final int n5, final int n6) {
        if (n6 == 1) {
            return;
        }
        Validate.isTrue(n6 > 1, "samplePeriod must be > 1");
        Validate.isTrue(n5 > 0 && n5 <= 16 && (n5 == 1 || n5 % 2 == 0), "bitsPerSample must be > 0 and <= 16 and a power of 2");
        Validate.isTrue(n4 > 0, "samplesPerPixel must be > 0");
        Validate.isTrue(n4 * n5 <= 16 || n4 * n5 % 16 == 0, "samplesPerPixel * bitsPerSample must be < 16 or a multiple of 16 ");
        for (int n7 = n5 * n4 / 16, i = 0; i < n2 * n7; i += n6 * n7) {
            System.arraycopy(array, n + i, array2, n3 + i / n6, n7);
        }
    }
    
    public static void subsampleRow(final int[] array, final int n, final int n2, final int[] array2, final int n3, final int n4, final int n5, final int n6) {
        if (n6 == 1) {
            return;
        }
        Validate.isTrue(n6 > 1, "samplePeriod must be > 1");
        Validate.isTrue(n5 > 0 && n5 <= 32 && (n5 == 1 || n5 % 2 == 0), "bitsPerSample must be > 0 and <= 32 and a power of 2");
        Validate.isTrue(n4 > 0, "samplesPerPixel must be > 0");
        Validate.isTrue(n4 * n5 <= 32 || n4 * n5 % 32 == 0, "samplesPerPixel * bitsPerSample must be < 32 or a multiple of 32 ");
        for (int n7 = n5 * n4 / 32, i = 0; i < n2 * n7; i += n6 * n7) {
            System.arraycopy(array, n + i, array2, n3 + i / n6, n7);
        }
    }
    
    public static void subsampleRow(final float[] array, final int n, final int n2, final float[] array2, final int n3, final int n4, final int n5, final int n6) {
        Validate.isTrue(n6 > 1, "samplePeriod must be > 1");
        Validate.isTrue(n5 > 0 && n5 <= 32 && (n5 == 1 || n5 % 2 == 0), "bitsPerSample must be > 0 and <= 32 and a power of 2");
        Validate.isTrue(n4 > 0, "samplesPerPixel must be > 0");
        Validate.isTrue(n4 * n5 <= 32 || n4 * n5 % 32 == 0, "samplesPerPixel * bitsPerSample must be < 32 or a multiple of 32 ");
        for (int n7 = n5 * n4 / 32, i = 0; i < n2 * n7; i += n6 * n7) {
            System.arraycopy(array, n + i, array2, n3 + i / n6, n7);
        }
    }
}
