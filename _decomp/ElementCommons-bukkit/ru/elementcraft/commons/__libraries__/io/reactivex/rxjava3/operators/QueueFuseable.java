// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators;

public interface QueueFuseable<T> extends SimpleQueue<T>
{
    public static final int NONE = 0;
    public static final int SYNC = 1;
    public static final int ASYNC = 2;
    public static final int ANY = 3;
    public static final int BOUNDARY = 4;
    
    int requestFusion(final int mode);
}
