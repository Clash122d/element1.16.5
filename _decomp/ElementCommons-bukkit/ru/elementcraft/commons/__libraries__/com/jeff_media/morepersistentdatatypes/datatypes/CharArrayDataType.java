// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.jeff_media.morepersistentdatatypes.datatypes;

import org.bukkit.persistence.PersistentDataAdapterContext;
import org.jetbrains.annotations.NotNull;
import org.bukkit.persistence.PersistentDataType;

public class CharArrayDataType implements PersistentDataType<int[], char[]>
{
    @NotNull
    public Class<int[]> getPrimitiveType() {
        return int[].class;
    }
    
    @NotNull
    public Class<char[]> getComplexType() {
        return char[].class;
    }
    
    @NotNull
    public int[] toPrimitive(final char[] chars, @NotNull final PersistentDataAdapterContext context) {
        final int[] ints = new int[chars.length];
        for (int i = 0; i < chars.length; ++i) {
            ints[i] = chars[i];
        }
        return ints;
    }
    
    @NotNull
    public char[] fromPrimitive(final int[] ints, @NotNull final PersistentDataAdapterContext context) {
        final char[] chars = new char[ints.length];
        for (int i = 0; i < ints.length; ++i) {
            chars[i] = (char)ints[i];
        }
        return chars;
    }
}
