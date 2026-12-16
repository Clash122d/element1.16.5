// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectableNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.jpa.AbstractJpaTupleElement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import java.util.List;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Predicate;

public class SqmJunctionPredicate extends AbstractSqmPredicate
{
    private final Predicate.BooleanOperator booleanOperator;
    private final List<SqmPredicate> predicates;
    
    public SqmJunctionPredicate(final Predicate.BooleanOperator booleanOperator, final SqmPredicate leftHandPredicate, final SqmPredicate rightHandPredicate, final NodeBuilder nodeBuilder) {
        super(leftHandPredicate.getExpressible(), nodeBuilder);
        this.booleanOperator = booleanOperator;
        (this.predicates = new ArrayList<SqmPredicate>(2)).add(leftHandPredicate);
        this.predicates.add(rightHandPredicate);
    }
    
    public SqmJunctionPredicate(final Predicate.BooleanOperator booleanOperator, final List<SqmPredicate> predicates, final NodeBuilder nodeBuilder) {
        super(predicates.get(0).getNodeType(), nodeBuilder);
        this.booleanOperator = booleanOperator;
        this.predicates = predicates;
    }
    
    @Override
    public SqmJunctionPredicate copy(final SqmCopyContext context) {
        final SqmJunctionPredicate existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final List<SqmPredicate> predicates = new ArrayList<SqmPredicate>(this.predicates.size());
        for (final SqmPredicate predicate : this.predicates) {
            predicates.add(predicate.copy(context));
        }
        final SqmJunctionPredicate predicate2 = context.registerCopy(this, new SqmJunctionPredicate(this.booleanOperator, predicates, this.nodeBuilder()));
        this.copyTo(predicate2, context);
        return predicate2;
    }
    
    public List<SqmPredicate> getPredicates() {
        return this.predicates;
    }
    
    @Override
    public <T> T accept(final SemanticQueryWalker<T> walker) {
        return walker.visitJunctionPredicate(this);
    }
    
    @Override
    public Predicate.BooleanOperator getOperator() {
        return this.booleanOperator;
    }
    
    @Override
    public boolean isNegated() {
        return false;
    }
    
    @Override
    public List<Expression<Boolean>> getExpressions() {
        return new ArrayList<Expression<Boolean>>(this.predicates);
    }
    
    @Override
    public SqmPredicate not() {
        return new SqmNegatedPredicate(this, this.nodeBuilder());
    }
    
    @Override
    public void appendHqlString(final StringBuilder sb) {
        final String separator = (this.booleanOperator == Predicate.BooleanOperator.AND) ? " and " : " or ";
        this.appendJunctionHqlString(this.predicates.get(0), sb);
        for (int i = 1; i < this.predicates.size(); ++i) {
            sb.append(separator);
            this.appendJunctionHqlString(this.predicates.get(i), sb);
        }
    }
    
    private void appendJunctionHqlString(final SqmPredicate p, final StringBuilder sb) {
        if (p instanceof SqmJunctionPredicate) {
            final SqmJunctionPredicate junction = (SqmJunctionPredicate)p;
            if (this.booleanOperator == junction.getOperator() || this.booleanOperator == Predicate.BooleanOperator.OR) {
                junction.appendHqlString(sb);
            }
            else {
                sb.append('(');
                junction.appendHqlString(sb);
                sb.append(')');
            }
        }
        else {
            p.appendHqlString(sb);
        }
    }
}
