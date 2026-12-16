// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.yaml.snakeyaml.util;

public final class Tuple<T, K>
{
    private final T _1;
    private final K _2;
    
    public Tuple(final T _1, final K _2) {
        this._1 = _1;
        this._2 = _2;
    }
    
    public K _2() {
        return this._2;
    }
    
    public T _1() {
        return this._1;
    }
}
