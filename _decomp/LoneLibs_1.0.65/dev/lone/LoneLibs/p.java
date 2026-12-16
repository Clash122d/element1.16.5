// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.LoneLibs;

public class p<T>
{
    public T v;
    
    p(final T varToPointTo) {
        this.v = varToPointTo;
    }
    
    public static <T> p<T> point(final T varToPointTo) {
        return new p<T>(varToPointTo);
    }
    
    public static <T> p<T> empty() {
        return new p<T>(null);
    }
    
    public boolean points() {
        return this.v != null;
    }
    
    public void to(final T varToPointTo) {
        this.v = varToPointTo;
    }
}
