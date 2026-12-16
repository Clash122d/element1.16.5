// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Images;

import com.Zrips.CMI.CMI;
import org.bukkit.entity.Player;
import java.util.concurrent.CompletableFuture;
import java.util.Collection;
import net.Zrips.CMILib.RawMessages.RawMessage;
import org.bukkit.command.CommandSender;
import java.awt.image.DataBufferByte;
import net.Zrips.CMILib.CMILib;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import net.Zrips.CMILib.Colors.CMIChatColor;
import javax.imageio.stream.ImageInputStream;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.imageio.ImageReader;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.io.File;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.awt.Color;

public class CMIImage
{
    public static String imageIndicator;
    public static String imageTextIndicator;
    public static String imageFiller;
    public static String imageEmptyFiller;
    private static String[][] steveHeadRaw;
    private static Color[][] steveHead;
    private static ConcurrentHashMap<String, CMIImage> cache;
    String name;
    private Color[][] array;
    private String[] stringArray;
    private long time;
    private static List<String> failed;
    
    public ArrayList<BufferedImage> getGifFrames(final File gif) throws IOException {
        final ArrayList<BufferedImage> frames = new ArrayList<BufferedImage>();
        ImageInputStream stream = null;
        try {
            final ImageReader reader = ImageIO.getImageReadersByFormatName("gif").next();
            stream = ImageIO.createImageInputStream(gif);
            reader.setInput(stream);
            for (int count = reader.getNumImages(true), index = 0; index < count; ++index) {
                final BufferedImage frame = reader.read(index);
                frames.add(frame);
            }
        }
        catch (final IOException ex) {}
        finally {
            if (stream != null) {
                stream.close();
            }
        }
        return frames;
    }
    
    public CMIImage(final String name, final Color[][] array) {
        this.time = 0L;
        this.name = name;
        this.array = array;
        this.time = System.currentTimeMillis();
    }
    
    public static String[][] colorToHexPlain(final Color[][] colors) {
        final String[][] result = new String[colors.length][colors[0].length];
        for (int i = 0; i < colors.length; ++i) {
            for (int y = 0; y < colors[0].length; ++y) {
                result[i][y] = Integer.toHexString(colors[i][y].getRGB()).substring(2);
            }
        }
        return result;
    }
    
    public static String[][] colorToHexTranslated(final Color[][] colors) {
        final String[][] result = new String[colors.length][colors[0].length];
        for (int i = 0; i < colors.length; ++i) {
            for (int y = 0; y < colors[0].length; ++y) {
                String er = Integer.toHexString(colors[i][y].getRGB());
                if (er.length() > 7) {
                    er = er.substring(2);
                    result[i][y] = CMIChatColor.translate("{#" + er + "}");
                }
                else {
                    result[i][y] = "";
                }
            }
        }
        return result;
    }
    
    public static Color[][] imageToArray(final String baseFolder, final String specification) {
        return imageToArray(baseFolder, specification, 8, 0);
    }
    
    private static BufferedImage getImage(final URL url) {
        if (url == null) {
            return null;
        }
        InputStream stream = null;
        BufferedImage res = null;
        try {
            final HttpURLConnection connection = (HttpURLConnection)url.openConnection();
            stream = connection.getInputStream();
            res = ImageIO.read(stream);
        }
        catch (final Throwable t) {
            if (stream != null) {
                try {
                    stream.close();
                }
                catch (final IOException e) {
                    e.printStackTrace();
                }
            }
        }
        finally {
            if (stream != null) {
                try {
                    stream.close();
                }
                catch (final IOException e2) {
                    e2.printStackTrace();
                }
            }
        }
        return res;
    }
    
