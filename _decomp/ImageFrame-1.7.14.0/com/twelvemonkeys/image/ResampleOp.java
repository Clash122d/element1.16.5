// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.image;

import java.awt.image.WritableRaster;
import java.awt.geom.Point2D;
import java.awt.Rectangle;
import java.awt.geom.Rectangle2D;
import java.util.Hashtable;
import java.awt.geom.AffineTransform;
import java.awt.Image;
import java.awt.image.ColorModel;
import java.awt.image.IndexColorModel;
import java.awt.image.BufferedImage;
import java.awt.RenderingHints;
import java.awt.image.BufferedImageOp;

public class ResampleOp implements BufferedImageOp
{
    public static final int FILTER_UNDEFINED = 0;
    public static final int FILTER_POINT = 1;
    public static final int FILTER_BOX = 2;
    public static final int FILTER_TRIANGLE = 3;
    public static final int FILTER_HERMITE = 4;
    public static final int FILTER_HANNING = 5;
    public static final int FILTER_HAMMING = 6;
    public static final int FILTER_BLACKMAN = 7;
    public static final int FILTER_GAUSSIAN = 8;
    public static final int FILTER_QUADRATIC = 9;
    public static final int FILTER_CUBIC = 10;
    public static final int FILTER_CATROM = 11;
    public static final int FILTER_MITCHELL = 12;
    public static final int FILTER_LANCZOS = 13;
    public static final int FILTER_BLACKMAN_BESSEL = 14;
    public static final int FILTER_BLACKMAN_SINC = 15;
    public static final RenderingHints.Key KEY_RESAMPLE_INTERPOLATION;
    public static final Object VALUE_INTERPOLATION_POINT;
    public static final Object VALUE_INTERPOLATION_BOX;
    public static final Object VALUE_INTERPOLATION_TRIANGLE;
    public static final Object VALUE_INTERPOLATION_HERMITE;
    public static final Object VALUE_INTERPOLATION_HANNING;
    public static final Object VALUE_INTERPOLATION_HAMMING;
    public static final Object VALUE_INTERPOLATION_BLACKMAN;
    public static final Object VALUE_INTERPOLATION_GAUSSIAN;
    public static final Object VALUE_INTERPOLATION_QUADRATIC;
    public static final Object VALUE_INTERPOLATION_CUBIC;
    public static final Object VALUE_INTERPOLATION_CATROM;
    public static final Object VALUE_INTERPOLATION_MITCHELL;
    public static final Object VALUE_INTERPOLATION_LANCZOS;
    public static final Object VALUE_INTERPOLATION_BLACKMAN_BESSEL;
    public static final Object VALUE_INTERPOLATION_BLACKMAN_SINC;
    int width;
    int height;
    int filterType;
    private static final double B = 0.3333333333333333;
    private static final double C = 0.3333333333333333;
    private static final double P0 = 0.8888888888888888;
    private static final double P2 = -2.0;
    private static final double P3 = 1.1666666666666667;
    private static final double Q0 = 1.7777777777777777;
    private static final double Q1 = -3.3333333333333335;
    private static final double Q2 = 2.0;
    private static final double Q3 = -0.3888888888888889;
    
    public ResampleOp(final int n, final int n2) {
        this(n, n2, 0);
    }
    
    public ResampleOp(final int n, final int n2, final RenderingHints renderingHints) {
        this(n, n2, getFilterType(renderingHints));
    }
    
