// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.gson;

import de.Keyle.MyPet.util.gson.reflect.TypeToken;

public interface TypeAdapterFactory
{
     <T> TypeAdapter<T> create(final Gson p0, final TypeToken<T> p1);
}
