// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.annotations;

import ru.elementcraft.commons.__libraries__.org.hibernate.Remove;
import ru.elementcraft.commons.__libraries__.org.hibernate.tuple.GenerationTiming;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.EventType;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.internal.CurrentTimestampGeneration;

@ValueGenerationType(generatedBy = CurrentTimestampGeneration.class)
@Retention(RetentionPolicy.RUNTIME)
@Target({ ElementType.FIELD, ElementType.METHOD, ElementType.ANNOTATION_TYPE })
public @interface CurrentTimestamp {
    EventType[] event() default { EventType.INSERT, EventType.UPDATE };
    
    @Deprecated(since = "6.2")
    @Remove
    GenerationTiming timing() default GenerationTiming.ALWAYS;
    
    SourceType source() default SourceType.DB;
}
