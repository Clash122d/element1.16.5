// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmTreatedPath;
import java.util.function.Consumer;
import java.util.Collections;
import java.util.Iterator;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import java.util.List;
import java.io.Serializable;

public class SqmFromClause implements Serializable
{
    private List<SqmRoot<?>> domainRoots;
    
    public SqmFromClause() {
    }
    
    public SqmFromClause(final int expectedNumberOfRoots) {
        this.domainRoots = (List<SqmRoot<?>>)CollectionHelper.arrayList(expectedNumberOfRoots);
    }
    
    private SqmFromClause(final SqmFromClause original, final SqmCopyContext context) {
        if (original.domainRoots != null) {
            this.domainRoots = new ArrayList<SqmRoot<?>>(original.domainRoots.size());
            for (final SqmRoot<?> domainRoot : original.domainRoots) {
                this.domainRoots.add(domainRoot.copy(context));
            }
        }
    }
    
    public SqmFromClause copy(final SqmCopyContext context) {
        return new SqmFromClause(this, context);
    }
    
    public List<SqmRoot<?>> getRoots() {
        return (this.domainRoots == null) ? Collections.emptyList() : Collections.unmodifiableList((List<? extends SqmRoot<?>>)this.domainRoots);
    }
    
    public void setRoots(final List<SqmRoot<?>> domainRoots) {
        this.domainRoots = domainRoots;
    }
    
    public void addRoot(final SqmRoot<?> root) {
        if (this.domainRoots == null) {
            this.domainRoots = new ArrayList<SqmRoot<?>>();
        }
        this.domainRoots.add(root);
    }
    
    public void visitRoots(final Consumer<SqmRoot<?>> consumer) {
        if (this.domainRoots != null) {
            this.domainRoots.forEach(consumer);
        }
    }
    
    public int getNumberOfRoots() {
        if (this.domainRoots == null) {
            return 0;
        }
        return this.domainRoots.size();
    }
    
    public void appendHqlString(final StringBuilder sb) {
        String separator = " ";
        for (final SqmRoot<?> root : this.getRoots()) {
            sb.append(separator);
            if (root.isCorrelated()) {
                if (root.containsOnlyInnerJoins()) {
                    this.appendJoins(root, root.getCorrelationParent().resolveAlias(), sb);
                }
                else {
                    sb.append(root.getCorrelationParent().resolveAlias());
                    sb.append(' ').append(root.resolveAlias());
                    appendJoins(root, sb);
                    appendTreatJoins(root, sb);
                }
            }
            else {
                sb.append(root.getEntityName());
                sb.append(' ').append(root.resolveAlias());
                appendJoins(root, sb);
                appendTreatJoins(root, sb);
            }
            separator = ", ";
        }
    }
    
    public static void appendJoins(final SqmFrom<?, ?> sqmFrom, final StringBuilder sb) {
        for (final SqmJoin<?, ?> sqmJoin : sqmFrom.getSqmJoins()) {
            switch (sqmJoin.getSqmJoinType()) {
                case LEFT: {
                    sb.append(" left join ");
                    break;
                }
                case RIGHT: {
                    sb.append(" right join ");
                    break;
                }
                case INNER: {
                    sb.append(" join ");
                    break;
                }
                case FULL: {
                    sb.append(" full join ");
                    break;
                }
                case CROSS: {
                    sb.append(" cross join ");
                    break;
                }
            }
            if (sqmJoin instanceof SqmAttributeJoin) {
                final SqmAttributeJoin<?, ?> attributeJoin = (SqmAttributeJoin)sqmJoin;
                if (sqmFrom instanceof SqmTreatedPath) {
                    final SqmTreatedPath<?, ?> treatedPath = (SqmTreatedPath)sqmFrom;
                    sb.append("treat(");
                    sb.append(treatedPath.getWrappedPath().resolveAlias());
                    sb.append(" as ").append(treatedPath.getTreatTarget().getTypeName()).append(')');
                }
                else {
                    sb.append(sqmFrom.resolveAlias());
                }
                sb.append('.').append(attributeJoin.getAttribute().getName());
                sb.append(' ').append(sqmJoin.resolveAlias());
                if (attributeJoin.getJoinPredicate() != null) {
                    sb.append(" on ");
                    attributeJoin.getJoinPredicate().appendHqlString(sb);
                }
                appendJoins(sqmJoin, sb);
            }
            else if (sqmJoin instanceof SqmCrossJoin) {
                sb.append(((SqmCrossJoin)sqmJoin).getEntityName());
                sb.append(' ').append(sqmJoin.resolveAlias());
                appendJoins(sqmJoin, sb);
            }
            else {
                if (!(sqmJoin instanceof SqmEntityJoin)) {
                    throw new UnsupportedOperationException("Unsupported join: " + sqmJoin);
                }
                final SqmEntityJoin<?> sqmEntityJoin = (SqmEntityJoin)sqmJoin;
                sb.append(sqmEntityJoin.getEntityName());
                sb.append(' ').append(sqmJoin.resolveAlias());
                if (sqmEntityJoin.getJoinPredicate() != null) {
                    sb.append(" on ");
                    sqmEntityJoin.getJoinPredicate().appendHqlString(sb);
                }
                appendJoins(sqmJoin, sb);
            }
        }
    }
    
    private void appendJoins(final SqmFrom<?, ?> sqmFrom, final String correlationPrefix, final StringBuilder sb) {
        String separator = "";
        for (final SqmJoin<?, ?> sqmJoin : sqmFrom.getSqmJoins()) {
            assert sqmJoin instanceof SqmAttributeJoin;
            sb.append(separator);
            sb.append(correlationPrefix).append('.');
            sb.append(((SqmAttributeJoin)sqmJoin).getAttribute().getName());
            sb.append(' ').append(sqmJoin.resolveAlias());
            appendJoins(sqmJoin, sb);
            separator = ", ";
        }
    }
    
    public static void appendTreatJoins(final SqmFrom<?, ?> sqmFrom, final StringBuilder sb) {
        for (final SqmFrom<?, ?> sqmTreat : sqmFrom.getSqmTreats()) {
            appendJoins(sqmTreat, sb);
        }
    }
}
