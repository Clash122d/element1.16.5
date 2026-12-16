// 
// Decompiled by Procyon v0.6.0
// 

package com.mojang.datafixers.optics;

import java.util.Iterator;
import java.util.function.Function;
import java.util.function.BiFunction;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.ImmutableList;
import com.mojang.datafixers.kinds.K1;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.FunctionType;
import com.mojang.datafixers.kinds.Applicative;
import java.util.List;

public final class ListTraversal<A, B> implements Traversal<List<A>, List<B>, A, B>
{
    static final ListTraversal<?, ?> INSTANCE;
    
    private ListTraversal() {
    }
    
    @Override
    public <F extends K1> FunctionType<List<A>, App<F, List<B>>> wander(final Applicative<F, ?> applicative, final FunctionType<A, App<F, B>> input) {
        return (FunctionType<List<A>, App<F, List<B>>>)(as -> {
            App<Object, ImmutableList.Builder<B>> result = applicative.point(ImmutableList.builder());
            as.iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final A a = iterator.next();
                result = (App<Object, ImmutableList.Builder<B>>)applicative.ap2(applicative.point(ImmutableList.Builder::add), result, input.apply(a));
            }
            return applicative.map(ImmutableList.Builder::build, result);
        });
    }
    
    @Override
    public String toString() {
        return "ListTraversal";
    }
    
    static {
        INSTANCE = new ListTraversal<Object, Object>();
    }
}
