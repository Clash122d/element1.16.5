// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.annotations;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.BasicJavaType;
import java.lang.annotation.Repeatable;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.Inherited;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

@Target({ ElementType.PACKAGE, ElementType.TYPE, ElementType.ANNOTATION_TYPE })
@Inherited
@Retention(RetentionPolicy.RUNTIME)
@Repeatable(JavaTypeRegistrations.class)
public @interface JavaTypeRegistration {
    Class<?> javaType();
    
    Class<? extends BasicJavaType<?>> descriptorClass();
}
