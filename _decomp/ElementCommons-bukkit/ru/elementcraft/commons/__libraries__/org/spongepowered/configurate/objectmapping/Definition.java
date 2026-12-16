// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping;

import com.google.auto.value.AutoValue;
import java.lang.annotation.Annotation;

@AutoValue
abstract class Definition<A extends Annotation, T, F>
{
    static <A extends Annotation, T, F> Definition<A, T, F> of(final Class<A> annotation, final Class<T> type, final F factory) {
        return new AutoValue_Definition<A, T, F>(annotation, type, factory);
    }
    
    abstract Class<A> annotation();
    
    abstract Class<T> type();
    
    abstract F factory();
}
