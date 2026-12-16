// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.core.unsafe;

import java.lang.reflect.Field;
import org.by1337.blib.util.invoke.LambdaMetafactoryUtil;
import org.bukkit.plugin.java.JavaPlugin;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles;
import sun.misc.Unsafe;
import java.net.URL;
import java.net.MalformedURLException;
import java.io.File;
import org.bukkit.plugin.Plugin;
import java.util.function.Function;
import java.lang.invoke.MethodHandle;
import org.by1337.blib.unsafe.PluginClasspathUtil;

public class PluginClasspathUtilImpl implements PluginClasspathUtil
{
    private static final MethodHandle ADD_URL;
    private static final MethodHandle DEFINE_CLASS;
    private static final Function<Plugin, ClassLoader> GET_CLASS_LOADER;
    
    @Override
    public void addUrl(final Plugin plugin, final File file) {
        try {
            this.addUrl(plugin, file.toPath().toUri().toURL());
        }
        catch (final MalformedURLException e) {
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public void addUrl(final Plugin plugin, final URL url) {
        try {
            PluginClasspathUtilImpl.ADD_URL.invoke((ClassLoader)PluginClasspathUtilImpl.GET_CLASS_LOADER.apply(plugin), url);
        }
        catch (final Throwable e) {
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public Class<?> defineClass(final Plugin plugin, final String name, final byte[] b, final int off, final int len) {
        try {
            return PluginClasspathUtilImpl.DEFINE_CLASS.invoke((ClassLoader)PluginClasspathUtilImpl.GET_CLASS_LOADER.apply(plugin), name, b, off, len);
        }
        catch (final Throwable e) {
            throw new RuntimeException(e);
        }
    }
    
    static {
        try {
            final Field theUnsafe = Unsafe.class.getDeclaredField("theUnsafe");
            theUnsafe.setAccessible(true);
            final Unsafe unsafe = (Unsafe)theUnsafe.get(null);
            final Field implLookup = MethodHandles.Lookup.class.getDeclaredField("IMPL_LOOKUP");
            final MethodHandles.Lookup lookup = (MethodHandles.Lookup)unsafe.getObject(unsafe.staticFieldBase(implLookup), unsafe.staticFieldOffset(implLookup));
            final Class<?> urlClassType = Class.forName("java.net.URLClassLoader");
            ADD_URL = lookup.findVirtual(urlClassType, "addURL", MethodType.methodType(Void.TYPE, URL.class));
            DEFINE_CLASS = lookup.findVirtual(urlClassType, "defineClass", MethodType.methodType(Class.class, String.class, byte[].class, Integer.TYPE, Integer.TYPE));
            final Field classLoader = JavaPlugin.class.getDeclaredField("classLoader");
            classLoader.setAccessible(true);
            GET_CLASS_LOADER = LambdaMetafactoryUtil.getterOf(classLoader);
        }
        catch (final Throwable t) {
            throw new ExceptionInInitializerError(t);
        }
    }
}
