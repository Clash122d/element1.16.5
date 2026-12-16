// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.function;

import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionVisitor;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.value.ValueBigint;
import ru.elementcraft.commons.__libraries__.h2.util.Utils;
import ru.elementcraft.commons.__libraries__.h2.value.ValueInteger;
import ru.elementcraft.commons.__libraries__.h2.engine.Constants;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import ru.elementcraft.commons.__libraries__.h2.value.ValueVarchar;
import ru.elementcraft.commons.__libraries__.h2.value.ValueBoolean;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.expression.Operation0;

public final class SysInfoFunction extends Operation0 implements NamedExpression
{
    public static final int AUTOCOMMIT = 0;
    public static final int DATABASE_PATH = 1;
    public static final int H2VERSION = 2;
    public static final int LOCK_MODE = 3;
    public static final int LOCK_TIMEOUT = 4;
    public static final int MEMORY_FREE = 5;
    public static final int MEMORY_USED = 6;
    public static final int READONLY = 7;
    public static final int SESSION_ID = 8;
    public static final int TRANSACTION_ID = 9;
    private static final int[] TYPES;
    private static final String[] NAMES;
    private final int function;
    private final TypeInfo type;
    
    public static String getName(final int n) {
        return SysInfoFunction.NAMES[n];
    }
    
    public SysInfoFunction(final int function) {
        this.function = function;
        this.type = TypeInfo.getTypeInfo(SysInfoFunction.TYPES[function]);
    }
    
    @Override
    public Value getValue(final SessionLocal sessionLocal) {
        Value value = null;
        switch (this.function) {
            case 0: {
                value = ValueBoolean.get(sessionLocal.getAutoCommit());
                break;
            }
            case 1: {
                final String databasePath = sessionLocal.getDatabase().getDatabasePath();
                value = ((databasePath != null) ? ValueVarchar.get(databasePath, sessionLocal) : ValueNull.INSTANCE);
                break;
            }
            case 2: {
                value = ValueVarchar.get(Constants.VERSION, sessionLocal);
                break;
            }
            case 3: {
                value = ValueInteger.get(sessionLocal.getDatabase().getLockMode());
                break;
            }
            case 4: {
                value = ValueInteger.get(sessionLocal.getLockTimeout());
                break;
            }
            case 5: {
                sessionLocal.getUser().checkAdmin();
                value = ValueBigint.get(Utils.getMemoryFree());
                break;
            }
            case 6: {
                sessionLocal.getUser().checkAdmin();
                value = ValueBigint.get(Utils.getMemoryUsed());
                break;
            }
            case 7: {
                value = ValueBoolean.get(sessionLocal.getDatabase().isReadOnly());
                break;
            }
            case 8: {
                value = ValueInteger.get(sessionLocal.getId());
                break;
            }
            case 9: {
                value = sessionLocal.getTransactionId();
                break;
            }
            default: {
                throw DbException.getInternalError("function=" + this.function);
            }
        }
        return value;
    }
    
    @Override
    public StringBuilder getUnenclosedSQL(final StringBuilder sb, final int n) {
        return sb.append(this.getName()).append("()");
    }
    
    @Override
    public boolean isEverything(final ExpressionVisitor expressionVisitor) {
        switch (expressionVisitor.getType()) {
            case 2: {
                return false;
            }
            default: {
                return true;
            }
        }
    }
    
    @Override
    public TypeInfo getType() {
        return this.type;
    }
    
    @Override
    public int getCost() {
        return 1;
    }
    
    @Override
    public String getName() {
        return SysInfoFunction.NAMES[this.function];
    }
    
    static {
        TYPES = new int[] { 8, 2, 2, 11, 11, 12, 12, 8, 11, 2 };
        NAMES = new String[] { "AUTOCOMMIT", "DATABASE_PATH", "H2VERSION", "LOCK_MODE", "LOCK_TIMEOUT", "MEMORY_FREE", "MEMORY_USED", "READONLY", "SESSION_ID", "TRANSACTION_ID" };
    }
}
