// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.mvstore.type;

import java.lang.reflect.Array;
import ru.elementcraft.commons.__libraries__.h2.util.Utils;
import java.util.HashMap;
import java.util.Arrays;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ByteArrayInputStream;
import java.io.OutputStream;
import java.io.ObjectOutputStream;
import java.io.ByteArrayOutputStream;
import java.util.Date;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.UUID;
import java.nio.ByteBuffer;
import ru.elementcraft.commons.__libraries__.h2.mvstore.DataUtils;
import ru.elementcraft.commons.__libraries__.h2.mvstore.WriteBuffer;

public class ObjectDataType extends BasicDataType<Object>
{
    static final int TYPE_NULL = 0;
    static final int TYPE_BOOLEAN = 1;
    static final int TYPE_BYTE = 2;
    static final int TYPE_SHORT = 3;
    static final int TYPE_INT = 4;
    static final int TYPE_LONG = 5;
    static final int TYPE_BIG_INTEGER = 6;
    static final int TYPE_FLOAT = 7;
    static final int TYPE_DOUBLE = 8;
    static final int TYPE_BIG_DECIMAL = 9;
    static final int TYPE_CHAR = 10;
    static final int TYPE_STRING = 11;
    static final int TYPE_UUID = 12;
    static final int TYPE_DATE = 13;
    static final int TYPE_ARRAY = 14;
    static final int TYPE_SERIALIZED_OBJECT = 19;
    static final int TAG_BOOLEAN_TRUE = 32;
    static final int TAG_INTEGER_NEGATIVE = 33;
    static final int TAG_INTEGER_FIXED = 34;
    static final int TAG_LONG_NEGATIVE = 35;
    static final int TAG_LONG_FIXED = 36;
    static final int TAG_BIG_INTEGER_0 = 37;
    static final int TAG_BIG_INTEGER_1 = 38;
    static final int TAG_BIG_INTEGER_SMALL = 39;
    static final int TAG_FLOAT_0 = 40;
    static final int TAG_FLOAT_1 = 41;
    static final int TAG_FLOAT_FIXED = 42;
    static final int TAG_DOUBLE_0 = 43;
    static final int TAG_DOUBLE_1 = 44;
    static final int TAG_DOUBLE_FIXED = 45;
    static final int TAG_BIG_DECIMAL_0 = 46;
    static final int TAG_BIG_DECIMAL_1 = 47;
    static final int TAG_BIG_DECIMAL_SMALL = 48;
    static final int TAG_BIG_DECIMAL_SMALL_SCALED = 49;
    static final int TAG_INTEGER_0_15 = 64;
    static final int TAG_LONG_0_7 = 80;
    static final int TAG_STRING_0_15 = 88;
    static final int TAG_BYTE_ARRAY_0_15 = 104;
    static final int FLOAT_ZERO_BITS;
    static final int FLOAT_ONE_BITS;
    static final long DOUBLE_ZERO_BITS;
    static final long DOUBLE_ONE_BITS;
    static final Class<?>[] COMMON_CLASSES;
    private AutoDetectDataType<Object> last;
    
    public ObjectDataType() {
        this.last = this.selectDataType(0);
    }
    
    @Override
    public Object[] createStorage(final int n) {
        return new Object[n];
    }
    
    @Override
    public int compare(final Object o, final Object o2) {
        final int typeId = getTypeId(o);
        final int i = typeId - getTypeId(o2);
        if (i == 0) {
            return this.newType(typeId).compare(o, o2);
        }
        return Integer.signum(i);
    }
    
    @Override
    public int getMemory(final Object o) {
        return this.switchType(o).getMemory(o);
    }
    
    @Override
    public void write(final WriteBuffer writeBuffer, final Object o) {
        this.switchType(o).write(writeBuffer, o);
    }
    
    private AutoDetectDataType<Object> newType(final int n) {
        if (n == this.last.typeId) {
            return this.last;
        }
        return this.selectDataType(n);
    }
    
    private AutoDetectDataType selectDataType(final int i) {
        switch (i) {
            case 0: {
                return NullType.INSTANCE;
            }
            case 1: {
                return BooleanType.INSTANCE;
            }
            case 2: {
                return ByteType.INSTANCE;
            }
            case 3: {
                return ShortType.INSTANCE;
            }
            case 10: {
                return CharacterType.INSTANCE;
            }
            case 4: {
                return IntegerType.INSTANCE;
            }
            case 5: {
                return LongType.INSTANCE;
            }
            case 7: {
                return FloatType.INSTANCE;
            }
            case 8: {
                return DoubleType.INSTANCE;
            }
            case 6: {
                return BigIntegerType.INSTANCE;
            }
            case 9: {
                return BigDecimalType.INSTANCE;
            }
            case 11: {
                return StringType.INSTANCE;
            }
            case 12: {
                return UUIDType.INSTANCE;
            }
            case 13: {
                return DateType.INSTANCE;
            }
            case 14: {
                return new ObjectArrayType();
            }
            case 19: {
                return new SerializedObjectType(this);
            }
            default: {
                throw DataUtils.newMVStoreException(3, "Unsupported type {0}", i);
            }
        }
    }
    
