// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.function;

import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionVisitor;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.value.ExtTypeInfo;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.expression.Operation0;

public final class CurrentDateTimeValueFunction extends Operation0 implements NamedExpression
{
    public static final int CURRENT_DATE = 0;
    public static final int CURRENT_TIME = 1;
    public static final int LOCALTIME = 2;
    public static final int CURRENT_TIMESTAMP = 3;
    public static final int LOCALTIMESTAMP = 4;
    private static final int[] TYPES;
    private static final String[] NAMES;
    private final int function;
    private final int scale;
    private final TypeInfo type;
    
    public static String getName(final int n) {
        return CurrentDateTimeValueFunction.NAMES[n];
    }
    
    public CurrentDateTimeValueFunction(final int function, int scale) {
        this.function = function;
        this.scale = scale;
        if (scale < 0) {
            scale = ((function >= 3) ? 6 : 0);
        }
        this.type = TypeInfo.getTypeInfo(CurrentDateTimeValueFunction.TYPES[function], 0L, scale, null);
    }
    
    @Override
    public Value getValue(final SessionLocal sessionLocal) {
        return sessionLocal.currentTimestamp().castTo(this.type, sessionLocal);
    }
    
    @Override
    public StringBuilder getUnenclosedSQL(final StringBuilder sb, final int n) {
        sb.append(this.getName());
        if (this.scale >= 0) {
            sb.append('(').append(this.scale).append(')');
        }
        return sb;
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
        return CurrentDateTimeValueFunction.NAMES[this.function];
    }
    
    static {
        TYPES = new int[] { 17, 19, 18, 21, 20 };
        NAMES = new String[] { "CURRENT_DATE", "CURRENT_TIME", "LOCALTIME", "CURRENT_TIMESTAMP", "LOCALTIMESTAMP" };
    }
}
