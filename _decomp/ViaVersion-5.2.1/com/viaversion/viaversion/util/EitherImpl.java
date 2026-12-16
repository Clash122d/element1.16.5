// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.util;

import java.util.Objects;
import com.google.common.base.Preconditions;

public class EitherImpl<X, Y> implements Either<X, Y>
{
    private final X left;
    private final Y right;
    
    protected EitherImpl(final X left, final Y value) {
        this.left = left;
        this.right = value;
        Preconditions.checkArgument(left == null || value == null, (Object)"Either.left and Either.right are both present");
        Preconditions.checkArgument(left != null || value != null, (Object)"Either.left and Either.right are both null");
    }
    
    @Override
    public boolean isLeft() {
        return this.left != null;
    }
    
    @Override
    public boolean isRight() {
        return this.right != null;
    }
    
    @Override
    public X left() {
        return this.left;
    }
    
    @Override
    public Y right() {
        return this.right;
    }
    
    @Override
    public String toString() {
        return "Either{" + this.left + ", " + this.right;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final EitherImpl<?, ?> pair = (EitherImpl<?, ?>)o;
        return Objects.equals(this.left, pair.left) && Objects.equals(this.right, pair.right);
    }
    
    @Override
    public int hashCode() {
        int result = (this.left != null) ? this.left.hashCode() : 0;
        result = 31 * result + ((this.right != null) ? this.right.hashCode() : 0);
        return result;
    }
}
