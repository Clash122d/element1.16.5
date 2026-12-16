// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.persistence;

import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.Repeatable;

@Repeatable(SecondaryTables.class)
@Target({ ElementType.TYPE })
@Retention(RetentionPolicy.RUNTIME)
public @interface SecondaryTable {
    String name();
    
    String catalog() default "";
    
    String schema() default "";
    
    PrimaryKeyJoinColumn[] pkJoinColumns() default {};
    
    ForeignKey foreignKey() default @ForeignKey(ConstraintMode.PROVIDER_DEFAULT);
    
    UniqueConstraint[] uniqueConstraints() default {};
    
    Index[] indexes() default {};
}
