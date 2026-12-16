// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.LazyInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.HibernateProxy;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.PropertyAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AggregatedIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.internal.AbstractCompositeIdentifierMapping;

public class EmbeddedIdentifierMappingImpl extends AbstractCompositeIdentifierMapping implements AggregatedIdentifierMapping
{
    private final String name;
    private final EmbeddableMappingType embeddableDescriptor;
    private final PropertyAccess propertyAccess;
    
    public EmbeddedIdentifierMappingImpl(final EntityMappingType entityMapping, final String name, final EmbeddableMappingType embeddableDescriptor, final PropertyAccess propertyAccess, final String tableExpression, final MappingModelCreationProcess creationProcess) {
        super(entityMapping, tableExpression, creationProcess);
        this.name = name;
        this.embeddableDescriptor = embeddableDescriptor;
        this.propertyAccess = propertyAccess;
    }
    
    @Override
    public String getPartName() {
        return this.name;
    }
    
    @Override
    public EntityIdentifierMapping.Nature getNature() {
        return EntityIdentifierMapping.Nature.COMPOSITE;
    }
    
    @Override
    public EmbeddableMappingType getPartMappingType() {
        return this.embeddableDescriptor;
    }
    
    @Override
    public EmbeddableMappingType getMappedIdEmbeddableTypeDescriptor() {
        return this.getMappedType();
    }
    
    @Override
    public void applySqlSelections(final NavigablePath navigablePath, final TableGroup tableGroup, final DomainResultCreationState creationState) {
        this.getEmbeddableTypeDescriptor().applySqlSelections(navigablePath, tableGroup, creationState);
    }
    
    @Override
    public void applySqlSelections(final NavigablePath navigablePath, final TableGroup tableGroup, final DomainResultCreationState creationState, final BiConsumer<SqlSelection, JdbcMapping> selectionConsumer) {
        this.getEmbeddableTypeDescriptor().applySqlSelections(navigablePath, tableGroup, creationState, selectionConsumer);
    }
    
    @Override
    public Object getIdentifier(final Object entity) {
        final LazyInitializer lazyInitializer = HibernateProxy.extractLazyInitializer(entity);
        if (lazyInitializer != null) {
            return lazyInitializer.getIdentifier();
        }
        return this.propertyAccess.getGetter().get(entity);
    }
    
    @Override
    public void setIdentifier(final Object entity, final Object id, final SharedSessionContractImplementor session) {
        this.propertyAccess.getSetter().set(entity, id);
    }
    
    @Override
    public String getSqlAliasStem() {
        return this.name;
    }
    
    @Override
    public String getFetchableName() {
        return this.name;
    }
    
    @Override
    public PropertyAccess getPropertyAccess() {
        return this.propertyAccess;
    }
    
    @Override
    public String getAttributeName() {
        return this.name;
    }
    
    @Override
    public int compare(final Object value1, final Object value2) {
        return this.getEmbeddableTypeDescriptor().compare(value1, value2);
    }
}
