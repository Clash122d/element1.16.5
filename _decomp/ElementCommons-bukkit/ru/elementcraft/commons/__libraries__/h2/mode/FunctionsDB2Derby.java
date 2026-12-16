// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.mode;

import ru.elementcraft.commons.__libraries__.h2.value.ExtTypeInfo;
import ru.elementcraft.commons.__libraries__.h2.value.ExtTypeInfoNumeric;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import java.util.HashMap;

public final class FunctionsDB2Derby extends ModeFunction
{
    private static final int IDENTITY_VAL_LOCAL = 5001;
    private static final HashMap<String, FunctionInfo> FUNCTIONS;
    private static final TypeInfo IDENTITY_VAL_LOCAL_TYPE;
    
    public static FunctionsDB2Derby getFunction(final String key) {
        final FunctionInfo functionInfo = FunctionsDB2Derby.FUNCTIONS.get(key);
        return (functionInfo != null) ? new FunctionsDB2Derby(functionInfo) : null;
    }
    
    private FunctionsDB2Derby(final FunctionInfo functionInfo) {
        super(functionInfo);
    }
    
    @Override
    public Value getValue(final SessionLocal sessionLocal) {
        switch (this.info.type) {
            case 5001: {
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
            case 5001: {
                this.type = FunctionsDB2Derby.IDENTITY_VAL_LOCAL_TYPE;
                return this;
            }
            default: {
                throw DbException.getInternalError("type=" + this.info.type);
            }
        }
    }
    
    static {
        FUNCTIONS = new HashMap<String, FunctionInfo>();
        IDENTITY_VAL_LOCAL_TYPE = TypeInfo.getTypeInfo(13, 31L, 0, ExtTypeInfoNumeric.DECIMAL);
        FunctionsDB2Derby.FUNCTIONS.put("IDENTITY_VAL_LOCAL", new FunctionInfo("IDENTITY_VAL_LOCAL", 5001, 0, 12, true, false));
    }
}
