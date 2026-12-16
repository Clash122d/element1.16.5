// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.internal.DiscriminatedEntityResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.internal.DiscriminatedEntityFetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchStyle;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.DiscriminatorValueDetails;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.DiscriminatorMapping;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.MetaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Column;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Selectable;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Any;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.AnyType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.NavigableRole;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchTiming;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.DiscriminatedAssociationModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingType;

public class DiscriminatedAssociationMapping implements MappingType, FetchOptions
{
    private final DiscriminatedAssociationModelPart modelPart;
    private final AnyDiscriminatorPart discriminatorPart;
    private final BasicValuedModelPart keyPart;
    private final JavaType<?> baseAssociationJtd;
    private final FetchTiming fetchTiming;
    private final SessionFactoryImplementor sessionFactory;
    
    public static DiscriminatedAssociationMapping from(final NavigableRole containerRole, final JavaType<?> baseAssociationJtd, final DiscriminatedAssociationModelPart declaringModelPart, final AnyType anyType, final Any bootValueMapping, final MappingModelCreationProcess creationProcess) {
        final Dialect dialect = creationProcess.getCreationContext().getDialect();
        final String tableName = MappingModelCreationHelper.getTableIdentifierExpression(bootValueMapping.getTable(), creationProcess);
        assert bootValueMapping.getColumnSpan() == 2;
        final Iterator<Selectable> columnIterator = bootValueMapping.getSelectables().iterator();
        assert columnIterator.hasNext();
        final Selectable metaSelectable = columnIterator.next();
        assert columnIterator.hasNext();
        final Selectable keySelectable = columnIterator.next();
        assert !columnIterator.hasNext();
        assert !metaSelectable.isFormula();
        assert !keySelectable.isFormula();
        final Column metaColumn = (Column)metaSelectable;
        final Column keyColumn = (Column)keySelectable;
        final MetaType metaType = (MetaType)anyType.getDiscriminatorType();
        final AnyDiscriminatorPart discriminatorPart = new AnyDiscriminatorPart(containerRole.append("{discriminator}"), declaringModelPart, tableName, metaColumn.getText(dialect), metaColumn.getCustomReadExpression(), metaColumn.getCustomWriteExpression(), metaColumn.getSqlType(), metaColumn.getLength(), metaColumn.getPrecision(), metaColumn.getScale(), bootValueMapping.isColumnInsertable(0), bootValueMapping.isColumnUpdateable(0), bootValueMapping.isPartitionKey(), (BasicType<?>)metaType.getBaseType(), metaType.getDiscriminatorValuesToEntityNameMap(), creationProcess.getCreationContext().getSessionFactory().getMappingMetamodel());
        final BasicType<?> keyType = (BasicType<?>)anyType.getIdentifierType();
        final BasicValuedModelPart keyPart = new AnyKeyPart(containerRole.append("{key}"), declaringModelPart, tableName, keyColumn.getText(dialect), keyColumn.getCustomReadExpression(), keyColumn.getCustomWriteExpression(), keyColumn.getSqlType(), keyColumn.getLength(), keyColumn.getPrecision(), keyColumn.getScale(), bootValueMapping.isNullable(), bootValueMapping.isColumnInsertable(1), bootValueMapping.isColumnUpdateable(1), bootValueMapping.isPartitionKey(), keyType);
        return new DiscriminatedAssociationMapping(declaringModelPart, discriminatorPart, keyPart, baseAssociationJtd, bootValueMapping.isLazy() ? FetchTiming.DELAYED : FetchTiming.IMMEDIATE, creationProcess.getCreationContext().getSessionFactory());
    }
    
    public DiscriminatedAssociationMapping(final DiscriminatedAssociationModelPart modelPart, final AnyDiscriminatorPart discriminatorPart, final BasicValuedModelPart keyPart, final JavaType<?> baseAssociationJtd, final FetchTiming fetchTiming, final SessionFactoryImplementor sessionFactory) {
        this.modelPart = modelPart;
        this.discriminatorPart = discriminatorPart;
        this.keyPart = keyPart;
        this.baseAssociationJtd = baseAssociationJtd;
        this.fetchTiming = fetchTiming;
        this.sessionFactory = sessionFactory;
    }
    
    public DiscriminatedAssociationModelPart getModelPart() {
        return this.modelPart;
    }
    
    public DiscriminatorMapping getDiscriminatorPart() {
        return this.discriminatorPart;
    }
    
    public BasicValuedModelPart getKeyPart() {
        return this.keyPart;
    }
    
    public Object resolveDiscriminatorValueToEntityMapping(final EntityMappingType entityMappingType) {
        final DiscriminatorValueDetails details = this.discriminatorPart.getValueConverter().getDetailsForEntityName(entityMappingType.getEntityName());
        return (details != null) ? details.getValue() : null;
    }
    
    public EntityMappingType resolveDiscriminatorValueToEntityMapping(final Object discriminatorValue) {
        final DiscriminatorValueDetails details = this.discriminatorPart.getValueConverter().getDetailsForDiscriminatorValue(discriminatorValue);
        return (details != null) ? details.getIndicatedEntity() : null;
    }
    
