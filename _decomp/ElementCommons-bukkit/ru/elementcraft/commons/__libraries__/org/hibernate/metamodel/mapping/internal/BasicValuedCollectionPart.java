// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.Bindable;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.IndexedConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchStyle;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.basic.BasicFetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.EntityIdentifierNavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.ResultsLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchTiming;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlExpressionResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.PluralTableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.basic.BasicResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.NavigableRole;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.CollectionPart;

public class BasicValuedCollectionPart implements CollectionPart, BasicValuedModelPart, FetchOptions
{
    private final NavigableRole navigableRole;
    private final CollectionPersister collectionDescriptor;
    private final Nature nature;
    private final SelectableMapping selectableMapping;
    
    public BasicValuedCollectionPart(final CollectionPersister collectionDescriptor, final Nature nature, final SelectableMapping selectableMapping) {
        this.navigableRole = collectionDescriptor.getNavigableRole().append(nature.getName());
        this.collectionDescriptor = collectionDescriptor;
        this.nature = nature;
        this.selectableMapping = selectableMapping;
    }
    
    @Override
    public Nature getNature() {
        return this.nature;
    }
    
    @Override
    public PluralAttributeMapping getCollectionAttribute() {
        return this.collectionDescriptor.getAttributeMapping();
    }
    
    @Override
    public MappingType getPartMappingType() {
        final JdbcMapping jdbcMapping = this.selectableMapping.getJdbcMapping();
        Objects.requireNonNull(jdbcMapping);
        return jdbcMapping::getJavaTypeDescriptor;
    }
    
    @Override
    public String getContainingTableExpression() {
        return this.selectableMapping.getContainingTableExpression();
    }
    
    @Override
    public String getSelectionExpression() {
        return this.selectableMapping.getSelectionExpression();
    }
    
    @Override
    public boolean isFormula() {
        return this.selectableMapping.isFormula();
    }
    
    @Override
    public boolean isNullable() {
        return this.selectableMapping.isNullable();
    }
    
    @Override
    public boolean isInsertable() {
        return this.selectableMapping.isInsertable();
    }
    
    @Override
    public boolean isPartitioned() {
        return this.selectableMapping.isPartitioned();
    }
    
    @Override
    public boolean isUpdateable() {
        return this.selectableMapping.isUpdateable();
    }
    
    @Override
    public String getCustomReadExpression() {
        return this.selectableMapping.getCustomReadExpression();
    }
    
    @Override
    public String getCustomWriteExpression() {
        return this.selectableMapping.getCustomWriteExpression();
    }
    
    @Override
    public String getColumnDefinition() {
        return this.selectableMapping.getColumnDefinition();
    }
    
    @Override
    public Long getLength() {
        return this.selectableMapping.getLength();
    }
    
    @Override
    public Integer getPrecision() {
        return this.selectableMapping.getPrecision();
    }
    
    @Override
    public Integer getTemporalPrecision() {
        return this.selectableMapping.getTemporalPrecision();
    }
    
    @Override
    public Integer getScale() {
        return this.selectableMapping.getScale();
    }
    
    @Override
    public JavaType<?> getJavaType() {
        return this.selectableMapping.getJdbcMapping().getJavaTypeDescriptor();
    }
    
    @Override
    public NavigableRole getNavigableRole() {
        return this.navigableRole;
    }
    
    @Override
    public String toString() {
        return "BasicValuedCollectionPart(" + this.navigableRole + ")@" + System.identityHashCode(this);
    }
    
    @Override
    public <T> DomainResult<T> createDomainResult(final NavigablePath navigablePath, final TableGroup tableGroup, final String resultVariable, final DomainResultCreationState creationState) {
        final SqlSelection sqlSelection = this.resolveSqlSelection(navigablePath, tableGroup, null, creationState);
        return new BasicResult<T>(sqlSelection.getValuesArrayPosition(), resultVariable, this.selectableMapping.getJdbcMapping(), navigablePath, false, !sqlSelection.isVirtual());
    }
    
    private SqlSelection resolveSqlSelection(final NavigablePath navigablePath, final TableGroup tableGroup, final FetchParent fetchParent, final DomainResultCreationState creationState) {
        final SqlExpressionResolver exprResolver = creationState.getSqlAstCreationState().getSqlExpressionResolver();
        TableGroup targetTableGroup;
        if (this.nature == Nature.INDEX && this.collectionDescriptor.getAttributeMapping().getIndexMetadata().getIndexPropertyName() != null) {
            targetTableGroup = ((PluralTableGroup)tableGroup).getElementTableGroup();
        }
        else {
            targetTableGroup = tableGroup;
        }
        final TableReference tableReference = targetTableGroup.resolveTableReference(navigablePath, this.getContainingTableExpression());
        return exprResolver.resolveSqlSelection(exprResolver.resolveSqlExpression(tableReference, this.selectableMapping), this.getJdbcMapping().getJdbcJavaType(), fetchParent, creationState.getSqlAstCreationState().getCreationContext().getSessionFactory().getTypeConfiguration());
    }
    
