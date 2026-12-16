// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.gson;

import java.lang.reflect.Type;

public interface JsonSerializer<T>
{
    JsonElement serialize(final T p0, final Type p1, final JsonSerializationContext p2);
}
