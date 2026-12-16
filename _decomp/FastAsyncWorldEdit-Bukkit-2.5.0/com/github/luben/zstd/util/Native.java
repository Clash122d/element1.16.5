// 
// Decompiled by Procyon v0.6.0
// 

package com.github.luben.zstd.util;

import java.io.InputStream;
import java.io.IOException;
import java.io.FileOutputStream;
import java.io.File;

public enum Native
{
    private static final String nativePathOverride = "ZstdNativePath";
    private static final String libnameShort = "zstd-jni";
    private static final String libname = "libzstd-jni";
    private static final String errorMsg;
    private static boolean loaded;
    
    private static String osName() {
        final String replace = System.getProperty("os.name").toLowerCase().replace(' ', '_');
        if (replace.startsWith("win")) {
            return "win";
        }
        if (replace.startsWith("mac")) {
            return "darwin";
        }
        return replace;
    }
    
    private static String osArch() {
        return System.getProperty("os.arch");
    }
    
    private static String libExtension() {
        if (osName().contains("os_x") || osName().contains("darwin")) {
            return "dylib";
        }
        if (osName().contains("win")) {
            return "dll";
        }
        return "so";
    }
    
    private static String resourceName() {
        return "/" + osName() + "/" + osArch() + "/" + "libzstd-jni" + "." + libExtension();
    }
    
    public static synchronized boolean isLoaded() {
        return Native.loaded;
    }
    
    public static synchronized void load() {
        load(null);
    }
    
    public static synchronized void load(final File directory) {
        if (Native.loaded) {
            return;
        }
        final String resourceName = resourceName();
        final String property = System.getProperty("ZstdNativePath");
        if (property != null) {
            System.load(property);
        }
        try {
            Class.forName("org.osgi.framework.BundleEvent");
            System.loadLibrary("libzstd-jni");
            Native.loaded = true;
        }
        catch (final Throwable t) {
            final InputStream resourceAsStream = Native.class.getResourceAsStream(resourceName);
            if (resourceAsStream == null) {
                try {
                    System.loadLibrary("zstd-jni");
                    Native.loaded = true;
                    return;
                }
                catch (final UnsatisfiedLinkError unsatisfiedLinkError) {
                    final UnsatisfiedLinkError unsatisfiedLinkError2 = new UnsatisfiedLinkError(unsatisfiedLinkError.getMessage() + "\n" + Native.errorMsg);
                    unsatisfiedLinkError2.setStackTrace(unsatisfiedLinkError.getStackTrace());
                    throw unsatisfiedLinkError2;
                }
            }
            File tempFile = null;
            FileOutputStream fileOutputStream = null;
            try {
                tempFile = File.createTempFile("libzstd-jni", "." + libExtension(), directory);
                tempFile.deleteOnExit();
                fileOutputStream = new FileOutputStream(tempFile);
                final byte[] array = new byte[4096];
                while (true) {
                    final int read = resourceAsStream.read(array);
                    if (read == -1) {
                        break;
                    }
                    fileOutputStream.write(array, 0, read);
                }
                try {
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    fileOutputStream = null;
                }
                catch (final IOException ex) {}
                try {
                    System.load(tempFile.getAbsolutePath());
                }
                catch (final UnsatisfiedLinkError unsatisfiedLinkError3) {
                    try {
                        System.loadLibrary("zstd-jni");
                    }
                    catch (final UnsatisfiedLinkError unsatisfiedLinkError4) {
                        final UnsatisfiedLinkError unsatisfiedLinkError5 = new UnsatisfiedLinkError(unsatisfiedLinkError3.getMessage() + "\n" + unsatisfiedLinkError4.getMessage() + "\n" + Native.errorMsg);
                        unsatisfiedLinkError5.setStackTrace(unsatisfiedLinkError4.getStackTrace());
                        throw unsatisfiedLinkError5;
                    }
                }
                Native.loaded = true;
            }
            catch (final IOException ex2) {
                final ExceptionInInitializerError exceptionInInitializerError = new ExceptionInInitializerError("Cannot unpack libzstd-jni: " + ex2.getMessage());
                exceptionInInitializerError.setStackTrace(ex2.getStackTrace());
                throw exceptionInInitializerError;
            }
            finally {
                try {
                    resourceAsStream.close();
                    if (fileOutputStream != null) {
                        fileOutputStream.close();
                    }
                    if (tempFile != null && tempFile.exists()) {
                        tempFile.delete();
                    }
                }
                catch (final IOException ex3) {}
            }
        }
    }
    
    static {
        errorMsg = "Unsupported OS/arch, cannot find " + resourceName() + " or load " + "zstd-jni" + " from system libraries. Please try building from source the jar or providing " + "libzstd-jni" + " in your system.";
        Native.loaded = false;
    }
}
