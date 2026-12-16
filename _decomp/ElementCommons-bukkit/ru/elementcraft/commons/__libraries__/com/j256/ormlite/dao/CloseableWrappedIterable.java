// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao;

public interface CloseableWrappedIterable<T> extends CloseableIterable<T>, AutoCloseable
{
    void close() throws Exception;
}
