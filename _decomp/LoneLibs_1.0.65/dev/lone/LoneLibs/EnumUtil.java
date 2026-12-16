// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.LoneLibs;

import org.bukkit.SoundCategory;
import lonelibs.org.jetbrains.annotations.Nullable;

public class EnumUtil
{
    public static <T extends Enum<T>> boolean isValid(final String str, final Class<T> enumType) {
        try {
            Enum.valueOf(enumType, str);
        }
        catch (final Exception e) {
            return false;
        }
        return true;
    }
    
    @Nullable
    public static <T extends Enum<T>> T safeGet(final String str, final Class<T> enumType) {
        return safeGet(str, enumType, (T)null);
    }
    
    public static <T extends Enum<T>> T safeGet(final String str, final Class<T> enumType, final T fallback) {
        try {
            return Enum.valueOf(enumType, str);
        }
        catch (final Exception e) {
            return fallback;
        }
    }
    
    public static SoundCategory sound(final String str, final SoundCategory def) {
        if (str == null) {
            return def;
        }
        return safeGet(str.toUpperCase(), SoundCategory.class, SoundCategory.MASTER);
    }
    
    public static SoundCategory sound(final String str) {
        return sound(str, SoundCategory.MASTER);
    }
}
