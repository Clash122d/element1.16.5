// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.annotations;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import java.lang.annotation.Repeatable;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.Inherited;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

@Target({ ElementType.PACKAGE, ElementType.TYPE })
@Inherited
@Retention(RetentionPolicy.RUNTIME)
@Repeatable(JdbcTypeRegistrations.class)
public @interface JdbcTypeRegistration {
    Class<? extends JdbcType> value();
    
    int registrationCode() default Integer.MIN_VALUE;
}
