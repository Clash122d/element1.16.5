// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.ImmutableMutabilityPlan;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.SharedSessionContract;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.Bindable;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableDiscriminatorMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.MutableCacheKeyBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMappingsList;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.IndexedConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetchable;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CascadeStyle;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Selectable;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Value;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.PropertyAccess;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.JdbcEnvironment;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcServices;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.EntityType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CollectionType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.Mapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMetadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchTiming;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.MutabilityPlan;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Any;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.AnyType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.Metadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Column;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.BasicValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Property;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.EmbeddableRepresentationStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CompositeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Component;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.NavigableRole;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ForeignKeyDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.UnsupportedMappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ManagedMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroupProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.spi.ReflectionOptimizer;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.internal.PropertyAccessStrategyBackRefImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMapping;
import java.util.Collections;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.EmbeddableInstantiator;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.Setter;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.Getter;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMappings;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableMappingType;

public abstract class AbstractEmbeddableMapping implements EmbeddableMappingType, ConcreteEmbeddableType
{
    protected final MutableAttributeMappingList attributeMappings;
    protected SelectableMappings selectableMappings;
    protected Getter[] getterCache;
    protected Setter[] setterCache;
    
    public AbstractEmbeddableMapping(final MutableAttributeMappingList attributeMappings) {
        this.attributeMappings = attributeMappings;
    }
    
    @Override
    public EmbeddableInstantiator getInstantiator() {
        return this.getRepresentationStrategy().getInstantiator();
    }
    
    @Override
    public int getSubclassId() {
        return 0;
    }
    
    @Override
    public Collection<ConcreteEmbeddableType> getConcreteEmbeddableTypes() {
        return (Collection<ConcreteEmbeddableType>)Collections.singleton(this);
    }
    
    @Override
    public boolean declaresAttribute(final AttributeMapping attributeMapping) {
        return true;
    }
    
    @Override
    public boolean declaresAttribute(final int attributeIndex) {
        return true;
    }
    
    @Override
    public Object getValue(final Object instance, final int position) {
        return this.getterCache[position].get(instance);
    }
    
    @Override
    public void setValue(final Object instance, final int position, final Object value) {
        this.setterCache[position].set(instance, value);
    }
    
    @Override
    public Object getDiscriminatorValue() {
        return null;
    }
    
    @Override
    public JavaType<?> getMappedJavaType() {
        return this.getRepresentationStrategy().getMappedJavaType();
    }
    
    @Override
    public Object[] getValues(final Object compositeInstance) {
        if (compositeInstance == PropertyAccessStrategyBackRefImpl.UNKNOWN) {
            return new Object[this.getNumberOfAttributeMappings()];
        }
        final ReflectionOptimizer optimizer = this.getRepresentationStrategy().getReflectionOptimizer();
        if (optimizer != null && optimizer.getAccessOptimizer() != null) {
            return optimizer.getAccessOptimizer().getPropertyValues(compositeInstance);
        }
        return this.getAttributeValues(compositeInstance);
    }
    
    protected Object[] getAttributeValues(final Object compositeInstance) {
        final Object[] results = new Object[this.getNumberOfAttributeMappings()];
        for (int i = 0; i < results.length; ++i) {
            results[i] = this.getValue(compositeInstance, i);
        }
        return results;
    }
    
    @Override
    public void setValues(final Object component, final Object[] values) {
        final ReflectionOptimizer optimizer = this.getRepresentationStrategy().getReflectionOptimizer();
        if (optimizer != null && optimizer.getAccessOptimizer() != null) {
            optimizer.getAccessOptimizer().setPropertyValues(component, values);
        }
        else {
            this.setAttributeValues(component, values);
        }
    }
    
    protected void setAttributeValues(final Object component, final Object[] values) {
        for (int i = 0; i < values.length; ++i) {
            this.setValue(component, i, values[i]);
        }
    }
    
