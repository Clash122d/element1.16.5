// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.annotations;

import ru.elementcraft.commons.__libraries__.org.hibernate.usertype.UserCollectionType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.CollectionClassification;
import java.lang.annotation.Repeatable;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

@Target({ ElementType.TYPE, ElementType.PACKAGE, ElementType.ANNOTATION_TYPE })
@Retention(RetentionPolicy.RUNTIME)
@Repeatable(CollectionTypeRegistrations.class)
public @interface CollectionTypeRegistration {
    CollectionClassification classification();
    
    Class<? extends UserCollectionType> type();
    
    Parameter[] parameters() default {};
}
