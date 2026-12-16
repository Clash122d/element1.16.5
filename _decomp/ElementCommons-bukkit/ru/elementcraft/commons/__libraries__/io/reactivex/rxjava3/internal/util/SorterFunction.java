// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;

public final class SorterFunction<T> implements Function<List<T>, List<T>>
{
    final Comparator<? super T> comparator;
    
    public SorterFunction(final Comparator<? super T> comparator) {
        this.comparator = comparator;
    }
    
    @Override
    public List<T> apply(final List<T> t) {
        Collections.sort(t, this.comparator);
        return t;
    }
}
