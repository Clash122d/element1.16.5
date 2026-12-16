// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.annotations;

import ru.elementcraft.commons.__libraries__.org.hibernate.tuple.ValueGenerator;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import ru.elementcraft.commons.__libraries__.org.hibernate.tuple.VmValueGeneration;

@ValueGenerationType(generatedBy = VmValueGeneration.class)
@Retention(RetentionPolicy.RUNTIME)
@Target({ ElementType.FIELD, ElementType.METHOD })
@Deprecated(since = "6.0")
public @interface GeneratorType {
    Class<? extends ValueGenerator<?>> type();
    
    GenerationTime when() default GenerationTime.ALWAYS;
}
