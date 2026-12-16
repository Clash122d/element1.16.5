// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.mode;

import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionVisitor;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.expression.function.CurrentDateTimeValueFunction;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import ru.elementcraft.commons.__libraries__.h2.engine.Mode;
import ru.elementcraft.commons.__libraries__.h2.engine.Database;
import ru.elementcraft.commons.__libraries__.h2.expression.function.FunctionN;

public abstract class ModeFunction extends FunctionN
{
    protected static final int VAR_ARGS = -1;
    protected final FunctionInfo info;
    
    public static ModeFunction getFunction(final Database database, final String s) {
        final Mode.ModeEnum enum1 = database.getMode().getEnum();
        if (enum1 != Mode.ModeEnum.REGULAR) {
            return getCompatibilityModeFunction(s, enum1);
        }
        return null;
    }
    
    private static ModeFunction getCompatibilityModeFunction(final String s, final Mode.ModeEnum modeEnum) {
        switch (modeEnum) {
            case LEGACY: {
                return FunctionsLegacy.getFunction(s);
            }
            case DB2:
            case Derby: {
                return FunctionsDB2Derby.getFunction(s);
            }
            case MSSQLServer: {
                return FunctionsMSSQLServer.getFunction(s);
            }
            case MySQL: {
                return FunctionsMySQL.getFunction(s);
            }
            case Oracle: {
                return FunctionsOracle.getFunction(s);
            }
            case PostgreSQL: {
                return FunctionsPostgreSQL.getFunction(s);
            }
            default: {
                return null;
            }
        }
    }
    
    public static Expression getCompatibilityDateTimeValueFunction(final Database database, final String s, final int n) {
        int n2 = -1;
        switch (s.hashCode()) {
            case -1019868197: {
                if (s.equals("SYSDATE")) {
                    n2 = 0;
                    break;
                }
                break;
            }
            case 525052137: {
                if (s.equals("SYSTIMESTAMP")) {
                    n2 = 1;
                    break;
                }
                break;
            }
            case 79996705: {
                if (s.equals("TODAY")) {
                    n2 = 2;
                    break;
                }
                break;
            }
        }
        Label_0278: {
            switch (n2) {
                case 0: {
                    switch (database.getMode().getEnum()) {
                        case LEGACY:
                        case Oracle:
                        case HSQLDB: {
                            return new CompatibilityDateTimeValueFunction(0, -1);
                        }
                        default: {
                            break Label_0278;
                        }
                    }
                    break;
                }
                case 1: {
                    switch (database.getMode().getEnum()) {
                        case LEGACY:
                        case Oracle: {
                            return new CompatibilityDateTimeValueFunction(1, n);
                        }
                        default: {
                            break Label_0278;
                        }
                    }
                    break;
                }
                case 2: {
                    switch (database.getMode().getEnum()) {
                        case LEGACY:
                        case HSQLDB: {
                            return new CurrentDateTimeValueFunction(0, n);
                        }
                        default: {
                            break Label_0278;
                        }
                    }
                    break;
                }
            }
        }
        return null;
    }
    
    ModeFunction(final FunctionInfo info) {
        super(new Expression[(info.parameterCount != -1) ? info.parameterCount : 4]);
        this.info = info;
    }
    
    static Value getNullOrValue(final SessionLocal sessionLocal, final Expression[] array, final Value[] array2, final int n) {
        if (n >= array.length) {
            return null;
        }
        Value value = array2[n];
        if (value == null) {
            final Expression expression = array[n];
            if (expression == null) {
                return null;
            }
            final Value value2 = expression.getValue(sessionLocal);
            array2[n] = value2;
            value = value2;
        }
        return value;
    }
    
    final Value[] getArgumentsValues(final SessionLocal sessionLocal, final Expression[] array) {
        final Value[] array2 = new Value[array.length];
        if (this.info.nullIfParameterIsNull) {
            for (int i = 0; i < array.length; ++i) {
                final Value value = array[i].getValue(sessionLocal);
                if (value == ValueNull.INSTANCE) {
                    return null;
                }
                array2[i] = value;
            }
        }
        return array2;
    }
    
    void checkParameterCount(final int n) {
        throw DbException.getInternalError("type=" + this.info.type);
    }
    
    @Override
    public void doneWithParameters() {
        final int parameterCount = this.info.parameterCount;
        if (parameterCount == -1) {
            this.checkParameterCount(this.argsCount);
            super.doneWithParameters();
        }
        else if (parameterCount != this.argsCount) {
            throw DbException.get(7001, this.info.name, Integer.toString(this.argsCount));
        }
    }
    
    final boolean optimizeArguments(final SessionLocal sessionLocal) {
        return this.optimizeArguments(sessionLocal, this.info.deterministic);
    }
    
    @Override
    public String getName() {
        return this.info.name;
    }
    
    @Override
    public boolean isEverything(final ExpressionVisitor expressionVisitor) {
        if (!super.isEverything(expressionVisitor)) {
            return false;
        }
        switch (expressionVisitor.getType()) {
            case 2:
            case 5:
            case 8: {
                return this.info.deterministic;
            }
            default: {
                return true;
            }
        }
    }
}
