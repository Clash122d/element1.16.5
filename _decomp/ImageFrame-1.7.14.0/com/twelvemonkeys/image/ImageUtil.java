// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.image;

import java.awt.image.ImageProducer;
import java.awt.image.FilteredImageSource;
import java.awt.Toolkit;
import java.awt.image.ImageFilter;
import java.awt.image.ConvolveOp;
import java.awt.Color;
import java.awt.Paint;
import java.awt.TexturePaint;
import java.awt.geom.Rectangle2D;
import java.awt.image.ImageObserver;
import java.awt.RenderingHints;
import java.awt.image.SampleModel;
import java.awt.image.ComponentSampleModel;
import java.awt.image.DataBuffer;
import java.awt.image.PackedColorModel;
import java.awt.image.IndexColorModel;
import java.awt.image.DataBufferByte;
import java.awt.image.DataBufferUShort;
import java.awt.image.DataBufferInt;
import java.awt.Image;
import java.awt.Graphics2D;
import java.awt.Composite;
import java.awt.AlphaComposite;
import java.awt.image.ColorModel;
import java.awt.image.Raster;
import java.awt.image.WritableRaster;
import java.util.Hashtable;
import java.awt.image.BufferedImage;
import java.awt.image.RenderedImage;
import java.awt.GraphicsEnvironment;
import java.awt.GraphicsConfiguration;
import java.awt.Point;
import java.awt.geom.AffineTransform;
import java.awt.MediaTracker;
import java.awt.Component;
import java.awt.image.Kernel;

public final class ImageUtil
{
    public static final int ROTATE_90_CCW = -90;
    public static final int ROTATE_90_CW = 90;
    public static final int ROTATE_180 = 180;
    public static final int FLIP_VERTICAL = -1;
    public static final int FLIP_HORIZONTAL = 1;
    public static final int EDGE_ZERO_FILL = 0;
    public static final int EDGE_NO_OP = 1;
    public static final int EDGE_REFLECT = 2;
    public static final int EDGE_WRAP = 3;
    public static final int DITHER_DEFAULT = 0;
    public static final int DITHER_NONE = 1;
    public static final int DITHER_DIFFUSION = 2;
    public static final int DITHER_DIFFUSION_ALTSCANS = 3;
    public static final int COLOR_SELECTION_DEFAULT = 0;
    public static final int COLOR_SELECTION_FAST = 256;
    public static final int COLOR_SELECTION_QUALITY = 512;
    public static final int TRANSPARENCY_DEFAULT = 0;
    public static final int TRANSPARENCY_OPAQUE = 65536;
    public static final int TRANSPARENCY_BITMASK = 131072;
    protected static final int TRANSPARENCY_TRANSLUCENT = 196608;
    private static final int BI_TYPE_ANY = -1;
    private static boolean VM_SUPPORTS_ACCELERATION;
    private static final float[] SHARPEN_MATRIX;
    private static final Kernel SHARPEN_KERNEL;
    private static final Component NULL_COMPONENT;
    private static MediaTracker sTracker;
    protected static final AffineTransform IDENTITY_TRANSFORM;
    protected static final Point LOCATION_UPPER_LEFT;
    private static final GraphicsConfiguration DEFAULT_CONFIGURATION;
    
    private static GraphicsConfiguration getDefaultGraphicsConfiguration() {
        try {
            final GraphicsEnvironment localGraphicsEnvironment = GraphicsEnvironment.getLocalGraphicsEnvironment();
            if (!localGraphicsEnvironment.isHeadlessInstance()) {
                return localGraphicsEnvironment.getDefaultScreenDevice().getDefaultConfiguration();
            }
        }
        catch (final LinkageError linkageError) {
            ImageUtil.VM_SUPPORTS_ACCELERATION = false;
        }
        return null;
    }
    
    private ImageUtil() {
    }
    