    protected boolean inverseInitializeCallback(final TableGroupProducer declaringTableGroupProducer, final SelectableMappings selectableMappings, final EmbeddableMappingType inverseMappingType, final MappingModelCreationProcess creationProcess, final ManagedMappingType declaringType, final MutableAttributeMappingList mappings) {
        final int size = inverseMappingType.getNumberOfAttributeMappings();
        if (size == 0) {
            return false;
        }
        mappings.clear();
        int currentIndex = 0;
        for (int j = 0; j < size; ++j) {
            AttributeMapping attributeMapping = inverseMappingType.getAttributeMapping(j);
            if (attributeMapping instanceof BasicAttributeMapping) {
                final BasicAttributeMapping original = (BasicAttributeMapping)attributeMapping;
                final SelectableMapping selectableMapping = selectableMappings.getSelectable(currentIndex);
                attributeMapping = BasicAttributeMapping.withSelectableMapping(declaringType, original, original.getPropertyAccess(), selectableMapping.isInsertable(), selectableMapping.isUpdateable(), selectableMapping);
                ++currentIndex;
            }
            else if (attributeMapping instanceof ToOneAttributeMapping) {
                final ToOneAttributeMapping original2 = (ToOneAttributeMapping)attributeMapping;
                final ForeignKeyDescriptor foreignKeyDescriptor = original2.getForeignKeyDescriptor();
                if (foreignKeyDescriptor == null) {
                    throw new IllegalStateException("Not yet ready: " + original2);
                }
                final ToOneAttributeMapping toOne = original2.copy(declaringType, declaringTableGroupProducer);
                final int offset = currentIndex;
                toOne.setIdentifyingColumnsTableExpression(selectableMappings.getSelectable(offset).getContainingTableExpression());
                toOne.setForeignKeyDescriptor(foreignKeyDescriptor.withKeySelectionMapping(declaringType, declaringTableGroupProducer, index -> selectableMappings.getSelectable(offset + index), creationProcess));
                attributeMapping = toOne;
                currentIndex += attributeMapping.getJdbcTypeCount();
            }
            else {
                if (!(attributeMapping instanceof EmbeddableValuedModelPart)) {
                    throw new UnsupportedMappingException("Only basic and to-one attributes are supported in composite fks");
                }
                final SelectableMapping[] subMappings = new SelectableMapping[attributeMapping.getJdbcTypeCount()];
                for (int i = 0; i < subMappings.length; ++i) {
                    subMappings[i] = selectableMappings.getSelectable(currentIndex++);
                }
                attributeMapping = MappingModelCreationHelper.createInverseModelPart((EmbeddableValuedModelPart)attributeMapping, declaringType, declaringTableGroupProducer, new SelectableMappingsImpl(subMappings), creationProcess);
            }
            mappings.add(attributeMapping);
        }
        this.buildGetterSetterCache();
        return true;
    }
    
