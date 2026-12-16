// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.function;

import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionVisitor;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.table.Column;
import ru.elementcraft.commons.__libraries__.h2.table.Table;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.mvstore.db.MVSpatialIndex;
import ru.elementcraft.commons.__libraries__.h2.index.Index;
import ru.elementcraft.commons.__libraries__.h2.value.ValueBigint;
import ru.elementcraft.commons.__libraries__.h2.command.Parser;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;

public final class TableInfoFunction extends Function1_2
{
    public static final int DISK_SPACE_USED = 0;
    public static final int ESTIMATED_ENVELOPE = 1;
    private static final String[] NAMES;
    private final int function;
    
    public TableInfoFunction(final Expression expression, final Expression expression2, final int function) {
        super(expression, expression2);
        this.function = function;
    }
    
    public Value getValue(final SessionLocal sessionLocal, Value value, final Value value2) {
        final Table tableName = new Parser(sessionLocal).parseTableName(value.getString());
        Label_0182: {
            switch (this.function) {
                case 0: {
                    value = ValueBigint.get(tableName.getDiskSpaceUsed());
                    break;
                }
                case 1: {
                    final Column column = tableName.getColumn(value2.getString());
                    final ArrayList<Index> indexes = tableName.getIndexes();
                    if (indexes != null) {
                        for (int i = 1; i < indexes.size(); ++i) {
                            final Index index = indexes.get(i);
                            if (index instanceof MVSpatialIndex && index.isFirstColumn(column)) {
                                value = ((MVSpatialIndex)index).getEstimatedBounds(sessionLocal);
                                break Label_0182;
                            }
                        }
                    }
                    value = ValueNull.INSTANCE;
                    break;
                }
                default: {
                    throw DbException.getInternalError("function=" + this.function);
                }
            }
        }
        return value;
    }
    
    @Override
    public Expression optimize(final SessionLocal sessionLocal) {
        this.left = this.left.optimize(sessionLocal);
        if (this.right != null) {
            this.right = this.right.optimize(sessionLocal);
        }
        switch (this.function) {
            case 0: {
                this.type = TypeInfo.TYPE_BIGINT;
                break;
            }
            case 1: {
                this.type = TypeInfo.TYPE_GEOMETRY;
                break;
            }
            default: {
                throw DbException.getInternalError("function=" + this.function);
            }
        }
        return this;
    }
    
    @Override
    public boolean isEverything(final ExpressionVisitor expressionVisitor) {
        switch (expressionVisitor.getType()) {
            case 2: {
                return false;
            }
            default: {
                return super.isEverything(expressionVisitor);
            }
        }
    }
    
    @Override
    public String getName() {
        return TableInfoFunction.NAMES[this.function];
    }
    
    static {
        NAMES = new String[] { "DISK_SPACE_USED", "ESTIMATED_ENVELOPE" };
    }
}
