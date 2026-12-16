// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.image;

import java.io.IOException;
import com.twelvemonkeys.io.FileUtil;
import java.io.File;
import javax.imageio.ImageIO;
import com.twelvemonkeys.lang.StringUtil;
import java.awt.Composite;
import java.awt.AlphaComposite;
import java.util.Hashtable;
import java.awt.image.WritableRaster;
import java.awt.Graphics2D;
import java.awt.image.ImageObserver;
import java.util.Map;
import java.awt.RenderingHints;
import java.awt.Color;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;
import java.awt.image.BufferedImage;
import java.awt.image.ColorModel;
import java.awt.image.RenderedImage;
import java.awt.image.IndexColorModel;
import java.awt.Image;

class IndexImage
{
    protected static final int DITHER_MASK = 255;
    public static final int DITHER_DEFAULT = 0;
    public static final int DITHER_NONE = 1;
    public static final int DITHER_DIFFUSION = 2;
    public static final int DITHER_DIFFUSION_ALTSCANS = 3;
    protected static final int COLOR_SELECTION_MASK = 65280;
    public static final int COLOR_SELECTION_DEFAULT = 0;
    public static final int COLOR_SELECTION_FAST = 256;
    public static final int COLOR_SELECTION_QUALITY = 512;
    protected static final int TRANSPARENCY_MASK = 16711680;
    public static final int TRANSPARENCY_DEFAULT = 0;
    public static final int TRANSPARENCY_OPAQUE = 65536;
    public static final int TRANSPARENCY_BITMASK = 131072;
    protected static final int TRANSPARENCY_TRANSLUCENT = 196608;
    
    private IndexImage() {
    }
    
    @Deprecated
    public static IndexColorModel getIndexColorModel(final Image image, final int n, final boolean b) {
        return getIndexColorModel(image, n, b ? 256 : 512);
    }
    
    public static IndexColorModel getIndexColorModel(final Image image, final int n, final int n2) throws ImageConversionException {
        IndexColorModel indexColorModel = null;
        RenderedImage bufferedImage = null;
        if (image instanceof RenderedImage) {
            bufferedImage = (RenderedImage)image;
            final ColorModel colorModel = bufferedImage.getColorModel();
            if (colorModel instanceof IndexColorModel && ((IndexColorModel)colorModel).getMapSize() <= n) {
                indexColorModel = (IndexColorModel)colorModel;
            }
        }
        else {
            final BufferedImageFactory bufferedImageFactory = new BufferedImageFactory(image);
            final ColorModel colorModel2 = bufferedImageFactory.getColorModel();
            if (colorModel2 instanceof IndexColorModel && ((IndexColorModel)colorModel2).getMapSize() <= n) {
                indexColorModel = (IndexColorModel)colorModel2;
            }
            else {
                bufferedImage = bufferedImageFactory.getBufferedImage();
            }
        }
        if (indexColorModel == null) {
            indexColorModel = createIndexColorModel(ImageUtil.toBuffered(bufferedImage), n, n2);
        }
        else if (!(indexColorModel instanceof InverseColorMapIndexColorModel)) {
            indexColorModel = new InverseColorMapIndexColorModel(indexColorModel);
        }
        return indexColorModel;
    }
    
