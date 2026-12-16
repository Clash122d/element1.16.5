// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.util;

import java.io.InputStream;
import java.io.Closeable;
import ru.elementcraft.commons.__libraries__.jodd.io.IOUtil;
import java.io.IOException;
import java.util.jar.JarFile;
import java.io.FileInputStream;
import java.util.jar.Manifest;
import java.io.File;
import java.security.AccessController;

public class ClassLoaderUtil
{
    public static ClassLoaderStrategy classLoaderStrategy;
    private static final String[] MANIFESTS;
    
    public static ClassLoader getDefaultClassLoader() {
        ClassLoader cl = getContextClassLoader();
        if (cl == null) {
            final Class callerClass = ClassUtil.getCallerClass(2);
            cl = callerClass.getClassLoader();
        }
        return cl;
    }
    
    public static ClassLoader getContextClassLoader() {
        if (System.getSecurityManager() == null) {
            return Thread.currentThread().getContextClassLoader();
        }
        return AccessController.doPrivileged(() -> Thread.currentThread().getContextClassLoader());
    }
    
    public static ClassLoader getSystemClassLoader() {
        if (System.getSecurityManager() == null) {
            return ClassLoader.getSystemClassLoader();
        }
        return AccessController.doPrivileged(ClassLoader::getSystemClassLoader);
    }
    
    public static Manifest getClasspathItemManifest(final File classpathItem) {
        Manifest manifest = null;
        if (classpathItem.isFile()) {
            FileInputStream fis = null;
            try {
                fis = new FileInputStream(classpathItem);
                final JarFile jar = new JarFile(classpathItem);
                manifest = jar.getManifest();
            }
            catch (final IOException ex) {}
            finally {
                IOUtil.close(fis);
            }
        }
        else {
            final File metaDir = new File(classpathItem, "META-INF");
            File manifestFile = null;
            if (metaDir.isDirectory()) {
                for (final String m : ClassLoaderUtil.MANIFESTS) {
                    final File mFile = new File(metaDir, m);
                    if (mFile.isFile()) {
                        manifestFile = mFile;
                        break;
                    }
                }
            }
            if (manifestFile != null) {
                FileInputStream fis2 = null;
                try {
                    fis2 = new FileInputStream(manifestFile);
                    manifest = new Manifest(fis2);
                }
                catch (final IOException ex2) {}
                finally {
                    IOUtil.close(fis2);
                }
            }
        }
        return manifest;
    }
    
    public static String getClasspathItemBaseDir(final File classpathItem) {
        String base;
        if (classpathItem.isFile()) {
            base = classpathItem.getParent();
        }
        else {
            base = classpathItem.toString();
        }
        return base;
    }
    
    public static InputStream getClassAsStream(final Class clazz) throws IOException {
        return ResourcesUtil.getResourceAsStream(ClassUtil.convertClassNameToFileName(clazz), clazz.getClassLoader());
    }
    
    public static InputStream getClassAsStream(final String className) throws IOException {
        return ResourcesUtil.getResourceAsStream(ClassUtil.convertClassNameToFileName(className));
    }
    
    public static InputStream getClassAsStream(final String className, final ClassLoader classLoader) throws IOException {
        return ResourcesUtil.getResourceAsStream(ClassUtil.convertClassNameToFileName(className), classLoader);
    }
    
    public static Class loadClass(final String className) throws ClassNotFoundException {
        return ClassLoaderUtil.classLoaderStrategy.loadClass(className, null);
    }
    
    public static Class loadClass(final String className, final ClassLoader classLoader) throws ClassNotFoundException {
        return ClassLoaderUtil.classLoaderStrategy.loadClass(className, classLoader);
    }
    
    public static String classLocation(final Class clazz) {
        return clazz.getProtectionDomain().getCodeSource().getLocation().getPath();
    }
    
    static {
        ClassLoaderUtil.classLoaderStrategy = new ClassLoaderStrategy.DefaultClassLoaderStrategy();
        MANIFESTS = new String[] { "Manifest.mf", "manifest.mf", "MANIFEST.MF" };
    }
}