    @Override
    public Object read(final ByteBuffer byteBuffer) {
        final byte value = byteBuffer.get();
        int n = 0;
        if (value <= 19) {
            n = value;
        }
        else {
            switch (value) {
                case 32: {
                    n = 1;
                    break;
                }
                case 33:
                case 34: {
                    n = 4;
                    break;
                }
                case 35:
                case 36: {
                    n = 5;
                    break;
                }
                case 37:
                case 38:
                case 39: {
                    n = 6;
                    break;
                }
                case 40:
                case 41:
                case 42: {
                    n = 7;
                    break;
                }
                case 43:
                case 44:
                case 45: {
                    n = 8;
                    break;
                }
                case 46:
                case 47:
                case 48:
                case 49: {
                    n = 9;
                    break;
                }
                default: {
                    if (value >= 64 && value <= 79) {
                        n = 4;
                        break;
                    }
                    if (value >= 88 && value <= 103) {
                        n = 11;
                        break;
                    }
                    if (value >= 80 && value <= 87) {
                        n = 5;
                        break;
                    }
                    if (value >= 104 && value <= 119) {
                        n = 14;
                        break;
                    }
                    throw DataUtils.newMVStoreException(6, "Unknown tag {0}", value);
                }
            }
        }
        AutoDetectDataType<Object> last = this.last;
        if (n != last.typeId) {
            last = (this.last = this.newType(n));
        }
        return last.read(byteBuffer, value);
    }
    
    private static int getTypeId(final Object o) {
        if (o instanceof Integer) {
            return 4;
        }
        if (o instanceof String) {
            return 11;
        }
        if (o instanceof Long) {
            return 5;
        }
        if (o instanceof Double) {
            return 8;
        }
        if (o instanceof Float) {
            return 7;
        }
        if (o instanceof Boolean) {
            return 1;
        }
        if (o instanceof UUID) {
            return 12;
        }
        if (o instanceof Byte) {
            return 2;
        }
        if (o instanceof Short) {
            return 3;
        }
        if (o instanceof Character) {
            return 10;
        }
        if (o == null) {
            return 0;
        }
        if (isDate(o)) {
            return 13;
        }
        if (isBigInteger(o)) {
            return 6;
        }
        if (isBigDecimal(o)) {
            return 9;
        }
        if (o.getClass().isArray()) {
            return 14;
        }
        return 19;
    }
    
    AutoDetectDataType<Object> switchType(final Object o) {
        final int typeId = getTypeId(o);
        AutoDetectDataType<Object> last = this.last;
        if (typeId != last.typeId) {
            last = (this.last = this.newType(typeId));
        }
        return last;
    }
    
    static boolean isBigInteger(final Object o) {
        return o != null && o.getClass() == BigInteger.class;
    }
    
    static boolean isBigDecimal(final Object o) {
        return o != null && o.getClass() == BigDecimal.class;
    }
    
    static boolean isDate(final Object o) {
        return o != null && o.getClass() == Date.class;
    }
    
    static boolean isArray(final Object o) {
        return o != null && o.getClass().isArray();
    }
    
    public static byte[] serialize(final Object obj) {
        try {
            final ByteArrayOutputStream out = new ByteArrayOutputStream();
            new ObjectOutputStream(out).writeObject(obj);
            return out.toByteArray();
        }
        catch (final Throwable t) {
            throw DataUtils.newIllegalArgumentException("Could not serialize {0}", obj, t);
        }
    }
    
    public static Object deserialize(final byte[] array) {
        try {
            return new ObjectInputStream(new ByteArrayInputStream(array)).readObject();
        }
        catch (final Throwable t) {
            throw DataUtils.newIllegalArgumentException("Could not deserialize {0}", Arrays.toString(array), t);
        }
    }
    
    public static int compareNotNull(final byte[] array, final byte[] array2) {
        if (array == array2) {
            return 0;
        }
        for (int min = Math.min(array.length, array2.length), i = 0; i < min; ++i) {
            final int n = array[i] & 0xFF;
            final int n2 = array2[i] & 0xFF;
            if (n != n2) {
                return (n > n2) ? 1 : -1;
            }
        }
        return Integer.signum(array.length - array2.length);
    }
    
    static {
        FLOAT_ZERO_BITS = Float.floatToIntBits(0.0f);
        FLOAT_ONE_BITS = Float.floatToIntBits(1.0f);
        DOUBLE_ZERO_BITS = Double.doubleToLongBits(0.0);
        DOUBLE_ONE_BITS = Double.doubleToLongBits(1.0);
        COMMON_CLASSES = new Class[] { Boolean.TYPE, Byte.TYPE, Short.TYPE, Character.TYPE, Integer.TYPE, Long.TYPE, Float.TYPE, Double.TYPE, Object.class, Boolean.class, Byte.class, Short.class, Character.class, Integer.class, Long.class, BigInteger.class, Float.class, Double.class, BigDecimal.class, String.class, UUID.class, Date.class };
    }
    
    private static class Holder
    {
        private static final HashMap<Class<?>, Integer> COMMON_CLASSES_MAP;
        
        static Integer getCommonClassId(final Class<?> key) {
            return Holder.COMMON_CLASSES_MAP.get(key);
        }
        
        static {
            COMMON_CLASSES_MAP = new HashMap<Class<?>, Integer>(32);
            for (int i = 0; i < ObjectDataType.COMMON_CLASSES.length; ++i) {
                Holder.COMMON_CLASSES_MAP.put(ObjectDataType.COMMON_CLASSES[i], i);
            }
        }
    }
    
