// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.function;

import ru.elementcraft.commons.__libraries__.h2.expression.TypedValueExpression;
import ru.elementcraft.commons.__libraries__.h2.value.ExtTypeInfo;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.value.ValueInteger;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import ru.elementcraft.commons.__libraries__.h2.value.ValueVarchar;
import java.nio.charset.StandardCharsets;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;

public final class SoundexFunction extends Function1_2
{
    public static final int SOUNDEX = 0;
    public static final int DIFFERENCE = 1;
    private static final String[] NAMES;
    private static final byte[] SOUNDEX_INDEX;
    private final int function;
    
    public SoundexFunction(final Expression expression, final Expression expression2, final int function) {
        super(expression, expression2);
        this.function = function;
    }
    
    public Value getValue(final SessionLocal sessionLocal, Value value, final Value value2) {
        switch (this.function) {
            case 0: {
                value = ValueVarchar.get(new String(getSoundex(value.getString()), StandardCharsets.ISO_8859_1), sessionLocal);
                break;
            }
            case 1: {
                value = ValueInteger.get(getDifference(value.getString(), value2.getString()));
                break;
            }
            default: {
                throw DbException.getInternalError("function=" + this.function);
            }
        }
        return value;
    }
    
    private static int getDifference(final String s, final String s2) {
        final byte[] soundex = getSoundex(s);
        final byte[] soundex2 = getSoundex(s2);
        int n = 0;
        for (int i = 0; i < 4; ++i) {
            if (soundex[i] == soundex2[i]) {
                ++n;
            }
        }
        return n;
    }
    
    private static byte[] getSoundex(final String s) {
        final byte[] array = { 48, 48, 48, 48 };
        byte b = 48;
        for (int index = 0, n = 0; index < s.length() && n < 4; ++index) {
            final char char1 = s.charAt(index);
            if (char1 >= 'A' && char1 <= 'z') {
                final byte b2 = SoundexFunction.SOUNDEX_INDEX[char1 - 'A'];
                if (b2 != 0) {
                    if (n == 0) {
                        array[n++] = (byte)char1;
                        b = b2;
                    }
                    else if (b2 <= 54) {
                        if (b2 != b) {
                            b = (array[n++] = b2);
                        }
                    }
                    else if (b2 == 55) {
                        b = b2;
                    }
                }
            }
        }
        return array;
    }
    
    @Override
    public Expression optimize(final SessionLocal sessionLocal) {
        this.left = this.left.optimize(sessionLocal);
        if (this.right != null) {
            this.right = this.right.optimize(sessionLocal);
        }
        switch (this.function) {
            case 0: {
                this.type = TypeInfo.getTypeInfo(2, 4L, 0, null);
                break;
            }
            case 1: {
                this.type = TypeInfo.TYPE_INTEGER;
                break;
            }
            default: {
                throw DbException.getInternalError("function=" + this.function);
            }
        }
        if (this.left.isConstant() && (this.right == null || this.right.isConstant())) {
            return TypedValueExpression.getTypedIfNull(this.getValue(sessionLocal), this.type);
        }
        return this;
    }
    
    @Override
    public String getName() {
        return SoundexFunction.NAMES[this.function];
    }
    
    static {
        NAMES = new String[] { "SOUNDEX", "DIFFERENCE" };
        SOUNDEX_INDEX = "71237128722455712623718272\u0000\u0000\u0000\u0000\u0000\u000071237128722455712623718272".getBytes(StandardCharsets.ISO_8859_1);
    }
}