    public static String[] imageToSingleArray(final String baseFolder, final String specification, final int height, final int width) {
        CMIImage old = CMIImage.cache.get(specification);
        if (old != null && old.getTime() + 3600000L > System.currentTimeMillis() && old.getStringArray() != null) {
            return old.getStringArray();
        }
        final Color[][] ar = imageToArray(baseFolder, specification, height, width);
        final String[][] colorArray = colorToHexTranslated(ar);
        final String[] array = new String[colorArray.length];
        for (int i = 0; i < colorArray.length; ++i) {
            final StringBuilder str = new StringBuilder();
            String prevColor = "";
            for (int y = 0; y < colorArray[0].length; ++y) {
                if (colorArray[i][y].isEmpty()) {
                    str.append(CMIImage.imageEmptyFiller);
                    prevColor = "";
                }
                else if (prevColor.equals(colorArray[i][y])) {
                    str.append(CMIImage.imageFiller);
                }
                else {
                    str.append(colorArray[i][y] + CMIImage.imageFiller);
                    prevColor = colorArray[i][y];
                }
            }
            array[i] = CMIChatColor.translate(str.toString());
        }
        old = CMIImage.cache.get(specification);
        if (old != null) {
            old.setStringArray(array);
        }
        return array;
    }
    
    public static Color[][] imageToArray(String baseFolder, String specification, int height, int width) {
        try {
            final String sp = specification;
            final CMIImage old = CMIImage.cache.get(specification);
            if (old != null && old.getTime() + 3600000L > System.currentTimeMillis()) {
                return old.getArray();
            }
            if (specification.contains(" ")) {
                final String[] split = specification.split(" ");
                try {
                    height = Integer.parseInt(split[1]);
                }
                catch (final Throwable t) {}
                if (split.length > 2) {
                    try {
                        width = Integer.parseInt(split[2]);
                    }
                    catch (final Throwable t2) {}
                }
                specification = specification.split(" ")[0];
            }
            BufferedImage bimg = null;
            if (specification.startsWith("img:head:")) {
                String headName = specification.substring("img:head:".length());
                headName = headName.split(" ")[0];
                bimg = getImage(new URL("https://minotar.net/avatar/" + headName + "/8.png"));
                if (bimg == null) {
                    bimg = getImage(new URL("https://minepic.org/avatar/" + headName + "/8"));
                }
            }
            else if (specification.startsWith("img:helmet:")) {
                final String line = specification.substring("img:helmet:".length());
                final String headName2 = line.split(" ")[0];
                bimg = getImage(new URL("https://minepic.org/avatar/8/" + headName2));
                if (bimg == null) {
                    bimg = getImage(new URL("https://minotar.net/helm/" + headName2 + "/8.png"));
                }
            }
            else if (specification.startsWith("img:body:")) {
                final String line = specification.substring("img:body:".length());
                final String headName2 = line.split(" ")[0];
                bimg = getImage(new URL("https://mc-heads.net/player/" + headName2 + "/64"));
                if (bimg == null) {
                    bimg = getImage(new URL("https://minepic.org/skin/" + headName2 + "/64"));
                }
            }
            else if (specification.startsWith("img:iso:")) {
                final String line = specification.substring("img:iso:".length());
                final String headName2 = line.split(" ")[0];
                bimg = getImage(new URL("https://mc-heads.net/head/" + headName2 + "/64"));
                if (bimg == null) {
                    bimg = getImage(new URL("https://minepic.org/head/" + headName2 + "/64"));
                }
            }
            else if (specification.startsWith("img:bust:")) {
                final String line = specification.substring("img:bust:".length());
                final String headName2 = line.split(" ")[0];
                bimg = getImage(new URL("https://minotar.net/armor/bust/" + headName2 + "/64"));
            }
            else if (specification.startsWith("img:")) {
                String path = specification.substring("img:".length());
                path = path.split(" ")[0];
                if (baseFolder != null && !baseFolder.endsWith(File.separator)) {
                    baseFolder += File.separator;
                }
                if (baseFolder == null) {
                    baseFolder = CMILib.getInstance().getDataFolder().getPath() + File.separator;
                }
                final File file = new File(baseFolder + path);
                if (file.isFile()) {
                    bimg = ImageIO.read(new File(baseFolder + path));
                }
            }
            Color[][] arr = CMIImage.steveHead;
            if (bimg != null) {
                arr = toArray(bimg, height, width);
            }
            final CMIImage image = new CMIImage(specification, arr);
            CMIImage.cache.put(sp, image);
            return arr;
        }
        catch (final IOException e) {
            e.printStackTrace();
            return CMIImage.steveHead;
        }
    }
    