    public static BufferedImage toBuffered(final RenderedImage renderedImage) {
        if (renderedImage instanceof BufferedImage) {
            return (BufferedImage)renderedImage;
        }
        if (renderedImage == null) {
            throw new IllegalArgumentException("original == null");
        }
        final String[] propertyNames = renderedImage.getPropertyNames();
        Hashtable properties;
        if (propertyNames != null && propertyNames.length > 0) {
            properties = new Hashtable(propertyNames.length);
            for (final String key : propertyNames) {
                properties.put(key, renderedImage.getProperty(key));
            }
        }
        else {
            properties = null;
        }
        final Raster data = renderedImage.getData();
        WritableRaster copyData;
        if (data instanceof WritableRaster) {
            copyData = (WritableRaster)data;
        }
        else {
            copyData = renderedImage.copyData(data.createCompatibleWritableRaster());
        }
        final ColorModel colorModel = renderedImage.getColorModel();
        return new BufferedImage(colorModel, copyData, colorModel.isAlphaPremultiplied(), properties);
    }
    
    public static BufferedImage toBuffered(final RenderedImage renderedImage, final int n) {
        if (renderedImage instanceof BufferedImage && ((BufferedImage)renderedImage).getType() == n) {
            return (BufferedImage)renderedImage;
        }
        if (renderedImage == null) {
            throw new IllegalArgumentException("original == null");
        }
        final BufferedImage buffered = createBuffered(renderedImage.getWidth(), renderedImage.getHeight(), n, 3);
        final Graphics2D graphics = buffered.createGraphics();
        try {
            graphics.setComposite(AlphaComposite.Src);
            graphics.drawRenderedImage(renderedImage, ImageUtil.IDENTITY_TRANSFORM);
        }
        finally {
            graphics.dispose();
        }
        return buffered;
    }
    
    public static BufferedImage toBuffered(final BufferedImage bufferedImage, final int n) {
        return toBuffered((RenderedImage)bufferedImage, n);
    }
    
    public static BufferedImage toBuffered(final Image image) {
        if (image instanceof BufferedImage) {
            return (BufferedImage)image;
        }
        if (image == null) {
            throw new IllegalArgumentException("original == null");
        }
        return new BufferedImageFactory(image).getBufferedImage();
    }
    
    public static BufferedImage createCopy(final BufferedImage bufferedImage) {
        if (bufferedImage == null) {
            throw new IllegalArgumentException("image == null");
        }
        final ColorModel colorModel = bufferedImage.getColorModel();
        final BufferedImage bufferedImage2 = new BufferedImage(colorModel, colorModel.createCompatibleWritableRaster(bufferedImage.getWidth(), bufferedImage.getHeight()), colorModel.isAlphaPremultiplied(), null);
        drawOnto(bufferedImage2, bufferedImage);
        return bufferedImage2;
    }
    
    static WritableRaster createRaster(final int w, final int h, final Object inData, final ColorModel colorModel) {
        DataBuffer dataBuffer = null;
        WritableRaster writableRaster = null;
        int numComponents;
        if (inData instanceof int[]) {
            final int[] dataArray = (int[])inData;
            dataBuffer = new DataBufferInt(dataArray, dataArray.length);
            numComponents = colorModel.getNumComponents();
        }
        else if (inData instanceof short[]) {
            final short[] dataArray2 = (short[])inData;
            dataBuffer = new DataBufferUShort(dataArray2, dataArray2.length);
            numComponents = dataArray2.length / (w * h);
        }
        else if (inData instanceof byte[]) {
            final byte[] dataArray3 = (byte[])inData;
            dataBuffer = new DataBufferByte(dataArray3, dataArray3.length);
            if (colorModel instanceof IndexColorModel) {
                numComponents = 1;
            }
            else {
                numComponents = dataArray3.length / (w * h);
            }
        }
        else {
            numComponents = -1;
            writableRaster = colorModel.createCompatibleWritableRaster(w, h);
            writableRaster.setDataElements(0, 0, w, h, inData);
        }
        if (writableRaster == null) {
            if (colorModel instanceof IndexColorModel && isIndexedPacked((IndexColorModel)colorModel)) {
                writableRaster = Raster.createPackedRaster(dataBuffer, w, h, colorModel.getPixelSize(), ImageUtil.LOCATION_UPPER_LEFT);
            }
            else if (colorModel instanceof PackedColorModel) {
                writableRaster = Raster.createPackedRaster(dataBuffer, w, h, w, ((PackedColorModel)colorModel).getMasks(), ImageUtil.LOCATION_UPPER_LEFT);
            }
            else {
                final int[] bandOffsets = new int[numComponents];
                for (int i = 0; i < numComponents; bandOffsets[i] = numComponents - ++i) {}
                writableRaster = Raster.createInterleavedRaster(dataBuffer, w, h, w * numComponents, numComponents, bandOffsets, ImageUtil.LOCATION_UPPER_LEFT);
            }
        }
        return writableRaster;
    }
    
