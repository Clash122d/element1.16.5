// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.gson.internal.bind;

import ru.elementcraft.commons.__libraries__.com.google.gson.TypeAdapter;

public abstract class SerializationDelegatingTypeAdapter<T> extends TypeAdapter<T>
{
    public abstract TypeAdapter<T> getSerializationDelegate();
}