    public static Color[][] imageToArray(final String url, final double percentage) {
        try {
            final BufferedImage hugeImage = ImageIO.read(new File(url));
            final int height = (int)(hugeImage.getHeight() * percentage / 100.0);
            final int width = (int)(hugeImage.getWidth() * percentage / 100.0);
            return toArray(hugeImage, height, width);
        }
        catch (final IOException e) {
            e.printStackTrace();
            return new Color[0][0];
        }
    }
    
    public static Color[][] toArray(final BufferedImage image) {
        return toArray(image, 0, 0);
    }
    
    public static Color[][] toArray(BufferedImage image, final int height, final int width) {
        if (height > 0 || width > 0) {
            image = resize(image, height, width);
        }
        final byte[] pixels = ((DataBufferByte)image.getRaster().getDataBuffer()).getData();
        final int w = image.getWidth();
        final int h = image.getHeight();
        final boolean hasAlphaChannel = image.getAlphaRaster() != null;
        final Color[][] result = new Color[h][w];
        if (hasAlphaChannel) {
            final int pixelLength = 4;
            int pixel = 0;
            int row = 0;
            int col = 0;
            while (pixel + 3 < pixels.length) {
                result[row][col] = new Color(pixels[pixel + 3] & 0xFF, pixels[pixel + 2] & 0xFF, pixels[pixel + 1] & 0xFF, pixels[pixel] & 0xFF);
                if (++col == w) {
                    col = 0;
                    ++row;
                }
                pixel += 4;
            }
        }
        else {
            final int pixelLength = 3;
            int pixel = 0;
            int row = 0;
            int col = 0;
            while (pixel + 2 < pixels.length) {
                result[row][col] = new Color(pixels[pixel + 3] & 0xFF, pixels[pixel + 2] & 0xFF, pixels[pixel + 1] & 0xFF, 255);
                if (++col == w) {
                    col = 0;
                    ++row;
                }
                pixel += 3;
            }
        }
        return result;
    }
    
    public static BufferedImage resize(final BufferedImage image, int height, int width) {
        final int ww = image.getWidth();
        final int hh = image.getHeight();
        if (height <= 0) {
            final double percent = width * 100.0 / ww;
            height = (int)(percent * hh / 100.0);
        }
        if (width <= 0) {
            final double percent = height * 100.0 / hh;
            width = (int)(percent * ww / 100.0);
        }
        final BufferedImage img = new BufferedImage(width, height, 6);
        final int[] ys = new int[height];
        for (int y = 0; y < height; ++y) {
            ys[y] = y * hh / height;
        }
        for (int x = 0; x < width; ++x) {
            final int newX = x * ww / width;
            for (int y = 0; y < height; ++y) {
                final int col = image.getRGB(newX, ys[y]);
                img.setRGB(x, y, col);
            }
        }
        return img;
    }
    