    private static boolean isIndexedPacked(final IndexColorModel indexColorModel) {
        return indexColorModel.getPixelSize() == 1 || indexColorModel.getPixelSize() == 2 || indexColorModel.getPixelSize() == 4;
    }
    
    static WritableRaster createCompatibleWritableRaster(final BufferedImage bufferedImage, final ColorModel colorModel, final int w, final int h) {
        if (colorModel == null || equals(bufferedImage.getColorModel(), colorModel)) {
            switch (bufferedImage.getType()) {
                case 5: {
                    return Raster.createInterleavedRaster(0, w, h, w * 3, 3, new int[] { 2, 1, 0 }, null);
                }
                case 6:
                case 7: {
                    return Raster.createInterleavedRaster(0, w, h, w * 4, 4, new int[] { 3, 2, 1, 0 }, null);
                }
                case 0: {
                    final SampleModel sampleModel = bufferedImage.getRaster().getSampleModel();
                    if (sampleModel instanceof ComponentSampleModel) {
                        final int[] bandOffsets = ((ComponentSampleModel)sampleModel).getBandOffsets();
                        return Raster.createInterleavedRaster(sampleModel.getDataType(), w, h, w * bandOffsets.length, bandOffsets.length, bandOffsets, null);
                    }
                    break;
                }
            }
            return bufferedImage.getColorModel().createCompatibleWritableRaster(w, h);
        }
        return colorModel.createCompatibleWritableRaster(w, h);
    }
    
    public static BufferedImage toBuffered(final Image image, final int n) {
        return toBuffered(image, n, null);
    }
    
    private static BufferedImage toBuffered(final Image image, final int imageType, final IndexColorModel cm) {
        if (image instanceof BufferedImage && ((BufferedImage)image).getType() == imageType && (cm == null || equals(((BufferedImage)image).getColorModel(), cm))) {
            return (BufferedImage)image;
        }
        if (image == null) {
            throw new IllegalArgumentException("original == null");
        }
        BufferedImage buffered;
        if (cm == null) {
            buffered = createBuffered(getWidth(image), getHeight(image), imageType, 3);
        }
        else {
            buffered = new BufferedImage(getWidth(image), getHeight(image), imageType, cm);
        }
        drawOnto(buffered, image);
        return buffered;
    }
    
    static void drawOnto(final BufferedImage bufferedImage, final Image image) {
        final Graphics2D graphics = bufferedImage.createGraphics();
        try {
            graphics.setComposite(AlphaComposite.Src);
            graphics.setRenderingHint(RenderingHints.KEY_DITHERING, RenderingHints.VALUE_DITHER_DISABLE);
            graphics.drawImage(image, 0, 0, null);
        }
        finally {
            graphics.dispose();
        }
    }
    
    public static BufferedImage createFlipped(final Image image, final int i) {
        switch (i) {
            case -1:
            case 1: {
                final BufferedImage buffered = toBuffered(image);
                AffineTransform affineTransform;
                if (i == 1) {
                    affineTransform = AffineTransform.getTranslateInstance(0.0, buffered.getHeight());
                    affineTransform.scale(1.0, -1.0);
                }
                else {
                    affineTransform = AffineTransform.getTranslateInstance(buffered.getWidth(), 0.0);
                    affineTransform.scale(-1.0, 1.0);
                }
                return new AffineTransformOp(affineTransform, 1).filter(buffered, null);
            }
            default: {
                throw new IllegalArgumentException("Illegal direction: " + i);
            }
        }
    }
    
    public static BufferedImage createRotated(final Image image, final int i) {
        switch (i) {
            case -90:
            case 90:
            case 180: {
                return createRotated(image, Math.toRadians(i));
            }
            default: {
                throw new IllegalArgumentException("Illegal direction: " + i);
            }
        }
    }
    
    public static BufferedImage createRotated(final Image image, final double n) {
        return createRotated0(toBuffered(image), n);
    }
    
