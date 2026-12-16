// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.insert;

import java.util.Collections;
import java.util.Iterator;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;
import java.util.List;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaValues;

public class SqmValues implements JpaValues, Serializable
{
    private final List<SqmExpression<?>> expressions;
    
    public SqmValues(final List<SqmExpression<?>> expressions) {
        this.expressions = expressions;
    }
    
    private SqmValues(final SqmValues original, final SqmCopyContext context) {
        this.expressions = new ArrayList<SqmExpression<?>>(original.expressions.size());
        for (final SqmExpression<?> expression : original.expressions) {
            this.expressions.add(expression.copy(context));
        }
    }
    
    public SqmValues copy(final SqmCopyContext context) {
        return new SqmValues(this, context);
    }
    
    @Override
    public List<SqmExpression<?>> getExpressions() {
        return Collections.unmodifiableList((List<? extends SqmExpression<?>>)this.expressions);
    }
}