    private static IndexColorModel createIndexColorModel(final BufferedImage bufferedImage, int n, final int n2) {
        final boolean transparent = isTransparent(n2);
        if (transparent) {
            --n;
        }
        final int width = bufferedImage.getWidth();
        final int height = bufferedImage.getHeight();
        final List[] array = new List[4096];
        int n3 = 1;
        if (isFast(n2)) {
            n3 += width * height / 16384;
        }
        int n4 = 0;
        for (int i = 0; i < width; ++i) {
        Label_0235:
            for (int j = i % n3; j < height; j += n3) {
                ++n4;
                final int n5 = bufferedImage.getRGB(i, j) & 0xFFFFFF;
                final int n6 = (n5 & 0xF00000) >>> 12 | (n5 & 0xF000) >>> 8 | (n5 & 0xF0) >>> 4;
                final List list = array[n6];
                if (list == null) {
                    final ArrayList list2 = new ArrayList();
                    list2.add(new Counter(n5));
                    array[n6] = list2;
                }
                else {
                    final Iterator iterator = list.iterator();
                    while (iterator.hasNext()) {
                        if (((Counter)iterator.next()).add(n5)) {
                            continue Label_0235;
                        }
                    }
                    list.add(new Counter(n5));
                }
            }
        }
        int k = 1;
        int n7 = 0;
        final Cube[] array2 = new Cube[n];
        array2[0] = new Cube(array, n4);
        while (k < n) {
            while (array2[n7].isDone() && ++n7 != k) {}
            if (n7 == k) {
                break;
            }
            Cube cube = array2[n7];
            Cube split = cube.split();
            if (split == null) {
                continue;
            }
            if (split.count > cube.count) {
                final Cube cube2 = cube;
                cube = split;
                split = cube2;
            }
            int n8 = n7;
            for (int count = cube.count, n9 = n7 + 1; n9 < k && array2[n9].count >= count; ++n9) {
                array2[n8++] = array2[n9];
            }
            array2[n8++] = cube;
            for (int count2 = split.count; n8 < k && array2[n8].count >= count2; ++n8) {}
            System.arraycopy(array2, n8, array2, n8 + 1, k - n8);
            array2[n8] = split;
            ++k;
        }
        final byte[] array3 = new byte[transparent ? (k + 1) : k];
        final byte[] array4 = new byte[transparent ? (k + 1) : k];
        final byte[] array5 = new byte[transparent ? (k + 1) : k];
        for (int l = 0; l < k; ++l) {
            final int averageColor = array2[l].averageColor();
            array3[l] = (byte)(averageColor >> 16 & 0xFF);
            array4[l] = (byte)(averageColor >> 8 & 0xFF);
            array5[l] = (byte)(averageColor & 0xFF);
        }
        final int n10 = 8;
        InverseColorMapIndexColorModel inverseColorMapIndexColorModel;
        if (transparent) {
            inverseColorMapIndexColorModel = new InverseColorMapIndexColorModel(n10, array3.length, array3, array4, array5, array3.length - 1);
        }
        else {
            inverseColorMapIndexColorModel = new InverseColorMapIndexColorModel(n10, array3.length, array3, array4, array5);
        }
        return inverseColorMapIndexColorModel;
    }
    
    public static BufferedImage getIndexedImage(final BufferedImage bufferedImage) {
        return getIndexedImage(bufferedImage, 256, 0);
    }
    
    private static boolean isFast(final int n) {
        return (n & 0xFF00) != 0x200;
    }
    
    static boolean isTransparent(final int n) {
        return (n & 0x20000) != 0x0 || (n & 0x30000) != 0x0;
    }
    
    public static BufferedImage getIndexedImage(final BufferedImage bufferedImage, final Image image, final Color color, final int n) throws ImageConversionException {
        return getIndexedImage(bufferedImage, getIndexColorModel(image, 256, n), color, n);
    }
    
    public static BufferedImage getIndexedImage(final BufferedImage bufferedImage, final int n, final Color color, int n2) {
        IndexColorModel indexColorModel;
        if (color != null) {
            indexColorModel = getIndexColorModel(createSolid(bufferedImage, color), n, n2);
        }
        else {
            indexColorModel = getIndexColorModel(bufferedImage, n, n2);
        }
        if ((n2 & 0xFF) != 0x1 && indexColorModel.getMapSize() < n) {
            n2 = ((n2 & 0xFFFFFF00) | 0x1);
        }
        return getIndexedImage(bufferedImage, indexColorModel, color, n2);
    }
    
    public static BufferedImage getIndexedImage(final BufferedImage bufferedImage, final IndexColorModel indexColorModel, final Color color, final int n) {
        final int width = bufferedImage.getWidth();
        final int height = bufferedImage.getHeight();
        final boolean b = isTransparent(n) && bufferedImage.getColorModel().getTransparency() != 1 && indexColorModel.getTransparency() != 1;
        BufferedImage solid = bufferedImage;
        if (color != null) {
            solid = createSolid(bufferedImage, color);
        }
        BufferedImage bufferedImage2;
        if (indexColorModel.getMapSize() > 2) {
            bufferedImage2 = new BufferedImage(width, height, 13, indexColorModel);
        }
        else {
            bufferedImage2 = new BufferedImage(width, height, 12, indexColorModel);
        }
        switch (n & 0xFF) {
            case 2:
            case 3: {
                final DiffusionDither diffusionDither = new DiffusionDither(indexColorModel);
                if ((n & 0xFF) == 0x3) {
                    diffusionDither.setAlternateScans(true);
                }
                diffusionDither.filter(solid, bufferedImage2);
                break;
            }
            case 1: {
                new CopyDither(indexColorModel).filter(solid, bufferedImage2);
                break;
            }
            default: {
                final Graphics2D graphics = bufferedImage2.createGraphics();
                try {
                    graphics.setRenderingHints(new RenderingHints(RenderingHints.KEY_DITHERING, RenderingHints.VALUE_DITHER_ENABLE));
                    graphics.drawImage(solid, 0, 0, null);
                }
                finally {
                    graphics.dispose();
                }
                break;
            }
        }
        if (b) {
            applyAlpha(bufferedImage2, bufferedImage);
        }
        return bufferedImage2;
    }
    
