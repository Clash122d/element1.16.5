// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tuple;

import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.Session;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.EventType;
import java.util.EnumSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.OnExecutionGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.BeforeExecutionGenerator;

@Deprecated(since = "6.2", forRemoval = true)
public interface ValueGeneration extends BeforeExecutionGenerator, OnExecutionGenerator
{
    GenerationTiming getGenerationTiming();
    
    default EnumSet<EventType> getEventTypes() {
        return this.getGenerationTiming().getEquivalent().eventTypes();
    }
    
    ValueGenerator<?> getValueGenerator();
    
    default Object generate(final SharedSessionContractImplementor session, final Object owner, final Object currentValue, final EventType eventType) {
        return this.getValueGenerator().generateValue(session.asSessionImplementor(), owner, currentValue);
    }
    
    boolean referenceColumnInSql();
    
    String getDatabaseGeneratedReferencedColumnValue();
    
    default String getDatabaseGeneratedReferencedColumnValue(final Dialect dialect) {
        return this.getDatabaseGeneratedReferencedColumnValue();
    }
    
    default String[] getReferencedColumnValues(final Dialect dialect) {
        final String columnValue = this.getDatabaseGeneratedReferencedColumnValue(dialect);
        return (String[])((columnValue == null) ? null : new String[] { columnValue });
    }
    
    default boolean referenceColumnsInSql(final Dialect dialect) {
        return this.referenceColumnInSql();
    }
    
    default boolean generatedOnExecution() {
        return this.getValueGenerator() == null;
    }
    
    default boolean writePropertyValue() {
        return !this.generatedOnExecution() || (this.referenceColumnInSql() && this.getDatabaseGeneratedReferencedColumnValue() == null);
    }
}
