// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.command.permission;

import ru.elementcraft.commons.__libraries__.litecommands.factory.FactoryAnnotationResolver;
import java.lang.annotation.Repeatable;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

@Target({ ElementType.TYPE, ElementType.METHOD })
@Retention(RetentionPolicy.RUNTIME)
@Repeatable(Permissions.class)
public @interface Permission {
    public static final FactoryAnnotationResolver<Permission> RESOLVER = new PermissionsAnnotationResolver();
    public static final FactoryAnnotationResolver<Permissions> REPEATABLE_RESOLVER = new PermissionAnnotationResolver();
    
    String[] value() default {};
}
