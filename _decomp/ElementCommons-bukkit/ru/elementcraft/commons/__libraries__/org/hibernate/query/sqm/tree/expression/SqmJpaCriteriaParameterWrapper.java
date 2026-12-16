// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectableNode;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.BindableType;

public class SqmJpaCriteriaParameterWrapper<T> extends AbstractSqmExpression<T> implements SqmParameter<T>
{
    private final JpaCriteriaParameter<T> jpaCriteriaParameter;
    
    public SqmJpaCriteriaParameterWrapper(final BindableType<T> type, final JpaCriteriaParameter<T> jpaCriteriaParameter, final NodeBuilder criteriaBuilder) {
        super(SqmExpressionHelper.toSqmType((BindableType<? super T>)type, criteriaBuilder), criteriaBuilder);
        this.jpaCriteriaParameter = jpaCriteriaParameter;
    }
    
    @Override
    public SqmJpaCriteriaParameterWrapper<T> copy(final SqmCopyContext context) {
        final SqmJpaCriteriaParameterWrapper<T> existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        return context.registerCopy(this, new SqmJpaCriteriaParameterWrapper((BindableType<Object>)this.getNodeType(), (JpaCriteriaParameter<Object>)this.jpaCriteriaParameter.copy(context), this.nodeBuilder()));
    }
    
    @Override
    public String getName() {
        return this.jpaCriteriaParameter.getName();
    }
    
    @Override
    public Integer getPosition() {
        return null;
    }
    
    public JpaCriteriaParameter<T> getJpaCriteriaParameter() {
        return this.jpaCriteriaParameter;
    }
    
    @Override
    public Class<T> getParameterType() {
        return this.jpaCriteriaParameter.getParameterType();
    }
    
    @Override
    public boolean allowMultiValuedBinding() {
        return this.jpaCriteriaParameter.allowsMultiValuedBinding();
    }
    
    @Override
    public BindableType<T> getAnticipatedType() {
        return this.getNodeType();
    }
    
    @Override
    public SqmParameter<T> copy() {
        return new SqmJpaCriteriaParameterWrapper((BindableType<Object>)this.getNodeType(), (JpaCriteriaParameter<Object>)this.jpaCriteriaParameter, this.nodeBuilder());
    }
    
    @Override
    public <X> X accept(final SemanticQueryWalker<X> walker) {
        throw new UnsupportedOperationException("Direct SemanticQueryWalker visitation of a SqmJpaCriteriaParameterWrapper is not supported.  Visitation for a criteria parameter should be handled during `SemanticQueryWalker#visitJpaCriteriaParameter`.  This wrapper is intended only for representing unique SQM parameter nodes for each criteria parameter in the SQM tree as part of the QueryParameter -> SqmParameter -> JdbcParameter transformation.  Each occurrence requires a unique SqmParameter to make sure weultimately get the complete set of JdbcParameter references");
    }
    
    @Override
    public void visitSubSelectableNodes(final Consumer<SqmSelectableNode<?>> jpaSelectionConsumer) {
    }
    
    @Override
    public void appendHqlString(final StringBuilder sb) {
        this.jpaCriteriaParameter.appendHqlString(sb);
    }
    
    @Override
    public int compareTo(final SqmParameter anotherParameter) {
        return (anotherParameter instanceof SqmJpaCriteriaParameterWrapper) ? this.getJpaCriteriaParameter().compareTo((SqmParameter)((SqmJpaCriteriaParameterWrapper)anotherParameter).getJpaCriteriaParameter()) : 1;
    }
}