    public <X, Y> int breakDownJdbcValues(final int offset, final X x, final Y y, final Object domainValue, final ModelPart.JdbcValueBiConsumer<X, Y> valueConsumer, final SharedSessionContractImplementor session) {
        if (domainValue == null) {
            valueConsumer.consume(offset, x, y, null, this.getDiscriminatorPart());
            valueConsumer.consume(offset + 1, x, y, null, this.getKeyPart());
            return this.getDiscriminatorPart().getJdbcTypeCount() + this.getKeyPart().getJdbcTypeCount();
        }
        final EntityMappingType concreteMappingType = this.determineConcreteType(domainValue, session);
        final Object discriminator = this.getModelPart().resolveDiscriminatorForEntityType(concreteMappingType);
        final Object disassembledDiscriminator = this.getDiscriminatorPart().disassemble(discriminator, session);
        valueConsumer.consume(offset, x, y, disassembledDiscriminator, this.getDiscriminatorPart());
        final EntityIdentifierMapping identifierMapping = concreteMappingType.getIdentifierMapping();
        final Object identifier = identifierMapping.getIdentifier(domainValue);
        final Object disassembledKey = this.getKeyPart().disassemble(identifier, session);
        valueConsumer.consume(offset + 1, x, y, disassembledKey, this.getKeyPart());
        return this.getDiscriminatorPart().getJdbcTypeCount() + this.getKeyPart().getJdbcTypeCount();
    }
    
    public <X, Y> int decompose(final int offset, final X x, final Y y, final Object domainValue, final ModelPart.JdbcValueBiConsumer<X, Y> valueConsumer, final SharedSessionContractImplementor session) {
        if (domainValue == null) {
            valueConsumer.consume(offset, x, y, null, this.getDiscriminatorPart());
            valueConsumer.consume(offset + 1, x, y, null, this.getKeyPart());
        }
        else {
            final EntityMappingType concreteMappingType = this.determineConcreteType(domainValue, session);
            final Object discriminator = this.getModelPart().resolveDiscriminatorForEntityType(concreteMappingType);
            this.getDiscriminatorPart().decompose(discriminator, offset, x, y, valueConsumer, session);
            final EntityIdentifierMapping identifierMapping = concreteMappingType.getIdentifierMapping();
            final Object identifier = identifierMapping.getIdentifier(domainValue);
            this.getKeyPart().decompose(identifier, offset + 1, x, y, valueConsumer, session);
        }
        return this.getDiscriminatorPart().getJdbcTypeCount() + this.getKeyPart().getJdbcTypeCount();
    }
    
    private EntityMappingType determineConcreteType(final Object entity, final SharedSessionContractImplementor session) {
        String entityName;
        if (session == null) {
            entityName = this.sessionFactory.bestGuessEntityName(entity);
        }
        else {
            entityName = session.bestGuessEntityName(entity);
        }
        return this.sessionFactory.getRuntimeMetamodels().getEntityMappingType(entityName);
    }
    
    public ModelPart findSubPart(final String name, final EntityMappingType treatTarget) {
        if ("{discriminator}".equals(name)) {
            return this.getDiscriminatorPart();
        }
        if ("{key}".equals(name)) {
            return this.getKeyPart();
        }
        if (treatTarget != null) {
            this.ensureMapped(treatTarget);
            return this.resolveAssociatedSubPart(name, treatTarget);
        }
        return this.discriminatorPart.getValueConverter().fromValueDetails(detail -> {
            try {
                final ModelPart subPart = this.resolveAssociatedSubPart(name, detail.getIndicatedEntity());
                if (subPart != null) {
                    return subPart;
                }
            }
            catch (final Exception ex) {}
            return null;
        });
    }
    
    private ModelPart resolveAssociatedSubPart(final String name, final EntityMappingType entityMapping) {
        final EntityIdentifierMapping identifierMapping = entityMapping.getIdentifierMapping();
        if (identifierMapping.getPartName().equals(name)) {
            return this.getKeyPart();
        }
        if (identifierMapping instanceof SingleAttributeIdentifierMapping) {
            final String idAttrName = identifierMapping.getAttributeName();
            if (idAttrName.equals(name)) {
                return this.getKeyPart();
            }
        }
        return entityMapping.findSubPart(name);
    }
    
    private void ensureMapped(final EntityMappingType treatTarget) {
        assert treatTarget != null;
        final DiscriminatorValueDetails details = this.discriminatorPart.getValueConverter().getDetailsForEntityName(treatTarget.getEntityName());
        if (details != null) {
            return;
        }
        throw new IllegalArgumentException(String.format(Locale.ROOT, "Treat-target [`%s`] is not not an entity mapped by ANY value : %s", treatTarget.getEntityName(), this.modelPart.getNavigableRole()));
    }
    
    public MappingType getPartMappingType() {
        return this;
    }
    
    public JavaType<?> getJavaType() {
        return this.baseAssociationJtd;
    }
    
    @Override
    public JavaType<?> getMappedJavaType() {
        return this.baseAssociationJtd;
    }
    
    @Override
    public FetchStyle getStyle() {
        return FetchStyle.SELECT;
    }
    
    @Override
    public FetchTiming getTiming() {
        return this.fetchTiming;
    }
    
    public Fetch generateFetch(final FetchParent fetchParent, final NavigablePath fetchablePath, final FetchTiming fetchTiming, final boolean selected, final String resultVariable, final DomainResultCreationState creationState) {
        return new DiscriminatedEntityFetch(fetchablePath, this.baseAssociationJtd, this.modelPart, fetchTiming, fetchParent, creationState);
    }
    
    public <T> DomainResult<T> createDomainResult(final NavigablePath navigablePath, final TableGroup tableGroup, final String resultVariable, final DomainResultCreationState creationState) {
        return new DiscriminatedEntityResult<T>(navigablePath, this.baseAssociationJtd, this.modelPart, resultVariable, creationState);
    }
}
