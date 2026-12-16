// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.util;

public class StringBuilderPool
{
    public static final StringBuilderPool DEFAULT;
    private final ThreadLocal<StringBuilder> pool;
    
    public StringBuilderPool() {
        this.pool = ThreadLocal.withInitial(() -> new StringBuilder(512));
    }
    
    public StringBuilder stringBuilder() {
        final StringBuilder sb = this.pool.get();
        sb.setLength();
        return sb;
    }
    
    static {
        DEFAULT = new StringBuilderPool();
    }
}
