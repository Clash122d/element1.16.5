// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

public class rv<A, B>
{
    public final A TR;
    public final B TS;
    
    public rv(final A tr, final B ts) {
        this.TR = tr;
        this.TS = ts;
    }
    
    public static <A, B> rv<A, B> f(final A a, final B b) {
        return new rv<A, B>(a, b);
    }
}