    @Override
    public void applySqlSelections(final NavigablePath navigablePath, final TableGroup tableGroup, final DomainResultCreationState creationState) {
        this.resolveSqlSelection(navigablePath, tableGroup, null, creationState);
    }
    
    @Override
    public void applySqlSelections(final NavigablePath navigablePath, final TableGroup tableGroup, final DomainResultCreationState creationState, final BiConsumer<SqlSelection, JdbcMapping> selectionConsumer) {
        selectionConsumer.accept(this.resolveSqlSelection(navigablePath, tableGroup, null, creationState), this.getJdbcMapping());
    }
    
    @Override
    public EntityMappingType findContainingEntityMapping() {
        return this.collectionDescriptor.getAttributeMapping().findContainingEntityMapping();
    }
    
    @Override
    public JdbcMapping getJdbcMapping() {
        return this.selectableMapping.getJdbcMapping();
    }
    
    @Override
    public MappingType getMappedType() {
        return this::getJavaType;
    }
    
    @Override
    public String getFetchableName() {
        return this.nature.getName();
    }
    
    @Override
    public int getFetchableKey() {
        return (this.nature != Nature.INDEX && this.collectionDescriptor.hasIndex()) ? 1 : 0;
    }
    
    @Override
    public FetchOptions getMappedFetchOptions() {
        return this;
    }
    
    @Override
    public Fetch generateFetch(final FetchParent fetchParent, final NavigablePath fetchablePath, final FetchTiming fetchTiming, final boolean selected, final String resultVariable, final DomainResultCreationState creationState) {
        if (ResultsLogger.RESULTS_LOGGER.isDebugEnabled()) {
            ResultsLogger.RESULTS_LOGGER.debugf("Generating Fetch for collection-part : `%s` -> `%s`", this.collectionDescriptor.getRole(), this.nature.getName());
        }
        NavigablePath parentNavigablePath = fetchablePath.getParent();
        if (parentNavigablePath instanceof EntityIdentifierNavigablePath) {
            parentNavigablePath = parentNavigablePath.getParent();
        }
        final TableGroup tableGroup = creationState.getSqlAstCreationState().getFromClauseAccess().findTableGroup(parentNavigablePath);
        final SqlSelection sqlSelection = this.resolveSqlSelection(fetchablePath, tableGroup, fetchParent, creationState);
        return new BasicFetch<Object>(sqlSelection.getValuesArrayPosition(), fetchParent, fetchablePath, this, FetchTiming.IMMEDIATE, creationState, !sqlSelection.isVirtual());
    }
    
    @Override
    public JdbcMapping getJdbcMapping(final int index) {
        if (index != 0) {
            throw new IndexOutOfBoundsException(index);
        }
        return this.getJdbcMapping();
    }
    
    @Override
    public JdbcMapping getSingleJdbcMapping() {
        return this.getJdbcMapping();
    }
    
    @Override
    public FetchStyle getStyle() {
        return FetchStyle.JOIN;
    }
    
    @Override
    public FetchTiming getTiming() {
        return FetchTiming.IMMEDIATE;
    }
    
    @Override
    public int forEachJdbcType(final int offset, final IndexedConsumer<JdbcMapping> action) {
        action.accept(offset, this.selectableMapping.getJdbcMapping());
        return this.getJdbcTypeCount();
    }
    
    @Override
    public int forEachSelectable(final int offset, final SelectableConsumer consumer) {
        consumer.accept(offset, this.selectableMapping);
        return this.getJdbcTypeCount();
    }
    
    @Override
    public <X, Y> int breakDownJdbcValues(final Object domainValue, final int offset, final X x, final Y y, final ModelPart.JdbcValueBiConsumer<X, Y> valueConsumer, final SharedSessionContractImplementor session) {
        valueConsumer.consume(offset, x, y, this.disassemble(domainValue, session), this);
        return this.getJdbcTypeCount();
    }
    
    @Override
    public <X, Y> int decompose(final Object domainValue, final int offset, final X x, final Y y, final ModelPart.JdbcValueBiConsumer<X, Y> valueConsumer, final SharedSessionContractImplementor session) {
        valueConsumer.consume(offset, x, y, this.disassemble(domainValue, session), this);
        return this.getJdbcTypeCount();
    }
    
    @Override
    public <X, Y> int forEachDisassembledJdbcValue(final Object value, final int offset, final X x, final Y y, final Bindable.JdbcValuesBiConsumer<X, Y> valuesConsumer, final SharedSessionContractImplementor session) {
        valuesConsumer.consume(offset, x, y, value, this.getJdbcMapping());
        return this.getJdbcTypeCount();
    }
}
