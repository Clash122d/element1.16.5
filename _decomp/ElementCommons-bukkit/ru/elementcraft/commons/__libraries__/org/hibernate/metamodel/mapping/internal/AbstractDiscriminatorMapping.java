// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.IndexedConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.Bindable;
import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.basic.BasicFetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchTiming;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlExpressionResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.spi.BasicValueConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.basic.BasicResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.DiscriminatorConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ManagedMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.DiscriminatorType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.NavigableRole;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityDiscriminatorMapping;

public abstract class AbstractDiscriminatorMapping implements EntityDiscriminatorMapping
{
    private final NavigableRole role;
    private final BasicType<Object> underlyingJdbcMapping;
    private final DiscriminatorType<Object> discriminatorType;
    private final ManagedMappingType mappingType;
    
    public AbstractDiscriminatorMapping(final ManagedMappingType mappingType, final DiscriminatorType<Object> discriminatorType, final BasicType<Object> underlyingJdbcMapping) {
        this.underlyingJdbcMapping = underlyingJdbcMapping;
        this.mappingType = mappingType;
        this.role = mappingType.getNavigableRole().append("{discriminator}");
        this.discriminatorType = discriminatorType;
    }
    
    public EntityMappingType getEntityDescriptor() {
        return this.mappingType.asEntityMappingType();
    }
    
    @Override
    public BasicType<?> getUnderlyingJdbcMapping() {
        return this.discriminatorType.getUnderlyingJdbcMapping();
    }
    
    @Override
    public DiscriminatorConverter<?, ?> getValueConverter() {
        return this.discriminatorType.getValueConverter();
    }
    
    @Override
    public NavigableRole getNavigableRole() {
        return this.role;
    }
    
    @Override
    public JdbcMapping getJdbcMapping() {
        return this.discriminatorType;
    }
    
    @Override
    public EntityMappingType findContainingEntityMapping() {
        return this.mappingType.findContainingEntityMapping();
    }
    
    @Override
    public MappingType getMappedType() {
        return this.getJdbcMapping();
    }
    
    @Override
    public JavaType<?> getJavaType() {
        return this.getJdbcMapping().getJavaTypeDescriptor();
    }
    
    @Override
    public DomainResult createDomainResult(final NavigablePath navigablePath, final TableGroup tableGroup, final String resultVariable, final DomainResultCreationState creationState) {
        final SqlSelection sqlSelection = this.resolveSqlSelection(navigablePath, this.underlyingJdbcMapping, tableGroup, null, creationState.getSqlAstCreationState());
        return new BasicResult(sqlSelection.getValuesArrayPosition(), resultVariable, this.discriminatorType.getJavaTypeDescriptor(), this.discriminatorType.getValueConverter(), navigablePath, false, !sqlSelection.isVirtual());
    }
    
    private SqlSelection resolveSqlSelection(final NavigablePath navigablePath, final JdbcMapping jdbcMappingToUse, final TableGroup tableGroup, final FetchParent fetchParent, final SqlAstCreationState creationState) {
        final SqlExpressionResolver expressionResolver = creationState.getSqlExpressionResolver();
        return expressionResolver.resolveSqlSelection(this.resolveSqlExpression(navigablePath, jdbcMappingToUse, tableGroup, creationState), jdbcMappingToUse.getJdbcJavaType(), fetchParent, creationState.getCreationContext().getSessionFactory().getTypeConfiguration());
    }
    
    @Override
    public BasicFetch<?> generateFetch(final FetchParent fetchParent, final NavigablePath fetchablePath, final FetchTiming fetchTiming, final boolean selected, final String resultVariable, final DomainResultCreationState creationState) {
        final SqlAstCreationState sqlAstCreationState = creationState.getSqlAstCreationState();
        final TableGroup tableGroup = sqlAstCreationState.getFromClauseAccess().getTableGroup(fetchParent.getNavigablePath());
        assert tableGroup != null;
        final SqlSelection sqlSelection = this.resolveSqlSelection(fetchablePath, this.underlyingJdbcMapping, tableGroup, fetchParent, creationState.getSqlAstCreationState());
        return new BasicFetch<Object>(sqlSelection.getValuesArrayPosition(), fetchParent, fetchablePath, this, this.discriminatorType.getValueConverter(), fetchTiming, true, creationState, false, !sqlSelection.isVirtual());
    }
    
    @Override
    public void applySqlSelections(final NavigablePath navigablePath, final TableGroup tableGroup, final DomainResultCreationState creationState) {
        this.resolveSqlSelection(navigablePath, this.underlyingJdbcMapping, tableGroup, null, creationState.getSqlAstCreationState());
    }
    
    @Override
    public void applySqlSelections(final NavigablePath navigablePath, final TableGroup tableGroup, final DomainResultCreationState creationState, final BiConsumer<SqlSelection, JdbcMapping> selectionConsumer) {
        selectionConsumer.accept(this.resolveSqlSelection(navigablePath, this.underlyingJdbcMapping, tableGroup, null, creationState.getSqlAstCreationState()), this.getJdbcMapping());
    }
    
    @Override
    public <X, Y> int forEachDisassembledJdbcValue(final Object value, final int offset, final X x, final Y y, final Bindable.JdbcValuesBiConsumer<X, Y> valuesConsumer, final SharedSessionContractImplementor session) {
        valuesConsumer.consume(offset, x, y, value, this.underlyingJdbcMapping);
        return this.getJdbcTypeCount();
    }
    
    @Override
    public int forEachJdbcType(final int offset, final IndexedConsumer<JdbcMapping> action) {
        action.accept(offset, this.underlyingJdbcMapping);
        return this.getJdbcTypeCount();
    }
    
    @Override
    public <X, Y> int breakDownJdbcValues(final Object domainValue, final int offset, final X x, final Y y, final ModelPart.JdbcValueBiConsumer<X, Y> valueConsumer, final SharedSessionContractImplementor session) {
        valueConsumer.consume(offset, x, y, this.disassemble(domainValue, session), this);
        return this.getJdbcTypeCount();
    }
    
    @Override
    public Object disassemble(final Object value, final SharedSessionContractImplementor session) {
        return value;
    }
    
    @Override
    public int forEachSelectable(final int offset, final SelectableConsumer consumer) {
        consumer.accept(offset, this);
        return this.getJdbcTypeCount();
    }
}
