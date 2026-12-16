// 
// Decompiled by Procyon v0.6.0
// 

package me.clip.placeholderapi.libs.gson;

import me.clip.placeholderapi.libs.gson.reflect.TypeToken;

public interface TypeAdapterFactory
{
     <T> TypeAdapter<T> create(final Gson p0, final TypeToken<T> p1);
}
