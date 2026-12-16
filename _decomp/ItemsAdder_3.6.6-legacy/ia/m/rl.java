// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import java.util.StringJoiner;
import java.util.List;
import java.util.regex.PatternSyntaxException;
import org.apache.commons.lang.StringUtils;
import java.text.StringCharacterIterator;
import org.apache.commons.io.FilenameUtils;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.Collection;
import java.util.Arrays;
import java.util.ArrayList;
import java.io.FileFilter;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Objects;
import java.util.Set;
import java.util.Map;
import java.nio.file.Files;
import java.nio.file.attribute.FileAttribute;
import java.io.File;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.apache.commons.lang.reflect.FieldUtils;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.ItemStack;
import java.awt.Color;
import java.util.regex.Matcher;
import net.md_5.bungee.api.ChatColor;
import org.bukkit.entity.Player;
import dev.lone.LoneLibs.chat.Comp;
import java.util.regex.Pattern;
import java.util.Random;

public class rL
{
    public String b;
    public static Random ql;
    private static final Pattern Ul;
    private static final Pattern Um;
    
    public rL() {
        this.b = "1132902";
    }
    
    public static String format(final double n) {
        return a(n, false);
    }
    
    public static String a(final double n, final boolean b) {
        return Comp.round(n, b);
    }
    
    public static float a(final float n, final float n2) {
        return rL.ql.nextFloat() * (n2 - n) + n;
    }
    
    public static double ps() {
        return rL.ql.nextDouble();
    }
    
    public static int a(final int n, final int n2) {
        if (n2 == n) {
            return n2;
        }
        return rL.ql.nextInt(n2 - n + 1) + n;
    }
    
    public static int a(final Random random, final int n, final int n2) {
        if (n2 == n) {
            return n2;
        }
        return random.nextInt(n2 - n + 1) + n;
    }
    
    public static boolean a(final int n) {
        return a(1, 100) <= n;
    }
    
    public static boolean a(final Player player, final String s) {
        return player.hasPermission(s) || player.isOp();
    }
    
    public static String e(final String s) {
        return s.replace("§", "&");
    }
    
    public static String f(String s) {
        if (iY.Gb) {
            for (Matcher matcher = rL.Ul.matcher(s); matcher.find(); matcher = rL.Ul.matcher(s)) {
                s = s.substring(0, matcher.start()) + ChatColor.of(matcher.group().substring(1, matcher.group().length() - 1)) + s.substring(matcher.end());
            }
        }
        return s.replace("&", "§");
    }
    
    public static boolean ea(final String s) {
        return s.contains("§([0-fk-or])") || s.contains("&([0-fk-or])");
    }
    
    public static boolean g(final String input) {
        return input != null && rL.Um.matcher(input).matches();
    }
    
    public static boolean b(final String[] array, final int n) {
        return n <= array.length - 1 && g(array[n]);
    }
    
    private static Color j(final String s) {
        try {
            return new Color(Integer.valueOf(s.substring(1, 3), 16), Integer.valueOf(s.substring(3, 5), 16), Integer.valueOf(s.substring(5, 7), 16));
        }
        catch (final Throwable t) {
            t.printStackTrace();
            return null;
        }
    }
    
    public static org.bukkit.Color eb(String s) {
        if (s == null) {
            return null;
        }
        if (s.endsWith(".0")) {
            s = s.replace(".0", "");
        }
        for (s = s.replace(".", ""); s.length() < 7; s = s) {}
        if (!s.startsWith("#")) {
            s = "#" + s;
        }
        final Color j = j(s);
        return org.bukkit.Color.fromRGB(j.getRed(), j.getGreen(), j.getBlue());
    }
    
    public static String aB(final int rgb) {
        final Color color = new Color(rgb);
        return i(color.getRed(), color.getGreen(), color.getBlue());
    }
    
    public static String a(final org.bukkit.Color color, final boolean b) {
        final Color color2 = new Color(color.asRGB());
        return a(color2.getRed(), color2.getGreen(), color2.getBlue(), b);
    }
    
    public static String i(final int n, final int n2, final int n3) {
        return a(n, n2, n3, true);
    }
    
    public static String a(final int n, final int n2, final int n3, final boolean b) {
        if (b) {
            return String.format("#%02x%02x%02x", n, n2, n3);
        }
        return String.format("%02x%02x%02x", n, n2, n3);
    }
    
    public static org.bukkit.Color aC(final int rgb) {
        final Color color = new Color(rgb);
        return org.bukkit.Color.fromRGB(color.getRed(), color.getGreen(), color.getBlue());
    }
    
    public static int b(final float n, final float n2) {
        return (int)Math.ceil(n / n2);
    }
    
