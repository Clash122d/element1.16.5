// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.utility;

import java.util.Iterator;
import java.util.ArrayList;
import java.io.Closeable;
import java.util.List;

@Deprecated
public class Closer implements AutoCloseable
{
    private final List<Closeable> list;
    
    private Closer() {
        this.list = new ArrayList<Closeable>();
    }
    
    public static Closer create() {
        return new Closer();
    }
    
    public static void closeQuietly(final Closeable close) {
        try {
            close.close();
        }
        catch (final Throwable t) {}
    }
    
    public <C extends Closeable> C register(final C close) {
        this.list.add(close);
        return close;
    }
    
    @Override
    public void close() {
        for (final Closeable close : this.list) {
            closeQuietly(close);
        }
    }
}
