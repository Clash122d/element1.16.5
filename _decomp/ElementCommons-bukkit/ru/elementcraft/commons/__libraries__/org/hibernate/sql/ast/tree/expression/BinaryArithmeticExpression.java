// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.basic.BasicResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicValuedMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.BinaryArithmeticOperator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.internal.DomainResultProducer;

public class BinaryArithmeticExpression implements Expression, DomainResultProducer
{
    private final Expression lhsOperand;
    private final BinaryArithmeticOperator operator;
    private final Expression rhsOperand;
    private final BasicValuedMapping resultType;
    
    public BinaryArithmeticExpression(final Expression lhsOperand, final BinaryArithmeticOperator operator, final Expression rhsOperand, final BasicValuedMapping resultType) {
        this.operator = operator;
        this.lhsOperand = lhsOperand;
        this.rhsOperand = rhsOperand;
        this.resultType = resultType;
    }
    
    @Override
    public BasicValuedMapping getExpressionType() {
        return this.resultType;
    }
    
    @Override
    public void accept(final SqlAstWalker walker) {
        walker.visitBinaryArithmeticExpression(this);
    }
    
    @Override
    public DomainResult createDomainResult(final String resultVariable, final DomainResultCreationState creationState) {
        final SqlSelection sqlSelection = this.resolveSqlSelection(creationState);
        return new BasicResult(sqlSelection.getValuesArrayPosition(), resultVariable, this.resultType.getJdbcMapping());
    }
    
    @Override
    public void applySqlSelections(final DomainResultCreationState creationState) {
        this.resolveSqlSelection(creationState);
    }
    
    public SqlSelection resolveSqlSelection(final DomainResultCreationState creationState) {
        return creationState.getSqlAstCreationState().getSqlExpressionResolver().resolveSqlSelection(this, this.resultType.getJdbcMapping().getJdbcJavaType(), null, creationState.getSqlAstCreationState().getCreationContext().getMappingMetamodel().getTypeConfiguration());
    }
    
    public Expression getLeftHandOperand() {
        return this.lhsOperand;
    }
    
    public BinaryArithmeticOperator getOperator() {
        return this.operator;
    }
    
    public Expression getRightHandOperand() {
        return this.rhsOperand;
    }
}
