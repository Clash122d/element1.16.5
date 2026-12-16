// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.NamedQueryMemento;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectableNode;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.spi.NamedCallableQueryMemento;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.BindableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryParameterImplementor;

public class JpaCriteriaParameter<T> extends AbstractSqmExpression<T> implements SqmParameter<T>, QueryParameterImplementor<T>
{
    private final String name;
    private boolean allowsMultiValuedBinding;
    
    public JpaCriteriaParameter(final String name, final BindableType<? super T> type, final boolean allowsMultiValuedBinding, final NodeBuilder nodeBuilder) {
        super(toSqmType((BindableType<? super T>)type, nodeBuilder), nodeBuilder);
        this.name = name;
        this.allowsMultiValuedBinding = allowsMultiValuedBinding;
    }
    
    protected JpaCriteriaParameter(final JpaCriteriaParameter<T> original) {
        super(original.getNodeType(), original.nodeBuilder());
        this.name = original.name;
        this.allowsMultiValuedBinding = original.allowsMultiValuedBinding;
    }
    
    private static <T> SqmExpressible<T> toSqmType(final BindableType<T> type, final NodeBuilder nodeBuilder) {
        if (type == null) {
            return null;
        }
        return type.resolveExpressible(nodeBuilder.getSessionFactory());
    }
    
    @Override
    public JpaCriteriaParameter<T> copy(final SqmCopyContext context) {
        return this;
    }
    
    @Override
    public String getName() {
        return this.name;
    }
    
    public T getValue() {
        return null;
    }
    
    @Override
    public Integer getPosition() {
        return null;
    }
    
    @Override
    public Integer getTupleLength() {
        return null;
    }
    
    @Override
    public boolean allowsMultiValuedBinding() {
        return this.allowsMultiValuedBinding;
    }
    
    @Override
    public void disallowMultiValuedBinding() {
        this.allowsMultiValuedBinding = false;
    }
    
    @Override
    public boolean allowMultiValuedBinding() {
        return this.allowsMultiValuedBinding();
    }
    
    @Override
    public BindableType<T> getAnticipatedType() {
        return this.getHibernateType();
    }
    
    @Override
    public void applyAnticipatedType(final BindableType type) {
        super.internalApplyInferableType(toSqmType((BindableType<?>)type, this.nodeBuilder()));
    }
    
    @Override
    public SqmParameter<T> copy() {
        return new JpaCriteriaParameter(this.getName(), this.getAnticipatedType(), this.allowMultiValuedBinding(), this.nodeBuilder());
    }
    
    @Override
    public BindableType<T> getHibernateType() {
        return this.getNodeType();
    }
    
    @Override
    public Class<T> getParameterType() {
        final SqmExpressible<T> nodeType = this.getNodeType();
        return (nodeType == null) ? null : nodeType.getExpressibleJavaType().getJavaTypeClass();
    }
    
    @Override
    protected void internalApplyInferableType(final SqmExpressible<?> newType) {
        super.internalApplyInferableType(newType);
    }
    
    @Override
    public <X> X accept(final SemanticQueryWalker<X> walker) {
        return walker.visitJpaCriteriaParameter(this);
    }
    
    @Override
    public NamedCallableQueryMemento.ParameterMemento toMemento() {
        throw new UnsupportedOperationException("ParameterMemento cannot be extracted from Criteria query parameter");
    }
    
    @Override
    public void appendHqlString(final StringBuilder sb) {
        sb.append(':');
        sb.append(this.getName());
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final JpaCriteriaParameter<?> parameter = (JpaCriteriaParameter<?>)o;
        return Objects.equals(this.name, parameter.name);
    }
    
    @Override
    public int hashCode() {
        if (this.name == null) {
            return super.hashCode();
        }
        return Objects.hash(this.name);
    }
    
    @Override
    public int compareTo(final SqmParameter anotherParameter) {
        return (anotherParameter instanceof JpaCriteriaParameter) ? Integer.compare(this.hashCode(), anotherParameter.hashCode()) : 1;
    }
}
