// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.annotations;

import ru.elementcraft.commons.__libraries__.org.hibernate.usertype.CompositeUserType;
import java.lang.annotation.Repeatable;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

@Target({ ElementType.TYPE, ElementType.ANNOTATION_TYPE, ElementType.PACKAGE })
@Retention(RetentionPolicy.RUNTIME)
@Repeatable(CompositeTypeRegistrations.class)
public @interface CompositeTypeRegistration {
    Class<?> embeddableClass();
    
    Class<? extends CompositeUserType<?>> userType();
}
