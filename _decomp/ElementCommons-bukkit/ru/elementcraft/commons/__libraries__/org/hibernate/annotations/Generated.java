// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.annotations;

import ru.elementcraft.commons.__libraries__.org.hibernate.generator.EventType;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.internal.GeneratedGeneration;

@ValueGenerationType(generatedBy = GeneratedGeneration.class)
@IdGeneratorType(GeneratedGeneration.class)
@Target({ ElementType.FIELD, ElementType.METHOD })
@Retention(RetentionPolicy.RUNTIME)
public @interface Generated {
    EventType[] event() default { EventType.INSERT };
    
    @Deprecated(since = "6.2")
    GenerationTime value() default GenerationTime.INSERT;
    
    String sql() default "";
    
    boolean writable() default false;
}