    public static BufferedImage getIndexedImage(final BufferedImage bufferedImage, final int n, final int n2) {
        return getIndexedImage(bufferedImage, n, null, n2);
    }
    
    public static BufferedImage getIndexedImage(final BufferedImage bufferedImage, final IndexColorModel indexColorModel, final int n) {
        return getIndexedImage(bufferedImage, indexColorModel, null, n);
    }
    
    public static BufferedImage getIndexedImage(final BufferedImage bufferedImage, final Image image, final int n) {
        return getIndexedImage(bufferedImage, image, null, n);
    }
    
    private static BufferedImage createSolid(final BufferedImage bufferedImage, final Color color) {
        final BufferedImage bufferedImage2 = new BufferedImage(bufferedImage.getColorModel(), bufferedImage.copyData(null), bufferedImage.isAlphaPremultiplied(), null);
        final Graphics2D graphics = bufferedImage2.createGraphics();
        try {
            graphics.setColor(color);
            graphics.setComposite(AlphaComposite.DstOver);
            graphics.fillRect(0, 0, bufferedImage.getWidth(), bufferedImage.getHeight());
        }
        finally {
            graphics.dispose();
        }
        return bufferedImage2;
    }
    
    private static void applyAlpha(final BufferedImage bufferedImage, final BufferedImage bufferedImage2) {
        for (int i = 0; i < bufferedImage2.getHeight(); ++i) {
            for (int j = 0; j < bufferedImage2.getWidth(); ++j) {
                if ((bufferedImage2.getRGB(j, i) >> 24 & 0xFF) < 64) {
                    bufferedImage.setRGB(j, i, 16777215);
                }
            }
        }
    }
    
