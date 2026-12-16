// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import java.util.function.Consumer;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPartContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ColumnReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;

public abstract class DelegatingTableGroup implements TableGroup
{
    protected abstract TableGroup getTableGroup();
    
    @Override
    public ModelPart getExpressionType() {
        return this.getTableGroup().getExpressionType();
    }
    
    @Override
    public Expression getSqlExpression() {
        return this.getTableGroup().getSqlExpression();
    }
    
    @Override
    public ColumnReference getColumnReference() {
        return this.getTableGroup().getColumnReference();
    }
    
    @Override
    public SqlSelection createSqlSelection(final int jdbcPosition, final int valuesArrayPosition, final JavaType javaType, final boolean virtual, final TypeConfiguration typeConfiguration) {
        return this.getTableGroup().createSqlSelection(jdbcPosition, valuesArrayPosition, javaType, virtual, typeConfiguration);
    }
    
    @Override
    public TableReference getTableReference(final NavigablePath navigablePath, final String tableExpression, final boolean resolve) {
        return this.getTableGroup().getTableReference(navigablePath, tableExpression, resolve);
    }
    
    @Override
    public TableReference getTableReference(final NavigablePath navigablePath, final ValuedModelPart modelPart, final String tableExpression, final boolean resolve) {
        return this.getTableGroup().getTableReference(navigablePath, modelPart, tableExpression, resolve);
    }
    
    @Override
    public NavigablePath getNavigablePath() {
        return this.getTableGroup().getNavigablePath();
    }
    
    @Override
    public String getGroupAlias() {
        return this.getTableGroup().getGroupAlias();
    }
    
    @Override
    public ModelPartContainer getModelPart() {
        return this.getTableGroup().getModelPart();
    }
    
    @Override
    public String getSourceAlias() {
        return this.getTableGroup().getSourceAlias();
    }
    
    @Override
    public List<TableGroupJoin> getTableGroupJoins() {
        return this.getTableGroup().getTableGroupJoins();
    }
    
    @Override
    public List<TableGroupJoin> getNestedTableGroupJoins() {
        return this.getTableGroup().getNestedTableGroupJoins();
    }
    
    @Override
    public boolean canUseInnerJoins() {
        return this.getTableGroup().canUseInnerJoins();
    }
    
    @Override
    public boolean isLateral() {
        return this.getTableGroup().isLateral();
    }
    
    @Override
    public void addTableGroupJoin(final TableGroupJoin join) {
        this.getTableGroup().addTableGroupJoin(join);
    }
    
    @Override
    public void prependTableGroupJoin(final NavigablePath navigablePath, final TableGroupJoin join) {
        this.getTableGroup().prependTableGroupJoin(navigablePath, join);
    }
    
    @Override
    public void addNestedTableGroupJoin(final TableGroupJoin join) {
        this.getTableGroup().addNestedTableGroupJoin(join);
    }
    
    @Override
    public void visitTableGroupJoins(final Consumer<TableGroupJoin> consumer) {
        this.getTableGroup().visitTableGroupJoins(consumer);
    }
    
    @Override
    public void visitNestedTableGroupJoins(final Consumer<TableGroupJoin> consumer) {
        this.getTableGroup().visitNestedTableGroupJoins(consumer);
    }
    
    @Override
    public void applyAffectedTableNames(final Consumer<String> nameCollector) {
        this.getTableGroup().applyAffectedTableNames(nameCollector);
    }
    
    @Override
    public TableReference getPrimaryTableReference() {
        return this.getTableGroup().getPrimaryTableReference();
    }
    
    @Override
    public List<TableReferenceJoin> getTableReferenceJoins() {
        return this.getTableGroup().getTableReferenceJoins();
    }
    
    @Override
    public DomainResult createDomainResult(final String resultVariable, final DomainResultCreationState creationState) {
        return this.getTableGroup().createDomainResult(resultVariable, creationState);
    }
    
    @Override
    public void applySqlSelections(final DomainResultCreationState creationState) {
        this.getTableGroup().applySqlSelections(creationState);
    }
    
    @Override
    public void accept(final SqlAstWalker sqlTreeWalker) {
        this.getTableGroup().accept(sqlTreeWalker);
    }
    
    @Override
    public boolean isRealTableGroup() {
        return this.getTableGroup().isRealTableGroup();
    }
    
    @Override
    public boolean isFetched() {
        return this.getTableGroup().isFetched();
    }
    
    @Override
    public boolean isInitialized() {
        return this.getTableGroup().isInitialized();
    }
}