    protected boolean finishInitialization(final NavigableRole navigableRole, final Component bootDescriptor, final CompositeType compositeType, final String rootTableExpression, final String[] rootTableKeyColumnNames, final EmbeddableMappingType declarer, final EmbeddableRepresentationStrategy representationStrategy, final AttributeTypeValidator attributeTypeValidator, final ConcreteTableResolver concreteTableResolver, final Consumer<AttributeMapping> attributeConsumer, final SuccessfulCompletionCallback completionCallback, final MappingModelCreationProcess creationProcess) {
        final TypeConfiguration typeConfiguration = creationProcess.getCreationContext().getTypeConfiguration();
        final JdbcServices jdbcServices = creationProcess.getCreationContext().getJdbcServices();
        final JdbcEnvironment jdbcEnvironment = jdbcServices.getJdbcEnvironment();
        final Dialect dialect = jdbcEnvironment.getDialect();
        final ru.elementcraft.commons.__libraries__.org.hibernate.type.Type[] subtypes = compositeType.getSubtypes();
        int attributeIndex = 0;
        int columnPosition = 0;
        for (Property bootPropertyDescriptor : bootDescriptor.getProperties()) {
            final ru.elementcraft.commons.__libraries__.org.hibernate.type.Type subtype = subtypes[attributeIndex];
            attributeTypeValidator.check(bootPropertyDescriptor.getName(), subtype);
            final PropertyAccess propertyAccess = representationStrategy.resolvePropertyAccess(bootPropertyDescriptor);
            final Value value = bootPropertyDescriptor.getValue();
            AttributeMapping attributeMapping;
            if (subtype instanceof BasicType) {
                final BasicValue basicValue = (BasicValue)value;
                final Selectable selectable = basicValue.getColumn();
                String columnExpression;
                String containingTableExpression;
                if (rootTableKeyColumnNames == null) {
                    if (selectable.isFormula()) {
                        columnExpression = selectable.getTemplate(dialect, creationProcess.getCreationContext().getTypeConfiguration(), creationProcess.getSqmFunctionRegistry());
                    }
                    else {
                        columnExpression = selectable.getText(dialect);
                    }
                    if (selectable instanceof Column) {
                        containingTableExpression = concreteTableResolver.resolve((Column)selectable, jdbcEnvironment);
                    }
                    else {
                        containingTableExpression = rootTableExpression;
                    }
                }
                else {
                    containingTableExpression = rootTableExpression;
                    columnExpression = rootTableKeyColumnNames[columnPosition];
                }
                final NavigableRole role = navigableRole.append(bootPropertyDescriptor.getName());
                String columnDefinition;
                Long length;
                Integer precision;
                Integer scale;
                Integer temporalPrecision;
                boolean nullable;
                boolean isLob;
                SelectablePath selectablePath;
                if (selectable instanceof Column) {
                    final Column column = (Column)selectable;
                    columnDefinition = column.getSqlType();
                    length = column.getLength();
                    precision = column.getPrecision();
                    scale = column.getScale();
                    temporalPrecision = column.getTemporalPrecision();
                    nullable = column.isNullable();
                    isLob = column.isSqlTypeLob(creationProcess.getCreationContext().getMetadata());
                    selectablePath = basicValue.createSelectablePath(column.getQuotedName(dialect));
                    MappingModelCreationHelper.resolveAggregateColumnBasicType(creationProcess, role, column);
                }
                else {
                    columnDefinition = null;
                    length = null;
                    precision = null;
                    scale = null;
                    temporalPrecision = null;
                    nullable = true;
                    isLob = false;
                    selectablePath = new SelectablePath(this.determineEmbeddablePrefix() + bootPropertyDescriptor.getName());
                }
                attributeMapping = MappingModelCreationHelper.buildBasicAttributeMapping(bootPropertyDescriptor.getName(), role, attributeIndex, attributeIndex, bootPropertyDescriptor, declarer, basicValue.getResolution().getLegacyResolvedBasicType(), containingTableExpression, columnExpression, selectablePath, selectable.isFormula(), selectable.getCustomReadExpression(), selectable.getWriteExpr(basicValue.getResolution().getJdbcMapping(), dialect), columnDefinition, length, precision, scale, temporalPrecision, isLob, nullable, value.isColumnInsertable(0), value.isColumnUpdateable(0), propertyAccess, compositeType.getCascadeStyle(attributeIndex), creationProcess);
                ++columnPosition;
            }
            else if (subtype instanceof AnyType) {
                final Any bootValueMapping = (Any)value;
                final AnyType anyType = (AnyType)subtype;
                final boolean nullable2 = bootValueMapping.isNullable();
                final boolean insertable = value.isColumnInsertable(0);
                final boolean updateable = value.isColumnUpdateable(0);
                final boolean includeInOptimisticLocking = bootPropertyDescriptor.isOptimisticLocked();
                final CascadeStyle cascadeStyle = compositeType.getCascadeStyle(attributeIndex);
                final SimpleAttributeMetadata attributeMetadataAccess = new SimpleAttributeMetadata(propertyAccess, getMutabilityPlan(updateable), nullable2, insertable, updateable, includeInOptimisticLocking, true, cascadeStyle);
                attributeMapping = new DiscriminatedAssociationAttributeMapping(navigableRole.append(bootPropertyDescriptor.getName()), typeConfiguration.getJavaTypeRegistry().getDescriptor(Object.class), declarer, attributeIndex, attributeIndex, attributeMetadataAccess, bootPropertyDescriptor.isLazy() ? FetchTiming.DELAYED : FetchTiming.IMMEDIATE, propertyAccess, bootPropertyDescriptor, anyType, bootValueMapping, creationProcess);
            }
            else if (subtype instanceof CompositeType) {
                final CompositeType subCompositeType = (CompositeType)subtype;
                final int columnSpan = subCompositeType.getColumnSpan(creationProcess.getCreationContext().getMetadata());
                String subTableExpression;
                String[] subRootTableKeyColumnNames;
                if (rootTableKeyColumnNames == null) {
                    subTableExpression = rootTableExpression;
                    subRootTableKeyColumnNames = null;
                }
                else {
                    subTableExpression = rootTableExpression;
                    subRootTableKeyColumnNames = new String[columnSpan];
                    System.arraycopy(rootTableKeyColumnNames, columnPosition, subRootTableKeyColumnNames, 0, columnSpan);
                }
                attributeMapping = MappingModelCreationHelper.buildEmbeddedAttributeMapping(bootPropertyDescriptor.getName(), attributeIndex, attributeIndex, bootPropertyDescriptor, declarer, subCompositeType, subTableExpression, subRootTableKeyColumnNames, propertyAccess, compositeType.getCascadeStyle(attributeIndex), creationProcess);
                columnPosition += columnSpan;
            }
            else if (subtype instanceof CollectionType) {
                attributeMapping = MappingModelCreationHelper.buildPluralAttributeMapping(bootPropertyDescriptor.getName(), attributeIndex, attributeIndex, bootPropertyDescriptor, this, propertyAccess, compositeType.getCascadeStyle(attributeIndex), compositeType.getFetchMode(attributeIndex), creationProcess);
            }
            else {
                if (!(subtype instanceof EntityType)) {
                    throw new MappingException(String.format(Locale.ROOT, "Unable to determine attribute nature : %s#%s", bootDescriptor.getOwner().getEntityName(), bootPropertyDescriptor.getName()));
                }
                final EntityPersister entityPersister = creationProcess.getEntityPersister(bootDescriptor.getOwner().getEntityName());
                attributeMapping = MappingModelCreationHelper.buildSingularAssociationAttributeMapping(bootPropertyDescriptor.getName(), navigableRole.append(bootPropertyDescriptor.getName()), attributeIndex, attributeIndex, bootPropertyDescriptor, this, entityPersister, (EntityType)subtype, representationStrategy.resolvePropertyAccess(bootPropertyDescriptor), compositeType.getCascadeStyle(attributeIndex), creationProcess);
                columnPosition += bootPropertyDescriptor.getColumnSpan();
            }
            attributeConsumer.accept(attributeMapping);
            ++attributeIndex;
        }
        completionCallback.success();
        return true;
    }
    
