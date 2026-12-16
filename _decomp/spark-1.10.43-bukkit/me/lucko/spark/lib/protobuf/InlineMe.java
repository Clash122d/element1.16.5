// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.lib.protobuf;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.Documented;

@Documented
@Target({ ElementType.METHOD, ElementType.CONSTRUCTOR })
@interface InlineMe {
    String replacement();
    
    String[] imports() default {};
    
    String[] staticImports() default {};
}