    public static void main(final String[] array) {
        int n = 0;
        int int1 = -1;
        boolean b = false;
        boolean b2 = false;
        boolean b3 = false;
        int int2 = 256;
        String anotherString = null;
        String s = null;
        String str = null;
        Color color = null;
        boolean b4 = false;
        String pathname = null;
        boolean b5 = false;
        while (n < array.length && array[n].charAt(0) == '-' && array[n].length() >= 2) {
            if (array[n].charAt(1) == 's' || array[n].equals("--speedtest")) {
                ++n;
                if (array.length > n && array[n].charAt(0) != '-') {
                    try {
                        int1 = Integer.parseInt(array[n++]);
                        continue;
                    }
                    catch (final NumberFormatException ex) {
                        b5 = true;
                        break;
                    }
                }
                int1 = 10;
            }
            else if (array[n].charAt(1) == 'w' || array[n].equals("--overwrite")) {
                b = true;
                ++n;
            }
            else {
                if (array[n].charAt(1) == 'c' || array[n].equals("--colors")) {
                    ++n;
                    try {
                        int2 = Integer.parseInt(array[n++]);
                        continue;
                    }
                    catch (final NumberFormatException ex2) {
                        b5 = true;
                        break;
                    }
                }
                if (array[n].charAt(1) == 'g' || array[n].equals("--grayscale")) {
                    ++n;
                    b3 = true;
                }
                else if (array[n].charAt(1) == 'm' || array[n].equals("--monochrome")) {
                    ++n;
                    int2 = 2;
                    b2 = true;
                }
                else if (array[n].charAt(1) == 'd' || array[n].equals("--dither")) {
                    ++n;
                    anotherString = array[n++];
                }
                else if (array[n].charAt(1) == 'p' || array[n].equals("--palette")) {
                    ++n;
                    pathname = array[n++];
                }
                else if (array[n].charAt(1) == 'q' || array[n].equals("--quality")) {
                    ++n;
                    s = array[n++];
                }
                else {
                    if (array[n].charAt(1) == 'b' || array[n].equals("--bgcolor")) {
                        ++n;
                        try {
                            color = StringUtil.toColor(array[n++]);
                            continue;
                        }
                        catch (final Exception ex3) {
                            b5 = true;
                            break;
                        }
                    }
                    if (array[n].charAt(1) == 't' || array[n].equals("--transparency")) {
                        ++n;
                        b4 = true;
                    }
                    else if (array[n].charAt(1) == 'f' || array[n].equals("--outputformat")) {
                        ++n;
                        str = StringUtil.toLowerCase(array[n++]);
                    }
                    else if (array[n].charAt(1) == 'h' || array[n].equals("--help")) {
                        ++n;
                        b5 = true;
                    }
                    else {
                        System.err.println("Unknown option \"" + array[n++] + "\"");
                    }
                }
            }
        }
        if (b5 || array.length < n + 1) {
            System.err.println("Usage: IndexImage [--help|-h] [--speedtest|-s <integer>] [--bgcolor|-b <color>] [--colors|-c <integer> | --grayscale|g | --monochrome|-m | --palette|-p <file>] [--dither|-d (default|diffusion|none)] [--quality|-q (default|high|low)] [--transparency|-t] [--outputformat|-f (gif|jpeg|png|wbmp|...)] [--overwrite|-w] <input> [<output>]");
            System.err.print("Input format names: ");
            final String[] readerFormatNames = ImageIO.getReaderFormatNames();
            for (int i = 0; i < readerFormatNames.length; ++i) {
                System.err.print(readerFormatNames[i] + ((i + 1 < readerFormatNames.length) ? ", " : "\n"));
            }
            System.err.print("Output format names: ");
            final String[] writerFormatNames = ImageIO.getWriterFormatNames();
            for (int j = 0; j < writerFormatNames.length; ++j) {
                System.err.print(writerFormatNames[j] + ((j + 1 < writerFormatNames.length) ? ", " : "\n"));
            }
            System.exit(5);
        }
        final File input = new File(array[n++]);
        if (!input.exists()) {
            System.err.println("File \"" + input.getAbsolutePath() + "\" does not exist!");
            System.exit(5);
        }
        File input2 = null;
        if (pathname != null) {
            input2 = new File(pathname);
            if (!input2.exists()) {
                System.err.println("File \"" + input.getAbsolutePath() + "\" does not exist!");
                System.exit(5);
            }
        }
        File output;
        if (n < array.length) {
            output = new File(array[n]);
            if (str == null) {
                str = FileUtil.getExtension(output);
            }
        }
        else {
            final String basename = FileUtil.getBasename(input);
            if (str == null) {
                str = "png";
            }
            output = new File(basename + '.' + str);
        }
        if (!b && output.exists()) {
            System.err.println("The file \"" + output.getAbsolutePath() + "\" allready exists!");
            System.exit(5);
        }
        BufferedImage bufferedImage = null;
        BufferedImage bufferedImage2 = null;
        try {
            bufferedImage = ImageIO.read(input);
            if (bufferedImage == null) {
                System.err.println("No reader for image: \"" + input.getAbsolutePath() + "\"!");
                System.exit(5);
            }
            if (input2 != null) {
                bufferedImage2 = ImageIO.read(input2);
                if (bufferedImage2 == null) {
                    System.err.println("No reader for image: \"" + input2.getAbsolutePath() + "\"!");
                    System.exit(5);
                }
            }
        }
        catch (final IOException ex4) {
            ex4.printStackTrace(System.err);
            System.exit(5);
        }
        int n2 = 0;
        if ("DIFFUSION".equalsIgnoreCase(anotherString)) {
            n2 |= 0x2;
        }
        else if ("DIFFUSION_ALTSCANS".equalsIgnoreCase(anotherString)) {
            n2 |= 0x3;
        }
        else if ("NONE".equalsIgnoreCase(anotherString)) {
            n2 |= 0x1;
        }
        if ("HIGH".equalsIgnoreCase(s)) {
            n2 |= 0x200;
        }
        else if ("LOW".equalsIgnoreCase(s)) {
            n2 |= 0x100;
        }
        if (b4) {
            n2 |= 0x20000;
        }
        if (color != null && bufferedImage2 == null) {
            bufferedImage2 = createSolid(bufferedImage, color);
        }
        long currentTimeMillis = 0L;
        if (int1 > 0) {
            System.out.println("Measuring speed!");
            currentTimeMillis = System.currentTimeMillis();
        }
        BufferedImage im;
        IndexColorModel indexColorModel;
        if (b2) {
            im = getIndexedImage(bufferedImage, MonochromeColorModel.getInstance(), color, n2);
            indexColorModel = MonochromeColorModel.getInstance();
        }
        else if (b3) {
            bufferedImage = ImageUtil.toBuffered(ImageUtil.grayscale(bufferedImage));
            im = getIndexedImage(bufferedImage, indexColorModel = getIndexColorModel(bufferedImage, int2, n2), color, n2);
            if (int1 > 0) {
                indexColorModel = getIndexColorModel(im, int2, n2);
            }
        }
        else if (bufferedImage2 != null) {
            im = getIndexedImage(ImageUtil.toBuffered(bufferedImage, 2), indexColorModel = getIndexColorModel(bufferedImage2, int2, n2), color, n2);
        }
        else {
            bufferedImage = ImageUtil.toBuffered(bufferedImage, 2);
            im = getIndexedImage(bufferedImage, indexColorModel = getIndexColorModel(bufferedImage, int2, n2), color, n2);
        }
        if (int1 > 0) {
            System.out.println("Color selection + dither: " + (System.currentTimeMillis() - currentTimeMillis) + " ms");
        }
        try {
            if (!ImageIO.write(im, str, output)) {
                System.err.println("No writer for format: \"" + str + "\"!");
            }
        }
        catch (final IOException ex5) {
            ex5.printStackTrace(System.err);
        }
        if (int1 > 0) {
            System.out.println("Measuring speed!");
            for (int k = 0; k < 10; ++k) {
                getIndexedImage(bufferedImage, indexColorModel, color, n2);
            }
            long lng = 0L;
            for (int l = 0; l < int1; ++l) {
                final long currentTimeMillis2 = System.currentTimeMillis();
                getIndexedImage(bufferedImage, indexColorModel, color, n2);
                lng += System.currentTimeMillis() - currentTimeMillis2;
                System.out.print('.');
                if ((l + 1) % 10 == 0) {
                    System.out.println("\nAverage (after " + (l + 1) + " iterations): " + lng / (l + 1) + "ms");
                }
            }
            System.out.println("\nDither only:");
            System.out.println("Total time (" + int1 + " invocations): " + lng + "ms");
            System.out.println("Average: " + lng / int1 + "ms");
        }
    }
    