    public static ItemStack a(final ItemStack itemStack, final String displayName) {
        final ItemMeta itemMeta = itemStack.getItemMeta();
        itemMeta.setDisplayName(displayName);
        itemStack.setItemMeta(itemMeta);
        return itemStack;
    }
    
    public static int m(final String s, final int n) {
        try {
            return Integer.parseInt(s);
        }
        catch (final Throwable t) {
            return n;
        }
    }
    
    public static float b(final String s, final float n) {
        try {
            return Float.parseFloat(s);
        }
        catch (final Throwable t) {
            return n;
        }
    }
    
    public static org.bukkit.Color ec(String s) {
        try {
            return (org.bukkit.Color)FieldUtils.readStaticField((Class)org.bukkit.Color.class, s);
        }
        catch (final Exception ex) {
            try {
                if (!g(s)) {
                    if (s == null) {
                        return null;
                    }
                    if (s.endsWith(".0")) {
                        s = s.replace(".0", "");
                    }
                    for (s = s.replace(".", ""); s.length() < 7; s = s) {}
                    if (!s.startsWith("#")) {
                        s = "#" + s;
                    }
                    final Color j = j(s);
                    return org.bukkit.Color.fromRGB(j.getRed(), j.getGreen(), j.getBlue());
                }
                else {
                    org.bukkit.Color.fromBGR(Integer.parseInt(s));
                }
            }
            catch (final Throwable t) {}
            return null;
        }
    }
    
    public static int ed(String s) {
        try {
            return ((org.bukkit.Color)FieldUtils.readStaticField((Class)org.bukkit.Color.class, s)).asRGB();
        }
        catch (final Exception ex) {
            try {
                if (g(s)) {
                    return Integer.parseInt(s);
                }
                if (s == null) {
                    return -1;
                }
                if (s.endsWith(".0")) {
                    s = s.replace(".0", "");
                }
                for (s = s.replace(".", ""); s.length() < 7; s = s) {}
                if (!s.startsWith("#")) {
                    s = "#" + s;
                }
                final Color j = j(s);
                return org.bukkit.Color.fromRGB(j.getRed(), j.getGreen(), j.getBlue()).asRGB();
            }
            catch (final Throwable t) {
                return -1;
            }
        }
    }
    
    public static boolean b(final int n, final int n2, final int n3, final boolean b) {
        if (b) {
            return n >= n2 && n <= n3;
        }
        return n > n2 && n < n3;
    }
    
    public static boolean j(final int n, final int n2, final int n3) {
        return b(n, n2, n3, true);
    }
    
    public static String pt() {
        return a(new Date());
    }
    
    public static String a(final Date date) {
        return new SimpleDateFormat("yyyy-MM-dd_HH-mm").format(date);
    }
    
    public static void pu() {
        try {
            final StackTraceElement[] stackTrace = new Throwable().fillInStackTrace().getStackTrace();
            final StringBuilder sb = new StringBuilder();
            for (int i = 1; i < stackTrace.length; ++i) {
                sb.append(stackTrace[i].getMethodName() + ":" + stackTrace[i].getLineNumber()).append("->");
            }
            System.out.println(sb.toString());
        }
        catch (final Throwable t) {}
    }
    
    public static String o(final int n, final int n2) {
        try {
            final StackTraceElement[] stackTrace = new Throwable().fillInStackTrace().getStackTrace();
            final StringBuilder sb = new StringBuilder();
            for (int n3 = n; n3 < stackTrace.length && n3 < n2; ++n3) {
                sb.append(stackTrace[n3].getMethodName() + ":" + stackTrace[n3].getLineNumber()).append("->");
            }
            return sb.toString();
        }
        catch (final Throwable t) {
            return null;
        }
    }
    
    public static void o(final Player player, final String s) {
        final ItemStack itemStack = new ItemStack(Material.WRITTEN_BOOK);
        Bukkit.getUnsafe().modifyItemStack(itemStack, s);
        player.openBook(itemStack);
    }
    
    public static int k(final int r, final int g, final int b) {
        return new Color(r, g, b, 255).getRGB();
    }
    
    public static boolean l(final String pathname, final boolean b) {
        final File file = new File(pathname);
        if (file.exists()) {
            return true;
        }
        try {
            Files.createDirectories(file.toPath(), (FileAttribute<?>[])new FileAttribute[0]);
        }
        catch (final Throwable t) {
            if (b) {
                t.printStackTrace();
            }
            return false;
        }
        return true;
    }
    
