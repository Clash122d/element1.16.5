// 
// Decompiled by Procyon v0.6.0
// 

package blib.com.mojang.datafixers;

import java.util.Objects;
import blib.com.mojang.datafixers.types.templates.RecursivePoint;
import blib.com.mojang.datafixers.types.Type;
import java.util.BitSet;

record RewriteResult<A, B>(View<A, B> view, BitSet recData) {
    public static <A, B> RewriteResult<A, B> create(final View<A, B> view, final BitSet recData) {
        return new RewriteResult<A, B>(view, recData);
    }
    
    public static <A> RewriteResult<A, A> nop(final Type<A> type) {
        return new RewriteResult<A, A>(View.nopView(type), new BitSet());
    }
    
    public <C> RewriteResult<C, B> compose(final RewriteResult<C, A> that) {
        BitSet newData;
        if (this.view.type() instanceof RecursivePoint.RecursivePointType && that.view.type() instanceof RecursivePoint.RecursivePointType) {
            newData = (BitSet)this.recData.clone();
            newData.or(that.recData);
        }
        else {
            newData = this.recData;
        }
        return create((View<C, B>)this.view.compose((View<A, A>)that.view), newData);
    }
    
    @Override
    public String toString() {
        return "RR[" + this.view;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final RewriteResult<?, ?> that = (RewriteResult<?, ?>)o;
        return Objects.equals(this.view, that.view);
    }
    
    @Override
    public int hashCode() {
        return this.view.hashCode();
    }
}