    abstract static class AutoDetectDataType<T> extends BasicDataType<T>
    {
        private final ObjectDataType base;
        final int typeId;
        
        AutoDetectDataType(final int typeId) {
            this.base = null;
            this.typeId = typeId;
        }
        
        AutoDetectDataType(final ObjectDataType base, final int typeId) {
            this.base = base;
            this.typeId = typeId;
        }
        
        @Override
        public int getMemory(final T t) {
            return this.getType(t).getMemory(t);
        }
        
        @Override
        public void write(final WriteBuffer writeBuffer, final T t) {
            this.getType(t).write(writeBuffer, t);
        }
        
        DataType<Object> getType(final Object o) {
            return this.base.switchType(o);
        }
        
        abstract Object read(final ByteBuffer p0, final int p1);
    }
    
    static class NullType extends AutoDetectDataType<Object>
    {
        static final NullType INSTANCE;
        
        private NullType() {
            super(0);
        }
        
        @Override
        public Object[] createStorage(final int n) {
            return null;
        }
        
        @Override
        public int compare(final Object o, final Object o2) {
            return 0;
        }
        
        @Override
        public int getMemory(final Object o) {
            return 0;
        }
        
        @Override
        public void write(final WriteBuffer writeBuffer, final Object o) {
            writeBuffer.put((byte)0);
        }
        
        @Override
        public Object read(final ByteBuffer byteBuffer) {
            return null;
        }
        
        public Object read(final ByteBuffer byteBuffer, final int n) {
            return null;
        }
        
        static {
            INSTANCE = new NullType();
        }
    }
    
    static class BooleanType extends AutoDetectDataType<Boolean>
    {
        static final BooleanType INSTANCE;
        
        private BooleanType() {
            super(1);
        }
        
        @Override
        public Boolean[] createStorage(final int n) {
            return new Boolean[n];
        }
        
        @Override
        public int compare(final Boolean b, final Boolean b2) {
            return b.compareTo(b2);
        }
        
        @Override
        public int getMemory(final Boolean b) {
            return 0;
        }
        
        @Override
        public void write(final WriteBuffer writeBuffer, final Boolean b) {
            writeBuffer.put((byte)(b ? 32 : 1));
        }
        
        @Override
        public Boolean read(final ByteBuffer byteBuffer) {
            return (byteBuffer.get() == 32) ? Boolean.TRUE : Boolean.FALSE;
        }
        
        public Boolean read(final ByteBuffer byteBuffer, final int n) {
            return (n == 1) ? Boolean.FALSE : Boolean.TRUE;
        }
        
        static {
            INSTANCE = new BooleanType();
        }
    }
    
    static class ByteType extends AutoDetectDataType<Byte>
    {
        static final ByteType INSTANCE;
        
        private ByteType() {
            super(2);
        }
        
        @Override
        public Byte[] createStorage(final int n) {
            return new Byte[n];
        }
        
        @Override
        public int compare(final Byte b, final Byte anotherByte) {
            return b.compareTo(anotherByte);
        }
        
        @Override
        public int getMemory(final Byte b) {
            return 1;
        }
        
        @Override
        public void write(final WriteBuffer writeBuffer, final Byte b) {
            writeBuffer.put((byte)2);
            writeBuffer.put(b);
        }
        
        @Override
        public Byte read(final ByteBuffer byteBuffer) {
            return byteBuffer.get();
        }
        
        public Object read(final ByteBuffer byteBuffer, final int n) {
            return byteBuffer.get();
        }
        
        static {
            INSTANCE = new ByteType();
        }
    }
    
    static class CharacterType extends AutoDetectDataType<Character>
    {
        static final CharacterType INSTANCE;
        
        private CharacterType() {
            super(10);
        }
        
        @Override
        public Character[] createStorage(final int n) {
            return new Character[n];
        }
        
        @Override
        public int compare(final Character c, final Character anotherCharacter) {
            return c.compareTo(anotherCharacter);
        }
        
        @Override
        public int getMemory(final Character c) {
            return 24;
        }
        
        @Override
        public void write(final WriteBuffer writeBuffer, final Character c) {
            writeBuffer.put((byte)10);
            writeBuffer.putChar(c);
        }
        
        @Override
        public Character read(final ByteBuffer byteBuffer) {
            return byteBuffer.getChar();
        }
        
        public Character read(final ByteBuffer byteBuffer, final int n) {
            return byteBuffer.getChar();
        }
        
        static {
            INSTANCE = new CharacterType();
        }
    }
    
    static class ShortType extends AutoDetectDataType<Short>
    {
        static final ShortType INSTANCE;
        
        private ShortType() {
            super(3);
        }
        
        @Override
        public Short[] createStorage(final int n) {
            return new Short[n];
        }
        
        @Override
        public int compare(final Short n, final Short anotherShort) {
            return n.compareTo(anotherShort);
        }
        
        @Override
        public int getMemory(final Short n) {
            return 24;
        }
        
        @Override
        public void write(final WriteBuffer writeBuffer, final Short n) {
            writeBuffer.put((byte)3);
            writeBuffer.putShort(n);
        }
        
