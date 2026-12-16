// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tuple.entity;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.BeforeExecutionGenerator;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Component;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.OnExecutionGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.EventTypeSets;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.EventType;
import java.util.EnumSet;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.Generator;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Property;

class CompositeGeneratorBuilder
{
    private final String entityName;
    private final Property mappingProperty;
    private final Dialect dialect;
    private boolean hadBeforeExecutionGeneration;
    private boolean hadOnExecutionGeneration;
    private final List<Generator> generators;
    
    public CompositeGeneratorBuilder(final String entityName, final Property mappingProperty, final Dialect dialect) {
        this.generators = new ArrayList<Generator>();
        this.entityName = entityName;
        this.mappingProperty = mappingProperty;
        this.dialect = dialect;
    }
    
    public void add(final Generator generator) {
        this.generators.add(generator);
        if (generator != null && generator.generatesSometimes()) {
            if (generator.generatedOnExecution()) {
                this.hadOnExecutionGeneration = true;
            }
            else {
                this.hadBeforeExecutionGeneration = true;
            }
        }
    }
    
    public Generator build() {
        if (this.hadBeforeExecutionGeneration && this.hadOnExecutionGeneration) {
            throw new CompositeValueGenerationException("Composite attribute contained both on-execution and before-execution generators: " + this.mappingProperty.getName());
        }
        if (this.hadBeforeExecutionGeneration) {
            return this.createCompositeBeforeExecutionGenerator();
        }
        if (this.hadOnExecutionGeneration) {
            return this.createCompositeOnExecutionGenerator();
        }
        return new Generator() {
            @Override
            public EnumSet<EventType> getEventTypes() {
                return EventTypeSets.NONE;
            }
            
            @Override
            public boolean generatedOnExecution() {
                return false;
            }
        };
    }
    
    private OnExecutionGenerator createCompositeOnExecutionGenerator() {
        final Component composite = (Component)this.mappingProperty.getValue();
        final EnumSet<EventType> eventTypes = EnumSet.noneOf(EventType.class);
        boolean referenceColumns = false;
        final String[] columnValues = new String[composite.getColumnSpan()];
        int columnIndex = 0;
        final List<Property> properties = composite.getProperties();
        for (int i = 0; i < properties.size(); ++i) {
            final Property property = properties.get(i);
            final OnExecutionGenerator generator = this.generators.get(i);
            if (generator == null) {
                throw new CompositeValueGenerationException("Property of on-execution generated embeddable is not generated: " + this.mappingProperty.getName() + "." + property.getName());
            }
            eventTypes.addAll((Collection<?>)generator.getEventTypes());
            if (generator.referenceColumnsInSql(this.dialect)) {
                referenceColumns = true;
                final String[] referencedColumnValues = generator.getReferencedColumnValues(this.dialect);
                if (referencedColumnValues != null) {
                    final int span = property.getColumnSpan();
                    if (referencedColumnValues.length != span) {
                        throw new CompositeValueGenerationException("Mismatch between number of collected generated column values and number of columns for composite attribute: " + this.mappingProperty.getName() + "." + property.getName());
                    }
                    System.arraycopy(referencedColumnValues, 0, columnValues, columnIndex, span);
                    columnIndex += span;
                }
            }
        }
        final boolean referenceColumnsInSql = referenceColumns;
        return new OnExecutionGenerator() {
            @Override
            public EnumSet<EventType> getEventTypes() {
                return eventTypes;
            }
            
            @Override
            public boolean referenceColumnsInSql(final Dialect dialect) {
                return referenceColumnsInSql;
            }
            
            @Override
            public String[] getReferencedColumnValues(final Dialect dialect) {
                return columnValues;
            }
            
            @Override
            public boolean writePropertyValue() {
                return false;
            }
        };
    }
    
    private BeforeExecutionGenerator createCompositeBeforeExecutionGenerator() {
        final Component composite = (Component)this.mappingProperty.getValue();
        final EnumSet<EventType> eventTypes = EnumSet.noneOf(EventType.class);
        final List<Property> properties = composite.getProperties();
        for (int i = 0; i < properties.size(); ++i) {
            final Generator generator = this.generators.get(i);
            if (generator != null) {
                eventTypes.addAll((Collection<?>)generator.getEventTypes());
            }
        }
        return new BeforeExecutionGenerator() {
            @Override
            public Object generate(final SharedSessionContractImplementor session, final Object owner, final Object currentValue, final EventType eventType) {
                final EntityPersister persister = session.getEntityPersister(CompositeGeneratorBuilder.this.entityName, owner);
                final int index = persister.getPropertyIndex(CompositeGeneratorBuilder.this.mappingProperty.getName());
                final EmbeddableMappingType descriptor = persister.getAttributeMapping(index).asEmbeddedAttributeMapping().getEmbeddableTypeDescriptor();
                final int size = properties.size();
                if (currentValue == null) {
                    final Object[] generatedValues = new Object[size];
                    for (int i = 0; i < size; ++i) {
                        final Generator generator = CompositeGeneratorBuilder.this.generators.get(i);
                        if (generator != null) {
                            generatedValues[i] = ((BeforeExecutionGenerator)generator).generate(session, owner, null, eventType);
                        }
                    }
                    return descriptor.getRepresentationStrategy().getInstantiator().instantiate(() -> generatedValues, session.getFactory());
                }
                for (int j = 0; j < size; ++j) {
                    final Generator generator2 = CompositeGeneratorBuilder.this.generators.get(j);
                    if (generator2 != null) {
                        final Object value = descriptor.getValue(currentValue, j);
                        final Object generatedValue = ((BeforeExecutionGenerator)generator2).generate(session, owner, value, eventType);
                        descriptor.setValue(currentValue, j, generatedValue);
                    }
                }
                return currentValue;
            }
            
            @Override
            public EnumSet<EventType> getEventTypes() {
                return eventTypes;
            }
        };
    }
}
