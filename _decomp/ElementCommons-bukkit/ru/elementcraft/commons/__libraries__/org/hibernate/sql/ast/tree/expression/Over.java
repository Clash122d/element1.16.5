// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.basic.BasicResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.FrameExclusion;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.FrameKind;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.FrameMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SortSpecification;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.internal.DomainResultProducer;

public class Over<T> implements Expression, DomainResultProducer<T>
{
    private final Expression expression;
    private final List<Expression> partitions;
    private final List<SortSpecification> orderList;
    private final FrameMode mode;
    private final FrameKind startKind;
    private final Expression startExpression;
    private final FrameKind endKind;
    private final Expression endExpression;
    private final FrameExclusion exclusion;
    
    public Over(final Expression expression, final List<Expression> partitions, final List<SortSpecification> orderList) {
        this.expression = expression;
        this.partitions = partitions;
        this.orderList = orderList;
        this.mode = FrameMode.RANGE;
        this.startKind = FrameKind.UNBOUNDED_PRECEDING;
        this.startExpression = null;
        this.endKind = FrameKind.CURRENT_ROW;
        this.endExpression = null;
        this.exclusion = FrameExclusion.NO_OTHERS;
    }
    
    public Over(final Expression expression, final List<Expression> partitions, final List<SortSpecification> orderList, final FrameMode mode, final FrameKind startKind, final Expression startExpression, final FrameKind endKind, final Expression endExpression, final FrameExclusion exclusion) {
        this.expression = expression;
        this.partitions = partitions;
        this.orderList = orderList;
        this.mode = mode;
        this.startKind = startKind;
        this.startExpression = startExpression;
        this.endKind = endKind;
        this.endExpression = endExpression;
        this.exclusion = exclusion;
    }
    
    public Expression getExpression() {
        return this.expression;
    }
    
    public List<Expression> getPartitions() {
        return this.partitions;
    }
    
    public List<SortSpecification> getOrderList() {
        return this.orderList;
    }
    
    public FrameMode getMode() {
        return this.mode;
    }
    
    public FrameKind getStartKind() {
        return this.startKind;
    }
    
    public Expression getStartExpression() {
        return this.startExpression;
    }
    
    public FrameKind getEndKind() {
        return this.endKind;
    }
    
    public Expression getEndExpression() {
        return this.endExpression;
    }
    
    public FrameExclusion getExclusion() {
        return this.exclusion;
    }
    
    @Override
    public JdbcMappingContainer getExpressionType() {
        return this.expression.getExpressionType();
    }
    
    @Override
    public void accept(final SqlAstWalker walker) {
        walker.visitOver(this);
    }
    
    @Override
    public DomainResult<T> createDomainResult(final String resultVariable, final DomainResultCreationState creationState) {
        final SqlSelection sqlSelection = this.createSelection(creationState.getSqlAstCreationState());
        return new BasicResult<T>(sqlSelection.getValuesArrayPosition(), resultVariable, this.expression.getExpressionType().getSingleJdbcMapping());
    }
    
    @Override
    public void applySqlSelections(final DomainResultCreationState creationState) {
        this.createSelection(creationState.getSqlAstCreationState());
    }
    
    private SqlSelection createSelection(final SqlAstCreationState creationState) {
        return creationState.getSqlExpressionResolver().resolveSqlSelection(this, this.expression.getExpressionType().getSingleJdbcMapping().getJdbcJavaType(), null, creationState.getCreationContext().getSessionFactory().getTypeConfiguration());
    }
}