    private static class Counter
    {
        public int val;
        public int count;
        
        public Counter(final int val) {
            this.count = 1;
            this.val = val;
        }
        
        public boolean add(final int n) {
            if (this.val != n) {
                return false;
            }
            ++this.count;
            return true;
        }
    }
    
    private static class Cube
    {
        int[] min;
        int[] max;
        boolean done;
        List<Counter>[] colors;
        int count;
        static final int RED = 0;
        static final int GRN = 1;
        static final int BLU = 2;
        
        public Cube(final List<Counter>[] colors, final int count) {
            this.min = new int[] { 0, 0, 0 };
            this.max = new int[] { 255, 255, 255 };
            this.done = false;
            this.colors = null;
            this.count = 0;
            this.colors = colors;
            this.count = count;
        }
        
        public boolean isDone() {
            return this.done;
        }
        
        public Cube split() {
            final int n = this.max[0] - this.min[0] + 1;
            final int n2 = this.max[1] - this.min[1] + 1;
            final int n3 = this.max[2] - this.min[2] + 1;
            int n4;
            int n5;
            int n6;
            if (n >= n2) {
                n4 = 1;
                if (n >= n3) {
                    n5 = 0;
                    n6 = 2;
                }
                else {
                    n5 = 2;
                    n6 = 0;
                }
            }
            else if (n2 >= n3) {
                n5 = 1;
                n4 = 0;
                n6 = 2;
            }
            else {
                n5 = 2;
                n4 = 0;
                n6 = 1;
            }
            final Cube splitChannel = this.splitChannel(n5, n4, n6);
            if (splitChannel != null) {
                return splitChannel;
            }
            final Cube splitChannel2 = this.splitChannel(n4, n5, n6);
            if (splitChannel2 != null) {
                return splitChannel2;
            }
            final Cube splitChannel3 = this.splitChannel(n6, n5, n4);
            if (splitChannel3 != null) {
                return splitChannel3;
            }
            this.done = true;
            return null;
        }
        
