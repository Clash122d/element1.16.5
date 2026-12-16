// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Selection;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.DomainType;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaSelection;
import java.util.Iterator;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaCompoundSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.AbstractSqmExpression;

public class SqmJpaCompoundSelection<T> extends AbstractSqmExpression<T> implements JpaCompoundSelection<T>, SqmExpressible<T>
{
    private final List<SqmSelectableNode<?>> selectableNodes;
    private final JavaType<T> javaType;
    
    public SqmJpaCompoundSelection(final List<SqmSelectableNode<?>> selectableNodes, final JavaType<T> javaType, final NodeBuilder criteriaBuilder) {
        super(null, criteriaBuilder);
        this.selectableNodes = selectableNodes;
        this.javaType = javaType;
        this.setExpressibleType(this);
    }
    
    @Override
    public SqmJpaCompoundSelection<T> copy(final SqmCopyContext context) {
        final SqmJpaCompoundSelection<T> existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final List<SqmSelectableNode<?>> selectableNodes = new ArrayList<SqmSelectableNode<?>>(this.selectableNodes.size());
        for (final SqmSelectableNode<?> selectableNode : this.selectableNodes) {
            selectableNodes.add(selectableNode.copy(context));
        }
        return context.registerCopy(this, new SqmJpaCompoundSelection(selectableNodes, (JavaType<Object>)this.javaType, this.nodeBuilder()));
    }
    
    @Override
    public JavaType<T> getJavaTypeDescriptor() {
        return this.javaType;
    }
    
    @Override
    public JavaType<T> getExpressibleJavaType() {
        return this.getJavaTypeDescriptor();
    }
    
    @Override
    public Class<T> getJavaType() {
        return this.getJavaTypeDescriptor().getJavaTypeClass();
    }
    
    @Override
    public Class<T> getBindableJavaType() {
        return this.getJavaType();
    }
    
    @Override
    public List<SqmSelectableNode<?>> getSelectionItems() {
        return this.selectableNodes;
    }
    
    @Override
    public JpaSelection<T> alias(final String name) {
        return this;
    }
    
    @Override
    public String getAlias() {
        return null;
    }
    
    @Override
    public boolean isCompoundSelection() {
        return true;
    }
    
    @Override
    public <X> X accept(final SemanticQueryWalker<X> walker) {
        return walker.visitJpaCompoundSelection(this);
    }
    
    @Override
    public void appendHqlString(final StringBuilder sb) {
        this.selectableNodes.get(0).appendHqlString(sb);
        for (int i = 1; i < this.selectableNodes.size(); ++i) {
            sb.append(", ");
            this.selectableNodes.get(i).appendHqlString(sb);
        }
    }
    
    @Override
    public void visitSubSelectableNodes(final Consumer<SqmSelectableNode<?>> jpaSelectionConsumer) {
        this.selectableNodes.forEach(jpaSelectionConsumer);
    }
    
    @Override
    public DomainType<T> getSqmType() {
        return null;
    }
}
