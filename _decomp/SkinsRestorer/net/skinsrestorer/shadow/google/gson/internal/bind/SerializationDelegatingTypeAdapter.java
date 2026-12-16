// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.google.gson.internal.bind;

import net.skinsrestorer.shadow.google.gson.TypeAdapter;

public abstract class SerializationDelegatingTypeAdapter<T> extends TypeAdapter<T>
{
    public abstract TypeAdapter<T> getSerializationDelegate();
}
