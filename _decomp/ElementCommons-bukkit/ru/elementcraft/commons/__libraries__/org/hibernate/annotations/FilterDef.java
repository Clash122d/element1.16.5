// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.annotations;

import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import java.lang.annotation.Repeatable;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

@Target({ ElementType.TYPE, ElementType.PACKAGE })
@Retention(RetentionPolicy.RUNTIME)
@Repeatable(FilterDefs.class)
public @interface FilterDef {
    String name();
    
    String defaultCondition() default "";
    
    ParamDef[] parameters() default {};
    
    boolean autoEnabled() default false;
    
    @Incubating
    boolean applyToLoadByKey() default false;
}
