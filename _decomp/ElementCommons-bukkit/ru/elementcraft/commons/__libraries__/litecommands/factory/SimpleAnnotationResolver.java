// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.factory;

import ru.elementcraft.commons.__libraries__.panda_std.Option;
import java.util.function.BiFunction;
import java.lang.annotation.Annotation;

class SimpleAnnotationResolver<A extends Annotation> implements FactoryAnnotationResolver<A>
{
    private final Class<A> annotationClass;
    private final BiFunction<A, CommandState, Option<CommandState>> resolver;
    
    SimpleAnnotationResolver(final Class<A> annotationClass, final BiFunction<A, CommandState, Option<CommandState>> resolver) {
        this.annotationClass = annotationClass;
        this.resolver = resolver;
    }
    
    @Override
    public Class<A> getAnnotationClass() {
        return this.annotationClass;
    }
    
    @Override
    public Option<CommandState> resolve(final A annotation, final CommandState state) {
        if (this.annotationClass.isInstance(annotation)) {
            return this.resolver.apply(this.annotationClass.cast(annotation), state);
        }
        throw new IllegalArgumentException("Annotation " + this.annotationClass.getName() + " is not instance of " + annotation.getClass().getName());
    }
}
