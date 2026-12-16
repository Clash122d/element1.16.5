// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.function;

import ru.elementcraft.commons.__libraries__.h2.engine.DbObject;
import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionVisitor;
import ru.elementcraft.commons.__libraries__.h2.table.TableFilter;
import ru.elementcraft.commons.__libraries__.h2.expression.ValueExpression;
import ru.elementcraft.commons.__libraries__.h2.table.ColumnResolver;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.schema.FunctionAlias;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;

public final class JavaFunction extends Expression implements NamedExpression
{
    private final FunctionAlias functionAlias;
    private final FunctionAlias.JavaMethod javaMethod;
    private final Expression[] args;
    
    public JavaFunction(final FunctionAlias functionAlias, final Expression[] args) {
        this.functionAlias = functionAlias;
        this.javaMethod = functionAlias.findJavaMethod(args);
        if (this.javaMethod.getDataType() == null) {
            throw DbException.get(90022, this.getName());
        }
        this.args = args;
    }
    
    @Override
    public Value getValue(final SessionLocal sessionLocal) {
        return this.javaMethod.getValue(sessionLocal, this.args, false);
    }
    
    @Override
    public TypeInfo getType() {
        return this.javaMethod.getDataType();
    }
    
    @Override
    public void mapColumns(final ColumnResolver columnResolver, final int n, final int n2) {
        final Expression[] args = this.args;
        for (int length = args.length, i = 0; i < length; ++i) {
            args[i].mapColumns(columnResolver, n, n2);
        }
    }
    
    @Override
    public Expression optimize(final SessionLocal sessionLocal) {
        boolean deterministic = this.functionAlias.isDeterministic();
        for (int i = 0; i < this.args.length; ++i) {
            final Expression optimize = this.args[i].optimize(sessionLocal);
            this.args[i] = optimize;
            deterministic &= optimize.isConstant();
        }
        if (deterministic) {
            return ValueExpression.get(this.getValue(sessionLocal));
        }
        return this;
    }
    
    @Override
    public void setEvaluatable(final TableFilter tableFilter, final boolean b) {
        for (final Expression expression : this.args) {
            if (expression != null) {
                expression.setEvaluatable(tableFilter, b);
            }
        }
    }
    
    @Override
    public StringBuilder getUnenclosedSQL(final StringBuilder sb, final int n) {
        return Expression.writeExpressions(this.functionAlias.getSQL(sb, n).append('('), this.args, n).append(')');
    }
    
    @Override
    public void updateAggregate(final SessionLocal sessionLocal, final int n) {
        for (final Expression expression : this.args) {
            if (expression != null) {
                expression.updateAggregate(sessionLocal, n);
            }
        }
    }
    
    @Override
    public String getName() {
        return this.functionAlias.getName();
    }
    
    @Override
    public boolean isEverything(final ExpressionVisitor expressionVisitor) {
        switch (expressionVisitor.getType()) {
            case 2:
            case 5:
            case 8: {
                if (!this.functionAlias.isDeterministic()) {
                    return false;
                }
                break;
            }
            case 7: {
                expressionVisitor.addDependency(this.functionAlias);
                break;
            }
        }
        for (final Expression expression : this.args) {
            if (expression != null && !expression.isEverything(expressionVisitor)) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public int getCost() {
        int n = this.javaMethod.hasConnectionParam() ? 25 : 5;
        final Expression[] args = this.args;
        for (int length = args.length, i = 0; i < length; ++i) {
            n += args[i].getCost();
        }
        return n;
    }
    
    @Override
    public int getSubexpressionCount() {
        return this.args.length;
    }
    
    @Override
    public Expression getSubexpression(final int n) {
        return this.args[n];
    }
}
