// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import java.util.zip.ZipEntry;
import java.net.URL;
import java.security.CodeSource;
import java.io.IOException;
import java.util.zip.ZipInputStream;
import java.util.function.Consumer;
import javax.annotation.Nullable;
import dev.lone.LoneLibs.p;
import java.lang.reflect.Constructor;
import lonelibs.dev.lone.fastnbt.nms.Version;

public abstract class iR
{
    private static final String FD;
    private static final String FE = "ia.m";
    
    public static <T> T l(final Class<T> clazz) {
        return a(clazz, false);
    }
    
    public static <T> T a(final Class<T> clazz, final boolean b) {
        final Class<?> a = a(clazz, Version.get());
        if (a == null) {
            a("Failed to find nms implementation for:", clazz, b, null);
            return null;
        }
        try {
            return (T)a.getDeclaredConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
        }
        catch (final Throwable t) {
            a("Failed to instantiate nms implementation for:", clazz, b, t);
            return null;
        }
    }
    
    public static <T> T a(final Class<T> clazz, final Object... array) {
        return a(clazz, false, array);
    }
    
    public static <T> T a(final Class<T> clazz, final boolean b, final Object... initargs) {
        final Class<?> a = a(clazz, Version.get());
        if (a == null) {
            a("Failed to find nms implementation for:", clazz, b, null);
            return null;
        }
        final Class[] array = new Class[initargs.length];
        for (int i = 0; i < initargs.length; ++i) {
            array[i] = initargs[i].getClass();
        }
        final Constructor<Object> b2 = iV.b(a, (Class<?>[])array);
        if (b2 == null) {
            a("Failed to find nms implementation constructor for:", clazz, b, null);
        }
        else {
            try {
                return (T)b2.newInstance(initargs);
            }
            catch (final Throwable t) {
                a("Failed to instantiate nms implementation for:", clazz, b, t);
            }
        }
        return null;
    }
    
    public static <T> Class<?> a(final Class<T> clazz, final Version version) {
        final p empty = p.empty();
        a(iR.FD, "ia.m", clazz3 -> {
            if (!clazz3.isAnnotationPresent(iS.class)) {
                return;
            }
            else {
                final iS is = clazz3.getAnnotation(iS.class);
                if (clazz2.equals(is.type()) && is.version() == version2) {
                    p4.to((Object)clazz3);
                }
                return;
            }
        });
        return (Class)empty.v;
    }
    
    public static <T> Constructor<T> a(final Class<T> clazz, final Class<?>... array) {
        return a(clazz, false, array);
    }
    
    public static <T> Constructor<T> a(final Class<T> clazz, final boolean b, final Class<?>... array) {
        return iV.b(a(clazz, Version.get()), array);
    }
    
    private static <T> void a(final String s, final Class<T> clazz, final boolean b, @Nullable final Throwable cause) {
        ru.dU(s + " " + clazz);
        if (b) {
            return;
        }
        if (cause != null) {
            throw new RuntimeException(cause);
        }
        throw new RuntimeException();
    }
    
    private static void a(final String s, @Nullable final String prefix, final Consumer<Class<?>> consumer) {
        final ClassLoader classLoader = iR.class.getClassLoader();
        final CodeSource codeSource = iR.class.getProtectionDomain().getCodeSource();
        if (codeSource == null) {
            return;
        }
        final URL location = codeSource.getLocation();
        try {
            ZipEntry nextEntry;
            while ((nextEntry = new ZipInputStream(location.openStream()).getNextEntry()) != null) {
                final String name = nextEntry.getName();
                if (!name.endsWith(".class")) {
                    continue;
                }
                final String replace = name.replace("\\", ".").replace("/", ".").replace(".class", "");
                if (!replace.startsWith(s)) {
                    if (prefix == null || !replace.startsWith(prefix)) {
                        continue;
                    }
                }
                try {
                    consumer.accept(classLoader.loadClass(replace));
                }
                catch (final ClassNotFoundException | NoClassDefFoundError | UnsupportedClassVersionError classNotFoundException | NoClassDefFoundError | UnsupportedClassVersionError) {}
            }
        }
        catch (final IOException ex) {
            ru.a("Error getting list of classes in JAR", ex);
        }
    }
    
    static {
        FD = iR.class.getPackageName();
    }
}
