// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.factory;

import java.util.function.BiFunction;
import ru.elementcraft.commons.__libraries__.panda_std.Option;
import java.lang.annotation.Annotation;

public interface FactoryAnnotationResolver<A extends Annotation>
{
    Option<CommandState> resolve(final A p0, final CommandState p1);
    
    default Option<CommandState> tryResolve(final Annotation annotation, final CommandState state) {
        return this.resolve(this.getAnnotationClass().cast(annotation), state);
    }
    
    Class<A> getAnnotationClass();
    
    default <T extends Annotation> FactoryAnnotationResolver<T> of(final Class<T> type, final BiFunction<T, CommandState, CommandState> resolver) {
        return new SimpleAnnotationResolver<T>(type, (t, commandState) -> Option.of((Object)resolver.apply(t, commandState)));
    }
    
    default <T extends Annotation> FactoryAnnotationResolver<T> ofOption(final Class<T> type, final BiFunction<T, CommandState, Option<CommandState>> resolver) {
        return new SimpleAnnotationResolver<T>(type, resolver);
    }
}