        @Override
        public Short read(final ByteBuffer byteBuffer) {
            return this.read(byteBuffer, byteBuffer.get());
        }
        
        public Short read(final ByteBuffer byteBuffer, final int n) {
            return byteBuffer.getShort();
        }
        
        static {
            INSTANCE = new ShortType();
        }
    }
    
    static class IntegerType extends AutoDetectDataType<Integer>
    {
        static final IntegerType INSTANCE;
        
        private IntegerType() {
            super(4);
        }
        
        @Override
        public Integer[] createStorage(final int n) {
            return new Integer[n];
        }
        
        @Override
        public int compare(final Integer n, final Integer anotherInteger) {
            return n.compareTo(anotherInteger);
        }
        
        @Override
        public int getMemory(final Integer n) {
            return 24;
        }
        
        @Override
        public void write(final WriteBuffer writeBuffer, final Integer n) {
            final int intValue = n;
            if (intValue < 0) {
                if (-intValue < 0 || -intValue > 2097151) {
                    writeBuffer.put((byte)34).putInt(intValue);
                }
                else {
                    writeBuffer.put((byte)33).putVarInt(-intValue);
                }
            }
            else if (intValue <= 15) {
                writeBuffer.put((byte)(64 + intValue));
            }
            else if (intValue <= 2097151) {
                writeBuffer.put((byte)4).putVarInt(intValue);
            }
            else {
                writeBuffer.put((byte)34).putInt(intValue);
            }
        }
        
        @Override
        public Integer read(final ByteBuffer byteBuffer) {
            return this.read(byteBuffer, byteBuffer.get());
        }
        
        public Integer read(final ByteBuffer byteBuffer, final int n) {
            switch (n) {
                case 4: {
                    return DataUtils.readVarInt(byteBuffer);
                }
                case 33: {
                    return -DataUtils.readVarInt(byteBuffer);
                }
                case 34: {
                    return byteBuffer.getInt();
                }
                default: {
                    return n - 64;
                }
            }
        }
        
        static {
            INSTANCE = new IntegerType();
        }
    }
    
    static class LongType extends AutoDetectDataType<Long>
    {
        static final LongType INSTANCE;
        
        private LongType() {
            super(5);
        }
        
        @Override
        public Long[] createStorage(final int n) {
            return new Long[n];
        }
        
        @Override
        public int compare(final Long n, final Long anotherLong) {
            return n.compareTo(anotherLong);
        }
        
        @Override
        public int getMemory(final Long n) {
            return 30;
        }
        
        @Override
        public void write(final WriteBuffer writeBuffer, final Long n) {
            final long longValue = n;
            if (longValue < 0L) {
                if (-longValue < 0L || -longValue > 562949953421311L) {
                    writeBuffer.put((byte)36);
                    writeBuffer.putLong(longValue);
                }
                else {
                    writeBuffer.put((byte)35);
                    writeBuffer.putVarLong(-longValue);
                }
            }
            else if (longValue <= 7L) {
                writeBuffer.put((byte)(80L + longValue));
            }
            else if (longValue <= 562949953421311L) {
                writeBuffer.put((byte)5);
                writeBuffer.putVarLong(longValue);
            }
            else {
                writeBuffer.put((byte)36);
                writeBuffer.putLong(longValue);
            }
        }
        
        @Override
        public Long read(final ByteBuffer byteBuffer) {
            return this.read(byteBuffer, byteBuffer.get());
        }
        
        public Long read(final ByteBuffer byteBuffer, final int n) {
            switch (n) {
                case 5: {
                    return DataUtils.readVarLong(byteBuffer);
                }
                case 35: {
                    return -DataUtils.readVarLong(byteBuffer);
                }
                case 36: {
                    return byteBuffer.getLong();
                }
                default: {
                    return (long)(n - 80);
                }
            }
        }
        
        static {
            INSTANCE = new LongType();
        }
    }
    
    static class FloatType extends AutoDetectDataType<Float>
    {
        static final FloatType INSTANCE;
        
        private FloatType() {
            super(7);
        }
        
        @Override
        public Float[] createStorage(final int n) {
            return new Float[n];
        }
        
        @Override
        public int compare(final Float n, final Float anotherFloat) {
            return n.compareTo(anotherFloat);
        }
        
        @Override
        public int getMemory(final Float n) {
            return 24;
        }
        
        @Override
        public void write(final WriteBuffer writeBuffer, final Float n) {
            final float floatValue = n;
            final int floatToIntBits = Float.floatToIntBits(floatValue);
            if (floatToIntBits == ObjectDataType.FLOAT_ZERO_BITS) {
                writeBuffer.put((byte)40);
            }
            else if (floatToIntBits == ObjectDataType.FLOAT_ONE_BITS) {
                writeBuffer.put((byte)41);
            }
            else {
                final int reverse = Integer.reverse(floatToIntBits);
                if (reverse >= 0 && reverse <= 2097151) {
                    writeBuffer.put((byte)7).putVarInt(reverse);
                }
                else {
                    writeBuffer.put((byte)42).putFloat(floatValue);
                }
            }
        }
        
        @Override
        public Float read(final ByteBuffer byteBuffer) {
            return this.read(byteBuffer, byteBuffer.get());
        }
        