    protected String determineEmbeddablePrefix() {
        NavigableRole root;
        for (root = this.getNavigableRole().getParent(); !root.isRoot(); root = root.getParent()) {}
        return this.getNavigableRole().getFullPath().substring(root.getFullPath().length() + 1);
    }
    
    @Override
    public int getNumberOfFetchables() {
        return this.getAttributeMappings().size();
    }
    
    @Override
    public Fetchable getFetchable(final int position) {
        return this.getAttributeMappings().get(position);
    }
    
    @Override
    public void visitFetchables(final Consumer<? super Fetchable> consumer, final EntityMappingType treatTargetType) {
        this.forEachAttributeMapping(consumer);
    }
    
    @Override
    public void visitFetchables(final IndexedConsumer<? super Fetchable> indexedConsumer, final EntityMappingType treatTargetType) {
        this.getAttributeMappings().indexedForEach(indexedConsumer);
    }
    
    @Override
    public int getNumberOfAttributeMappings() {
        return this.getAttributeMappings().size();
    }
    
    @Override
    public AttributeMapping getAttributeMapping(final int position) {
        return this.getAttributeMappings().get(position);
    }
    
    @Override
    public AttributeMapping findAttributeMapping(final String name) {
        final AttributeMappingsList attributes = this.getAttributeMappings();
        for (int i = 0; i < attributes.size(); ++i) {
            final AttributeMapping attr = attributes.get(i);
            if (name.equals(attr.getAttributeName())) {
                return attr;
            }
        }
        return null;
    }
    
    @Override
    public AttributeMappingsList getAttributeMappings() {
        this.checkIsReady();
        return this.attributeMappings;
    }
    
    private void checkIsReady() {
        if (this.selectableMappings == null) {
            throw new IllegalStateException("Not yet ready");
        }
    }
    
    @Override
    public SelectableMapping getSelectable(final int columnIndex) {
        return this.getSelectableMappings().getSelectable(columnIndex);
    }
    
    @Override
    public int forEachSelectable(final SelectableConsumer consumer) {
        return this.getSelectableMappings().forEachSelectable(0, consumer);
    }
    
    @Override
    public int forEachSelectable(final int offset, final SelectableConsumer consumer) {
        return this.getSelectableMappings().forEachSelectable(offset, consumer);
    }
    
    @Override
    public int getJdbcTypeCount() {
        return this.getSelectableMappings().getJdbcTypeCount();
    }
    
    @Override
    public int forEachJdbcType(final int offset, final IndexedConsumer<JdbcMapping> action) {
        return this.getSelectableMappings().forEachSelectable(offset, (index, selectable) -> action.accept(index, selectable.getJdbcMapping()));
    }
    
