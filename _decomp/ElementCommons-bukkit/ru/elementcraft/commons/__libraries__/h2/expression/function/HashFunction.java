// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.function;

import ru.elementcraft.commons.__libraries__.h2.expression.TypedValueExpression;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import ru.elementcraft.commons.__libraries__.h2.value.ValueBigint;
import ru.elementcraft.commons.__libraries__.h2.util.Bits;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.value.ValueVarbinary;
import java.security.MessageDigest;
import ru.elementcraft.commons.__libraries__.h2.security.SHA3;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;

public final class HashFunction extends FunctionN
{
    public static final int HASH = 0;
    public static final int ORA_HASH = 1;
    private static final String[] NAMES;
    private final int function;
    
    public HashFunction(final Expression expression, final int function) {
        super(new Expression[] { expression });
        this.function = function;
    }
    
    public HashFunction(final Expression expression, final Expression expression2, final Expression expression3, final int function) {
        super((expression3 == null) ? new Expression[] { expression, expression2 } : new Expression[] { expression, expression2, expression3 });
        this.function = function;
    }
    
    public Value getValue(final SessionLocal sessionLocal, Value value, final Value value2, final Value value3) {
        switch (this.function) {
            case 0: {
                value = getHash(value.getString(), value2, (value3 == null) ? 1 : value3.getInt());
                break;
            }
            case 1: {
                value = oraHash(value, (value2 == null) ? 4294967295L : value2.getLong(), (value3 == null) ? 0L : value3.getLong());
                break;
            }
            default: {
                throw DbException.getInternalError("function=" + this.function);
            }
        }
        return value;
    }
    
    private static Value getHash(final String s, final Value value, final int i) {
        if (i <= 0) {
            throw DbException.getInvalidValueException("iterations", i);
        }
        final String upperEnglish = StringUtils.toUpperEnglish(s);
        MessageDigest messageDigest = null;
        switch (upperEnglish) {
            case "MD5":
            case "SHA-1":
            case "SHA-224":
            case "SHA-256":
            case "SHA-384":
            case "SHA-512": {
                messageDigest = hashImpl(value, s);
                break;
            }
            case "SHA256": {
                messageDigest = hashImpl(value, "SHA-256");
                break;
            }
            case "SHA3-224": {
                messageDigest = hashImpl(value, SHA3.getSha3_224());
                break;
            }
            case "SHA3-256": {
                messageDigest = hashImpl(value, SHA3.getSha3_256());
                break;
            }
            case "SHA3-384": {
                messageDigest = hashImpl(value, SHA3.getSha3_384());
                break;
            }
            case "SHA3-512": {
                messageDigest = hashImpl(value, SHA3.getSha3_512());
                break;
            }
            default: {
                throw DbException.getInvalidValueException("algorithm", s);
            }
        }
        byte[] input = messageDigest.digest();
        for (int j = 1; j < i; ++j) {
            input = messageDigest.digest(input);
        }
        return ValueVarbinary.getNoCopy(input);
    }
    
    private static Value oraHash(final Value value, final long l, final long i) {
        if ((l & 0xFFFFFFFF00000000L) != 0x0L) {
            throw DbException.getInvalidValueException("bucket", l);
        }
        if ((i & 0xFFFFFFFF00000000L) != 0x0L) {
            throw DbException.getInvalidValueException("seed", i);
        }
        final MessageDigest hashImpl = hashImpl(value, "SHA-1");
        if (hashImpl == null) {
            return ValueNull.INSTANCE;
        }
        if (i != 0L) {
            final byte[] input = new byte[4];
            Bits.writeInt(input, 0, (int)i);
            hashImpl.update(input);
        }
        return ValueBigint.get((Bits.readLong(hashImpl.digest(), 0) & Long.MAX_VALUE) % (l + 1L));
    }
    
    private static MessageDigest hashImpl(final Value value, final String algorithm) {
        MessageDigest instance;
        try {
            instance = MessageDigest.getInstance(algorithm);
        }
        catch (final Exception ex) {
            throw DbException.convert(ex);
        }
        return hashImpl(value, instance);
    }
    
    private static MessageDigest hashImpl(final Value value, final MessageDigest messageDigest) {
        try {
            switch (value.getValueType()) {
                case 1:
                case 2:
                case 4: {
                    messageDigest.update(value.getString().getBytes(StandardCharsets.UTF_8));
                    break;
                }
                case 3:
                case 7: {
                    final byte[] array = new byte[4096];
                    try (final InputStream inputStream = value.getInputStream()) {
                        int read;
                        while ((read = inputStream.read(array)) > 0) {
                            messageDigest.update(array, 0, read);
                        }
                    }
                    break;
                }
                default: {
                    messageDigest.update(value.getBytesNoCopy());
                    break;
                }
            }
            return messageDigest;
        }
        catch (final Exception ex) {
            throw DbException.convert(ex);
        }
    }
    
    @Override
    public Expression optimize(final SessionLocal sessionLocal) {
        final boolean optimizeArguments = this.optimizeArguments(sessionLocal, true);
        switch (this.function) {
            case 0: {
                this.type = TypeInfo.TYPE_VARBINARY;
                break;
            }
            case 1: {
                this.type = TypeInfo.TYPE_BIGINT;
                break;
            }
            default: {
                throw DbException.getInternalError("function=" + this.function);
            }
        }
        if (optimizeArguments) {
            return TypedValueExpression.getTypedIfNull(this.getValue(sessionLocal), this.type);
        }
        return this;
    }
    
    @Override
    public String getName() {
        return HashFunction.NAMES[this.function];
    }
    
    static {
        NAMES = new String[] { "HASH", "ORA_HASH" };
    }
}
