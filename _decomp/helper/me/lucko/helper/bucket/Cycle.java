// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.bucket;

import javax.annotation.Nonnull;
import java.util.List;

public interface Cycle<E>
{
    @Nonnull
    default <E> Cycle<E> of(@Nonnull final List<E> objects) {
        return new CycleImpl<E>(objects);
    }
    
    int cursor();
    
    void setCursor(final int p0);
    
    @Nonnull
    E current();
    
    @Nonnull
    E next();
    
    @Nonnull
    E previous();
    
    int nextPosition();
    
    int previousPosition();
    
    @Nonnull
    E peekNext();
    
    @Nonnull
    E peekPrevious();
    
    @Nonnull
    List<E> getBacking();
    
    Cycle<E> copy();
}
