// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.annotations;

import ru.elementcraft.commons.__libraries__.org.hibernate.generator.internal.SourceGeneration;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import ru.elementcraft.commons.__libraries__.org.hibernate.Remove;

@Deprecated(since = "6.2")
@Remove
@Target({ ElementType.METHOD, ElementType.FIELD })
@Retention(RetentionPolicy.RUNTIME)
@ValueGenerationType(generatedBy = SourceGeneration.class)
public @interface Source {
    SourceType value() default SourceType.VM;
}
