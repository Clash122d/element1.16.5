// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.mode;

import ru.elementcraft.commons.__libraries__.h2.value.ValueUuid;
import ru.elementcraft.commons.__libraries__.h2.expression.function.DateTimeFunction;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.expression.ValueExpression;
import ru.elementcraft.commons.__libraries__.h2.value.ExtTypeInfo;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import java.util.HashMap;

public final class FunctionsOracle extends ModeFunction
{
    private static final int ADD_MONTHS = 2001;
    private static final int SYS_GUID = 2002;
    private static final int TO_DATE = 2003;
    private static final int TO_TIMESTAMP = 2004;
    private static final int TO_TIMESTAMP_TZ = 2005;
    private static final HashMap<String, FunctionInfo> FUNCTIONS;
    
    public static FunctionsOracle getFunction(final String key) {
        final FunctionInfo functionInfo = FunctionsOracle.FUNCTIONS.get(key);
        return (functionInfo != null) ? new FunctionsOracle(functionInfo) : null;
    }
    
    private FunctionsOracle(final FunctionInfo functionInfo) {
        super(functionInfo);
    }
    
    protected void checkParameterCount(final int n) {
        int i = 0;
        int j = 0;
        switch (this.info.type) {
            case 2004:
            case 2005: {
                i = 1;
                j = 2;
                break;
            }
            case 2003: {
                i = 1;
                j = 3;
                break;
            }
            default: {
                throw DbException.getInternalError("type=" + this.info.type);
            }
        }
        if (n < i || n > j) {
            throw DbException.get(7001, this.info.name, i + ".." + j);
        }
    }
    
    @Override
    public Expression optimize(final SessionLocal sessionLocal) {
        final boolean optimizeArguments = this.optimizeArguments(sessionLocal);
        switch (this.info.type) {
            case 2002: {
                this.type = TypeInfo.getTypeInfo(6, 16L, 0, null);
                break;
            }
            default: {
                this.type = TypeInfo.getTypeInfo(this.info.returnDataType);
                break;
            }
        }
        if (optimizeArguments) {
            return ValueExpression.get(this.getValue(sessionLocal));
        }
        return this;
    }
    
    @Override
    public Value getValue(final SessionLocal sessionLocal) {
        final Value[] argumentsValues = this.getArgumentsValues(sessionLocal, this.args);
        if (argumentsValues == null) {
            return ValueNull.INSTANCE;
        }
        final Value nullOrValue = ModeFunction.getNullOrValue(sessionLocal, this.args, argumentsValues, 0);
        final Value nullOrValue2 = ModeFunction.getNullOrValue(sessionLocal, this.args, argumentsValues, 1);
        Value value = null;
        switch (this.info.type) {
            case 2001: {
                value = DateTimeFunction.dateadd(sessionLocal, 1, nullOrValue2.getInt(), nullOrValue);
                break;
            }
            case 2002: {
                value = ValueUuid.getNewRandom().convertTo(TypeInfo.TYPE_VARBINARY);
                break;
            }
            case 2003: {
                value = ToDateParser.toDate(sessionLocal, nullOrValue.getString(), (nullOrValue2 == null) ? null : nullOrValue2.getString());
                break;
            }
            case 2004: {
                value = ToDateParser.toTimestamp(sessionLocal, nullOrValue.getString(), (nullOrValue2 == null) ? null : nullOrValue2.getString());
                break;
            }
            case 2005: {
                value = ToDateParser.toTimestampTz(sessionLocal, nullOrValue.getString(), (nullOrValue2 == null) ? null : nullOrValue2.getString());
                break;
            }
            default: {
                throw DbException.getInternalError("type=" + this.info.type);
            }
        }
        return value;
    }
    
    static {
        (FUNCTIONS = new HashMap<String, FunctionInfo>()).put("ADD_MONTHS", new FunctionInfo("ADD_MONTHS", 2001, 2, 20, true, true));
        FunctionsOracle.FUNCTIONS.put("SYS_GUID", new FunctionInfo("SYS_GUID", 2002, 0, 6, false, false));
        FunctionsOracle.FUNCTIONS.put("TO_DATE", new FunctionInfo("TO_DATE", 2003, -1, 20, true, true));
        FunctionsOracle.FUNCTIONS.put("TO_TIMESTAMP", new FunctionInfo("TO_TIMESTAMP", 2004, -1, 20, true, true));
        FunctionsOracle.FUNCTIONS.put("TO_TIMESTAMP_TZ", new FunctionInfo("TO_TIMESTAMP_TZ", 2005, -1, 21, true, true));
    }
}