    private static RawMessage processImagePart(final CommandSender sender, final String baseFolder, final String image, final List<String> imageText) {
        final RawMessage rm = new RawMessage();
        final String[] sa = imageToSingleArray(baseFolder, image, 8, 0);
        for (int i = 0; i < sa.length; ++i) {
            if (imageText.size() > i) {
                final String textLine = imageText.get(i);
                if (textLine.contains("<T>")) {
                    String text = imageText.get(i);
                    if (text.startsWith(" ")) {
                        text = text.substring(1);
                        text = "<T> </T>" + text;
                    }
                    rm.addRM(RawMessage.translateRawMessage(sender, "<T>" + sa[i] + "</T>" + text));
                }
                else {
                    rm.addRM(RawMessage.translateRawMessage(sender, "<T>" + sa[i] + imageText.get(i)));
                }
            }
            else {
                if (i > 0) {
                    rm.addText("\n");
                }
                rm.addText(sa[i]);
            }
        }
        return rm;
    }
    
    private static List<String> processImagePartString(final String baseFolder, final String image, final List<String> imageText) {
        final List<String> rm = new ArrayList<String>();
        final String[] sa = imageToSingleArray(baseFolder, image, 8, 0);
        boolean firstJson = true;
        for (int i = 0; i < sa.length; ++i) {
            if (imageText.size() > i) {
                final String textLine = imageText.get(i);
                if (textLine.contains("<T>")) {
                    if (firstJson) {
                        firstJson = false;
                    }
                    rm.add(sa[i] + imageText.get(i));
                }
                else {
                    rm.add(sa[i] + imageText.get(i));
                }
            }
            else {
                rm.add(sa[i]);
            }
        }
        return rm;
    }
    
    private static RawMessage processLines(final CommandSender sender, final String baseFolder, final List<String> testLs) {
        final RawMessage rm = new RawMessage();
        String image = null;
        final List<String> imageText = new ArrayList<String>();
        for (int i = 0; i < testLs.size() && i >= 0; ++i) {
            final String one = testLs.get(i);
            if (image == null) {
                if (!one.startsWith(CMIImage.imageIndicator)) {
                    rm.addRM(RawMessage.translateRawMessage(sender, one.contains("<T>") ? one : ("<T>" + one + "</T>")));
                    testLs.remove(i);
                    --i;
                }
                else {
                    image = one;
                    testLs.remove(i);
                    --i;
                }
            }
            else {
                if (!one.startsWith(CMIImage.imageTextIndicator)) {
                    break;
                }
                final String text = one.substring(CMIImage.imageTextIndicator.length());
                testLs.remove(i);
                --i;
                imageText.add(text);
            }
        }
        if (image != null) {
            rm.addRM(processImagePart(sender, baseFolder, image, imageText));
        }
        if (!testLs.isEmpty()) {
            rm.addRM(processLines(sender, baseFolder, testLs));
        }
        return rm;
    }
    
    private static List<String> processStringLines(final CommandSender sender, final String baseFolder, final List<String> testLs) {
        final List<String> rm = new ArrayList<String>();
        String image = null;
        final List<String> imageText = new ArrayList<String>();
        for (int i = 0; i < testLs.size() && i >= 0; ++i) {
            final String one = testLs.get(i);
            if (image == null) {
                if (!one.startsWith(CMIImage.imageIndicator)) {
                    rm.add(one);
                    testLs.remove(i);
                    --i;
                }
                else {
                    image = one;
                    testLs.remove(i);
                    --i;
                }
            }
            else {
                if (!one.startsWith(CMIImage.imageTextIndicator)) {
                    break;
                }
                final String text = one.substring(CMIImage.imageTextIndicator.length());
                testLs.remove(i);
                --i;
                imageText.add(text);
            }
        }
        if (image != null) {
            rm.addAll(processImagePartString(baseFolder, image, imageText));
        }
        if (!testLs.isEmpty()) {
            rm.addAll(processStringLines(sender, baseFolder, testLs));
        }
        return rm;
    }
    
