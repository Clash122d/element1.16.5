// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.collections4.functors;

import ru.elementcraft.commons.__libraries__.org.apache.commons.collections4.Predicate;

public interface PredicateDecorator<T> extends Predicate<T>
{
    Predicate<? super T>[] getPredicates();
}
