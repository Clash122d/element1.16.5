// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.util;

import java.util.Arrays;

public class EnumSelector
{
    public static <T extends Enum<T>> T find(final Class<T> aEnum, final String... names) {
        final int length = names.length;
        int i = 0;
        while (i < length) {
            final String name = names[i];
            try {
                return Enum.valueOf(aEnum, name);
            }
            catch (final IllegalArgumentException ex) {
                ++i;
                continue;
            }
            break;
        }
        throw new IllegalArgumentException(Arrays.toString(names));
    }
}
