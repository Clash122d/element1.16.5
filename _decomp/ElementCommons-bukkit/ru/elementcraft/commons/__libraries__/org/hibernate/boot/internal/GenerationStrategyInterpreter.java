// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.SequenceGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.IdentifierGeneratorDefinition;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.IncrementGenerator;
import java.util.UUID;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.UUIDGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.enhanced.TableGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.enhanced.SequenceStyleGenerator;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.GenerationType;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;

public class GenerationStrategyInterpreter
{
    private static final CoreMessageLogger LOG;
    public static final GenerationStrategyInterpreter STRATEGY_INTERPRETER;
    
    private GenerationStrategyInterpreter() {
    }
    
    public String determineGeneratorName(final GenerationType generationType, final GeneratorNameDeterminationContext context) {
        switch (generationType) {
            case IDENTITY: {
                return "identity";
            }
            case SEQUENCE: {
                return SequenceStyleGenerator.class.getName();
            }
            case TABLE: {
                return TableGenerator.class.getName();
            }
            case UUID: {
                return UUIDGenerator.class.getName();
            }
            case AUTO: {
                if (UUID.class.isAssignableFrom(context.getIdType())) {
                    return UUIDGenerator.class.getName();
                }
                if ("increment".equalsIgnoreCase(context.getGeneratedValueGeneratorName())) {
                    return IncrementGenerator.class.getName();
                }
                return SequenceStyleGenerator.class.getName();
            }
            default: {
                throw new UnsupportedOperationException("Unsupported generation type:" + generationType);
            }
        }
    }
    
    public void interpretTableGenerator(final ru.elementcraft.commons.__libraries__.jakarta.persistence.TableGenerator tableGeneratorAnnotation, final IdentifierGeneratorDefinition.Builder definitionBuilder) {
        definitionBuilder.setName(tableGeneratorAnnotation.name());
        definitionBuilder.setStrategy(TableGenerator.class.getName());
        definitionBuilder.addParam("prefer_entity_table_as_segment_value", "true");
        if (!tableGeneratorAnnotation.catalog().isEmpty()) {
            definitionBuilder.addParam("catalog", tableGeneratorAnnotation.catalog());
        }
        if (!tableGeneratorAnnotation.schema().isEmpty()) {
            definitionBuilder.addParam("schema", tableGeneratorAnnotation.schema());
        }
        if (!tableGeneratorAnnotation.table().isEmpty()) {
            definitionBuilder.addParam("table_name", tableGeneratorAnnotation.table());
        }
        if (!tableGeneratorAnnotation.pkColumnName().isEmpty()) {
            definitionBuilder.addParam("segment_column_name", tableGeneratorAnnotation.pkColumnName());
        }
        if (!tableGeneratorAnnotation.pkColumnValue().isEmpty()) {
            definitionBuilder.addParam("segment_value", tableGeneratorAnnotation.pkColumnValue());
        }
        if (!tableGeneratorAnnotation.valueColumnName().isEmpty()) {
            definitionBuilder.addParam("value_column_name", tableGeneratorAnnotation.valueColumnName());
        }
        definitionBuilder.addParam("increment_size", String.valueOf(tableGeneratorAnnotation.allocationSize()));
        definitionBuilder.addParam("initial_value", String.valueOf(tableGeneratorAnnotation.initialValue() + 1));
        if (tableGeneratorAnnotation.uniqueConstraints() != null && tableGeneratorAnnotation.uniqueConstraints().length > 0) {
            GenerationStrategyInterpreter.LOG.ignoringTableGeneratorConstraints(tableGeneratorAnnotation.name());
        }
    }
    
    public void interpretSequenceGenerator(final SequenceGenerator sequenceGeneratorAnnotation, final IdentifierGeneratorDefinition.Builder definitionBuilder) {
        definitionBuilder.setName(sequenceGeneratorAnnotation.name());
        definitionBuilder.setStrategy(SequenceStyleGenerator.class.getName());
        if (!sequenceGeneratorAnnotation.catalog().isEmpty()) {
            definitionBuilder.addParam("catalog", sequenceGeneratorAnnotation.catalog());
        }
        if (!sequenceGeneratorAnnotation.schema().isEmpty()) {
            definitionBuilder.addParam("schema", sequenceGeneratorAnnotation.schema());
        }
        if (!sequenceGeneratorAnnotation.sequenceName().isEmpty()) {
            definitionBuilder.addParam("sequence_name", sequenceGeneratorAnnotation.sequenceName());
        }
        definitionBuilder.addParam("increment_size", String.valueOf(sequenceGeneratorAnnotation.allocationSize()));
        definitionBuilder.addParam("initial_value", String.valueOf(sequenceGeneratorAnnotation.initialValue()));
    }
    
    static {
        LOG = CoreLogging.messageLogger(GenerationStrategyInterpreter.class);
        STRATEGY_INTERPRETER = new GenerationStrategyInterpreter();
    }
    
    public interface GeneratorNameDeterminationContext
    {
        Class<?> getIdType();
        
        String getGeneratedValueGeneratorName();
    }
}
