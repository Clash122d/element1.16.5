// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.command.execute;

import ru.elementcraft.commons.__libraries__.litecommands.factory.FactoryAnnotationResolver;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

@Target({ ElementType.METHOD })
@Retention(RetentionPolicy.RUNTIME)
public @interface Execute {
    public static final FactoryAnnotationResolver<Execute> RESOLVER = new ExecuteAnnotationResolver();
    
    String route() default "";
    
    String[] aliases() default {};
    
    int required() default -1;
    
    int min() default -1;
    
    int max() default -1;
}
