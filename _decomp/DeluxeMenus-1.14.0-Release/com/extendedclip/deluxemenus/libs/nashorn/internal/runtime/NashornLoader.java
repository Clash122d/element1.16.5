// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.runtime;

import java.io.InputStream;
import java.io.UncheckedIOException;
import java.net.MalformedURLException;
import java.io.IOException;
import java.util.function.Function;
import java.util.Arrays;
import java.io.File;
import java.net.URL;
import java.net.URLClassLoader;
import java.security.Permissions;
import java.security.PermissionCollection;
import java.security.CodeSource;
import java.lang.reflect.InvocationTargetException;
import java.security.PrivilegedAction;
import java.security.AccessController;
import java.lang.reflect.Method;
import java.security.Permission;
import java.security.SecureClassLoader;

abstract class NashornLoader extends SecureClassLoader
{
    protected static final String OBJECTS_PKG = "com.extendedclip.deluxemenus.libs.nashorn.internal.objects";
    protected static final String RUNTIME_PKG = "com.extendedclip.deluxemenus.libs.nashorn.internal.runtime";
    protected static final String RUNTIME_ARRAYS_PKG = "com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.arrays";
    protected static final String RUNTIME_LINKER_PKG = "com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.linker";
    protected static final String SCRIPTS_PKG = "com.extendedclip.deluxemenus.libs.nashorn.internal.scripts";
    static final Module NASHORN_MODULE;
    private static final Permission[] SCRIPT_PERMISSIONS;
    private static final String MODULE_MANIPULATOR_NAME = "com.extendedclip.deluxemenus.libs.nashorn.internal.scripts.ModuleGraphManipulator";
    private static final byte[] MODULE_MANIPULATOR_BYTES;
    private Method addModuleExport;
    
    NashornLoader(final ClassLoader parent) {
        super(parent);
    }
    
    void loadModuleManipulator() {
        final Class<?> clazz = this.defineClass("com.extendedclip.deluxemenus.libs.nashorn.internal.scripts.ModuleGraphManipulator", NashornLoader.MODULE_MANIPULATOR_BYTES, 0, NashornLoader.MODULE_MANIPULATOR_BYTES.length);
        try {
            Class.forName("com.extendedclip.deluxemenus.libs.nashorn.internal.scripts.ModuleGraphManipulator", true, this);
        }
        catch (final Exception ex) {
            throw new RuntimeException(ex);
        }
        final PrivilegedAction<Void> pa = (PrivilegedAction<Void>)(() -> {
            try {
                (this.addModuleExport = clazz.getDeclaredMethod("addExport", Module.class)).setAccessible(true);
            }
            catch (final NoSuchMethodException | SecurityException ex2) {
                throw new RuntimeException(ex2);
            }
            return null;
        });
        AccessController.doPrivileged(pa);
    }
    
    final void addModuleExport(final Module to) {
        try {
            this.addModuleExport.invoke(null, to);
        }
        catch (final IllegalAccessException | IllegalArgumentException | InvocationTargetException ex) {
            throw new RuntimeException(ex);
        }
    }
    
    static boolean isInNamedModule() {
        return NashornLoader.NASHORN_MODULE.isNamed();
    }
    
    protected static void checkPackageAccess(final String name) {
        final int i = name.lastIndexOf(46);
        if (i != -1) {
            final SecurityManager sm = System.getSecurityManager();
            if (sm != null) {
                final String substring;
                final String pkgName = substring = name.substring(0, i);
                switch (substring) {
                    case "com.extendedclip.deluxemenus.libs.nashorn.internal.runtime":
                    case "com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.arrays":
                    case "com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.linker":
                    case "com.extendedclip.deluxemenus.libs.nashorn.internal.objects":
                    case "com.extendedclip.deluxemenus.libs.nashorn.internal.scripts": {
                        break;
                    }
                    default: {
                        sm.checkPackageAccess(pkgName);
                        break;
                    }
                }
            }
        }
    }
    
    @Override
    protected PermissionCollection getPermissions(final CodeSource codesource) {
        final Permissions permCollection = new Permissions();
        for (final Permission perm : NashornLoader.SCRIPT_PERMISSIONS) {
            permCollection.add(perm);
        }
        return permCollection;
    }
    
    static ClassLoader createClassLoader(final String classPath, final ClassLoader parent) {
        final URL[] urls = pathToURLs(classPath);
        return URLClassLoader.newInstance(urls, parent);
    }
    
    private static URL[] pathToURLs(final String path) {
        final String[] components = path.split(File.pathSeparator);
        return Arrays.stream(components).map((Function<? super String, ?>)File::new).map((Function<? super Object, ?>)NashornLoader::fileToURL).toArray(URL[]::new);
    }
    
    private static URL fileToURL(final File file) {
        String name;
        try {
            name = file.getCanonicalPath();
        }
        catch (final IOException e) {
            name = file.getAbsolutePath();
        }
        name = name.replace(File.separatorChar, '/');
        if (!name.startsWith("/")) {
            name = "/" + name;
        }
        if (!file.isFile()) {
            name = name;
        }
        try {
            return new URL("file", "", name);
        }
        catch (final MalformedURLException e2) {
            throw new IllegalArgumentException("file");
        }
    }
    
    private static byte[] readModuleManipulatorBytes() {
        final PrivilegedAction<byte[]> pa = () -> {
            final String res = "/" + "com.extendedclip.deluxemenus.libs.nashorn.internal.scripts.ModuleGraphManipulator".replace('.', '/') + ".class";
            try (final InputStream in = NashornLoader.class.getResourceAsStream(res)) {
                in.readAllBytes();
                return;
            }
            catch (final IOException exp) {
                throw new UncheckedIOException(exp);
            }
        };
        return AccessController.doPrivileged(pa);
    }
    
    static {
        NASHORN_MODULE = Context.class.getModule();
        MODULE_MANIPULATOR_BYTES = readModuleManipulatorBytes();
        SCRIPT_PERMISSIONS = new Permission[] { new RuntimePermission("accessClassInPackage.org.openjdk.nashorn.internal.runtime"), new RuntimePermission("accessClassInPackage.org.openjdk.nashorn.internal.runtime.linker"), new RuntimePermission("accessClassInPackage.org.openjdk.nashorn.internal.objects"), new RuntimePermission("accessClassInPackage.org.openjdk.nashorn.internal.scripts"), new RuntimePermission("accessClassInPackage.org.openjdk.nashorn.internal.runtime.arrays") };
    }
}