    @Override
    public JdbcMapping getJdbcMapping(final int index) {
        return this.getSelectable(index).getJdbcMapping();
    }
    
    @Override
    public void forEachAttributeMapping(final IndexedConsumer<? super AttributeMapping> consumer) {
        this.getAttributeMappings().indexedForEach(consumer);
    }
    
    @Override
    public void forEachAttributeMapping(final Consumer<? super AttributeMapping> action) {
        this.getAttributeMappings().forEach(action);
    }
    
    @Override
    public ModelPart findSubPart(final String name, final EntityMappingType treatTargetType) {
        return this.findAttributeMapping(name);
    }
    
    @Override
    public void forEachSubPart(final IndexedConsumer<ModelPart> consumer, final EntityMappingType treatTarget) {
        final AttributeMappingsList attributes = this.getAttributeMappings();
        for (int i = 0; i < attributes.size(); ++i) {
            consumer.accept(i, attributes.get(i));
        }
    }
    
    @Override
    public void visitSubParts(final Consumer<ModelPart> consumer, final EntityMappingType treatTargetType) {
        this.forEachAttributeMapping(consumer);
    }
    
    @Override
    public <X, Y> int breakDownJdbcValues(final Object domainValue, final int offset, final X x, final Y y, final ModelPart.JdbcValueBiConsumer<X, Y> valueConsumer, final SharedSessionContractImplementor session) {
        int span = 0;
        if (domainValue == null) {
            for (int i = 0; i < this.attributeMappings.size(); ++i) {
                final AttributeMapping attribute = this.attributeMappings.get(i);
                span += attribute.breakDownJdbcValues(null, offset + span, x, y, valueConsumer, session);
            }
        }
        else {
            for (int i = 0; i < this.attributeMappings.size(); ++i) {
                final AttributeMapping attribute = this.attributeMappings.get(i);
                final Object attributeValue = attribute.getValue(domainValue);
                span += attribute.breakDownJdbcValues(attributeValue, offset + span, x, y, valueConsumer, session);
            }
        }
        return span;
    }
    
    @Override
    public Object disassemble(final Object value, final SharedSessionContractImplementor session) {
        if (value == null) {
            return null;
        }
        final int size = this.attributeMappings.size();
        final Object[] result = new Object[size];
        for (int i = 0; i < size; ++i) {
            final AttributeMapping attributeMapping = this.attributeMappings.get(i);
            final Object o = attributeMapping.getValue(value);
            result[i] = attributeMapping.disassemble(o, session);
        }
        return result;
    }
    
    @Override
    public void addToCacheKey(final MutableCacheKeyBuilder cacheKey, final Object value, final SharedSessionContractImplementor session) {
        final int size = this.attributeMappings.size();
        if (value == null) {
            for (int i = 0; i < size; ++i) {
                this.attributeMappings.get(i).addToCacheKey(cacheKey, null, session);
            }
        }
        else {
            for (int i = 0; i < size; ++i) {
                final AttributeMapping attributeMapping = this.attributeMappings.get(i);
                attributeMapping.addToCacheKey(cacheKey, attributeMapping.getValue(value), session);
            }
        }
        if (this.isPolymorphic()) {
            final EmbeddableDiscriminatorMapping discriminatorMapping = this.getDiscriminatorMapping();
            final Object discriminatorValue = (value != null) ? discriminatorMapping.getDiscriminatorValue(value.getClass().getName()) : null;
            discriminatorMapping.addToCacheKey(cacheKey, discriminatorValue, session);
        }
    }
    
    @Override
    public <X, Y> int forEachDisassembledJdbcValue(final Object value, final int offset, final X x, final Y y, final Bindable.JdbcValuesBiConsumer<X, Y> valuesConsumer, final SharedSessionContractImplementor session) {
        int span = 0;
        if (value == null) {
            for (int i = 0; i < this.attributeMappings.size(); ++i) {
                final AttributeMapping mapping = this.attributeMappings.get(i);
                span += mapping.forEachDisassembledJdbcValue(null, span + offset, x, y, valuesConsumer, session);
            }
        }
        else {
            final Object[] values = (Object[])value;
            for (int j = 0; j < this.attributeMappings.size(); ++j) {
                final AttributeMapping mapping2 = this.attributeMappings.get(j);
                span += mapping2.forEachDisassembledJdbcValue(values[j], span + offset, x, y, valuesConsumer, session);
            }
        }
        return span;
    }
    