        public Float read(final ByteBuffer byteBuffer, final int n) {
            switch (n) {
                case 40: {
                    return 0.0f;
                }
                case 41: {
                    return 1.0f;
                }
                case 42: {
                    return byteBuffer.getFloat();
                }
                default: {
                    return Float.intBitsToFloat(Integer.reverse(DataUtils.readVarInt(byteBuffer)));
                }
            }
        }
        
        static {
            INSTANCE = new FloatType();
        }
    }
    
    static class DoubleType extends AutoDetectDataType<Double>
    {
        static final DoubleType INSTANCE;
        
        private DoubleType() {
            super(8);
        }
        
        @Override
        public Double[] createStorage(final int n) {
            return new Double[n];
        }
        
        @Override
        public int compare(final Double n, final Double anotherDouble) {
            return n.compareTo(anotherDouble);
        }
        
        @Override
        public int getMemory(final Double n) {
            return 30;
        }
        
        @Override
        public void write(final WriteBuffer writeBuffer, final Double n) {
            final double doubleValue = n;
            final long doubleToLongBits = Double.doubleToLongBits(doubleValue);
            if (doubleToLongBits == ObjectDataType.DOUBLE_ZERO_BITS) {
                writeBuffer.put((byte)43);
            }
            else if (doubleToLongBits == ObjectDataType.DOUBLE_ONE_BITS) {
                writeBuffer.put((byte)44);
            }
            else {
                final long reverse = Long.reverse(doubleToLongBits);
                if (reverse >= 0L && reverse <= 562949953421311L) {
                    writeBuffer.put((byte)8);
                    writeBuffer.putVarLong(reverse);
                }
                else {
                    writeBuffer.put((byte)45);
                    writeBuffer.putDouble(doubleValue);
                }
            }
        }
        
        @Override
        public Double read(final ByteBuffer byteBuffer) {
            return this.read(byteBuffer, byteBuffer.get());
        }
        
        public Double read(final ByteBuffer byteBuffer, final int n) {
            switch (n) {
                case 43: {
                    return 0.0;
                }
                case 44: {
                    return 1.0;
                }
                case 45: {
                    return byteBuffer.getDouble();
                }
                default: {
                    return Double.longBitsToDouble(Long.reverse(DataUtils.readVarLong(byteBuffer)));
                }
            }
        }
        
        static {
            INSTANCE = new DoubleType();
        }
    }
    
    static class BigIntegerType extends AutoDetectDataType<BigInteger>
    {
        static final BigIntegerType INSTANCE;
        
        private BigIntegerType() {
            super(6);
        }
        
        @Override
        public BigInteger[] createStorage(final int n) {
            return new BigInteger[n];
        }
        
        @Override
        public int compare(final BigInteger bigInteger, final BigInteger val) {
            return bigInteger.compareTo(val);
        }
        
        @Override
        public int getMemory(final BigInteger bigInteger) {
            return 100;
        }
        
        @Override
        public void write(final WriteBuffer writeBuffer, final BigInteger bigInteger) {
            if (BigInteger.ZERO.equals(bigInteger)) {
                writeBuffer.put((byte)37);
            }
            else if (BigInteger.ONE.equals(bigInteger)) {
                writeBuffer.put((byte)38);
            }
            else if (bigInteger.bitLength() <= 63) {
                writeBuffer.put((byte)39).putVarLong(bigInteger.longValue());
            }
            else {
                final byte[] byteArray = bigInteger.toByteArray();
                writeBuffer.put((byte)6).putVarInt(byteArray.length).put(byteArray);
            }
        }
        
        @Override
        public BigInteger read(final ByteBuffer byteBuffer) {
            return this.read(byteBuffer, byteBuffer.get());
        }
        
        public BigInteger read(final ByteBuffer byteBuffer, final int n) {
            switch (n) {
                case 37: {
                    return BigInteger.ZERO;
                }
                case 38: {
                    return BigInteger.ONE;
                }
                case 39: {
                    return BigInteger.valueOf(DataUtils.readVarLong(byteBuffer));
                }
                default: {
                    final byte[] bytes = Utils.newBytes(DataUtils.readVarInt(byteBuffer));
                    byteBuffer.get(bytes);
                    return new BigInteger(bytes);
                }
            }
        }
        
        static {
            INSTANCE = new BigIntegerType();
        }
    }
    
    static class BigDecimalType extends AutoDetectDataType<BigDecimal>
    {
        static final BigDecimalType INSTANCE;
        
        private BigDecimalType() {
            super(9);
        }
        
        @Override
        public BigDecimal[] createStorage(final int n) {
            return new BigDecimal[n];
        }
        
        @Override
        public int compare(final BigDecimal bigDecimal, final BigDecimal val) {
            return bigDecimal.compareTo(val);
        }
        
        @Override
        public int getMemory(final BigDecimal bigDecimal) {
            return 150;
        }
        
