// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.function.table;

import ru.elementcraft.commons.__libraries__.h2.engine.Database;
import ru.elementcraft.commons.__libraries__.h2.value.ValueInteger;
import ru.elementcraft.commons.__libraries__.h2.value.ValueCollectionBase;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.result.LocalResult;
import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionColumn;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.result.ResultInterface;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import ru.elementcraft.commons.__libraries__.h2.table.Column;

public final class ArrayTableFunction extends TableFunction
{
    public static final int UNNEST = 0;
    public static final int TABLE = 1;
    public static final int TABLE_DISTINCT = 2;
    private Column[] columns;
    private static final String[] NAMES;
    private final int function;
    
    public ArrayTableFunction(final int function) {
        super(new Expression[1]);
        this.function = function;
    }
    
    @Override
    public ResultInterface getValue(final SessionLocal sessionLocal) {
        return this.getTable(sessionLocal, false);
    }
    
    @Override
    public void optimize(final SessionLocal sessionLocal) {
        super.optimize(sessionLocal);
        if (this.args.length < 1) {
            throw DbException.get(7001, this.getName(), ">0");
        }
    }
    
    @Override
    public StringBuilder getSQL(final StringBuilder sb, final int n) {
        if (this.function == 0) {
            super.getSQL(sb, n);
            if (this.args.length < this.columns.length) {
                sb.append(" WITH ORDINALITY");
            }
        }
        else {
            sb.append(this.getName()).append('(');
            for (int i = 0; i < this.args.length; ++i) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append(this.columns[i].getCreateSQL()).append('=');
                this.args[i].getUnenclosedSQL(sb, n);
            }
            sb.append(')');
        }
        return sb;
    }
    
    @Override
    public ResultInterface getValueTemplate(final SessionLocal sessionLocal) {
        return this.getTable(sessionLocal, true);
    }
    
    public void setColumns(final ArrayList<Column> list) {
        this.columns = list.toArray(new Column[0]);
    }
    
    private ResultInterface getTable(final SessionLocal sessionLocal, final boolean b) {
        final int length = this.columns.length;
        final Expression[] array = new Expression[length];
        final Database database = sessionLocal.getDatabase();
        for (int i = 0; i < length; ++i) {
            array[i] = new ExpressionColumn(database, this.columns[i]);
        }
        final LocalResult localResult = new LocalResult(sessionLocal, array, length, length);
        if (!b && this.function == 2) {
            localResult.setDistinct();
        }
        if (!b) {
            int length2 = length;
            final boolean b2 = this.function == 0;
            boolean b3 = false;
            if (b2) {
                length2 = this.args.length;
                if (length2 < length) {
                    b3 = true;
                }
            }
            final Value[][] array2 = new Value[length2][];
            int max = 0;
            for (int j = 0; j < length2; ++j) {
                Value value = this.args[j].getValue(sessionLocal);
                if (value == ValueNull.INSTANCE) {
                    array2[j] = Value.EMPTY_VALUES;
                }
                else {
                    final int valueType = value.getValueType();
                    if (valueType != 40 && valueType != 41) {
                        value = value.convertToAnyArray(sessionLocal);
                    }
                    final Value[] list = ((ValueCollectionBase)value).getList();
                    array2[j] = list;
                    max = Math.max(max, list.length);
                }
            }
            for (int k = 0; k < max; ++k) {
                final Value[] array3 = new Value[length];
                for (int l = 0; l < length2; ++l) {
                    final Value[] array4 = array2[l];
                    Value value2;
                    if (array4.length <= k) {
                        value2 = ValueNull.INSTANCE;
                    }
                    else {
                        final Column column = this.columns[l];
                        value2 = array4[k];
                        if (!b2) {
                            value2 = value2.convertForAssignTo(column.getType(), sessionLocal, column);
                        }
                    }
                    array3[l] = value2;
                }
                if (b3) {
                    array3[length2] = ValueInteger.get(k + 1);
                }
                localResult.addRow(array3);
            }
        }
        localResult.done();
        return localResult;
    }
    
    @Override
    public String getName() {
        return ArrayTableFunction.NAMES[this.function];
    }
    
    @Override
    public boolean isDeterministic() {
        return true;
    }
    
    public int getFunctionType() {
        return this.function;
    }
    
    static {
        NAMES = new String[] { "UNNEST", "TABLE", "TABLE_DISTINCT" };
    }
}