        public Cube splitChannel(final int n, final int n2, final int n3) {
            if (this.min[n] == this.max[n]) {
                return null;
            }
            final int n4 = (2 - n) * 4;
            final int n5 = (2 - n2) * 4;
            final int n6 = (2 - n3) * 4;
            final int n7 = this.count / 2;
            final int[] array = new int[256];
            int n8 = 0;
            final int[] array2 = { this.min[0] >> 4, this.min[1] >> 4, this.min[2] >> 4 };
            final int[] array3 = { this.max[0] >> 4, this.max[1] >> 4, this.max[2] >> 4 };
            final int n9 = this.min[0];
            final int n10 = this.min[1];
            final int n11 = this.min[2];
            final int n12 = this.max[0];
            final int n13 = this.max[1];
            final int n14 = this.max[2];
            final int[] array4 = { 0, 0, 0 };
            for (int i = array2[n]; i <= array3[n]; ++i) {
                final int n15 = i << n4;
                for (int j = array2[n2]; j <= array3[n2]; ++j) {
                    final int n16 = n15 | j << n5;
                    for (int k = array2[n3]; k <= array3[n3]; ++k) {
                        final List<Counter> list = this.colors[n16 | k << n6];
                        if (list != null) {
                            for (final Counter counter : list) {
                                final int val = counter.val;
                                array4[0] = (val & 0xFF0000) >> 16;
                                array4[1] = (val & 0xFF00) >> 8;
                                array4[2] = (val & 0xFF);
                                if (array4[0] >= n9 && array4[0] <= n12 && array4[1] >= n10 && array4[1] <= n13 && array4[2] >= n11 && array4[2] <= n14) {
                                    final int[] array5 = array;
                                    final int n17 = array4[n];
                                    array5[n17] += counter.count;
                                    n8 += counter.count;
                                }
                            }
                        }
                    }
                }
                if (n8 >= n7) {
                    break;
                }
            }
            int n18 = 0;
            int n19 = -1;
            int n20 = this.min[n];
            int n21 = this.max[n];
            for (int l = this.min[n]; l <= this.max[n]; ++l) {
                final int n22 = array[l];
                if (n22 == 0) {
                    if (n18 == 0 && l < this.max[n]) {
                        this.min[n] = l + 1;
                    }
                }
                else if (n18 + n22 < n7) {
                    n19 = l;
                    n18 += n22;
                }
                else if (n7 - n18 <= n18 + n22 - n7) {
                    if (n19 != -1) {
                        n20 = n19;
                        n21 = l;
                        break;
                    }
                    if (n22 == this.count) {
                        this.max[n] = l;
                        return null;
                    }
                    n20 = l;
                    n21 = l + 1;
                    break;
                }
                else {
                    if (l != this.max[n]) {
                        n18 += n22;
                        n20 = l;
                        n21 = l + 1;
                        break;
                    }
                    if (n22 == this.count) {
                        return null;
                    }
                    n20 = n19;
                    n21 = l;
                    break;
                }
            }
            final Cube cube = new Cube(this.colors, n18);
            this.count -= n18;
            cube.min[n] = this.min[n];
            cube.max[n] = n20;
            this.min[n] = n21;
            cube.min[n2] = this.min[n2];
            cube.max[n2] = this.max[n2];
            cube.min[n3] = this.min[n3];
            cube.max[n3] = this.max[n3];
            return cube;
        }
        
        public int averageColor() {
            if (this.count == 0) {
                return 0;
            }
            float n = 0.0f;
            float n2 = 0.0f;
            float n3 = 0.0f;
            final int n4 = this.min[0];
            final int n5 = this.min[1];
            final int n6 = this.min[2];
            final int n7 = this.max[0];
            final int n8 = this.max[1];
            final int n9 = this.max[2];
            final int[] array = { n4 >> 4, n5 >> 4, n6 >> 4 };
            final int[] array2 = { n7 >> 4, n8 >> 4, n9 >> 4 };
            for (int i = array[0]; i <= array2[0]; ++i) {
                final int n10 = i << 8;
                for (int j = array[1]; j <= array2[1]; ++j) {
                    final int n11 = n10 | j << 4;
                    for (int k = array[2]; k <= array2[2]; ++k) {
                        final List<Counter> list = this.colors[n11 | k];
                        if (list != null) {
                            for (final Counter counter : list) {
                                final int val = counter.val;
                                final int n12 = (val & 0xFF0000) >> 16;
                                final int n13 = (val & 0xFF00) >> 8;
                                final int n14 = val & 0xFF;
                                if (n12 >= n4 && n12 <= n7 && n13 >= n5 && n13 <= n8 && n14 >= n6 && n14 <= n9) {
                                    final float n15 = counter.count / (float)this.count;
                                    n += n12 * n15;
                                    n2 += n13 * n15;
                                    n3 += n14 * n15;
                                }
                            }
                        }
                    }
                }
            }
            return (int)(n + 0.5f) << 16 | (int)(n2 + 0.5f) << 8 | (int)(n3 + 0.5f);
        }
    }
}
