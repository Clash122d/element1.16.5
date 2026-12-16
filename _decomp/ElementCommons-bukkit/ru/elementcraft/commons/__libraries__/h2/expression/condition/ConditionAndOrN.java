// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.condition;

import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionVisitor;
import ru.elementcraft.commons.__libraries__.h2.table.ColumnResolver;
import java.util.Collection;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.h2.value.ValueBoolean;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.table.TableFilter;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import java.util.ArrayList;
import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import java.util.List;

public class ConditionAndOrN extends Condition
{
    private final int andOrType;
    private final List<Expression> expressions;
    private List<Expression> added;
    private static final Comparator<Expression> COMPARE_BY_COST;
    
    public ConditionAndOrN(final int andOrType, final Expression expression, final Expression expression2, final Expression expression3) {
        this.andOrType = andOrType;
        (this.expressions = new ArrayList<Expression>(3)).add(expression);
        this.expressions.add(expression2);
        this.expressions.add(expression3);
    }
    
    public ConditionAndOrN(final int andOrType, final List<Expression> expressions) {
        this.andOrType = andOrType;
        this.expressions = expressions;
    }
    
    int getAndOrType() {
        return this.andOrType;
    }
    
    void addFirst(final Expression expression) {
        this.expressions.add(0, expression);
    }
    
    @Override
    public boolean needParentheses() {
        return true;
    }
    
    @Override
    public StringBuilder getUnenclosedSQL(final StringBuilder sb, final int n) {
        final Iterator<Expression> iterator = this.expressions.iterator();
        iterator.next().getSQL(sb, n, 0);
        while (iterator.hasNext()) {
            switch (this.andOrType) {
                case 0: {
                    sb.append("\n    AND ");
                    break;
                }
                case 1: {
                    sb.append("\n    OR ");
                    break;
                }
                default: {
                    throw DbException.getInternalError("andOrType=" + this.andOrType);
                }
            }
            iterator.next().getSQL(sb, n, 0);
        }
        return sb;
    }
    
    @Override
    public void createIndexConditions(final SessionLocal sessionLocal, final TableFilter tableFilter) {
        if (this.andOrType == 0) {
            final Iterator<Expression> iterator = this.expressions.iterator();
            while (iterator.hasNext()) {
                iterator.next().createIndexConditions(sessionLocal, tableFilter);
            }
            if (this.added != null) {
                final Iterator<Expression> iterator2 = this.added.iterator();
                while (iterator2.hasNext()) {
                    iterator2.next().createIndexConditions(sessionLocal, tableFilter);
                }
            }
        }
    }
    
    @Override
    public Expression getNotIfPossible(final SessionLocal sessionLocal) {
        final ArrayList list = new ArrayList(this.expressions.size());
        for (final Expression expression : this.expressions) {
            Expression notIfPossible = expression.getNotIfPossible(sessionLocal);
            if (notIfPossible == null) {
                notIfPossible = new ConditionNot(expression);
            }
            list.add(notIfPossible);
        }
        return new ConditionAndOrN((this.andOrType == 0) ? 1 : 0, list);
    }
    
    @Override
    public Value getValue(final SessionLocal sessionLocal) {
        int n = 0;
        switch (this.andOrType) {
            case 0: {
                final Iterator<Expression> iterator = this.expressions.iterator();
                while (iterator.hasNext()) {
                    final Value value = iterator.next().getValue(sessionLocal);
                    if (value == ValueNull.INSTANCE) {
                        n = 1;
                    }
                    else {
                        if (!value.getBoolean()) {
                            return ValueBoolean.FALSE;
                        }
                        continue;
                    }
                }
                return (n != 0) ? ValueNull.INSTANCE : ValueBoolean.TRUE;
            }
            case 1: {
                final Iterator<Expression> iterator2 = this.expressions.iterator();
                while (iterator2.hasNext()) {
                    final Value value2 = iterator2.next().getValue(sessionLocal);
                    if (value2 == ValueNull.INSTANCE) {
                        n = 1;
                    }
                    else {
                        if (value2.getBoolean()) {
                            return ValueBoolean.TRUE;
                        }
                        continue;
                    }
                }
                return (n != 0) ? ValueNull.INSTANCE : ValueBoolean.FALSE;
            }
            default: {
                throw DbException.getInternalError("type=" + this.andOrType);
            }
        }
    }
    