    @Override
    public <X, Y> int forEachJdbcValue(final Object value, final int offset, final X x, final Y y, final Bindable.JdbcValuesBiConsumer<X, Y> valuesConsumer, final SharedSessionContractImplementor session) {
        int span = 0;
        if (value == null) {
            for (int i = 0; i < this.attributeMappings.size(); ++i) {
                final AttributeMapping attributeMapping = this.attributeMappings.get(i);
                if (!(attributeMapping instanceof PluralAttributeMapping)) {
                    span += attributeMapping.forEachJdbcValue(null, span + offset, x, y, valuesConsumer, session);
                }
            }
        }
        else {
            for (int i = 0; i < this.attributeMappings.size(); ++i) {
                final AttributeMapping attributeMapping = this.attributeMappings.get(i);
                if (!(attributeMapping instanceof PluralAttributeMapping)) {
                    final Object o = this.getValue(value, i);
                    span += attributeMapping.forEachJdbcValue(o, span + offset, x, y, valuesConsumer, session);
                }
            }
        }
        return span;
    }
    
    protected void addAttribute(final AttributeMapping attributeMapping) {
        for (int i = 0; i < this.attributeMappings.size(); ++i) {
            final AttributeMapping previous = this.attributeMappings.get(i);
            if (attributeMapping.getAttributeName().equals(previous.getAttributeName())) {
                this.attributeMappings.setAttributeMapping(i, attributeMapping);
                return;
            }
        }
        this.attributeMappings.add(attributeMapping);
    }
    
    protected SelectableMappings getSelectableMappings() {
        this.checkIsReady();
        return this.selectableMappings;
    }
    
    protected boolean initColumnMappings() {
        final int propertySpan = this.attributeMappings.size();
        final List<SelectableMapping> selectableMappings = (List<SelectableMapping>)CollectionHelper.arrayList(propertySpan);
        this.attributeMappings.indexedForEach((index, attributeMapping) -> attributeMapping.forEachSelectable((columnIndex, selection) -> selectableMappings.add(selection)));
        if (this.getDiscriminatorMapping() != null) {
            this.getDiscriminatorMapping().forEachSelectable((index, selection) -> selectableMappings.add(selection));
        }
        this.selectableMappings = new SelectableMappingsImpl(selectableMappings.toArray(new SelectableMapping[0]));
        this.buildGetterSetterCache();
        return true;
    }
    
    protected void buildGetterSetterCache() {
        final int propertySpan = this.attributeMappings.size();
        final Getter[] getterCache = new Getter[propertySpan];
        final Setter[] setterCache = new Setter[propertySpan];
        for (int i = 0; i < propertySpan; ++i) {
            final PropertyAccess propertyAccess = this.attributeMappings.get(i).getPropertyAccess();
            getterCache[i] = propertyAccess.getGetter();
            setterCache[i] = propertyAccess.getSetter();
        }
        this.getterCache = getterCache;
        this.setterCache = setterCache;
    }
    
    private static MutabilityPlan<?> getMutabilityPlan(final boolean updateable) {
        if (updateable) {
            return new MutabilityPlan<Object>() {
                @Override
                public boolean isMutable() {
                    return true;
                }
                
                @Override
                public Object deepCopy(final Object value) {
                    return value;
                }
                
                @Override
                public Serializable disassemble(final Object value, final SharedSessionContract session) {
                    throw new UnsupportedOperationException();
                }
                
                @Override
                public Object assemble(final Serializable cached, final SharedSessionContract session) {
                    throw new UnsupportedOperationException();
                }
            };
        }
        return ImmutableMutabilityPlan.INSTANCE;
    }
    
    protected static class IllegalAttributeType extends RuntimeException
    {
        public IllegalAttributeType(final String message) {
            super(message);
        }
    }
    
    @FunctionalInterface
    protected interface AttributeTypeValidator
    {
        void check(final String p0, final ru.elementcraft.commons.__libraries__.org.hibernate.type.Type p1) throws IllegalAttributeType;
    }
    
    @FunctionalInterface
    protected interface SuccessfulCompletionCallback
    {
        void success();
    }
    
    @FunctionalInterface
    protected interface ConcreteTableResolver
    {
        String resolve(final Column p0, final JdbcEnvironment p1);
    }
}