    public ResampleOp(final int width, final int height, final int n) {
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("width and height must be positive");
        }
        this.width = width;
        this.height = height;
        this.filterType = validateFilterType(n);
    }
    
    private static int validateFilterType(final int i) {
        switch (i) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15: {
                return i;
            }
            default: {
                throw new IllegalArgumentException("Unknown filter type: " + i);
            }
        }
    }
    
    private static int getFilterType(final RenderingHints renderingHints) {
        if (renderingHints == null) {
            return 0;
        }
        if (renderingHints.containsKey(ResampleOp.KEY_RESAMPLE_INTERPOLATION)) {
            final Object value = renderingHints.get(ResampleOp.KEY_RESAMPLE_INTERPOLATION);
            if (!ResampleOp.KEY_RESAMPLE_INTERPOLATION.isCompatibleValue(value)) {
                throw new IllegalArgumentException(value + " incompatible with key " + ResampleOp.KEY_RESAMPLE_INTERPOLATION);
            }
            return (value != null) ? ((Value)value).getFilterType() : 0;
        }
        else {
            if (RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR.equals(renderingHints.get(RenderingHints.KEY_INTERPOLATION)) || (!renderingHints.containsKey(RenderingHints.KEY_INTERPOLATION) && (RenderingHints.VALUE_RENDER_SPEED.equals(renderingHints.get(RenderingHints.KEY_RENDERING)) || RenderingHints.VALUE_COLOR_RENDER_SPEED.equals(renderingHints.get(RenderingHints.KEY_COLOR_RENDERING))))) {
                return 1;
            }
            if (RenderingHints.VALUE_INTERPOLATION_BILINEAR.equals(renderingHints.get(RenderingHints.KEY_INTERPOLATION))) {
                return 3;
            }
            if (RenderingHints.VALUE_INTERPOLATION_BICUBIC.equals(renderingHints.get(RenderingHints.KEY_INTERPOLATION))) {
                return 9;
            }
            if (RenderingHints.VALUE_RENDER_QUALITY.equals(renderingHints.get(RenderingHints.KEY_RENDERING)) || RenderingHints.VALUE_COLOR_RENDER_QUALITY.equals(renderingHints.get(RenderingHints.KEY_COLOR_RENDERING))) {
                return 12;
            }
            return 0;
        }
    }
    
    @Override
    public final BufferedImage filter(final BufferedImage bufferedImage, final BufferedImage bufferedImage2) {
        if (bufferedImage == null) {
            throw new NullPointerException("Input == null");
        }
        if (bufferedImage == bufferedImage2) {
            throw new IllegalArgumentException("Output image cannot be the same as the input image");
        }
        switch (this.filterType) {
            case 1: {
                if (bufferedImage.getType() != 0) {
                    return fastResample(bufferedImage, bufferedImage2, this.width, this.height, 1);
                }
            }
            case 3: {
                if (bufferedImage.getType() != 0) {
                    return fastResample(bufferedImage, bufferedImage2, this.width, this.height, 2);
                }
            }
            case 9: {
                if (bufferedImage.getType() != 0) {
                    return fastResample(bufferedImage, bufferedImage2, this.width, this.height, 3);
                }
                break;
            }
        }
        final InterpolationFilter filter = createFilter(this.filterType);
        if (Math.min(bufferedImage.getWidth(), bufferedImage.getHeight()) <= filter.support() || Math.min(this.width, this.height) <= filter.support()) {
            return fastResample(bufferedImage, bufferedImage2, this.width, this.height, 2);
        }
        final BufferedImage filter2 = MagickAccelerator.filter(this, bufferedImage, bufferedImage2);
        if (filter2 != null) {
            return filter2;
        }
        final ColorModel colorModel;
        BufferedImage buffered;
        if (this.filterType != 1 && this.filterType != 2 && (colorModel = bufferedImage.getColorModel()) instanceof IndexColorModel) {
            buffered = ImageUtil.toBuffered(bufferedImage, colorModel.hasAlpha() ? 6 : 5);
        }
        else {
            buffered = bufferedImage;
        }
        BufferedImage bufferedImage3 = (bufferedImage2 != null && buffered.getType() != 0) ? ImageUtil.toBuffered(bufferedImage2, buffered.getType()) : this.createCompatibleDestImage(buffered, null);
        this.resample(buffered, bufferedImage3, filter);
        if (bufferedImage2 != null && bufferedImage2 != bufferedImage3) {
            ImageUtil.drawOnto(bufferedImage2, bufferedImage3);
            bufferedImage3 = bufferedImage2;
        }
        return bufferedImage3;
    }
    
    private static BufferedImage fastResample(final BufferedImage bufferedImage, final BufferedImage bufferedImage2, final int n, final int n2, final int n3) {
        BufferedImage bufferedImage3 = bufferedImage;
        if (n3 > 1 && (n < bufferedImage.getWidth() || n2 < bufferedImage.getHeight())) {
            int i = n;
            int j = n2;
            while (i < bufferedImage.getWidth() / 2) {
                i *= 2;
            }
            while (j < bufferedImage.getHeight() / 2) {
                j *= 2;
            }
            bufferedImage3 = new AffineTransformOp(AffineTransform.getScaleInstance(i / (double)bufferedImage.getWidth(), j / (double)bufferedImage.getHeight()), 2).filter(bufferedImage3, null);
        }
        AffineTransformOp affineTransformOp = null;
        double sx = n / (double)bufferedImage3.getWidth();
        double sy = n2 / (double)bufferedImage3.getHeight();
        if (n3 > 1) {
            while (sx < 0.5 || sy < 0.5) {
                if (sx >= 0.5) {
                    affineTransformOp = new AffineTransformOp(AffineTransform.getScaleInstance(1.0, 0.5), 2);
                    sy *= 2.0;
                }
                else if (sy >= 0.5) {
                    affineTransformOp = new AffineTransformOp(AffineTransform.getScaleInstance(0.5, 1.0), 2);
                    sx *= 2.0;
                }
                else {
                    sx *= 2.0;
                    sy *= 2.0;
                }
                if (affineTransformOp == null) {
                    affineTransformOp = new AffineTransformOp(AffineTransform.getScaleInstance(0.5, 0.5), 2);
                }
                bufferedImage3 = affineTransformOp.filter(bufferedImage3, null);
            }
        }
        return new AffineTransformOp(AffineTransform.getScaleInstance(sx, sy), n3).filter(bufferedImage3, bufferedImage2);
    }
    
    public int getFilterType() {
        return this.filterType;
    }
    
    private static InterpolationFilter createFilter(int i) {
        if (i == 0) {
            i = 13;
        }
        switch (i) {
            case 1: {
                return new PointFilter();
            }
            case 2: {
                return new BoxFilter();
            }
            case 3: {
                return new TriangleFilter();
            }
            case 4: {
                return new HermiteFilter();
            }
            case 5: {
                return new HanningFilter();
            }
            case 6: {
                return new HammingFilter();
            }
            case 7: {
                return new BlacmanFilter();
            }
            case 8: {
                return new GaussianFilter();
            }
            case 9: {
                return new QuadraticFilter();
            }
            case 10: {
                return new CubicFilter();
            }
            case 11: {
                return new CatromFilter();
            }
            case 12: {
                return new MitchellFilter();
            }
            case 13: {
                return new LanczosFilter();
            }
            case 14: {
                return new BlackmanBesselFilter();
            }
            case 15: {
                return new BlackmanSincFilter();
            }
            default: {
                throw new IllegalStateException("Unknown filter type: " + i);
            }
        }
    }
    
    @Override
    public final BufferedImage createCompatibleDestImage(final BufferedImage bufferedImage, final ColorModel colorModel) {
        if (bufferedImage == null) {
            throw new NullPointerException("pInput == null");
        }
        final ColorModel cm = (colorModel != null) ? colorModel : bufferedImage.getColorModel();
        return new BufferedImage(cm, ImageUtil.createCompatibleWritableRaster(bufferedImage, cm, this.width, this.height), cm.isAlphaPremultiplied(), null);
    }
    
    @Override
    public RenderingHints getRenderingHints() {
        Object value = null;
        switch (this.filterType) {
            case 0: {
                return null;
            }
            case 1: {
                value = ResampleOp.VALUE_INTERPOLATION_POINT;
                break;
            }
            case 2: {
                value = ResampleOp.VALUE_INTERPOLATION_BOX;
                break;
            }
            case 3: {
                value = ResampleOp.VALUE_INTERPOLATION_TRIANGLE;
                break;
            }
            case 4: {
                value = ResampleOp.VALUE_INTERPOLATION_HERMITE;
                break;
            }
            case 5: {
                value = ResampleOp.VALUE_INTERPOLATION_HANNING;
                break;
            }
            case 6: {
                value = ResampleOp.VALUE_INTERPOLATION_HAMMING;
                break;
            }
            case 7: {
                value = ResampleOp.VALUE_INTERPOLATION_BLACKMAN;
                break;
            }
            case 8: {
                value = ResampleOp.VALUE_INTERPOLATION_GAUSSIAN;
                break;
            }
            case 9: {
                value = ResampleOp.VALUE_INTERPOLATION_QUADRATIC;
                break;
            }
            case 10: {
                value = ResampleOp.VALUE_INTERPOLATION_CUBIC;
                break;
            }
            case 11: {
                value = ResampleOp.VALUE_INTERPOLATION_CATROM;
                break;
            }
            case 12: {
                value = ResampleOp.VALUE_INTERPOLATION_MITCHELL;
                break;
            }
            case 13: {
                value = ResampleOp.VALUE_INTERPOLATION_LANCZOS;
                break;
            }
            case 14: {
                value = ResampleOp.VALUE_INTERPOLATION_BLACKMAN_BESSEL;
                break;
            }
            case 15: {
                value = ResampleOp.VALUE_INTERPOLATION_BLACKMAN_SINC;
                break;
            }
            default: {
                throw new IllegalStateException("Unknown filter type: " + this.filterType);
            }
        }
        return new RenderingHints(ResampleOp.KEY_RESAMPLE_INTERPOLATION, value);
    }
    
    @Override
    public Rectangle2D getBounds2D(final BufferedImage bufferedImage) {
        return new Rectangle(this.width, this.height);
    }
    
    @Override
    public Point2D getPoint2D(final Point2D location, Point2D o) {
        if (o == null) {
            if (location instanceof Point2D.Double) {
                o = new Point2D.Double();
            }
            else {
                o = new Point2D.Float();
            }
            ((Point2D)o).setLocation(location);
        }
        return (Point2D)o;
    }
    
    private static double sinc(double a) {
        a *= 3.141592653589793;
        if (a != 0.0) {
            return Math.sin(a) / a;
        }
        return 1.0;
    }
    
    private static double j1(final double n) {
        final double[] array = { 5.811993540016061E20, -6.672106568924916E19, 2.3164335806340024E18, -3.588817569910106E16, 2.9087952638347756E14, -1.3229834803321265E12, 3.4132341823017006E9, -4695753.530642996, 2701.1227108923235 };
        final double[] array2 = { 1.1623987080032122E21, 1.185770712190321E19, 6.092061398917522E16, 2.0816612213076075E14, 5.2437102621676495E11, 1.013863514358674E9, 1501793.5949985855, 1606.9315734814877, 1.0 };
        double n2 = array[8];
        double n3 = array2[8];
        for (int i = 7; i >= 0; --i) {
            n2 = n2 * n * n + array[i];
            n3 = n3 * n * n + array2[i];
        }
        return n2 / n3;
    }
    
    private static double p1(final double n) {
        final double[] array = { 35224.66491336798, 62758.84524716128, 31353.963110915956, 4985.4832060594335, 211.15291828539623, 1.2571716929145342 };
        final double[] array2 = { 35224.66491336798, 62694.34695935605, 31240.406381904104, 4930.396490181089, 203.07751891347593, 1.0 };
        double n2 = array[5];
        double n3 = array2[5];
        for (int i = 4; i >= 0; --i) {
            n2 = n2 * (8.0 / n) * (8.0 / n) + array[i];
            n3 = n3 * (8.0 / n) * (8.0 / n) + array2[i];
        }
        return n2 / n3;
    }
    
    private static double q1(final double n) {
        final double[] array = { 351.17519143035526, 721.0391804904475, 425.98730116544425, 83.18989576738508, 4.568171629551227, 0.03532840052740124 };
        final double[] array2 = { 7491.737417180912, 15414.177339265098, 9152.231701516992, 1811.1867005523513, 103.81875854621337, 1.0 };
        double n2 = array[5];
        double n3 = array2[5];
        for (int i = 4; i >= 0; --i) {
            n2 = n2 * (8.0 / n) * (8.0 / n) + array[i];
            n3 = n3 * (8.0 / n) * (8.0 / n) + array2[i];
        }
        return n2 / n3;
    }
    
    static double besselOrderOne(double n) {
        if (n == 0.0) {
            return 0.0;
        }
        final double n2 = n;
        if (n < 0.0) {
            n = -n;
        }
        if (n < 8.0) {
            return n2 * j1(n);
        }
        double n3 = Math.sqrt(2.0 / (3.141592653589793 * n)) * (p1(n) * (1.0 / Math.sqrt(2.0) * (Math.sin(n) - Math.cos(n))) - 8.0 / n * q1(n) * (-1.0 / Math.sqrt(2.0) * (Math.sin(n) + Math.cos(n))));
        if (n2 < 0.0) {
            n3 = -n3;
        }
        return n3;
    }
    
    private static double bessel(final double n) {
        if (n == 0.0) {
            return 0.7853981633974483;
        }
        return besselOrderOne(3.141592653589793 * n) / (2.0 * n);
    }
    
    private static double blackman(final double n) {
        return 0.42 + 0.5 * Math.cos(3.141592653589793 * n) + 0.08 * Math.cos(6.283185307179586 * n);
    }
    
    static int round(final double n) {
        int n2 = (int)n;
        double n3 = n - n2;
        if (n3 < 0.0) {
            n3 = -n3;
        }
        if (n3 >= 0.5) {
            if (n < 0.0) {
                --n2;
            }
            else {
                ++n2;
            }
        }
        return n2;
    }
    
    private ContributorList calcXContrib(final double n, final double n2, final int n3, final InterpolationFilter interpolationFilter, final int n4) {
        final ContributorList list = new ContributorList();
        if (n < 1.0) {
            double n5 = n2 / n;
            double n6 = 1.0 / n;
            if (n5 <= 0.5) {
                n5 = 0.500001;
                n6 = 1.0;
            }
            list.p = new Contributor[(int)(n5 * 2.0 + 1.0 + 0.5)];
            final double n7 = n4 / n;
            final int n8 = (int)Math.ceil(n7 - n5);
            final int n9 = (int)Math.floor(n7 + n5);
            double n10 = 0.0;
            for (int i = n8; i <= n9; ++i) {
                final double weight = interpolationFilter.filter((n7 - i) / n6) / n6;
                int pixel;
                if (i < 0) {
                    pixel = -i;
                }
                else if (i >= n3) {
                    pixel = n3 - i + n3 - 1;
                }
                else {
                    pixel = i;
                }
                if (pixel >= n3) {
                    pixel %= n3;
                }
                else if (pixel < 0) {
                    pixel = n3 - 1;
                }
                final int n11 = list.n++;
                list.p[n11] = new Contributor();
                list.p[n11].pixel = pixel;
                list.p[n11].weight = weight;
                n10 += weight;
            }
            if (n10 != 0.0 && n10 != 1.0) {
                final double n12 = 1.0 / n10;
                for (int j = 0; j < list.n; ++j) {
                    final Contributor contributor = list.p[j];
                    contributor.weight *= n12;
                }
            }
        }
        else {
            list.p = new Contributor[(int)(n2 * 2.0 + 1.0 + 0.5)];
            final double n13 = n4 / n;
            final int n14 = (int)Math.ceil(n13 - n2);
            for (int n15 = (int)Math.floor(n13 + n2), k = n14; k <= n15; ++k) {
                final double filter = interpolationFilter.filter(n13 - k);
                int pixel2;
                if (k < 0) {
                    pixel2 = -k;
                }
                else if (k >= n3) {
                    pixel2 = n3 - k + n3 - 1;
                }
                else {
                    pixel2 = k;
                }
                if (pixel2 >= n3) {
                    pixel2 %= n3;
                }
                else if (pixel2 < 0) {
                    pixel2 = n3 - 1;
                }
                final int n16 = list.n++;
                list.p[n16] = new Contributor();
                list.p[n16].pixel = pixel2;
                list.p[n16].weight = filter;
            }
        }
        return list;
    }
    
    private BufferedImage resample(final BufferedImage bufferedImage, final BufferedImage bufferedImage2, final InterpolationFilter interpolationFilter) {
        final int width = bufferedImage2.getWidth();
        final int height = bufferedImage2.getHeight();
        final int width2 = bufferedImage.getWidth();
        final int height2 = bufferedImage.getHeight();
        final WritableRaster compatibleWritableRaster = ImageUtil.createCompatibleWritableRaster(bufferedImage, bufferedImage.getColorModel(), 1, height2);
        final double n = width / (double)width2;
        final double n2 = height / (double)height2;
        final ContributorList[] array = new ContributorList[height];
        for (int i = 0; i < array.length; ++i) {
            array[i] = new ContributorList();
        }
        final double support = interpolationFilter.support();
        if (n2 < 1.0) {
            double n3 = support / n2;
            double n4 = 1.0 / n2;
            if (n3 <= 0.5) {
                n3 = 0.500001;
                n4 = 1.0;
            }
            for (int j = 0; j < height; ++j) {
                array[j].p = new Contributor[(int)(n3 * 2.0 + 1.0 + 0.5)];
                final double n5 = j / n2;
                final int n6 = (int)Math.ceil(n5 - n3);
                final int n7 = (int)Math.floor(n5 + n3);
                double n8 = 0.0;
                for (int k = n6; k <= n7; ++k) {
                    final double weight = interpolationFilter.filter((n5 - k) / n4) / n4;
                    int pixel;
                    if (k < 0) {
                        pixel = -k;
                    }
                    else if (k >= height2) {
                        pixel = height2 - k + height2 - 1;
                    }
                    else {
                        pixel = k;
                    }
                    if (pixel >= height2) {
                        pixel %= height2;
                    }
                    else if (pixel < 0) {
                        pixel = height2 - 1;
                    }
                    final int n9 = array[j].n++;
                    array[j].p[n9] = new Contributor();
                    array[j].p[n9].pixel = pixel;
                    array[j].p[n9].weight = weight;
                    n8 += weight;
                }
                if (n8 != 0.0 && n8 != 1.0) {
                    final double n10 = 1.0 / n8;
                    for (int l = 0; l < array[j].n; ++l) {
                        final Contributor contributor = array[j].p[l];
                        contributor.weight *= n10;
                    }
                }
            }
        }
        else {
            for (int n11 = 0; n11 < height; ++n11) {
                array[n11].p = new Contributor[(int)(support * 2.0 + 1.0 + 0.5)];
                final double n12 = n11 / n2;
                final double ceil = Math.ceil(n12 - support);
                final double floor = Math.floor(n12 + support);
                for (int n13 = (int)ceil; n13 <= floor; ++n13) {
                    final double filter = interpolationFilter.filter(n12 - n13);
                    int pixel2;
                    if (n13 < 0) {
                        pixel2 = -n13;
                    }
                    else if (n13 >= height2) {
                        pixel2 = height2 - n13 + height2 - 1;
                    }
                    else {
                        pixel2 = n13;
                    }
                    if (pixel2 >= height2) {
                        pixel2 %= height2;
                    }
                    else if (pixel2 < 0) {
                        pixel2 = height2 - 1;
                    }
                    final int n14 = array[n11].n++;
                    array[n11].p[n14] = new Contributor();
                    array[n11].p[n14].pixel = pixel2;
                    array[n11].p[n14].weight = filter;
                }
            }
        }
        final WritableRaster raster = bufferedImage.getRaster();
        final WritableRaster raster2 = bufferedImage2.getRaster();
        final int numBands = raster.getNumBands();
        final int[] array2 = new int[numBands];
        for (int componentIdx = 0; componentIdx < numBands; ++componentIdx) {
            array2[componentIdx] = (1 << bufferedImage.getColorModel().getComponentSize(componentIdx)) - 1;
        }
        for (int x = 0; x < width; ++x) {
            final ContributorList calcXContrib = this.calcXContrib(n, support, width2, interpolationFilter, x);
            for (int y = 0; y < height2; ++y) {
                for (int b = 0; b < numBands; ++b) {
                    double n15 = 0.0;
                    boolean b2 = false;
                    final double n16 = raster.getSample(calcXContrib.p[0].pixel, y, b);
                    for (int n17 = 0; n17 < calcXContrib.n; ++n17) {
                        final double n18 = (n17 == 0) ? n16 : raster.getSample(calcXContrib.p[n17].pixel, y, b);
                        if (n18 != n16) {
                            b2 = true;
                        }
                        n15 += n18 * calcXContrib.p[n17].weight;
                    }
                    double s = b2 ? round(n15) : n16;
                    if (s < 0.0) {
                        s = 0.0;
                    }
                    else if (s > array2[b]) {
                        s = array2[b];
                    }
                    compatibleWritableRaster.setSample(0, y, b, s);
                }
            }
            for (int y2 = 0; y2 < height; ++y2) {
                for (int b3 = 0; b3 < numBands; ++b3) {
                    double n19 = 0.0;
                    boolean b4 = false;
                    final double n20 = compatibleWritableRaster.getSample(0, array[y2].p[0].pixel, b3);
                    for (int n21 = 0; n21 < array[y2].n; ++n21) {
                        final double n22 = (n21 == 0) ? n20 : compatibleWritableRaster.getSample(0, array[y2].p[n21].pixel, b3);
                        if (n22 != n20) {
                            b4 = true;
                        }
                        n19 += n22 * array[y2].p[n21].weight;
                    }
                    double s2 = b4 ? round(n19) : n20;
                    if (s2 < 0.0) {
                        s2 = 0.0;
                    }
                    else if (s2 > array2[b3]) {
                        s2 = array2[b3];
                    }
                    raster2.setSample(x, y2, b3, s2);
                }
            }
        }
        return bufferedImage2;
    }
    
    static {
        KEY_RESAMPLE_INTERPOLATION = new Key("ResampleInterpolation");
        VALUE_INTERPOLATION_POINT = new Value(ResampleOp.KEY_RESAMPLE_INTERPOLATION, "Point", 1);
        VALUE_INTERPOLATION_BOX = new Value(ResampleOp.KEY_RESAMPLE_INTERPOLATION, "Box", 2);
        VALUE_INTERPOLATION_TRIANGLE = new Value(ResampleOp.KEY_RESAMPLE_INTERPOLATION, "Triangle", 3);
        VALUE_INTERPOLATION_HERMITE = new Value(ResampleOp.KEY_RESAMPLE_INTERPOLATION, "Hermite", 4);
        VALUE_INTERPOLATION_HANNING = new Value(ResampleOp.KEY_RESAMPLE_INTERPOLATION, "Hanning", 5);
        VALUE_INTERPOLATION_HAMMING = new Value(ResampleOp.KEY_RESAMPLE_INTERPOLATION, "Hamming", 6);
        VALUE_INTERPOLATION_BLACKMAN = new Value(ResampleOp.KEY_RESAMPLE_INTERPOLATION, "Blackman", 7);
        VALUE_INTERPOLATION_GAUSSIAN = new Value(ResampleOp.KEY_RESAMPLE_INTERPOLATION, "Gaussian", 8);
        VALUE_INTERPOLATION_QUADRATIC = new Value(ResampleOp.KEY_RESAMPLE_INTERPOLATION, "Quadratic", 9);
        VALUE_INTERPOLATION_CUBIC = new Value(ResampleOp.KEY_RESAMPLE_INTERPOLATION, "Cubic", 10);
        VALUE_INTERPOLATION_CATROM = new Value(ResampleOp.KEY_RESAMPLE_INTERPOLATION, "Catrom", 11);
        VALUE_INTERPOLATION_MITCHELL = new Value(ResampleOp.KEY_RESAMPLE_INTERPOLATION, "Mitchell", 12);
        VALUE_INTERPOLATION_LANCZOS = new Value(ResampleOp.KEY_RESAMPLE_INTERPOLATION, "Lanczos", 13);
        VALUE_INTERPOLATION_BLACKMAN_BESSEL = new Value(ResampleOp.KEY_RESAMPLE_INTERPOLATION, "Blackman-Bessel", 14);
        VALUE_INTERPOLATION_BLACKMAN_SINC = new Value(ResampleOp.KEY_RESAMPLE_INTERPOLATION, "Blackman-Sinc", 15);
    }
    
    static class Key extends RenderingHints.Key
    {
        static int sIndex;
        private final String name;
        
        public Key(final String name) {
            super(Key.sIndex++);
            this.name = name;
        }
        
        @Override
        public boolean isCompatibleValue(final Object o) {
            return o instanceof Value && ((Value)o).isCompatibleKey(this);
        }
        
        @Override
        public String toString() {
            return this.name;
        }
        
        static {
            Key.sIndex = 10000;
        }
    }
    
    static final class Value
    {
        private final RenderingHints.Key key;
        private final String name;
        private final int type;
        
        public Value(final RenderingHints.Key key, final String name, final int n) {
            this.key = key;
            this.name = name;
            this.type = validateFilterType(n);
        }
        
        public boolean isCompatibleKey(final Key key) {
            return key == this.key;
        }
        
        public int getFilterType() {
            return this.type;
        }
        
        @Override
        public String toString() {
            return this.name;
        }
    }
    
    static class HermiteFilter implements InterpolationFilter
    {
        @Override
        public final double filter(double n) {
            if (n < 0.0) {
                n = -n;
            }
            if (n < 1.0) {
                return (2.0 * n - 3.0) * n * n + 1.0;
            }
            return 0.0;
        }
        
        @Override
        public final double support() {
            return 1.0;
        }
    }
    
    static class PointFilter extends BoxFilter
    {
        public PointFilter() {
            super(0.0);
        }
    }
    
    static class BoxFilter implements InterpolationFilter
    {
        private final double mSupport;
        
        public BoxFilter() {
            this.mSupport = 0.5;
        }
        
        protected BoxFilter(final double mSupport) {
            this.mSupport = mSupport;
        }
        
        @Override
        public final double filter(final double n) {
            if (n >= -0.5 && n < 0.5) {
                return 1.0;
            }
            return 0.0;
        }
        
        @Override
        public final double support() {
            return this.mSupport;
        }
    }
    
    static class TriangleFilter implements InterpolationFilter
    {
        @Override
        public final double filter(double n) {
            if (n < 0.0) {
                n = -n;
            }
            if (n < 1.0) {
                return 1.0 - n;
            }
            return 0.0;
        }
        
        @Override
        public final double support() {
            return 1.0;
        }
    }
    
    static class QuadraticFilter implements InterpolationFilter
    {
        @Override
        public final double filter(double n) {
            if (n < 0.0) {
                n = -n;
            }
            if (n < 0.5) {
                return 0.75 - n * n;
            }
            if (n < 1.5) {
                n -= 1.5;
                return 0.5 * (n * n);
            }
            return 0.0;
        }
        
        @Override
        public final double support() {
            return 1.5;
        }
    }
    
    static class CubicFilter implements InterpolationFilter
    {
        @Override
        public final double filter(double n) {
            if (n < 0.0) {
                n = -n;
            }
            if (n < 1.0) {
                final double n2 = n * n;
                return 0.5 * n2 * n - n2 + 0.6666666666666666;
            }
            if (n < 2.0) {
                n = 2.0 - n;
                return 0.16666666666666666 * (n * n * n);
            }
            return 0.0;
        }
        
        @Override
        public final double support() {
            return 2.0;
        }
    }
    
    static class LanczosFilter implements InterpolationFilter
    {
        @Override
        public final double filter(double n) {
            if (n < 0.0) {
                n = -n;
            }
            if (n < 3.0) {
                return sinc(n) * sinc(n / 3.0);
            }
            return 0.0;
        }
        
        @Override
        public final double support() {
            return 3.0;
        }
    }
    
    static class MitchellFilter implements InterpolationFilter
    {
        @Override
        public final double filter(final double n) {
            if (n < -2.0) {
                return 0.0;
            }
            if (n < -1.0) {
                return 1.7777777777777777 - n * (-3.3333333333333335 - n * (2.0 - n * -0.3888888888888889));
            }
            if (n < 0.0) {
                return 0.8888888888888888 + n * n * (-2.0 - n * 1.1666666666666667);
            }
            if (n < 1.0) {
                return 0.8888888888888888 + n * n * (-2.0 + n * 1.1666666666666667);
            }
            if (n < 2.0) {
                return 1.7777777777777777 + n * (-3.3333333333333335 + n * (2.0 + n * -0.3888888888888889));
            }
            return 0.0;
        }
        
        @Override
        public final double support() {
            return 2.0;
        }
    }
    
    static class BlacmanFilter implements InterpolationFilter
    {
        @Override
        public final double filter(final double n) {
            return blackman(n);
        }
        
        @Override
        public final double support() {
            return 1.0;
        }
    }
    
    static class CatromFilter implements InterpolationFilter
    {
        @Override
        public final double filter(double n) {
            if (n < 0.0) {
                n = -n;
            }
            if (n < 1.0) {
                return 0.5 * (2.0 + n * n * (-5.0 + n * 3.0));
            }
            if (n < 2.0) {
                return 0.5 * (4.0 + n * (-8.0 + n * (5.0 - n)));
            }
            return 0.0;
        }
        
        @Override
        public final double support() {
            return 2.0;
        }
    }
    
    static class GaussianFilter implements InterpolationFilter
    {
        @Override
        public final double filter(final double n) {
            return Math.exp(-2.0 * n * n) * Math.sqrt(0.6366197723675814);
        }
        
        @Override
        public final double support() {
            return 1.25;
        }
    }
    
    static class HanningFilter implements InterpolationFilter
    {
        @Override
        public final double filter(final double n) {
            return 0.5 + 0.5 * Math.cos(3.141592653589793 * n);
        }
        
        @Override
        public final double support() {
            return 1.0;
        }
    }
    
    static class HammingFilter implements InterpolationFilter
    {
        @Override
        public final double filter(final double n) {
            return 0.54 + 0.46 * Math.cos(3.141592653589793 * n);
        }
        
        @Override
        public final double support() {
            return 1.0;
        }
    }
    
    static class BlackmanBesselFilter implements InterpolationFilter
    {
        @Override
        public final double filter(final double n) {
            return blackman(n / this.support()) * bessel(n);
        }
        
        @Override
        public final double support() {
            return 3.2383;
        }
    }
    
    static class BlackmanSincFilter implements InterpolationFilter
    {
        @Override
        public final double filter(final double n) {
            return blackman(n / this.support()) * sinc(n);
        }
        
        @Override
        public final double support() {
            return 4.0;
        }
    }
    
    class Contributor
    {
        int pixel;
        double weight;
    }
    
    class ContributorList
    {
        int n;
        Contributor[] p;
    }
    
    interface InterpolationFilter
    {
        double filter(final double p0);
        
        double support();
    }
}
