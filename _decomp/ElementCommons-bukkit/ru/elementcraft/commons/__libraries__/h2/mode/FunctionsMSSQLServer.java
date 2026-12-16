// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.mode;

import ru.elementcraft.commons.__libraries__.h2.value.ExtTypeInfo;
import ru.elementcraft.commons.__libraries__.h2.expression.TypedValueExpression;
import ru.elementcraft.commons.__libraries__.h2.expression.function.RandFunction;
import ru.elementcraft.commons.__libraries__.h2.expression.function.CoalesceFunction;
import ru.elementcraft.commons.__libraries__.h2.expression.function.CurrentDateTimeValueFunction;
import ru.elementcraft.commons.__libraries__.h2.expression.function.StringFunction;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import ru.elementcraft.commons.__libraries__.h2.value.ValueBigint;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import java.util.HashMap;

public final class FunctionsMSSQLServer extends ModeFunction
{
    private static final HashMap<String, FunctionInfo> FUNCTIONS;
    private static final int CHARINDEX = 4001;
    private static final int GETDATE = 4002;
    private static final int ISNULL = 4003;
    private static final int LEN = 4004;
    private static final int NEWID = 4005;
    private static final int SCOPE_IDENTITY = 4006;
    private static final TypeInfo SCOPE_IDENTITY_TYPE;
    
    public static FunctionsMSSQLServer getFunction(final String key) {
        final FunctionInfo functionInfo = FunctionsMSSQLServer.FUNCTIONS.get(key);
        if (functionInfo != null) {
            return new FunctionsMSSQLServer(functionInfo);
        }
        return null;
    }
    
    private FunctionsMSSQLServer(final FunctionInfo functionInfo) {
        super(functionInfo);
    }
    
    protected void checkParameterCount(final int n) {
        switch (this.info.type) {
            case 4001: {
                final int i = 2;
                final int j = 3;
                if (n < i || n > j) {
                    throw DbException.get(7001, this.info.name, i + ".." + j);
                }
                return;
            }
            default: {
                throw DbException.getInternalError("type=" + this.info.type);
            }
        }
    }
    
    @Override
    public Value getValue(final SessionLocal sessionLocal) {
        final Value[] argumentsValues = this.getArgumentsValues(sessionLocal, this.args);
        if (argumentsValues == null) {
            return ValueNull.INSTANCE;
        }
        final Value nullOrValue = ModeFunction.getNullOrValue(sessionLocal, this.args, argumentsValues, 0);
        switch (this.info.type) {
            case 4004: {
                long charLength;
                if (nullOrValue.getValueType() == 1) {
                    String string;
                    int length;
                    for (string = nullOrValue.getString(), length = string.length(); length > 0 && string.charAt(length - 1) == ' '; --length) {}
                    charLength = length;
                }
                else {
                    charLength = nullOrValue.charLength();
                }
                return ValueBigint.get(charLength);
            }
            case 4006: {
                return sessionLocal.getLastIdentity().convertTo(this.type);
            }
            default: {
                throw DbException.getInternalError("type=" + this.info.type);
            }
        }
    }
    
    @Override
    public Expression optimize(final SessionLocal sessionLocal) {
        switch (this.info.type) {
            case 4001: {
                return new StringFunction(this.args, 0).optimize(sessionLocal);
            }
            case 4002: {
                return new CurrentDateTimeValueFunction(4, 3).optimize(sessionLocal);
            }
            case 4003: {
                return new CoalesceFunction(0, this.args).optimize(sessionLocal);
            }
            case 4005: {
                return new RandFunction(null, 2).optimize(sessionLocal);
            }
            case 4006: {
                this.type = FunctionsMSSQLServer.SCOPE_IDENTITY_TYPE;
                break;
            }
            default: {
                this.type = TypeInfo.getTypeInfo(this.info.returnDataType);
                if (this.optimizeArguments(sessionLocal)) {
                    return TypedValueExpression.getTypedIfNull(this.getValue(sessionLocal), this.type);
                }
                break;
            }
        }
        return this;
    }
    
    static {
        FUNCTIONS = new HashMap<String, FunctionInfo>();
        SCOPE_IDENTITY_TYPE = TypeInfo.getTypeInfo(13, 38L, 0, null);
        FunctionsMSSQLServer.FUNCTIONS.put("CHARINDEX", new FunctionInfo("CHARINDEX", 4001, -1, 11, true, true));
        FunctionsMSSQLServer.FUNCTIONS.put("GETDATE", new FunctionInfo("GETDATE", 4002, 0, 20, false, true));
        FunctionsMSSQLServer.FUNCTIONS.put("LEN", new FunctionInfo("LEN", 4004, 1, 11, true, true));
        FunctionsMSSQLServer.FUNCTIONS.put("NEWID", new FunctionInfo("NEWID", 4005, 0, 39, true, false));
        FunctionsMSSQLServer.FUNCTIONS.put("ISNULL", new FunctionInfo("ISNULL", 4003, 2, 0, false, true));
        FunctionsMSSQLServer.FUNCTIONS.put("SCOPE_IDENTITY", new FunctionInfo("SCOPE_IDENTITY", 4006, 0, 13, true, false));
    }
}