    public static <T, E> Set<T> a(final Map<T, E> map, final E e) {
        return map.entrySet().stream().filter(entry -> Objects.equals(entry.getValue(), b)).map((Function<? super Object, ?>)Map.Entry::getKey).collect((Collector<? super Object, ?, Set<T>>)Collectors.toSet());
    }
    
    public static String r(final File file) {
        return ee(file.getAbsolutePath());
    }
    
    public static String ee(final String s) {
        if (s == null) {
            return null;
        }
        String s2 = s.replace("\\", "/");
        final int index = s2.indexOf("plugins/");
        if (index != -1) {
            s2 = s2.substring(index);
        }
        final int index2 = s2.indexOf("/");
        if (index2 != -1) {
            s2 = s2.substring(index2 + 1);
        }
        final int index3 = s2.indexOf("/");
        if (index3 != -1) {
            s2 = s2.substring(index3 + 1);
        }
        return s2;
    }
    
    public static String ef(final String s) {
        if (s == null) {
            return null;
        }
        String s2 = s.replace("\\", "/");
        final int index = s2.indexOf("plugins/");
        if (index != -1) {
            s2 = s2.substring(index);
        }
        if (s2.startsWith("plugins/ItemsAdder/")) {
            return s2.replace("plugins/ItemsAdder/", "");
        }
        return s2;
    }
    
    public static ArrayList<File> a(final File file, final FileFilter filter) {
        final File[] listFiles = file.listFiles(filter);
        if (listFiles != null) {
            return new ArrayList<File>(Arrays.asList(listFiles));
        }
        return new ArrayList<File>();
    }
    
    public static int s(final File file) {
        final String[] list = file.list();
        if (list == null) {
            return 0;
        }
        return list.length;
    }
    
    public static String t(final File file) {
        String pathname = Bukkit.getServer().getWorldContainer().getAbsolutePath();
        if (pathname.endsWith(".")) {
            pathname = pathname.substring(0, pathname.length() - 2);
        }
        return file.getAbsolutePath().replace(new File(pathname).getParentFile().getAbsolutePath(), "");
    }
    
    public static Path eg(final String pathname) {
        return new File(pathname).toPath();
    }
    
    public static String eh(String s) {
        s = s.replace("\\", "/");
        if (s.startsWith("/")) {
            s = s.substring(1);
        }
        return s;
    }
    
    public static String u(final File file) {
        return eh(file.getAbsolutePath());
    }
    
    public static String F(final String s, final String prefix) {
        if (s.startsWith(prefix)) {
            return s.substring(prefix.length());
        }
        return s;
    }
    
    public static String G(final String s, final String s2) {
        return s.replaceFirst(s2, "");
    }
    
    public static String ei(final String s) {
        return s.substring(s.lastIndexOf(47) + 1);
    }
    
    public static String ej(final String s) {
        return new String(s.getBytes(StandardCharsets.UTF_8));
    }
    
    public static <T> T[] a(final T[] original) {
        return Arrays.copyOf(original, original.length);
    }
    
    public static String v(final File file) {
        return FilenameUtils.getExtension(file.getAbsolutePath());
    }
    
    public static String a(final File file, final boolean b) {
        if (b) {
            return file.getName();
        }
        return FilenameUtils.getBaseName(file.getAbsolutePath());
    }
    
    public static String b(long n) {
        if (-1000L < n && n < 1000L) {
            return n + " B";
        }
        final StringCharacterIterator stringCharacterIterator = new StringCharacterIterator("kMGTPE");
        while (n <= -999950L || n >= 999950L) {
            n /= 1000L;
            stringCharacterIterator.next();
        }
        return String.format("%.1f %cB", n / 1000.0, stringCharacterIterator.current());
    }
    
    public static int l(final int a, final int n, final int b) {
        if (a < n) {
            return n;
        }
        return Math.min(a, b);
    }
    
    public static String H(final String s, final String str) {
        return s.substring(s.indexOf(str));
    }
    
    public static boolean ek(final String regex) {
        try {
            Pattern.compile(regex);
            return StringUtils.countMatches(regex, ":") != 1;
        }
        catch (final PatternSyntaxException ex) {
            return false;
        }
    }
    
    public static boolean aD(final int n) {
        final double n2 = Math.log(n) / Math.log(2.0);
        return Math.ceil(n2) == Math.floor(n2);
    }
    
    public static String s(final List<?> list) {
        final StringJoiner stringJoiner = new StringJoiner(",");
        list.forEach(o -> stringJoiner2.add(o.toString()));
        return stringJoiner.toString();
    }
    
    static {
        rL.ql = new Random();
        Ul = Pattern.compile("%#([A-Fa-f0-9]){6}%");
        Um = Pattern.compile("-?\\d+(\\.\\d+)?");
    }
}
