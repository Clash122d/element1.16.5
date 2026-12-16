// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.function;

import ru.elementcraft.commons.__libraries__.h2.expression.TypedValueExpression;
import ru.elementcraft.commons.__libraries__.h2.value.ExtTypeInfo;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.value.DataType;
import ru.elementcraft.commons.__libraries__.h2.util.Utils;
import ru.elementcraft.commons.__libraries__.h2.util.MathUtils;
import ru.elementcraft.commons.__libraries__.h2.security.BlockCipher;
import ru.elementcraft.commons.__libraries__.h2.value.ValueVarbinary;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.security.CipherFactory;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;

public final class CryptFunction extends FunctionN
{
    public static final int ENCRYPT = 0;
    public static final int DECRYPT = 1;
    private static final String[] NAMES;
    private final int function;
    
    public CryptFunction(final Expression expression, final Expression expression2, final Expression expression3, final int function) {
        super(new Expression[] { expression, expression2, expression3 });
        this.function = function;
    }
    
    public Value getValue(final SessionLocal sessionLocal, final Value value, final Value value2, final Value value3) {
        final BlockCipher blockCipher = CipherFactory.getBlockCipher(value.getString());
        blockCipher.setKey(getPaddedArrayCopy(value2.getBytesNoCopy(), blockCipher.getKeyLength()));
        final byte[] paddedArrayCopy = getPaddedArrayCopy(value3.getBytesNoCopy(), 16);
        switch (this.function) {
            case 0: {
                blockCipher.encrypt(paddedArrayCopy, 0, paddedArrayCopy.length);
                break;
            }
            case 1: {
                blockCipher.decrypt(paddedArrayCopy, 0, paddedArrayCopy.length);
                break;
            }
            default: {
                throw DbException.getInternalError("function=" + this.function);
            }
        }
        return ValueVarbinary.getNoCopy(paddedArrayCopy);
    }
    
    private static byte[] getPaddedArrayCopy(final byte[] array, final int n) {
        return Utils.copyBytes(array, MathUtils.roundUpInt(array.length, n));
    }
    
    @Override
    public Expression optimize(final SessionLocal sessionLocal) {
        final boolean optimizeArguments = this.optimizeArguments(sessionLocal, true);
        final TypeInfo type = this.args[2].getType();
        this.type = (DataType.isBinaryStringType(type.getValueType()) ? TypeInfo.getTypeInfo(6, type.getPrecision(), 0, null) : TypeInfo.TYPE_VARBINARY);
        if (optimizeArguments) {
            return TypedValueExpression.getTypedIfNull(this.getValue(sessionLocal), this.type);
        }
        return this;
    }
    
    @Override
    public String getName() {
        return CryptFunction.NAMES[this.function];
    }
    
    static {
        NAMES = new String[] { "ENCRYPT", "DECRYPT" };
    }
}