        @Override
        public void write(final WriteBuffer writeBuffer, final BigDecimal bigDecimal) {
            if (BigDecimal.ZERO.equals(bigDecimal)) {
                writeBuffer.put((byte)46);
            }
            else if (BigDecimal.ONE.equals(bigDecimal)) {
                writeBuffer.put((byte)47);
            }
            else {
                final int scale = bigDecimal.scale();
                final BigInteger unscaledValue = bigDecimal.unscaledValue();
                if (unscaledValue.bitLength() < 64) {
                    if (scale == 0) {
                        writeBuffer.put((byte)48);
                    }
                    else {
                        writeBuffer.put((byte)49).putVarInt(scale);
                    }
                    writeBuffer.putVarLong(unscaledValue.longValue());
                }
                else {
                    final byte[] byteArray = unscaledValue.toByteArray();
                    writeBuffer.put((byte)9).putVarInt(scale).putVarInt(byteArray.length).put(byteArray);
                }
            }
        }
        
        @Override
        public BigDecimal read(final ByteBuffer byteBuffer) {
            return this.read(byteBuffer, byteBuffer.get());
        }
        
        public BigDecimal read(final ByteBuffer byteBuffer, final int n) {
            switch (n) {
                case 46: {
                    return BigDecimal.ZERO;
                }
                case 47: {
                    return BigDecimal.ONE;
                }
                case 48: {
                    return BigDecimal.valueOf(DataUtils.readVarLong(byteBuffer));
                }
                case 49: {
                    return BigDecimal.valueOf(DataUtils.readVarLong(byteBuffer), DataUtils.readVarInt(byteBuffer));
                }
                default: {
                    final int varInt = DataUtils.readVarInt(byteBuffer);
                    final byte[] bytes = Utils.newBytes(DataUtils.readVarInt(byteBuffer));
                    byteBuffer.get(bytes);
                    return new BigDecimal(new BigInteger(bytes), varInt);
                }
            }
        }
        
        static {
            INSTANCE = new BigDecimalType();
        }
    }
    
    static class StringType extends AutoDetectDataType<String>
    {
        static final StringType INSTANCE;
        
        private StringType() {
            super(11);
        }
        
        @Override
        public String[] createStorage(final int n) {
            return new String[n];
        }
        
        @Override
        public int getMemory(final String s) {
            return 24 + 2 * s.length();
        }
        
        @Override
        public int compare(final String s, final String anotherString) {
            return s.compareTo(anotherString);
        }
        
        @Override
        public void write(final WriteBuffer writeBuffer, final String s) {
            final int length = s.length();
            if (length <= 15) {
                writeBuffer.put((byte)(88 + length));
            }
            else {
                writeBuffer.put((byte)11).putVarInt(length);
            }
            writeBuffer.putStringData(s, length);
        }
        
        @Override
        public String read(final ByteBuffer byteBuffer) {
            return this.read(byteBuffer, byteBuffer.get());
        }
        
        public String read(final ByteBuffer byteBuffer, final int n) {
            int varInt;
            if (n == 11) {
                varInt = DataUtils.readVarInt(byteBuffer);
            }
            else {
                varInt = n - 88;
            }
            return DataUtils.readString(byteBuffer, varInt);
        }
        
        static {
            INSTANCE = new StringType();
        }
    }
    
    static class UUIDType extends AutoDetectDataType<UUID>
    {
        static final UUIDType INSTANCE;
        
        private UUIDType() {
            super(12);
        }
        
        @Override
        public UUID[] createStorage(final int n) {
            return new UUID[n];
        }
        
        @Override
        public int getMemory(final UUID uuid) {
            return 40;
        }
        
        @Override
        public int compare(final UUID uuid, final UUID val) {
            return uuid.compareTo(val);
        }
        
        @Override
        public void write(final WriteBuffer writeBuffer, final UUID uuid) {
            writeBuffer.put((byte)12);
            writeBuffer.putLong(uuid.getMostSignificantBits());
            writeBuffer.putLong(uuid.getLeastSignificantBits());
        }
        
        @Override
        public UUID read(final ByteBuffer byteBuffer) {
            return this.read(byteBuffer, byteBuffer.get());
        }
        
        public UUID read(final ByteBuffer byteBuffer, final int n) {
            return new UUID(byteBuffer.getLong(), byteBuffer.getLong());
        }
        
        static {
            INSTANCE = new UUIDType();
        }
    }
    
    static class DateType extends AutoDetectDataType<Date>
    {
        static final DateType INSTANCE;
        
        private DateType() {
            super(13);
        }
        
        @Override
        public Date[] createStorage(final int n) {
            return new Date[n];
        }
        
        @Override
        public int getMemory(final Date date) {
            return 40;
        }
        
        @Override
        public int compare(final Date date, final Date anotherDate) {
            return date.compareTo(anotherDate);
        }
        
        @Override
        public void write(final WriteBuffer writeBuffer, final Date date) {
            writeBuffer.put((byte)13);
            writeBuffer.putLong(date.getTime());
        }
        
        @Override
        public Date read(final ByteBuffer byteBuffer) {
            return this.read(byteBuffer, byteBuffer.get());
        }
        
        public Date read(final ByteBuffer byteBuffer, final int n) {
            return new Date(byteBuffer.getLong());
        }
        
        static {
            INSTANCE = new DateType();
        }
    }
    
    static class ObjectArrayType extends AutoDetectDataType<Object>
    {
        private final ObjectDataType elementType;
        
        ObjectArrayType() {
            super(14);
            this.elementType = new ObjectDataType();
        }
        
        @Override
        public Object[] createStorage(final int n) {
            return new Object[n];
        }
        
