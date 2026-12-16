// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util;

import java.util.Iterator;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.BiFunction;

public final class MergerBiFunction<T> implements BiFunction<List<T>, List<T>, List<T>>
{
    final Comparator<? super T> comparator;
    
    public MergerBiFunction(final Comparator<? super T> comparator) {
        this.comparator = comparator;
    }
    
    @Override
    public List<T> apply(final List<T> a, final List<T> b) {
        final int n = a.size() + b.size();
        if (n == 0) {
            return new ArrayList<T>();
        }
        final List<T> both = new ArrayList<T>(n);
        final Iterator<T> at = a.iterator();
        final Iterator<T> bt = b.iterator();
        T s1 = at.hasNext() ? at.next() : null;
        T s2 = bt.hasNext() ? bt.next() : null;
        while (s1 != null && s2 != null) {
            if (this.comparator.compare((Object)s1, (Object)s2) < 0) {
                both.add(s1);
                s1 = (at.hasNext() ? at.next() : null);
            }
            else {
                both.add(s2);
                s2 = (bt.hasNext() ? bt.next() : null);
            }
        }
        if (s1 != null) {
            both.add(s1);
            while (at.hasNext()) {
                both.add(at.next());
            }
        }
        else {
            both.add(s2);
            while (bt.hasNext()) {
                both.add(bt.next());
            }
        }
        return both;
    }
}
