// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.annotations;

import ru.elementcraft.commons.__libraries__.org.hibernate.generator.Generator;
import java.lang.annotation.Repeatable;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

@Target({ ElementType.PACKAGE, ElementType.TYPE, ElementType.METHOD, ElementType.FIELD })
@Retention(RetentionPolicy.RUNTIME)
@Repeatable(GenericGenerators.class)
@Deprecated(since = "6.5")
public @interface GenericGenerator {
    String name();
    
    Class<? extends Generator> type() default Generator.class;
    
    @Deprecated(since = "6.2")
    String strategy() default "native";
    
    Parameter[] parameters() default {};
}
