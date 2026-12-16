// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.table;

import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.index.Index;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.schema.Schema;
import ru.elementcraft.commons.__libraries__.h2.index.RangeIndex;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;

public class RangeTable extends VirtualTable
{
    public static final String NAME = "SYSTEM_RANGE";
    public static final String ALIAS = "GENERATE_SERIES";
    private Expression min;
    private Expression max;
    private Expression step;
    private boolean optimized;
    private final RangeIndex index;
    
    public RangeTable(final Schema schema, final Expression min, final Expression max) {
        super(schema, 0, "SYSTEM_RANGE");
        this.min = min;
        this.max = max;
        final Column[] columns = { new Column("X", TypeInfo.TYPE_BIGINT) };
        this.setColumns(columns);
        this.index = new RangeIndex(this, IndexColumn.wrap(columns));
    }
    
    public RangeTable(final Schema schema, final Expression expression, final Expression expression2, final Expression step) {
        this(schema, expression, expression2);
        this.step = step;
    }
    
    @Override
    public StringBuilder getSQL(final StringBuilder sb, final int n) {
        sb.append("SYSTEM_RANGE").append('(');
        this.min.getUnenclosedSQL(sb, n).append(", ");
        this.max.getUnenclosedSQL(sb, n);
        if (this.step != null) {
            this.step.getUnenclosedSQL(sb.append(", "), n);
        }
        return sb.append(')');
    }
    
    @Override
    public boolean canGetRowCount(final SessionLocal sessionLocal) {
        return true;
    }
    
    @Override
    public long getRowCount(final SessionLocal sessionLocal) {
        final long step = this.getStep(sessionLocal);
        if (step == 0L) {
            throw DbException.get(90142);
        }
        final long n = this.getMax(sessionLocal) - this.getMin(sessionLocal);
        if (step > 0L) {
            if (n < 0L) {
                return 0L;
            }
        }
        else if (n > 0L) {
            return 0L;
        }
        return n / step + 1L;
    }
    
    @Override
    public TableType getTableType() {
        return TableType.SYSTEM_TABLE;
    }
    
    @Override
    public Index getScanIndex(final SessionLocal sessionLocal) {
        return this.index;
    }
    
    @Override
    public ArrayList<Index> getIndexes() {
        final ArrayList list = new ArrayList(2);
        list.add(this.index);
        list.add(this.index);
        return list;
    }
    
    public long getMin(final SessionLocal sessionLocal) {
        this.optimize(sessionLocal);
        return this.min.getValue(sessionLocal).getLong();
    }
    
    public long getMax(final SessionLocal sessionLocal) {
        this.optimize(sessionLocal);
        return this.max.getValue(sessionLocal).getLong();
    }
    
    public long getStep(final SessionLocal sessionLocal) {
        this.optimize(sessionLocal);
        if (this.step == null) {
            return 1L;
        }
        return this.step.getValue(sessionLocal).getLong();
    }
    
    private void optimize(final SessionLocal sessionLocal) {
        if (!this.optimized) {
            this.min = this.min.optimize(sessionLocal);
            this.max = this.max.optimize(sessionLocal);
            if (this.step != null) {
                this.step = this.step.optimize(sessionLocal);
            }
            this.optimized = true;
        }
    }
    
    @Override
    public long getMaxDataModificationId() {
        return 0L;
    }
    
    @Override
    public long getRowCountApproximation(final SessionLocal sessionLocal) {
        return 100L;
    }
    
    @Override
    public boolean isDeterministic() {
        return true;
    }
}
