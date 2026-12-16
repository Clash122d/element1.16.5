// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.util;

import com.google.common.base.Preconditions;

public interface Either<X, Y>
{
    default <X, Y> Either<X, Y> left(final X left) {
        Preconditions.checkNotNull((Object)left);
        return new EitherImpl<X, Y>(left, null);
    }
    
    default <X, Y> Either<X, Y> right(final Y right) {
        Preconditions.checkNotNull((Object)right);
        return new EitherImpl<X, Y>(null, right);
    }
    
    boolean isLeft();
    
    boolean isRight();
    
    X left();
    
    Y right();
}
