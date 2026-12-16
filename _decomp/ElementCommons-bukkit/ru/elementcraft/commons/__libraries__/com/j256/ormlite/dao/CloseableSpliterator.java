// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao;

import java.util.Spliterator;

public interface CloseableSpliterator<T> extends Spliterator<T>, AutoCloseable
{
    void closeQuietly();
}