    private static BufferedImage createRotated0(final BufferedImage txtr, final double theta) {
        if (Math.abs(Math.toDegrees(theta)) % 360.0 == 0.0) {
            return txtr;
        }
        final boolean b = Math.abs(Math.toDegrees(theta)) % 90.0 == 0.0;
        final int width = txtr.getWidth();
        final int height = txtr.getHeight();
        final double abs = Math.abs(Math.sin(theta));
        final double abs2 = Math.abs(Math.cos(theta));
        final int n = (int)Math.floor(width * abs2 + height * abs);
        final int n2 = (int)Math.floor(height * abs2 + width * abs);
        final AffineTransform translateInstance = AffineTransform.getTranslateInstance((n - width) / 2.0, (n2 - height) / 2.0);
        translateInstance.rotate(theta, width / 2.0, height / 2.0);
        final BufferedImage transparent = createTransparent(n, n2);
        final Graphics2D graphics = transparent.createGraphics();
        try {
            graphics.transform(translateInstance);
            if (!b) {
                graphics.setRenderingHint(RenderingHints.KEY_ALPHA_INTERPOLATION, RenderingHints.VALUE_ALPHA_INTERPOLATION_QUALITY);
                graphics.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
                graphics.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                graphics.setPaint(new TexturePaint(txtr, new Rectangle2D.Float(0.0f, 0.0f, (float)txtr.getWidth(), (float)txtr.getHeight())));
                graphics.fillRect(0, 0, txtr.getWidth(), txtr.getHeight());
            }
            else {
                graphics.drawImage(txtr, 0, 0, null);
            }
        }
        finally {
            graphics.dispose();
        }
        return transparent;
    }
    
    public static BufferedImage createScaled(final Image image, final int w, final int h, final int n) {
        int type = -1;
        ColorModel cm;
        if (image instanceof RenderedImage) {
            cm = ((RenderedImage)image).getColorModel();
            if (image instanceof BufferedImage) {
                type = ((BufferedImage)image).getType();
            }
        }
        else {
            cm = new BufferedImageFactory(image).getColorModel();
        }
        BufferedImage resampled = createResampled(image, w, h, n);
        if ((type != resampled.getType() && type != -1) || !equals(resampled.getColorModel(), cm)) {
            WritableRaster raster;
            if (image instanceof BufferedImage) {
                raster = createCompatibleWritableRaster((BufferedImage)image, cm, w, h);
            }
            else {
                raster = cm.createCompatibleWritableRaster(w, h);
            }
            final BufferedImage bufferedImage = new BufferedImage(cm, raster, cm.isAlphaPremultiplied(), null);
            if (cm instanceof IndexColorModel && n == 4) {
                new DiffusionDither((IndexColorModel)cm).filter(resampled, bufferedImage);
            }
            else {
                drawOnto(bufferedImage, resampled);
            }
            resampled = bufferedImage;
        }
        return resampled;
    }
    
    private static boolean equals(final ColorModel colorModel, final ColorModel obj) {
        if (colorModel == obj) {
            return true;
        }
        if (!colorModel.equals(obj)) {
            return false;
        }
        if (!(colorModel instanceof IndexColorModel)) {
            return true;
        }
        final IndexColorModel indexColorModel = (IndexColorModel)colorModel;
        final IndexColorModel indexColorModel2 = (IndexColorModel)obj;
        final int mapSize = indexColorModel.getMapSize();
        if (mapSize != indexColorModel2.getMapSize()) {
            return false;
        }
        for (int i = 0; i < mapSize; ++i) {
            if (indexColorModel.getRGB(i) != indexColorModel2.getRGB(i)) {
                return false;
            }
        }
        return true;
    }
    
    public static BufferedImage createResampled(final Image image, final int n, final int n2, final int n3) {
        return createResampled((image instanceof BufferedImage) ? ((BufferedImage)image) : toBuffered(image, 6), n, n2, n3);
    }
    
    public static BufferedImage createResampled(final RenderedImage renderedImage, final int n, final int n2, final int n3) {
        return createResampled((renderedImage instanceof BufferedImage) ? ((BufferedImage)renderedImage) : toBuffered(renderedImage, renderedImage.getColorModel().hasAlpha() ? 6 : 5), n, n2, n3);
    }
    
