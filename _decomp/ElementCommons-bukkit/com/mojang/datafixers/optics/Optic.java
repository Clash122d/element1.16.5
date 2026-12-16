// 
// Decompiled by Procyon v0.6.0
// 

package com.mojang.datafixers.optics;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import ru.elementcraft.commons.__libraries__.com.google.common.reflect.TypeToken;
import java.util.Set;
import com.mojang.datafixers.kinds.App2;
import java.util.function.Function;
import com.mojang.datafixers.kinds.K2;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.K1;

public interface Optic<Proof extends K1, S, T, A, B>
{
     <P extends K2> Function<App2<P, A, B>, App2<P, S, T>> eval(final App<? extends Proof, P> p0);
    
    default <Proof2 extends K1> Optional<Optic<? super Proof2, S, T, A, B>> upCast(final Set<TypeToken<? extends K1>> proofBounds, final TypeToken<Proof2> proof) {
        if (proofBounds.stream().allMatch(bound -> bound.isSupertypeOf(proof))) {
            return Optional.of(this);
        }
        return Optional.empty();
    }
    
    record CompositionOptic<Proof extends K1, S, T, A, B>(List<? extends Optic<? super Proof, ?, ?, ?, ?>> optics) implements Optic<Proof, S, T, A, B> {
        @Override
        public <P extends K2> Function<App2<P, A, B>, App2<P, S, T>> eval(final App<? extends Proof, P> proof) {
            final List<Function<? extends App2<P, ?, ?>, ? extends App2<P, ?, ?>>> functions = new ArrayList<Function<? extends App2<P, ?, ?>, ? extends App2<P, ?, ?>>>(this.optics.size());
            for (int i = this.optics.size() - 1; i >= 0; --i) {
                functions.add(((Optic)this.optics.get(i)).eval(proof));
            }
            return (Function<App2<P, A, B>, App2<P, S, T>>)(input -> {
                App2<Object, ?, ?> result = input;
                functions.iterator();
                final Iterator iterator;
                while (iterator.hasNext()) {
                    final Function<? extends App2<Object, ?, ?>, ? extends App2<Object, ?, ?>> function = iterator.next();
                    result = applyUnchecked(function, result);
                }
                return result;
            });
        }
        
        private static <P extends K2, T extends App2<P, ?, ?>> App2<P, ?, ?> applyUnchecked(final Function<T, ? extends App2<P, ?, ?>> function, final App2<P, ?, ?> input) {
            return (App2)function.apply((T)input);
        }
        
        @Override
        public String toString() {
            return "(" + (String)this.optics.stream().map((Function<? super Object, ?>)Object::toString).collect((Collector<? super Object, ?, String>)Collectors.joining(" \u25e6 "));
        }
    }
}
