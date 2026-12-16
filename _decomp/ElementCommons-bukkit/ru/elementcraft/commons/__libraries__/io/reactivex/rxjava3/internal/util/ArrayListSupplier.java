// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util;

import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;
import java.util.List;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Supplier;

public enum ArrayListSupplier implements Supplier<List<Object>>, Function<Object, List<Object>>
{
    INSTANCE;
    
    public static <T> Supplier<List<T>> asSupplier() {
        return (Supplier<List<T>>)ArrayListSupplier.INSTANCE;
    }
    
    public static <T, O> Function<O, List<T>> asFunction() {
        return (Function<O, List<T>>)ArrayListSupplier.INSTANCE;
    }
    
    @Override
    public List<Object> get() {
        return new ArrayList<Object>();
    }
    
    @Override
    public List<Object> apply(final Object o) {
        return new ArrayList<Object>();
    }
}
