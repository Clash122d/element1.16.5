// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.command.amount;

import ru.elementcraft.commons.__libraries__.litecommands.factory.CommandState;
import ru.elementcraft.commons.__libraries__.litecommands.factory.FactoryAnnotationResolver;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

@Target({ ElementType.METHOD })
@Retention(RetentionPolicy.RUNTIME)
public @interface Between {
    public static final FactoryAnnotationResolver<Between> RESOLVER = FactoryAnnotationResolver.of(Between.class, (between, state) -> state.validator(validator -> validator.min(between.min()).max(between.max())));
    
    int min();
    
    int max();
}
