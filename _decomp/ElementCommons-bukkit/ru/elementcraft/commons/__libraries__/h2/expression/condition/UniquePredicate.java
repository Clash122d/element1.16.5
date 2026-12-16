// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.condition;

import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.table.ColumnResolver;
import ru.elementcraft.commons.__libraries__.h2.table.TableFilter;
import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionVisitor;
import ru.elementcraft.commons.__libraries__.h2.value.ValueBoolean;
import ru.elementcraft.commons.__libraries__.h2.result.ResultTarget;
import ru.elementcraft.commons.__libraries__.h2.result.LocalResult;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.expression.ValueExpression;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.command.query.Query;

public class UniquePredicate extends PredicateWithSubquery
{
    public UniquePredicate(final Query query) {
        super(query);
    }
    
    @Override
    public Expression optimize(final SessionLocal sessionLocal) {
        super.optimize(sessionLocal);
        if (this.query.isStandardDistinct()) {
            return ValueExpression.TRUE;
        }
        return this;
    }
    
    @Override
    public Value getValue(final SessionLocal session) {
        this.query.setSession(session);
        final int columnCount = this.query.getColumnCount();
        final LocalResult localResult = new LocalResult(session, this.query.getExpressions().toArray(new Expression[0]), columnCount, columnCount);
        localResult.setDistinct();
        final Target target = new Target(columnCount, localResult);
        this.query.query(2147483647L, target);
        localResult.close();
        return ValueBoolean.get(!target.hasDuplicates);
    }
    
    @Override
    public StringBuilder getUnenclosedSQL(final StringBuilder sb, final int n) {
        return super.getUnenclosedSQL(sb.append("UNIQUE"), n);
    }
    
    private static final class Target implements ResultTarget
    {
        private final int columnCount;
        private final LocalResult result;
        boolean hasDuplicates;
        
        Target(final int columnCount, final LocalResult result) {
            this.columnCount = columnCount;
            this.result = result;
        }
        
        @Override
        public void limitsWereApplied() {
        }
        
        @Override
        public long getRowCount() {
            return 0L;
        }
        
        @Override
        public void addRow(Value... original) {
            if (this.hasDuplicates) {
                return;
            }
            for (int i = 0; i < this.columnCount; ++i) {
                if (original[i] == ValueNull.INSTANCE) {
                    return;
                }
            }
            if (original.length != this.columnCount) {
                original = Arrays.copyOf(original, this.columnCount);
            }
            final long n = this.result.getRowCount() + 1L;
            this.result.addRow(original);
            if (n != this.result.getRowCount()) {
                this.hasDuplicates = true;
                this.result.close();
            }
        }
    }
}
