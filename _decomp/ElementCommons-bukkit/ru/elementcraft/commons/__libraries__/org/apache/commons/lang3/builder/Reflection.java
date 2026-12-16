// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.builder;

import java.util.Objects;
import java.lang.reflect.Field;

final class Reflection
{
    static Object getUnchecked(final Field field, final Object obj) {
        try {
            return Objects.requireNonNull(field, "field").get(obj);
        }
        catch (final IllegalAccessException e) {
            throw new IllegalArgumentException(e);
        }
    }
}