        @Override
        public int getMemory(final Object o) {
            if (!ObjectDataType.isArray(o)) {
                return super.getMemory(o);
            }
            int n = 64;
            final Class<?> componentType = o.getClass().getComponentType();
            if (componentType.isPrimitive()) {
                final int length = Array.getLength(o);
                if (componentType == Boolean.TYPE || componentType == Byte.TYPE) {
                    n += length;
                }
                else if (componentType == Character.TYPE || componentType == Short.TYPE) {
                    n += length * 2;
                }
                else if (componentType == Integer.TYPE || componentType == Float.TYPE) {
                    n += length * 4;
                }
                else if (componentType == Double.TYPE || componentType == Long.TYPE) {
                    n += length * 8;
                }
            }
            else {
                for (final Object o2 : (Object[])o) {
                    if (o2 != null) {
                        n += this.elementType.getMemory(o2);
                    }
                }
            }
            return n * 2;
        }
        
        @Override
        public int compare(final Object o, final Object o2) {
            if (!ObjectDataType.isArray(o) || !ObjectDataType.isArray(o2)) {
                return super.compare(o, o2);
            }
            if (o == o2) {
                return 0;
            }
            final Class<?> componentType = o.getClass().getComponentType();
            final Class<?> componentType2 = o2.getClass().getComponentType();
            if (componentType == componentType2) {
                final int length = Array.getLength(o);
                final int length2 = Array.getLength(o2);
                final int min = Math.min(length, length2);
                if (componentType.isPrimitive()) {
                    if (componentType == Byte.TYPE) {
                        return ObjectDataType.compareNotNull((byte[])o, (byte[])o2);
                    }
                    for (int i = 0; i < min; ++i) {
                        int n;
                        if (componentType == Boolean.TYPE) {
                            n = Integer.signum((((boolean[])o)[i] - ((boolean[])o2)[i]) ? 1 : 0);
                        }
                        else if (componentType == Character.TYPE) {
                            n = Integer.signum(((char[])o)[i] - ((char[])o2)[i]);
                        }
                        else if (componentType == Short.TYPE) {
                            n = Integer.signum(((short[])o)[i] - ((short[])o2)[i]);
                        }
                        else if (componentType == Integer.TYPE) {
                            n = Integer.compare(((int[])o)[i], ((int[])o2)[i]);
                        }
                        else if (componentType == Float.TYPE) {
                            n = Float.compare(((float[])o)[i], ((float[])o2)[i]);
                        }
                        else if (componentType == Double.TYPE) {
                            n = Double.compare(((double[])o)[i], ((double[])o2)[i]);
                        }
                        else {
                            n = Long.compare(((long[])o)[i], ((long[])o2)[i]);
                        }
                        if (n != 0) {
                            return n;
                        }
                    }
                }
                else {
                    final Object[] array = (Object[])o;
                    final Object[] array2 = (Object[])o2;
                    for (int j = 0; j < min; ++j) {
                        final int compare = this.elementType.compare(array[j], array2[j]);
                        if (compare != 0) {
                            return compare;
                        }
                    }
                }
                return Integer.compare(length, length2);
            }
            final Integer commonClassId = Holder.getCommonClassId(componentType);
            final Integer commonClassId2 = Holder.getCommonClassId(componentType2);
            if (commonClassId != null) {
                if (commonClassId2 != null) {
                    return commonClassId.compareTo(commonClassId2);
                }
                return -1;
            }
            else {
                if (commonClassId2 != null) {
                    return 1;
                }
                return componentType.getName().compareTo(componentType2.getName());
            }
        }
        
        @Override
        public void write(final WriteBuffer writeBuffer, final Object o) {
            if (!ObjectDataType.isArray(o)) {
                super.write(writeBuffer, o);
                return;
            }
            final Class<?> componentType = o.getClass().getComponentType();
            final Integer commonClassId = Holder.getCommonClassId(componentType);
            if (commonClassId != null) {
                if (componentType.isPrimitive()) {
                    if (componentType == Byte.TYPE) {
                        final byte[] array = (byte[])o;
                        final int length = array.length;
                        if (length <= 15) {
                            writeBuffer.put((byte)(104 + length));
                        }
                        else {
                            writeBuffer.put((byte)14).put((byte)(int)commonClassId).putVarInt(length);
                        }
                        writeBuffer.put(array);
                        return;
                    }
                    final int length2 = Array.getLength(o);
                    writeBuffer.put((byte)14).put((byte)(int)commonClassId).putVarInt(length2);
                    for (int i = 0; i < length2; ++i) {
                        if (componentType == Boolean.TYPE) {
                            writeBuffer.put((byte)(((boolean[])o)[i] ? 1 : 0));
                        }
                        else if (componentType == Character.TYPE) {
                            writeBuffer.putChar(((char[])o)[i]);
                        }
                        else if (componentType == Short.TYPE) {
                            writeBuffer.putShort(((short[])o)[i]);
                        }
                        else if (componentType == Integer.TYPE) {
                            writeBuffer.putInt(((int[])o)[i]);
                        }
                        else if (componentType == Float.TYPE) {
                            writeBuffer.putFloat(((float[])o)[i]);
                        }
                        else if (componentType == Double.TYPE) {
                            writeBuffer.putDouble(((double[])o)[i]);
                        }
                        else {
                            writeBuffer.putLong(((long[])o)[i]);
                        }
                    }
                    return;
                }
                else {
                    writeBuffer.put((byte)14).put((byte)(int)commonClassId);
                }
            }
            else {
                writeBuffer.put((byte)14).put((byte)(-1));
                StringDataType.INSTANCE.write(writeBuffer, componentType.getName());
            }
            final Object[] array2 = (Object[])o;
            writeBuffer.putVarInt(array2.length);
            final Object[] array3 = array2;
            for (int length3 = array3.length, j = 0; j < length3; ++j) {
                this.elementType.write(writeBuffer, array3[j]);
            }
        }
        