    public static BufferedImage createResampled(final BufferedImage bufferedImage, final int n, final int n2, final int n3) {
        return new ResampleOp(n, n2, convertAWTHints(n3)).filter(bufferedImage, null);
    }
    
    private static int convertAWTHints(final int n) {
        switch (n) {
            case 2:
            case 8: {
                return 1;
            }
            case 16: {
                return 2;
            }
            case 4: {
                return 13;
            }
            default: {
                return 9;
            }
        }
    }
    
    public static IndexColorModel getIndexColorModel(final Image image, final int n, final int n2) {
        return IndexImage.getIndexColorModel(image, n, n2);
    }
    
    public static BufferedImage createIndexed(final Image image) {
        return IndexImage.getIndexedImage(toBuffered(image), 256, Color.black, 0);
    }
    
    public static BufferedImage createIndexed(final Image image, final int n, final Color color, final int n2) {
        return IndexImage.getIndexedImage(toBuffered(image), n, color, n2);
    }
    
    public static BufferedImage createIndexed(final Image image, final IndexColorModel indexColorModel, final Color color, final int n) {
        return IndexImage.getIndexedImage(toBuffered(image), indexColorModel, color, n);
    }
    
    public static BufferedImage createIndexed(final Image image, final Image image2, final Color color, final int n) {
        return IndexImage.getIndexedImage(toBuffered(image), IndexImage.getIndexColorModel(image2, 255, n), color, n);
    }
    
    public static BufferedImage sharpen(final BufferedImage bufferedImage) {
        return convolve(bufferedImage, ImageUtil.SHARPEN_KERNEL, 2);
    }
    
    public static BufferedImage sharpen(final BufferedImage bufferedImage, final float n) {
        if (n == 0.0f) {
            return bufferedImage;
        }
        return convolve(bufferedImage, new Kernel(3, 3, new float[] { 0.0f, -n, 0.0f, -n, 4.0f * n + 1.0f, -n, 0.0f, -n, 0.0f }), 2);
    }
    
    public static BufferedImage blur(final BufferedImage bufferedImage) {
        return blur(bufferedImage, 1.5f);
    }
    
    public static BufferedImage blur(final BufferedImage bufferedImage, final float n) {
        if (n <= 1.0f) {
            return bufferedImage;
        }
        final Kernel kernel = makeKernel(n);
        final Kernel kernel2 = new Kernel(kernel.getHeight(), kernel.getWidth(), kernel.getKernelData(null));
        return convolve(convolve(addBorder(bufferedImage, kernel.getWidth() / 2, kernel2.getHeight() / 2, 2), kernel, 1), kernel2, 1).getSubimage(kernel.getWidth() / 2, kernel2.getHeight() / 2, bufferedImage.getWidth(), bufferedImage.getHeight());
    }
    
    private static Kernel makeKernel(final float n) {
        final int n2 = (int)Math.ceil(n);
        final int width = n2 * 2 + 1;
        final float[] data = new float[width];
        final float n3 = n / 3.0f;
        final float n4 = 2.0f * n3 * n3;
        final float n5 = (float)Math.sqrt((float)(6.283185307179586 * n3));
        final float n6 = n * n;
        float n7 = 0.0f;
        int n8 = 0;
        for (int i = -n2; i <= n2; ++i) {
            final float n9 = (float)(i * i);
            if (n9 > n6) {
                data[n8] = 0.0f;
            }
            else {
                data[n8] = (float)Math.exp(-n9 / n4) / n5;
            }
            n7 += data[n8];
            ++n8;
        }
        for (int j = 0; j < width; ++j) {
            final float[] array = data;
            final int n10 = j;
            array[n10] /= n7;
        }
        return new Kernel(width, 1, data);
    }
    
