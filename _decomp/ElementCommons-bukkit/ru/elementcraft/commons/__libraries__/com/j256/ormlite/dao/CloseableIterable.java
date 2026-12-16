// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao;

public interface CloseableIterable<T> extends Iterable<T>
{
    CloseableIterator<T> closeableIterator();
}
