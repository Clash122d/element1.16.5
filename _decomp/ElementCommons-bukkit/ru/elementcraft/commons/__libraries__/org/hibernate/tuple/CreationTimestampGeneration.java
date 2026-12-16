// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tuple;

import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.SourceType;
import ru.elementcraft.commons.__libraries__.org.hibernate.Remove;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.CreationTimestamp;

@Internal
@Deprecated(since = "6.2")
@Remove
public class CreationTimestampGeneration implements AnnotationValueGeneration<CreationTimestamp>
{
    private ValueGenerator<?> generator;
    
    @Override
    public void initialize(final CreationTimestamp annotation, final Class<?> propertyType) {
        if (annotation.source() == SourceType.VM) {
            this.generator = TimestampGenerators.get(propertyType);
        }
    }
    
    @Override
    public GenerationTiming getGenerationTiming() {
        return GenerationTiming.INSERT;
    }
    
    @Override
    public ValueGenerator<?> getValueGenerator() {
        return this.generator;
    }
    
    @Override
    public boolean referenceColumnInSql() {
        return false;
    }
    
    @Override
    public String getDatabaseGeneratedReferencedColumnValue() {
        return "current_timestamp";
    }
    
    @Override
    public String getDatabaseGeneratedReferencedColumnValue(final Dialect dialect) {
        return dialect.currentTimestamp();
    }
}
