// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.util;

import de.Keyle.MyPet.MyPetApi;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Field;

public class NMSUtil
{
    private static Class<?> SoundEffectClazz;
    private static Field SoundEffectB;
    private static Class<?> MinecraftKeyClazz;
    private static Method MinecraftKeyGetKey;
    
    public static String getSoundEffectId(final Object s) {
        try {
            return (String)NMSUtil.MinecraftKeyGetKey.invoke(NMSUtil.SoundEffectB.get(s), new Object[0]);
        }
        catch (final IllegalAccessException e) {
            e.printStackTrace();
        }
        catch (final InvocationTargetException e2) {
            e2.printStackTrace();
        }
        return null;
    }
    
    private static Class<?> getNMSClass(final String name) {
        final String clazz = "net.minecraft.server." + MyPetApi.getCompatUtil().getInternalVersion() + "." + name;
        try {
            return Class.forName(clazz);
        }
        catch (final ClassNotFoundException e) {
            try {
                throw new Throwable("Unable to find class " + clazz + ".");
            }
            catch (final Throwable throwable) {
                throwable.printStackTrace();
                return null;
            }
        }
    }
    
    static {
        NMSUtil.MinecraftKeyClazz = getNMSClass("MinecraftKey");
        try {
            NMSUtil.MinecraftKeyGetKey = NMSUtil.MinecraftKeyClazz.getDeclaredMethod("getKey", (Class<?>[])new Class[0]);
        }
        catch (final NoSuchMethodException e) {
            e.printStackTrace();
        }
        NMSUtil.SoundEffectClazz = getNMSClass("SoundEffect");
        for (final Field f : NMSUtil.SoundEffectClazz.getDeclaredFields()) {
            if (f.getType().toString().contains("MinecraftKey")) {
                f.setAccessible(true);
                NMSUtil.SoundEffectB = f;
            }
        }
        if (NMSUtil.SoundEffectB == null) {
            try {
                throw new Throwable("Unable to find sound effect key field.");
            }
            catch (final Throwable throwable) {
                throwable.printStackTrace();
            }
        }
    }
}
