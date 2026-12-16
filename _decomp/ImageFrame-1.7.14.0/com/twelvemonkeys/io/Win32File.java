// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.io;

import java.io.FilenameFilter;
import java.io.FileFilter;
import java.io.IOException;
import java.io.File;

final class Win32File extends File
{
    private static final boolean IS_WINDOWS;
    
    private static boolean isWindows() {
        try {
            return System.getProperty("os.name").toLowerCase().indexOf("windows") >= 0;
        }
        catch (final Throwable t) {
            return false;
        }
    }
    
    private Win32File(final File file) {
        super(file.getPath());
    }
    
    public static void main(final String[] array) {
        int n = 0;
        boolean b = false;
        while (array.length > n + 1 && array[n].charAt(0) == '-' && array[n].length() > 1) {
            if (array[n].charAt(1) == 'R' || array[n].equals("--recursive")) {
                b = true;
            }
            else {
                System.err.println("Unknown option: " + array[n]);
            }
            ++n;
        }
        final File wrap = wrap(new File(array[n]));
        System.out.println("file: " + wrap);
        System.out.println("file.getClass(): " + wrap.getClass());
        listFiles(wrap, 0, b);
    }
    
    private static void listFiles(final File obj, final int n, final boolean b) {
        if (obj.isDirectory()) {
            final File[] listFiles = obj.listFiles();
            for (int i = 0; i < n; ++i) {
                System.out.print(" ");
            }
            System.out.println("Contents of " + obj + ": ");
            for (final File obj2 : listFiles) {
                for (int k = 0; k < n; ++k) {
                    System.out.print(" ");
                }
                System.out.println("  " + obj2);
                if (b) {
                    listFiles(obj2, n + 1, n < 4);
                }
            }
        }
    }
    
    public static File wrap(final File file) {
        if (file == null) {
            return null;
        }
        if (!Win32File.IS_WINDOWS) {
            return file;
        }
        if (file instanceof Win32File || file instanceof Win32Lnk) {
            return file;
        }
        if (file.exists() && file.getName().endsWith(".lnk")) {
            try {
                return new Win32Lnk(file);
            }
            catch (final IOException ex) {
                ex.printStackTrace();
            }
        }
        return new Win32File(file);
    }
    
    public static File[] wrap(final File[] array) {
        if (Win32File.IS_WINDOWS) {
            for (int n = 0; array != null && n < array.length; ++n) {
                array[n] = wrap(array[n]);
            }
        }
        return array;
    }
    
    @Override
    public File getAbsoluteFile() {
        return wrap(super.getAbsoluteFile());
    }
    
    @Override
    public File getCanonicalFile() throws IOException {
        return wrap(super.getCanonicalFile());
    }
    
    @Override
    public File getParentFile() {
        return wrap(super.getParentFile());
    }
    
    @Override
    public File[] listFiles() {
        return wrap(super.listFiles());
    }
    
    @Override
    public File[] listFiles(final FileFilter filter) {
        return wrap(super.listFiles(filter));
    }
    
    @Override
    public File[] listFiles(final FilenameFilter filter) {
        return wrap(super.listFiles(filter));
    }
    
    static {
        IS_WINDOWS = isWindows();
    }
}
