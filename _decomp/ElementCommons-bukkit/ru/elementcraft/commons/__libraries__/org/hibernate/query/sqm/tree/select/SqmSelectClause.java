// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Selection;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import java.util.function.Consumer;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;
import java.util.Collections;
import java.util.Iterator;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.AbstractSqmNode;

public class SqmSelectClause extends AbstractSqmNode implements SqmAliasedExpressionContainer<SqmSelection<?>>, JpaSelection<Object>
{
    private boolean distinct;
    private List<SqmSelection<?>> selections;
    
    public SqmSelectClause(final boolean distinct, final NodeBuilder nodeBuilder) {
        super(nodeBuilder);
        this.distinct = distinct;
    }
    
    public SqmSelectClause(final boolean distinct, final int expectedNumberOfSelections, final NodeBuilder nodeBuilder) {
        super(nodeBuilder);
        this.distinct = distinct;
        this.selections = (List<SqmSelection<?>>)CollectionHelper.arrayList(expectedNumberOfSelections);
    }
    
    @Override
    public SqmSelectClause copy(final SqmCopyContext context) {
        final SqmSelectClause selectClause = new SqmSelectClause(this.distinct, this.nodeBuilder());
        if (this.selections != null) {
            selectClause.selections = new ArrayList<SqmSelection<?>>(this.selections.size());
            for (final SqmSelection<?> selection : this.selections) {
                selectClause.selections.add(selection.copy(context));
            }
        }
        return selectClause;
    }
    
    public boolean isDistinct() {
        return this.distinct;
    }
    
    public void makeDistinct(final boolean distinct) {
        this.distinct = distinct;
    }
    
    public List<SqmSelection<?>> getSelections() {
        if (this.selections == null) {
            return Collections.emptyList();
        }
        return Collections.unmodifiableList((List<? extends SqmSelection<?>>)this.selections);
    }
    
    public void addSelection(final SqmSelection<?> selection) {
        if (this.selections == null) {
            this.selections = new ArrayList<SqmSelection<?>>();
        }
        this.selections.add(selection);
    }
    
    @Override
    public SqmSelection<?> add(final SqmExpression<?> expression, final String alias) {
        final SqmSelection<?> selection = new SqmSelection<Object>(expression, alias, this.nodeBuilder());
        this.addSelection(selection);
        return selection;
    }
    
    @Override
    public void add(final SqmSelection<?> aliasExpression) {
        this.addSelection(aliasExpression);
    }
    
    public void setSelection(final SqmSelection<?> sqmSelection) {
        if (this.selections != null) {
            this.selections.clear();
        }
        this.addSelection(sqmSelection);
    }
    
    public void setSelection(final SqmSelectableNode<?> selectableNode) {
        this.setSelection(new SqmSelection<Object>(selectableNode, selectableNode.getAlias(), this.nodeBuilder()));
    }
    
    public JpaSelection<?> resolveJpaSelection() {
        if (this.selections == null || this.selections.size() != 1) {
            return this;
        }
        return this.selections.get(0).getSelectableNode();
    }
    
    @Override
    public List<SqmSelectableNode<?>> getSelectionItems() {
        final List<SqmSelectableNode<?>> subSelections = new ArrayList<SqmSelectableNode<?>>();
        if (this.selections != null) {
            if (this.selections.size() == 1) {
                final SqmSelectableNode selectableNode = this.selections.get(0).getSelectableNode();
                final List<SqmSelectableNode<?>> obj = subSelections;
                Objects.requireNonNull((ArrayList)obj);
                selectableNode.visitSubSelectableNodes(obj::add);
            }
            else {
                for (final SqmSelection<?> selection : this.selections) {
                    final SqmSelectableNode<?> selectableNode2 = selection.getSelectableNode();
                    final List<SqmSelectableNode<?>> obj2 = subSelections;
                    Objects.requireNonNull((ArrayList)obj2);
                    selectableNode2.visitSubSelectableNodes((Consumer)obj2::add);
                }
            }
        }
        return subSelections;
    }
    
    @Override
    public JpaSelection<Object> alias(final String name) {
        return null;
    }
    
    @Override
    public boolean isCompoundSelection() {
        return true;
    }
    
    @Override
    public JavaType<Object> getJavaTypeDescriptor() {
        return null;
    }
    
    @Override
    public String getAlias() {
        return null;
    }
}
