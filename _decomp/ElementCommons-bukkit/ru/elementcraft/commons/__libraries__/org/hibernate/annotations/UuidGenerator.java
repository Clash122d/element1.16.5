// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.annotations;

import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.uuid.UuidValueGenerator;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;

@IdGeneratorType(ru.elementcraft.commons.__libraries__.org.hibernate.id.uuid.UuidGenerator.class)
@ValueGenerationType(generatedBy = ru.elementcraft.commons.__libraries__.org.hibernate.id.uuid.UuidGenerator.class)
@Retention(RetentionPolicy.RUNTIME)
@Target({ ElementType.FIELD, ElementType.METHOD })
public @interface UuidGenerator {
    Style style() default Style.AUTO;
    
    @Incubating
    Class<? extends UuidValueGenerator> algorithm() default UuidValueGenerator.class;
    
    public enum Style
    {
        AUTO, 
        RANDOM, 
        TIME;
    }
}
