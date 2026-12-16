// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.basic.BasicResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.Bindable;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.MutableCacheKeyBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.IndexedConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingModelExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.Queryable;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.DiscriminatorType;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicValuedMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.internal.DomainResultProducer;

public class EntityTypeLiteral implements Expression, DomainResultProducer<Object>, BasicValuedMapping
{
    private final EntityPersister entityTypeDescriptor;
    private final DiscriminatorType<?> discriminatorType;
    
    public EntityTypeLiteral(final EntityPersister entityTypeDescriptor) {
        this.entityTypeDescriptor = entityTypeDescriptor;
        this.discriminatorType = (DiscriminatorType)((Queryable)entityTypeDescriptor).getTypeDiscriminatorMetadata().getResolutionType();
    }
    
    public EntityPersister getEntityTypeDescriptor() {
        return this.entityTypeDescriptor;
    }
    
    @Override
    public MappingModelExpressible getExpressionType() {
        return this;
    }
    
    @Override
    public JdbcMapping getJdbcMapping() {
        return this.discriminatorType;
    }
    
    @Override
    public MappingType getMappedType() {
        return this.discriminatorType;
    }
    
    @Override
    public int getJdbcTypeCount() {
        return this.discriminatorType.getJdbcTypeCount();
    }
    
    @Override
    public JdbcMapping getJdbcMapping(final int index) {
        return this.discriminatorType.getJdbcMapping(index);
    }
    
    @Override
    public JdbcMapping getSingleJdbcMapping() {
        return this.discriminatorType.getSingleJdbcMapping();
    }
    
    @Override
    public int forEachJdbcType(final int offset, final IndexedConsumer<JdbcMapping> action) {
        return this.discriminatorType.forEachJdbcType(offset, action);
    }
    
    @Override
    public Object disassemble(final Object value, final SharedSessionContractImplementor session) {
        return this.discriminatorType.disassemble(value, session);
    }
    
    @Override
    public void addToCacheKey(final MutableCacheKeyBuilder cacheKey, final Object value, final SharedSessionContractImplementor session) {
        this.discriminatorType.addToCacheKey(cacheKey, value, session);
    }
    
    @Override
    public <X, Y> int forEachDisassembledJdbcValue(final Object value, final int offset, final X x, final Y y, final Bindable.JdbcValuesBiConsumer<X, Y> valuesConsumer, final SharedSessionContractImplementor session) {
        return this.discriminatorType.forEachDisassembledJdbcValue(value, offset, x, y, valuesConsumer, session);
    }
    
    @Override
    public <X, Y> int forEachJdbcValue(final Object value, final int offset, final X x, final Y y, final Bindable.JdbcValuesBiConsumer<X, Y> valuesConsumer, final SharedSessionContractImplementor session) {
        return this.discriminatorType.forEachJdbcValue(value, offset, x, y, valuesConsumer, session);
    }
    
    @Override
    public void applySqlSelections(final DomainResultCreationState creationState) {
        this.createSqlSelection(creationState);
    }
    
    @Override
    public DomainResult<Object> createDomainResult(final String resultVariable, final DomainResultCreationState creationState) {
        return new BasicResult<Object>(this.createSqlSelection(creationState).getValuesArrayPosition(), resultVariable, this.discriminatorType);
    }
    
    private SqlSelection createSqlSelection(final DomainResultCreationState creationState) {
        return creationState.getSqlAstCreationState().getSqlExpressionResolver().resolveSqlSelection(this, this.discriminatorType.getJdbcJavaType(), null, creationState.getSqlAstCreationState().getCreationContext().getMappingMetamodel().getTypeConfiguration());
    }
    
    @Override
    public void accept(final SqlAstWalker sqlTreeWalker) {
        sqlTreeWalker.visitEntityTypeLiteral(this);
    }
    
    @Override
    public JavaType getExpressibleJavaType() {
        return this.discriminatorType.getExpressibleJavaType();
    }
}