    @Override
    public Expression optimize(final SessionLocal sessionLocal) {
        for (int i = 0; i < this.expressions.size(); ++i) {
            this.expressions.set(i, this.expressions.get(i).optimize(sessionLocal));
        }
        Collections.sort(this.expressions, ConditionAndOrN.COMPARE_BY_COST);
        this.optimizeMerge(0);
        int j = 1;
        while (j < this.expressions.size()) {
            final Expression expression = this.expressions.get(j - 1);
            final Expression expression2 = this.expressions.get(j);
            switch (this.andOrType) {
                case 0: {
                    if (!sessionLocal.getDatabase().getSettings().optimizeTwoEquals) {
                        break;
                    }
                    if (expression instanceof Comparison && expression2 instanceof Comparison) {
                        final Expression additionalAnd = ((Comparison)expression).getAdditionalAnd(sessionLocal, (Comparison)expression2);
                        if (additionalAnd != null) {
                            if (this.added == null) {
                                this.added = new ArrayList<Expression>();
                            }
                            this.added.add(additionalAnd.optimize(sessionLocal));
                        }
                        break;
                    }
                    break;
                }
                case 1: {
                    if (!sessionLocal.getDatabase().getSettings().optimizeOr) {
                        break;
                    }
                    Expression expression3;
                    if (expression instanceof Comparison && expression2 instanceof Comparison) {
                        expression3 = ((Comparison)expression).optimizeOr(sessionLocal, (Comparison)expression2);
                    }
                    else if (expression instanceof ConditionIn && expression2 instanceof Comparison) {
                        expression3 = ((ConditionIn)expression).getAdditional((Comparison)expression2);
                    }
                    else if (expression2 instanceof ConditionIn && expression instanceof Comparison) {
                        expression3 = ((ConditionIn)expression2).getAdditional((Comparison)expression);
                    }
                    else if (expression instanceof ConditionInConstantSet && expression2 instanceof Comparison) {
                        expression3 = ((ConditionInConstantSet)expression).getAdditional(sessionLocal, (Comparison)expression2);
                    }
                    else if (expression2 instanceof ConditionInConstantSet && expression instanceof Comparison) {
                        expression3 = ((ConditionInConstantSet)expression2).getAdditional(sessionLocal, (Comparison)expression);
                    }
                    else {
                        if (!(expression instanceof ConditionAndOr) || !(expression2 instanceof ConditionAndOr)) {
                            break;
                        }
                        expression3 = ConditionAndOr.optimizeConditionAndOr((ConditionAndOr)expression, (ConditionAndOr)expression2);
                    }
                    if (expression3 != null) {
                        this.expressions.remove(j);
                        this.expressions.set(j - 1, expression3.optimize(sessionLocal));
                        continue;
                    }
                    break;
                }
            }
            final Expression optimizeIfConstant = ConditionAndOr.optimizeIfConstant(sessionLocal, this.andOrType, expression, expression2);
            if (optimizeIfConstant != null) {
                this.expressions.remove(j);
                this.expressions.set(j - 1, optimizeIfConstant);
            }
            else {
                if (this.optimizeMerge(j)) {
                    continue;
                }
                ++j;
            }
        }
        Collections.sort(this.expressions, ConditionAndOrN.COMPARE_BY_COST);
        if (this.expressions.size() == 1) {
            return Condition.castToBoolean(sessionLocal, this.expressions.get(0));
        }
        return this;
    }
    
    private boolean optimizeMerge(final int n) {
        final Expression expression = this.expressions.get(n);
        if (expression instanceof ConditionAndOrN) {
            final ConditionAndOrN conditionAndOrN = (ConditionAndOrN)expression;
            if (this.andOrType == conditionAndOrN.andOrType) {
                this.expressions.remove(n);
                this.expressions.addAll(n, conditionAndOrN.expressions);
                return true;
            }
        }
        else if (expression instanceof ConditionAndOr) {
            final ConditionAndOr conditionAndOr = (ConditionAndOr)expression;
            if (this.andOrType == conditionAndOr.getAndOrType()) {
                this.expressions.set(n, conditionAndOr.getSubexpression(0));
                this.expressions.add(n + 1, conditionAndOr.getSubexpression(1));
                return true;
            }
        }
        return false;
    }
    
    @Override
    public void addFilterConditions(final TableFilter tableFilter) {
        if (this.andOrType == 0) {
            final Iterator<Expression> iterator = this.expressions.iterator();
            while (iterator.hasNext()) {
                iterator.next().addFilterConditions(tableFilter);
            }
        }
        else {
            super.addFilterConditions(tableFilter);
        }
    }
    
    @Override
    public void mapColumns(final ColumnResolver columnResolver, final int n, final int n2) {
        final Iterator<Expression> iterator = this.expressions.iterator();
        while (iterator.hasNext()) {
            iterator.next().mapColumns(columnResolver, n, n2);
        }
    }
    
    @Override
    public void setEvaluatable(final TableFilter tableFilter, final boolean b) {
        final Iterator<Expression> iterator = this.expressions.iterator();
        while (iterator.hasNext()) {
            iterator.next().setEvaluatable(tableFilter, b);
        }
    }
    
    @Override
    public void updateAggregate(final SessionLocal sessionLocal, final int n) {
        final Iterator<Expression> iterator = this.expressions.iterator();
        while (iterator.hasNext()) {
            iterator.next().updateAggregate(sessionLocal, n);
        }
    }
    
    @Override
    public boolean isEverything(final ExpressionVisitor expressionVisitor) {
        final Iterator<Expression> iterator = this.expressions.iterator();
        while (iterator.hasNext()) {
            if (!iterator.next().isEverything(expressionVisitor)) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public int getCost() {
        int n = 0;
        final Iterator<Expression> iterator = this.expressions.iterator();
        while (iterator.hasNext()) {
            n += iterator.next().getCost();
        }
        return n;
    }
    
    @Override
    public int getSubexpressionCount() {
        return this.expressions.size();
    }
    
    @Override
    public Expression getSubexpression(final int n) {
        return this.expressions.get(n);
    }
    
    static {
        COMPARE_BY_COST = new Comparator<Expression>() {
            @Override
            public int compare(final Expression expression, final Expression expression2) {
                return expression.getCost() - expression2.getCost();
            }
        };
    }
}
