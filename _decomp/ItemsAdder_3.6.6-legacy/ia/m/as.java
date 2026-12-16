// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.apache.commons.lang.StringEscapeUtils;
import java.awt.image.RenderedImage;
import java.awt.Color;
import dev.lone.itemsadder.Main;
import org.bukkit.ChatColor;
import dev.lone.itemsadder.a;
import javax.imageio.ImageReadParam;
import java.util.Iterator;
import javax.imageio.stream.ImageInputStream;
import javax.imageio.ImageReader;
import javax.imageio.ImageIO;
import java.io.File;
import java.awt.image.BufferedImage;

public class aS extends K implements Cloneable
{
    public static final int kn = 1;
    private static final int ko = 16;
    private static final int kp = 16;
    private String kq;
    String kr;
    String ks;
    int kt;
    int ku;
    int kv;
    String kw;
    boolean kx;
    boolean ky;
    String kz;
    String kA;
    String kB;
    boolean kC;
    
    public static BufferedImage ap(final String pathname) {
        if (pathname == null) {
            return null;
        }
        return e(new File(pathname));
    }
    
    public static BufferedImage e(final File input) {
        if (input == null || !input.exists()) {
            return null;
        }
        final ImageInputStream imageInputStream = ImageIO.createImageInputStream(input);
        final Iterator<ImageReader> imageReaders = ImageIO.getImageReaders(imageInputStream);
        if (!imageReaders.hasNext()) {
            ru.dU("Error initializing PNG image reader. Something's wrong with your Java installation.");
            return null;
        }
        final ImageReader imageReader = imageReaders.next();
        final ImageReadParam defaultReadParam = imageReader.getDefaultReadParam();
        BufferedImage read;
        try {
            imageReader.setInput(imageInputStream, false, true);
            read = imageReader.read(0, defaultReadParam);
        }
        finally {
            imageReader.dispose();
            imageInputStream.close();
        }
        return read;
    }
    
    public aS(final String ks, final String s, String kr, final int kt, final int ku, final String ka, final boolean kx, final boolean ky) {
        super(ks, s);
        this.kt = 0;
        this.ku = 9;
        this.kv = 0;
        this.ks = ks;
        if (kr == null || kr.isEmpty() || kr.equals(" ")) {
            ru.dU("Blank path for font_image '" + this.getNamespacedID() + "'. Please specify one.");
            return;
        }
        if (kr.contains(":")) {
            final String[] split = kr.split(":");
            if (split.length == 2) {
                this.ks = split[0];
                kr = split[1];
            }
            else {
                ru.dU("Bad path for font_image '" + this.getNamespacedID() + "'. It contains " + split.length + " ':' characters. Only one is allowed.");
            }
        }
        if (!kr.endsWith(".png")) {
            kr += ".png";
        }
        this.kB = ":" + s;
        this.kt = kt;
        this.kz = a.bB(ka);
        this.kA = ka;
        this.kx = kx;
        this.ky = ky;
        this.kr = kr;
        this.kq = "assets/" + this.ks + "/textures/" + kr;
        final File b = G.B(this.kq);
        if (b == null || !b.exists()) {
            if (!this.ks.equals("minecraft")) {
                ru.dU("Image not found for font_image '" + this.getNamespacedID() + "'. " + this.kq);
                return;
            }
            this.ku = 16;
            this.kv = 16;
        }
        else {
            try {
                final aT at = new aT(b);
                this.kv = at.kE;
                this.ku = at.kD;
            }
            catch (final Throwable t) {
                ru.a("Error calculating font_image '" + this.getNamespacedID() + "' dimensions. File: " + this.kq, t);
            }
        }
        if (ku != 0) {
            this.kv = a(this.kv, this.ku, ku);
            this.ku = ku;
        }
        if (kt > this.ku) {
            ru.dU(ChatColor.RED + "Error loading font_image '" + this.getNamespacedID() + "': &6y_position &cmust be lower or equal to &6scale_ratio&c (or &6png height&c).");
            ru.dU("&6y_position: " + kt + " &c| &6scale_ratio: " + ku + " &c| &6png height: " + this.ku + "&c. ");
        }
        if (Main.Aw.cP("debug.items.log-font-images-loading")) {
            ru.dT("    size: " + this.kv + "x" + this.ku);
        }
    }
    
    public void cZ() {
        try {
            final File b = G.B(this.kq);
            a(b, e(b));
        }
        catch (final Throwable t) {
            ru.a("Failed to fix transparent pixels of font image '" + this.getNamespacedID() + "'. File: " + this.kq, t);
        }
    }
    
    public File da() {
        return G.B(this.kq);
    }
    
    public aS db() {
        try {
            return (aS)super.clone();
        }
        catch (final CloneNotSupportedException ex) {
            ex.printStackTrace();
            return null;
        }
    }
    
    public void aq(final String kw) {
        this.kw = kw;
        this.kC = b(kw.charAt(0));
    }
    
    public String dc() {
        return this.ks + ":" + this.kr;
    }
    
    public String dd() {
        return this.ks;
    }
    
    public String de() {
        return this.kr;
    }
    
    public int df() {
        return this.kt;
    }
    
    public int getHeight() {
        return this.ku;
    }
    
    public int getWidth() {
        return this.kv;
    }
    
    public void h(final int kv) {
        this.kv = kv;
    }
    
    public String dg() {
        return this.r(true);
    }
    
    public String r(final boolean b) {
        if (b) {
            return aW.e(this.kw, -1);
        }
        return this.kw;
    }
    
    public boolean dh() {
        return this.kx;
    }
    
    public boolean di() {
        return this.ky;
    }
    
    @Deprecated
    public String dj() {
        return this.kA;
    }
    
    public String dk() {
        return this.kz;
    }
    
    @Deprecated
    public String dl() {
        return this.kB;
    }
    
    public boolean dm() {
        return this.kC;
    }
    
    public static boolean b(final String s, final int index) {
        return index <= s.length() - 1 && b(s.charAt(index)) && b(s.charAt(index + 1));
    }
    
    public static boolean b(final char c) {
        return c >= '\ud7fc' && c <= '\udfff';
    }
    
    @Deprecated
    public static int a(final BufferedImage bufferedImage) {
        final int n = 0;
        final int n2 = 0;
        final int width = bufferedImage.getWidth();
        final int height = bufferedImage.getHeight();
        int i;
        for (i = width - 1; i >= 0; --i) {
            final int x = n * width + i;
            for (int j = 0; j < height; ++j) {
                if (new Color(bufferedImage.getRGB(x, n2 * height + j), true).getAlpha() != 0) {
                    return i + 1;
                }
            }
        }
        return i + 1;
    }
    
    public static BufferedImage a(final File file, final BufferedImage bufferedImage) {
        a(bufferedImage, 0, 0);
        a(bufferedImage, bufferedImage.getWidth() - 1, bufferedImage.getHeight() - 1);
        rk.a(bufferedImage, "PNG", file);
        return bufferedImage;
    }
    
    public static void a(final BufferedImage bufferedImage, final int n, final int n2) {
        final Color color = new Color(bufferedImage.getRGB(n, n2), true);
        if (color.getAlpha() < 5) {
            bufferedImage.setRGB(n, n2, new Color(color.getRed(), color.getGreen(), color.getBlue(), 5).getRGB());
        }
    }
    
    public static int a(final int n, final int n2, final int n3) {
        return (int)(n3 * (double)n / n2 + 0.5);
    }
    
    public static String ar(final String s) {
        return StringEscapeUtils.escapeJavaScript(s);
    }
}
