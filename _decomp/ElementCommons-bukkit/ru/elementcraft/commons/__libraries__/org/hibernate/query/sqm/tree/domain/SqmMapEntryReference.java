// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Selection;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.DomainType;
import java.util.Collections;
import java.util.List;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Expression;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectableNode;

public class SqmMapEntryReference<K, V> implements SqmSelectableNode<Map.Entry<K, V>>, Expression<Map.Entry<K, V>>, SqmExpressible<Map.Entry<K, V>>
{
    private final SqmPath<?> mapPath;
    private final NodeBuilder nodeBuilder;
    private final JavaType<Map.Entry<K, V>> mapEntryTypeDescriptor;
    private String explicitAlias;
    
    public SqmMapEntryReference(final SqmPath<?> mapPath, final NodeBuilder nodeBuilder) {
        this.mapPath = mapPath;
        this.nodeBuilder = nodeBuilder;
        this.mapEntryTypeDescriptor = nodeBuilder.getTypeConfiguration().getJavaTypeRegistry().getDescriptor(Map.Entry.class);
    }
    
    @Override
    public SqmMapEntryReference<K, V> copy(final SqmCopyContext context) {
        final SqmMapEntryReference<K, V> existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final SqmMapEntryReference<K, V> path = context.registerCopy(this, new SqmMapEntryReference(this.mapPath.copy(context), this.nodeBuilder()));
        return path;
    }
    
    @Override
    public String getAlias() {
        return this.explicitAlias;
    }
    
    public SqmPath<?> getMapPath() {
        return this.mapPath;
    }
    
    @Override
    public JpaSelection<Map.Entry<K, V>> alias(final String name) {
        this.explicitAlias = name;
        return this;
    }
    
    @Override
    public JavaType<Map.Entry<K, V>> getJavaTypeDescriptor() {
        return this.mapEntryTypeDescriptor;
    }
    
    @Override
    public JavaType<Map.Entry<K, V>> getNodeJavaType() {
        return this.mapEntryTypeDescriptor;
    }
    
    @Override
    public JavaType<Map.Entry<K, V>> getExpressibleJavaType() {
        return this.mapEntryTypeDescriptor;
    }
    
    @Override
    public <X> X accept(final SemanticQueryWalker<X> walker) {
        return walker.visitMapEntryFunction(this);
    }
    
    @Override
    public void visitSubSelectableNodes(final Consumer<SqmSelectableNode<?>> jpaSelectionConsumer) {
        jpaSelectionConsumer.accept(this);
    }
    
    @Override
    public boolean isCompoundSelection() {
        return false;
    }
    
    @Override
    public List<? extends JpaSelection<?>> getSelectionItems() {
        return Collections.emptyList();
    }
    
    @Override
    public SqmExpressible<Map.Entry<K, V>> getNodeType() {
        return this;
    }
    
    @Override
    public DomainType<Map.Entry<K, V>> getSqmType() {
        return null;
    }
    
    @Override
    public Class<Map.Entry<K, V>> getBindableJavaType() {
        return this.getNodeType().getBindableJavaType();
    }
    
    @Override
    public NodeBuilder nodeBuilder() {
        return this.nodeBuilder;
    }
    
    @Override
    public void appendHqlString(final StringBuilder sb) {
        sb.append("entry(");
        this.mapPath.appendHqlString(sb);
        sb.append(')');
    }
    
    @Override
    public Predicate isNull() {
        throw new UnsupportedOperationException("Whatever JPA");
    }
    
    @Override
    public Predicate isNotNull() {
        throw new UnsupportedOperationException("Whatever JPA");
    }
    
    @Override
    public Predicate in(final Object... values) {
        throw new UnsupportedOperationException("Whatever JPA");
    }
    
    @Override
    public Predicate in(final Expression<?>... values) {
        throw new UnsupportedOperationException("Whatever JPA");
    }
    
    @Override
    public Predicate in(final Collection<?> values) {
        throw new UnsupportedOperationException("Whatever JPA");
    }
    
    @Override
    public Predicate in(final Expression<Collection<?>> values) {
        throw new UnsupportedOperationException("Whatever JPA");
    }
    
    @Override
    public <X> Expression<X> as(final Class<X> type) {
        throw new UnsupportedOperationException("Whatever JPA");
    }
}
