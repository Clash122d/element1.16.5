// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.function;

import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionVisitor;
import ru.elementcraft.commons.__libraries__.h2.value.ExtTypeInfo;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import java.util.Random;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.value.ValueUuid;
import ru.elementcraft.commons.__libraries__.h2.value.ValueVarbinary;
import ru.elementcraft.commons.__libraries__.h2.util.MathUtils;
import ru.elementcraft.commons.__libraries__.h2.value.ValueDouble;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;

public final class RandFunction extends Function0_1
{
    public static final int RAND = 0;
    public static final int SECURE_RAND = 1;
    public static final int RANDOM_UUID = 2;
    private static final String[] NAMES;
    private final int function;
    
    public RandFunction(final Expression expression, final int function) {
        super(expression);
        this.function = function;
    }
    
    @Override
    public Value getValue(final SessionLocal sessionLocal) {
        Value value;
        if (this.arg != null) {
            value = this.arg.getValue(sessionLocal);
            if (value == ValueNull.INSTANCE) {
                return ValueNull.INSTANCE;
            }
        }
        else {
            value = null;
        }
        Value value2 = null;
        switch (this.function) {
            case 0: {
                final Random random = sessionLocal.getRandom();
                if (value != null) {
                    random.setSeed(value.getInt());
                }
                value2 = ValueDouble.get(random.nextDouble());
                break;
            }
            case 1: {
                value2 = ValueVarbinary.getNoCopy(MathUtils.secureRandomBytes(value.getInt()));
                break;
            }
            case 2: {
                value2 = ValueUuid.getNewRandom();
                break;
            }
            default: {
                throw DbException.getInternalError("function=" + this.function);
            }
        }
        return value2;
    }
    
    @Override
    public Expression optimize(final SessionLocal sessionLocal) {
        if (this.arg != null) {
            this.arg = this.arg.optimize(sessionLocal);
        }
        switch (this.function) {
            case 0: {
                this.type = TypeInfo.TYPE_DOUBLE;
                break;
            }
            case 1: {
                final Value value;
                this.type = ((this.arg.isConstant() && (value = this.arg.getValue(sessionLocal)) != ValueNull.INSTANCE) ? TypeInfo.getTypeInfo(6, Math.max(value.getInt(), 1), 0, null) : TypeInfo.TYPE_VARBINARY);
                break;
            }
            case 2: {
                this.type = TypeInfo.TYPE_UUID;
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
        return RandFunction.NAMES[this.function];
    }
    
    static {
        NAMES = new String[] { "RAND", "SECURE_RAND", "RANDOM_UUID" };
    }
}
