// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.google.gson;

import net.skinsrestorer.shadow.google.gson.reflect.TypeToken;

public interface TypeAdapterFactory
{
     <T> TypeAdapter<T> create(final Gson p0, final TypeToken<T> p1);
}
