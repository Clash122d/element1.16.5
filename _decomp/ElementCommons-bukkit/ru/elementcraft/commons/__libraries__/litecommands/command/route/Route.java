// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.command.route;

import ru.elementcraft.commons.__libraries__.litecommands.factory.FactoryAnnotationResolver;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

@Target({ ElementType.TYPE, ElementType.METHOD })
@Retention(RetentionPolicy.RUNTIME)
public @interface Route {
    public static final FactoryAnnotationResolver<Route> RESOLVER = new RouteAnnotationResolver();
    
    String name();
    
    String[] aliases() default {};
}
