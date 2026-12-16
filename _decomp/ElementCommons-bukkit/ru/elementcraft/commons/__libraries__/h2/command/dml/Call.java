// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.dml;

import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionVisitor;
import ru.elementcraft.commons.__libraries__.h2.expression.Alias;
import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionColumn;
import ru.elementcraft.commons.__libraries__.h2.table.Column;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.result.LocalResult;
import ru.elementcraft.commons.__libraries__.h2.result.ResultInterface;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.expression.function.table.TableFunction;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import ru.elementcraft.commons.__libraries__.h2.command.Prepared;

public class Call extends Prepared
{
    private Expression expression;
    private TableFunction tableFunction;
    private Expression[] expressions;
    
    public Call(final SessionLocal sessionLocal) {
        super(sessionLocal);
    }
    
    @Override
    public ResultInterface queryMeta() {
        final int length = this.expressions.length;
        final LocalResult localResult = new LocalResult(this.session, this.expressions, length, length);
        localResult.done();
        return localResult;
    }
    
    @Override
    public long update() {
        if (this.tableFunction != null) {
            return super.update();
        }
        final Value value = this.expression.getValue(this.session);
        switch (value.getValueType()) {
            case -1:
            case 0: {
                return 0L;
            }
            default: {
                return value.getInt();
            }
        }
    }
    
    @Override
    public ResultInterface query(final long n) {
        this.setCurrentRowNumber(1L);
        if (this.tableFunction != null) {
            return this.tableFunction.getValue(this.session);
        }
        final LocalResult localResult = new LocalResult(this.session, this.expressions, 1, 1);
        localResult.addRow(this.expression.getValue(this.session));
        localResult.done();
        return localResult;
    }
    
    @Override
    public void prepare() {
        if (this.tableFunction != null) {
            this.prepareAlways = true;
            this.tableFunction.optimize(this.session);
            final ResultInterface valueTemplate = this.tableFunction.getValueTemplate(this.session);
            final int visibleColumnCount = valueTemplate.getVisibleColumnCount();
            this.expressions = new Expression[visibleColumnCount];
            for (int i = 0; i < visibleColumnCount; ++i) {
                final String columnName = valueTemplate.getColumnName(i);
                final String alias = valueTemplate.getAlias(i);
                Expression expression = new ExpressionColumn(this.session.getDatabase(), new Column(columnName, valueTemplate.getColumnType(i)));
                if (!alias.equals(columnName)) {
                    expression = new Alias(expression, alias, false);
                }
                this.expressions[i] = expression;
            }
        }
        else {
            this.expressions = new Expression[] { this.expression = this.expression.optimize(this.session) };
        }
    }
    
    public void setExpression(final Expression expression) {
        this.expression = expression;
    }
    
    public void setTableFunction(final TableFunction tableFunction) {
        this.tableFunction = tableFunction;
    }
    
    @Override
    public boolean isQuery() {
        return true;
    }
    
    @Override
    public boolean isTransactional() {
        return true;
    }
    
    @Override
    public boolean isReadOnly() {
        return this.tableFunction == null && this.expression.isEverything(ExpressionVisitor.READONLY_VISITOR);
    }
    
    @Override
    public int getType() {
        return 57;
    }
    
    @Override
    public boolean isCacheable() {
        return this.tableFunction == null;
    }
}