    public static BufferedImage convolve(final BufferedImage bufferedImage, final Kernel kernel, final int edgeCondition) {
        BufferedImage addBorder = null;
        switch (edgeCondition) {
            case 2:
            case 3: {
                addBorder = addBorder(bufferedImage, kernel.getWidth() / 2, kernel.getHeight() / 2, edgeCondition);
                break;
            }
            default: {
                addBorder = bufferedImage;
                break;
            }
        }
        final ConvolveOp convolveOp = new ConvolveOp(kernel, edgeCondition, null);
        BufferedImage buffered = null;
        if (addBorder.getType() == 5) {
            buffered = createBuffered(bufferedImage.getWidth(), bufferedImage.getHeight(), bufferedImage.getType(), bufferedImage.getColorModel().getTransparency());
        }
        BufferedImage bufferedImage2 = convolveOp.filter(addBorder, buffered);
        if (bufferedImage != addBorder) {
            bufferedImage2 = bufferedImage2.getSubimage(kernel.getWidth() / 2, kernel.getHeight() / 2, bufferedImage.getWidth(), bufferedImage.getHeight());
        }
        return bufferedImage2;
    }
    
    private static BufferedImage addBorder(final BufferedImage bufferedImage, final int n, final int n2, final int i) {
        final int width = bufferedImage.getWidth();
        final int height = bufferedImage.getHeight();
        final ColorModel colorModel = bufferedImage.getColorModel();
        final BufferedImage bufferedImage2 = new BufferedImage(colorModel, colorModel.createCompatibleWritableRaster(width + 2 * n, height + 2 * n2), colorModel.isAlphaPremultiplied(), null);
        final Graphics2D graphics = bufferedImage2.createGraphics();
        try {
            graphics.setComposite(AlphaComposite.Src);
            graphics.setRenderingHint(RenderingHints.KEY_DITHERING, RenderingHints.VALUE_DITHER_DISABLE);
            graphics.drawImage(bufferedImage, n, n2, null);
            switch (i) {
                case 2: {
                    graphics.drawImage(bufferedImage, n, 0, n + width, n2, 0, 0, width, 1, null);
                    graphics.drawImage(bufferedImage, -width + n, n2, n, height + n2, 0, 0, 1, height, null);
                    graphics.drawImage(bufferedImage, width + n, n2, 2 * n + width, height + n2, width - 1, 0, width, height, null);
                    graphics.drawImage(bufferedImage, n, n2 + height, n + width, 2 * n2 + height, 0, height - 1, width, height, null);
                    break;
                }
                case 3: {
                    graphics.drawImage(bufferedImage, -width + n, -height + n2, null);
                    graphics.drawImage(bufferedImage, n, -height + n2, null);
                    graphics.drawImage(bufferedImage, width + n, -height + n2, null);
                    graphics.drawImage(bufferedImage, -width + n, n2, null);
                    graphics.drawImage(bufferedImage, width + n, n2, null);
                    graphics.drawImage(bufferedImage, -width + n, height + n2, null);
                    graphics.drawImage(bufferedImage, n, height + n2, null);
                    graphics.drawImage(bufferedImage, width + n, height + n2, null);
                    break;
                }
                default: {
                    throw new IllegalArgumentException("Illegal edge operation " + i);
                }
            }
        }
        finally {
            graphics.dispose();
        }
        return bufferedImage2;
    }
    
    public static Image contrast(final Image image) {
        return contrast(image, 0.3f);
    }
    
    public static Image contrast(final Image image, final float n) {
        if (n == 0.0f) {
            return image;
        }
        return filter(image, new BrightnessContrastFilter(0.0f, n));
    }
    
    public static Image brightness(final Image image, final float n) {
        if (n == 0.0f) {
            return image;
        }
        return filter(image, new BrightnessContrastFilter(n, 0.0f));
    }
    
    public static Image grayscale(final Image image) {
        return filter(image, new GrayFilter());
    }
    
    public static Image filter(final Image image, final ImageFilter imgf) {
        return Toolkit.getDefaultToolkit().createImage(new FilteredImageSource(image.getSource(), imgf));
    }
    
    public static BufferedImage accelerate(final Image image) {
        return accelerate(image, null, ImageUtil.DEFAULT_CONFIGURATION);
    }
    
    public static BufferedImage accelerate(final Image image, final GraphicsConfiguration graphicsConfiguration) {
        return accelerate(image, null, graphicsConfiguration);
    }
    
