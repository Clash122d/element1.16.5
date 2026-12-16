// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.xyz.jpenilla.pluginbase.legacy;

import com.google.gson.JsonElement;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.serializer.gson.GsonComponentSerializer;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.Component;
import java.lang.reflect.Method;

public final class PaperComponentUtil
{
    private static final String KYORI_PREFIX;
    private static final Object NATIVE_GSON;
    private static final Method NATIVE_DESERIALIZE;
    private static final Method NATIVE_SERIALIZE;
    
    private PaperComponentUtil() {
    }
    
    public static Object toNative(final Component component) {
        if (component.getClass().getName().startsWith(PaperComponentUtil.KYORI_PREFIX)) {
            return component;
        }
        if (PaperComponentUtil.NATIVE_GSON == null || PaperComponentUtil.NATIVE_DESERIALIZE == null) {
            throw new IllegalStateException();
        }
        try {
            return PaperComponentUtil.NATIVE_DESERIALIZE.invoke(PaperComponentUtil.NATIVE_GSON, GsonComponentSerializer.gson().serializeToTree(component));
        }
        catch (final ReflectiveOperationException ex) {
            throw new RuntimeException(ex);
        }
    }
    
    public static Component fromNative(final Object component) {
        if (Component.class.getName().startsWith(PaperComponentUtil.KYORI_PREFIX)) {
            return (Component)component;
        }
        if (PaperComponentUtil.NATIVE_GSON == null || PaperComponentUtil.NATIVE_SERIALIZE == null) {
            throw new IllegalStateException();
        }
        try {
            return GsonComponentSerializer.gson().deserializeFromTree((JsonElement)PaperComponentUtil.NATIVE_SERIALIZE.invoke(PaperComponentUtil.NATIVE_GSON, component));
        }
        catch (final ReflectiveOperationException ex) {
            throw new RuntimeException(ex);
        }
    }
    
    public static Class<?> nativeAdventureComponentClass() {
        try {
            return Class.forName(String.join(".", "net", "kyori", "adventure", "text", "Component"));
        }
        catch (final ClassNotFoundException ex) {
            throw new RuntimeException(ex);
        }
    }
    
    static {
        KYORI_PREFIX = String.join(".", "net", "kyori");
        if (!Environment.paper()) {
            NATIVE_GSON = null;
            NATIVE_DESERIALIZE = null;
            NATIVE_SERIALIZE = null;
        }
        else {
            try {
                final Class<?> gsonClass = Class.forName(String.join(".", "net", "kyori", "adventure", "text", "serializer", "gson", "GsonComponentSerializer"));
                NATIVE_DESERIALIZE = gsonClass.getMethod("deserializeFromTree", JsonElement.class);
                NATIVE_SERIALIZE = gsonClass.getMethod("serializeToTree", nativeAdventureComponentClass());
                NATIVE_GSON = gsonClass.getDeclaredMethod("gson", (Class<?>[])new Class[0]).invoke(null, new Object[0]);
            }
            catch (final ReflectiveOperationException ex) {
                throw new RuntimeException(ex);
            }
        }
    }
}
