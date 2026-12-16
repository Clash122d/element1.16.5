// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.mode;

import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import java.util.HashMap;

public class FunctionsLegacy extends ModeFunction
{
    private static final HashMap<String, FunctionInfo> FUNCTIONS;
    private static final int IDENTITY = 6001;
    private static final int SCOPE_IDENTITY = 6002;
    
    public static FunctionsLegacy getFunction(final String key) {
        final FunctionInfo functionInfo = FunctionsLegacy.FUNCTIONS.get(key);
        if (functionInfo != null) {
            return new FunctionsLegacy(functionInfo);
        }
        return null;
    }
    
    private FunctionsLegacy(final FunctionInfo functionInfo) {
        super(functionInfo);
    }
    
    @Override
    public Value getValue(final SessionLocal sessionLocal) {
        switch (this.info.type) {
            case 6001:
            case 6002: {
                return sessionLocal.getLastIdentity().convertTo(this.type);
            }
            default: {
                throw DbException.getInternalError("type=" + this.info.type);
            }
        }
    }
    
    @Override
    public Expression optimize(final SessionLocal sessionLocal) {
        this.type = TypeInfo.getTypeInfo(this.info.returnDataType);
        return this;
    }
    
    static {
        (FUNCTIONS = new HashMap<String, FunctionInfo>()).put("IDENTITY", new FunctionInfo("IDENTITY", 6001, 0, 12, true, false));
        FunctionsLegacy.FUNCTIONS.put("SCOPE_IDENTITY", new FunctionInfo("SCOPE_IDENTITY", 6002, 0, 12, true, false));
    }
}