        @Override
        public Object read(final ByteBuffer byteBuffer) {
            return this.read(byteBuffer, byteBuffer.get());
        }
        
        public Object read(final ByteBuffer byteBuffer, final int n) {
            if (n != 14) {
                final byte[] bytes = Utils.newBytes(n - 104);
                byteBuffer.get(bytes);
                return bytes;
            }
            final byte value = byteBuffer.get();
            Class<?> forName;
            if (value == -1) {
                final String read = StringDataType.INSTANCE.read(byteBuffer);
                try {
                    forName = Class.forName(read);
                }
                catch (final Exception ex) {
                    throw DataUtils.newMVStoreException(8, "Could not get class {0}", read, ex);
                }
            }
            else {
                forName = ObjectDataType.COMMON_CLASSES[value];
            }
            final int varInt = DataUtils.readVarInt(byteBuffer);
            Object instance;
            try {
                instance = Array.newInstance(forName, varInt);
            }
            catch (final Exception ex2) {
                throw DataUtils.newMVStoreException(8, "Could not create array of type {0} length {1}", forName, varInt, ex2);
            }
            if (forName.isPrimitive()) {
                for (int i = 0; i < varInt; ++i) {
                    if (forName == Boolean.TYPE) {
                        ((boolean[])instance)[i] = (byteBuffer.get() == 1);
                    }
                    else if (forName == Byte.TYPE) {
                        ((byte[])instance)[i] = byteBuffer.get();
                    }
                    else if (forName == Character.TYPE) {
                        ((char[])instance)[i] = byteBuffer.getChar();
                    }
                    else if (forName == Short.TYPE) {
                        ((short[])instance)[i] = byteBuffer.getShort();
                    }
                    else if (forName == Integer.TYPE) {
                        ((int[])instance)[i] = byteBuffer.getInt();
                    }
                    else if (forName == Float.TYPE) {
                        ((float[])instance)[i] = byteBuffer.getFloat();
                    }
                    else if (forName == Double.TYPE) {
                        ((double[])instance)[i] = byteBuffer.getDouble();
                    }
                    else {
                        ((long[])instance)[i] = byteBuffer.getLong();
                    }
                }
            }
            else {
                final Object[] array = (Object[])instance;
                for (int j = 0; j < varInt; ++j) {
                    array[j] = this.elementType.read(byteBuffer);
                }
            }
            return instance;
        }
    }
    
    static class SerializedObjectType extends AutoDetectDataType<Object>
    {
        private int averageSize;
        
        SerializedObjectType(final ObjectDataType objectDataType) {
            super(objectDataType, 19);
            this.averageSize = 10000;
        }
        
        @Override
        public Object[] createStorage(final int n) {
            return new Object[n];
        }
        
        @Override
        public int compare(final Object o, final Object o2) {
            if (o == o2) {
                return 0;
            }
            final DataType<Object> type = this.getType(o);
            final DataType<Object> type2 = this.getType(o2);
            if (type != this || type2 != this) {
                if (type == type2) {
                    return type.compare(o, o2);
                }
                return super.compare(o, o2);
            }
            else {
                if (o instanceof Comparable && o.getClass().isAssignableFrom(o2.getClass())) {
                    return ((Comparable)o).compareTo(o2);
                }
                if (o2 instanceof Comparable && o2.getClass().isAssignableFrom(o.getClass())) {
                    return -((Comparable)o2).compareTo(o);
                }
                return ObjectDataType.compareNotNull(ObjectDataType.serialize(o), ObjectDataType.serialize(o2));
            }
        }
        
        @Override
        public int getMemory(final Object o) {
            final DataType<Object> type = this.getType(o);
            if (type == this) {
                return this.averageSize;
            }
            return type.getMemory(o);
        }
        
        @Override
        public void write(final WriteBuffer writeBuffer, final Object o) {
            final DataType<Object> type = this.getType(o);
            if (type != this) {
                type.write(writeBuffer, o);
                return;
            }
            final byte[] serialize = ObjectDataType.serialize(o);
            this.averageSize = (int)((serialize.length * 2 + 15L * this.averageSize) / 16L);
            writeBuffer.put((byte)19).putVarInt(serialize.length).put(serialize);
        }
        
        @Override
        public Object read(final ByteBuffer byteBuffer) {
            return this.read(byteBuffer, byteBuffer.get());
        }
        
        public Object read(final ByteBuffer byteBuffer, final int n) {
            final byte[] bytes = Utils.newBytes(DataUtils.readVarInt(byteBuffer));
            this.averageSize = (int)((bytes.length * 2 + 15L * this.averageSize) / 16L);
            byteBuffer.get(bytes);
            return ObjectDataType.deserialize(bytes);
        }
    }
}