    public static CompletableFuture<RawMessage> convertIntoRawMessage(final CommandSender sender, final String baseFolder, final List<String> testLs, final boolean updatePlaceholders) {
        Player player = null;
        final ArrayList<String> lines = new ArrayList<String>(testLs);
        if (updatePlaceholders) {
            if (sender instanceof Player) {
                player = (Player)sender;
            }
            for (int i = 0; i < lines.size(); ++i) {
                if (player != null) {
                    lines.set(i, CMI.getInstance().getPlaceholderAPIManager().updatePlaceHolders(player, (String)lines.get(i)));
                }
            }
        }
        return CompletableFuture.supplyAsync(() -> processLines(sender, baseFolder, lines));
    }
    
    public static CompletableFuture<List<String>> convertLines(final CommandSender sender, final String baseFolder, final List<String> testLs, final boolean updatePlaceholders) {
        Player player = null;
        final ArrayList<String> lines = new ArrayList<String>(testLs);
        if (updatePlaceholders) {
            if (sender instanceof Player) {
                player = (Player)sender;
            }
            for (int i = 0; i < lines.size(); ++i) {
                if (player != null) {
                    lines.set(i, CMI.getInstance().getPlaceholderAPIManager().updatePlaceHolders(player, (String)lines.get(i)));
                }
            }
        }
        return CompletableFuture.supplyAsync(() -> processStringLines(sender, baseFolder, lines));
    }
    
    public Color[][] getArray() {
        return this.array;
    }
    
    public void setArray(final Color[][] array) {
        this.array = array;
    }
    
    public long getTime() {
        return this.time;
    }
    
    public void setTime(final long time) {
        this.time = time;
    }
    
    public String[] getStringArray() {
        return this.stringArray;
    }
    
    public void setStringArray(final String[] stringArray) {
        this.stringArray = stringArray;
    }
    
    static {
        CMIImage.imageIndicator = "img:";
        CMIImage.imageTextIndicator = "imgtext:";
        CMIImage.imageFiller = "\u2b1b";
        CMIImage.imageEmptyFiller = CMIChatColor.GRAY + "_|";
        CMIImage.steveHeadRaw = new String[][] { { "{#2f200d}", "{#2b1e0d}", "{#2f1f0f}", "{#281c0b}", "{#241808}", "{#261a0a}", "{#2b1e0d}", "{#2a1d0d}" }, { "{#2b1e0d}", "{#2b1e0d}", "{#2b1e0d}", "{#332411}", "{#422a12}", "{#3f2a15}", "{#2c1e0e}", "{#281c0b}" }, { "{#2b1e0d}", "{#b6896c}", "{#bd8e72}", "{#c69680}", "{#bd8b72}", "{#bd8e74}", "{#ac765a}", "{#342512}" }, { "{#aa7d67}", "{#b4846d}", "{#aa7d66}", "{#ad806d}", "{#9c725c}", "{#bb8972}", "{#9c694c}", "{#9c694c}" }, { "{#b4846d}", "{#white}", "{#white}", "{#b57b67}", "{#bb8972}", "{#white}", "{#white}", "{#aa7d66}" }, { "{#9c6346}", "{#b37b62}", "{#b78272}", "{#6a4030}", "{#6a4030}", "{#be886c}", "{#a26a47}", "{#805334}" }, { "{#905e43}", "{#965f40}", "{#40200a}", "{#874a3a}", "{#874a3a}", "{#40200a}", "{#8f5e3e}", "{#815339}" }, { "{#6f452c}", "{#6d432b}", "{#40200a}", "{#40200a}", "{#40200a}", "{#40200a}", "{#83553b}", "{#7a4e33}" } };
        CMIImage.steveHead = new Color[8][8];
        for (int i = 0; i < CMIImage.steveHeadRaw.length; ++i) {
            for (int y = 0; y < CMIImage.steveHeadRaw[0].length; ++y) {
                CMIImage.steveHead[i][y] = CMIChatColor.getColor(CMIImage.steveHeadRaw[i][y]).getJavaColor();
            }
        }
        CMIImage.cache = new ConcurrentHashMap<String, CMIImage>();
        CMIImage.failed = new ArrayList<String>();
    }
}
