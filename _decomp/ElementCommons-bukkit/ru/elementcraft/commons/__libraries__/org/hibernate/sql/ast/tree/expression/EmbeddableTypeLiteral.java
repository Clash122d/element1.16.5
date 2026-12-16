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
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EmbeddableDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicValuedMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.internal.DomainResultProducer;

public class EmbeddableTypeLiteral implements Expression, DomainResultProducer<Object>, BasicValuedMapping
{
    private final Class<?> embeddableClass;
    private final BasicType<?> basicType;
    
    public EmbeddableTypeLiteral(final EmbeddableDomainType<?> embeddableDomainType, final BasicType<?> basicType) {
        this.embeddableClass = embeddableDomainType.getJavaType();
        this.basicType = basicType;
    }
    
    public Object getEmbeddableClass() {
        return this.embeddableClass;
    }
    
    @Override
    public MappingModelExpressible<?> getExpressionType() {
        return this;
    }
    
    @Override
    public JdbcMapping getJdbcMapping() {
        return this.basicType;
    }
    
    @Override
    public MappingType getMappedType() {
        return this.basicType;
    }
    
    @Override
    public int getJdbcTypeCount() {
        return this.basicType.getJdbcTypeCount();
    }
    
    @Override
    public JdbcMapping getJdbcMapping(final int index) {
        return this.basicType.getJdbcMapping(index);
    }
    
    @Override
    public JdbcMapping getSingleJdbcMapping() {
        return this.basicType.getSingleJdbcMapping();
    }
    
    @Override
    public int forEachJdbcType(final int offset, final IndexedConsumer<JdbcMapping> action) {
        return this.basicType.forEachJdbcType(offset, action);
    }
    
    @Override
    public Object disassemble(final Object value, final SharedSessionContractImplementor session) {
        return this.basicType.disassemble(value, session);
    }
    
    @Override
    public void addToCacheKey(final MutableCacheKeyBuilder cacheKey, final Object value, final SharedSessionContractImplementor session) {
        this.basicType.addToCacheKey(cacheKey, value, session);
    }
    
    @Override
    public <X, Y> int forEachDisassembledJdbcValue(final Object value, final int offset, final X x, final Y y, final Bindable.JdbcValuesBiConsumer<X, Y> valuesConsumer, final SharedSessionContractImplementor session) {
        return this.basicType.forEachDisassembledJdbcValue(value, offset, x, y, valuesConsumer, session);
    }
    
    @Override
    public <X, Y> int forEachJdbcValue(final Object value, final int offset, final X x, final Y y, final Bindable.JdbcValuesBiConsumer<X, Y> valuesConsumer, final SharedSessionContractImplementor session) {
        return this.basicType.forEachJdbcValue(value, offset, x, y, valuesConsumer, session);
    }
    
    @Override
    public void applySqlSelections(final DomainResultCreationState creationState) {
        this.createSqlSelection(creationState);
    }
    
    @Override
    public DomainResult<Object> createDomainResult(final String resultVariable, final DomainResultCreationState creationState) {
        return new BasicResult<Object>(this.createSqlSelection(creationState).getValuesArrayPosition(), resultVariable, this.basicType);
    }
    
    private SqlSelection createSqlSelection(final DomainResultCreationState creationState) {
        return creationState.getSqlAstCreationState().getSqlExpressionResolver().resolveSqlSelection(this, this.basicType.getJdbcJavaType(), null, creationState.getSqlAstCreationState().getCreationContext().getMappingMetamodel().getTypeConfiguration());
    }
    
    @Override
    public void accept(final SqlAstWalker sqlTreeWalker) {
        sqlTreeWalker.visitEmbeddableTypeLiteral(this);
    }
    
    @Override
    public JavaType getExpressibleJavaType() {
        return this.basicType.getExpressibleJavaType();
    }
}
