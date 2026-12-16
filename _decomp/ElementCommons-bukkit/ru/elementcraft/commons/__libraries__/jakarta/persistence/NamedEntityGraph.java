// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.persistence;

import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.Repeatable;

@Repeatable(NamedEntityGraphs.class)
@Target({ ElementType.TYPE })
@Retention(RetentionPolicy.RUNTIME)
public @interface NamedEntityGraph {
    String name() default "";
    
    NamedAttributeNode[] attributeNodes() default {};
    
    boolean includeAllAttributes() default false;
    
    NamedSubgraph[] subgraphs() default {};
    
    NamedSubgraph[] subclassSubgraphs() default {};
}