    static BufferedImage accelerate(final Image image, final Color color, final GraphicsConfiguration graphicsConfiguration) {
        if (image instanceof BufferedImage) {
            final BufferedImage bufferedImage = (BufferedImage)image;
            if (bufferedImage.getType() != 0 && equals(bufferedImage.getColorModel(), graphicsConfiguration.getColorModel(bufferedImage.getTransparency()))) {
                return bufferedImage;
            }
        }
        if (image == null) {
            throw new IllegalArgumentException("image == null");
        }
        final BufferedImage clear = createClear(getWidth(image), getHeight(image), -1, getTransparency(image), color, graphicsConfiguration);
        drawOnto(clear, image);
        return clear;
    }
    
    private static int getTransparency(final Image image) {
        if (image instanceof BufferedImage) {
            return ((BufferedImage)image).getTransparency();
        }
        return 1;
    }
    
    public static BufferedImage createTransparent(final int n, final int n2) {
        return createTransparent(n, n2, -1);
    }
    
    public static BufferedImage createTransparent(final int n, final int n2, final int n3) {
        final BufferedImage buffered = createBuffered(n, n2, n3, 3);
        final Graphics2D graphics = buffered.createGraphics();
        try {
            graphics.setComposite(AlphaComposite.Clear);
            graphics.fillRect(0, 0, n, n2);
        }
        finally {
            graphics.dispose();
        }
        return buffered;
    }
    
    public static BufferedImage createClear(final int n, final int n2, final Color color) {
        return createClear(n, n2, -1, color);
    }
    
    public static BufferedImage createClear(final int n, final int n2, final int n3, final Color color) {
        return createClear(n, n2, n3, 1, color, ImageUtil.DEFAULT_CONFIGURATION);
    }
    
    static BufferedImage createClear(final int n, final int n2, final int n3, final int n4, final Color color, final GraphicsConfiguration graphicsConfiguration) {
        final BufferedImage buffered = createBuffered(n, n2, n3, (color != null) ? color.getTransparency() : n4, graphicsConfiguration);
        if (color != null) {
            final Graphics2D graphics = buffered.createGraphics();
            try {
                graphics.setComposite(AlphaComposite.Src);
                graphics.setColor(color);
                graphics.fillRect(0, 0, n, n2);
            }
            finally {
                graphics.dispose();
            }
        }
        return buffered;
    }
    
    private static BufferedImage createBuffered(final int n, final int n2, final int n3, final int n4) {
        return createBuffered(n, n2, n3, n4, ImageUtil.DEFAULT_CONFIGURATION);
    }
    
    static BufferedImage createBuffered(final int n, final int n2, final int n3, final int transparency, final GraphicsConfiguration graphicsConfiguration) {
        if (ImageUtil.VM_SUPPORTS_ACCELERATION && n3 == -1 && supportsAcceleration(GraphicsEnvironment.getLocalGraphicsEnvironment())) {
            return getConfiguration(graphicsConfiguration).createCompatibleImage(n, n2, transparency);
        }
        return new BufferedImage(n, n2, getImageType(n3, transparency));
    }
    
    private static GraphicsConfiguration getConfiguration(final GraphicsConfiguration graphicsConfiguration) {
        return (graphicsConfiguration != null) ? graphicsConfiguration : ImageUtil.DEFAULT_CONFIGURATION;
    }
    
    private static int getImageType(final int n, final int i) {
        if (n != -1) {
            return n;
        }
        switch (i) {
            case 1: {
                return 1;
            }
            case 2:
            case 3: {
                return 2;
            }
            default: {
                throw new IllegalArgumentException("Unknown transparency type: " + i);
            }
        }
    }
    
    private static boolean supportsAcceleration(final GraphicsEnvironment graphicsEnvironment) {
        try {
            return !graphicsEnvironment.isHeadlessInstance();
        }
        catch (final LinkageError linkageError) {
            return ImageUtil.VM_SUPPORTS_ACCELERATION = false;
        }
    }
    
    public static int getWidth(final Image image) {
        int n = image.getWidth(ImageUtil.NULL_COMPONENT);
        if (n < 0) {
            if (!waitForImage(image)) {
                return -1;
            }
            n = image.getWidth(ImageUtil.NULL_COMPONENT);
        }
        return n;
    }
    
    public static int getHeight(final Image image) {
        int n = image.getHeight(ImageUtil.NULL_COMPONENT);
        if (n < 0) {
            if (!waitForImage(image)) {
                return -1;
            }
            n = image.getHeight(ImageUtil.NULL_COMPONENT);
        }
        return n;
    }
    
