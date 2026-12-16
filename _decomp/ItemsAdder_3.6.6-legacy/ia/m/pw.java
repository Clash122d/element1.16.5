// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import com.google.common.primitives.Longs;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.io.File;

public class pW
{
    public static Integer b(final File file, final String s) {
        try {
            return Integer.parseInt(new String((byte[])Files.getAttribute(file.toPath(), "user:" + s, new LinkOption[0])));
        }
        catch (final Throwable t) {
            return null;
        }
    }
    
    public static void a(final File file, final String s, final int i) {
        try {
            final long h = h(file);
            Files.setAttribute(file.toPath(), "user:" + s, (Object)Integer.toString(i).getBytes(), new LinkOption[0]);
            if (!file.setLastModified(h)) {
                throw new RuntimeException("Failed to set file lastModified attribute. Check your FTP permissions.");
            }
        }
        catch (final Throwable t) {
            ru.a("Can't set file file attribute " + s + ": " + file.getAbsolutePath(), t);
        }
    }
    
    public static Long c(final File file, final String s) {
        try {
            return Longs.fromByteArray((byte[])Files.getAttribute(file.toPath(), "user:" + s, new LinkOption[0]));
        }
        catch (final Throwable t) {
            return null;
        }
    }
    
    public static void a(final File file, final String s, final long n) {
        try {
            final long h = h(file);
            Files.setAttribute(file.toPath(), "user:" + s, (Object)Longs.toByteArray(n), new LinkOption[0]);
            if (!file.setLastModified(h)) {
                throw new RuntimeException("Failed to set file lastModified attribute. Check your FTP permissions.");
            }
        }
        catch (final Throwable t) {
            ru.a("Can't set file file attribute " + s + ": " + file.getAbsolutePath(), t);
        }
    }
    
    public static void d(final File file, final String s) {
        try {
            final long h = h(file);
            Files.setAttribute(file.toPath(), "user:" + s, (Object)Longs.toByteArray(h), new LinkOption[0]);
            if (!file.setLastModified(h)) {
                throw new RuntimeException("Failed to set file lastModified attribute. Check your FTP permissions.");
            }
        }
        catch (final Throwable t) {
            ru.a("Can't set file file attribute " + s + ": " + file.getAbsolutePath(), t);
        }
    }
    
    public static void a(final File file, final int i, final int j) {
        try {
            final long h = h(file);
            Files.setAttribute(file.toPath(), "user:ia_img_cached_date", Longs.toByteArray(h), new LinkOption[0]);
            Files.setAttribute(file.toPath(), "user:ia_img_height", Integer.toString(i).getBytes(), new LinkOption[0]);
            Files.setAttribute(file.toPath(), "user:ia_img_width", Integer.toString(j).getBytes(), new LinkOption[0]);
            if (!file.setLastModified(h)) {
                throw new RuntimeException("Failed to set file lastModified attribute. Check your FTP permissions.");
            }
        }
        catch (final Throwable t) {
            ru.a("Can't set file file attributes ia_img_cached_date, ia_img_height, ia_img_width: " + file.getAbsolutePath(), t);
        }
    }
    
    public static boolean e(final File file, final String s) {
        try {
            return Longs.fromByteArray((byte[])Files.getAttribute(file.toPath(), "user:" + s, new LinkOption[0])) == file.lastModified();
        }
        catch (final Throwable t) {
            return false;
        }
    }
    
    private static long h(final File file) {
        long n = file.lastModified();
        if (n < 0L) {
            n = System.currentTimeMillis();
        }
        return n;
    }
}
