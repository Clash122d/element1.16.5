// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util;

import java.util.List;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.BiFunction;

public enum ListAddBiConsumer implements BiFunction<List, Object, List>
{
    INSTANCE;
    
    public static <T> BiFunction<List<T>, T, List<T>> instance() {
        return (BiFunction<List<T>, T, List<T>>)ListAddBiConsumer.INSTANCE;
    }
    
    @Override
    public List apply(final List t1, final Object t2) {
        t1.add(t2);
        return t1;
    }
}