    public static boolean waitForImage(final Image image) {
        return waitForImages(new Image[] { image }, -1L);
    }
    
    public static boolean waitForImage(final Image image, final long n) {
        return waitForImages(new Image[] { image }, n);
    }
    
    public static boolean waitForImages(final Image[] array) {
        return waitForImages(array, -1L);
    }
    
    public static boolean waitForImages(final Image[] array, final long ms) {
        boolean waitForID = true;
        final int id = (array.length == 1) ? System.identityHashCode(array[0]) : System.identityHashCode(array);
        for (final Image image : array) {
            ImageUtil.sTracker.addImage(image, id);
            if (ImageUtil.sTracker.checkID(id, false)) {
                ImageUtil.sTracker.removeImage(image, id);
            }
        }
        try {
            if (ms < 0L) {
                ImageUtil.sTracker.waitForID(id);
            }
            else {
                waitForID = ImageUtil.sTracker.waitForID(id, ms);
            }
        }
        catch (final InterruptedException ex) {
            waitForID = false;
        }
        finally {
            for (int length2 = array.length, j = 0; j < length2; ++j) {
                ImageUtil.sTracker.removeImage(array[j], id);
            }
        }
        return waitForID && !ImageUtil.sTracker.isErrorID(id);
    }
    
    public static boolean hasTransparentPixels(final RenderedImage renderedImage, final boolean b) {
        if (renderedImage == null) {
            return false;
        }
        final ColorModel colorModel = renderedImage.getColorModel();
        if (!colorModel.hasAlpha()) {
            return false;
        }
        if (colorModel.getTransparency() != 2 && colorModel.getTransparency() != 3) {
            return false;
        }
        Object dataElements = null;
        for (int i = renderedImage.getMinTileY(); i < renderedImage.getNumYTiles(); ++i) {
            for (int j = renderedImage.getMinTileX(); j < renderedImage.getNumXTiles(); ++j) {
                final Raster tile = renderedImage.getTile(j, i);
                final int n = b ? Math.max(tile.getWidth() / 10, 1) : 1;
                for (int n2 = b ? Math.max(tile.getHeight() / 10, 1) : 1, k = 0; k < tile.getHeight(); k += n2) {
                    for (int l = 0; l < tile.getWidth(); l += n) {
                        dataElements = tile.getDataElements(l, k, dataElements);
                        if (colorModel.getAlpha(dataElements) != 255) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
    
    public static Color createTranslucent(final Color color, final int n) {
        return new Color((n & 0xFF) << 24 | (color.getRGB() & 0xFFFFFF), true);
    }
    
    static int blend(final int n, final int n2) {
        return (((n ^ n2) & 0xFEFEFEFE) >> 1) + (n & n2);
    }
    
    public static Color blend(final Color color, final Color color2) {
        return new Color(blend(color.getRGB(), color2.getRGB()), true);
    }
    
    public static Color blend(final Color color, final Color color2, final float n) {
        final float n2 = 1.0f - n;
        return new Color(clamp(color.getRed() * n2 + color2.getRed() * n), clamp(color.getGreen() * n2 + color2.getGreen() * n), clamp(color.getBlue() * n2 + color2.getBlue() * n), clamp(color.getAlpha() * n2 + color2.getAlpha() * n));
    }
    
    private static int clamp(final float n) {
        return (int)n;
    }
    
    static {
        ImageUtil.VM_SUPPORTS_ACCELERATION = true;
        SHARPEN_MATRIX = new float[] { 0.0f, -0.3f, 0.0f, -0.3f, 2.2f, -0.3f, 0.0f, -0.3f, 0.0f };
        SHARPEN_KERNEL = new Kernel(3, 3, ImageUtil.SHARPEN_MATRIX);
        NULL_COMPONENT = new Component() {};
        ImageUtil.sTracker = new MediaTracker(ImageUtil.NULL_COMPONENT);
        IDENTITY_TRANSFORM = new AffineTransform();
        LOCATION_UPPER_LEFT = new Point(0, 0);
        DEFAULT_CONFIGURATION = getDefaultGraphicsConfiguration();
    }
}
