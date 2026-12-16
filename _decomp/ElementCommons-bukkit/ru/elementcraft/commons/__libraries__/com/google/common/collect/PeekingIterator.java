// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.common.collect;

import ru.elementcraft.commons.__libraries__.com.google.errorprone.annotations.CanIgnoreReturnValue;
import ru.elementcraft.commons.__libraries__.com.google.common.annotations.GwtCompatible;
import ru.elementcraft.commons.__libraries__.com.google.errorprone.annotations.DoNotMock;
import java.util.Iterator;

@DoNotMock("Use Iterators.peekingIterator")
@ElementTypesAreNonnullByDefault
@GwtCompatible
public interface PeekingIterator<E> extends Iterator<E>
{
    @ParametricNullness
    E peek();
    
    @ParametricNullness
    @CanIgnoreReturnValue
    E next();
    
    void remove();
}
