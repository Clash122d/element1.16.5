// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.value;

import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import java.util.UUID;
import ru.elementcraft.commons.__libraries__.h2.util.Bits;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.util.MathUtils;

public final class ValueUuid extends Value
{
    static final int PRECISION = 16;
    static final int DISPLAY_SIZE = 36;
    private final long high;
    private final long low;
    
    private ValueUuid(final long high, final long low) {
        this.high = high;
        this.low = low;
    }
    
    @Override
    public int hashCode() {
        return (int)(this.high >>> 32 ^ this.high ^ this.low >>> 32 ^ this.low);
    }
    
    public static ValueUuid getNewRandom() {
        return new ValueUuid((MathUtils.secureRandomLong() & 0xFFFFFFFFFFFF0FFFL) | 0x4000L, (MathUtils.secureRandomLong() & 0x3FFFFFFFFFFFFFFFL) | Long.MIN_VALUE);
    }
    
    public static ValueUuid get(final byte[] array) {
        final int length = array.length;
        if (length != 16) {
            throw DbException.get(22018, "UUID requires 16 bytes, got " + length);
        }
        return get(Bits.readLong(array, 0), Bits.readLong(array, 8));
    }
    
    public static ValueUuid get(final long n, final long n2) {
        return (ValueUuid)Value.cache(new ValueUuid(n, n2));
    }
    
    public static ValueUuid get(final UUID uuid) {
        return get(uuid.getMostSignificantBits(), uuid.getLeastSignificantBits());
    }
    
    public static ValueUuid get(final String s) {
        long n = 0L;
        long n2 = 0L;
        int n3 = 0;
        for (int i = 0; i < s.length(); ++i) {
            final char char1 = s.charAt(i);
            if (char1 >= '0' && char1 <= '9') {
                n = (n << 4 | (long)(char1 - '0'));
            }
            else if (char1 >= 'a' && char1 <= 'f') {
                n = (n << 4 | (long)(char1 - 'W'));
            }
            else {
                if (char1 == '-') {
                    continue;
                }
                if (char1 >= 'A' && char1 <= 'F') {
                    n = (n << 4 | (long)(char1 - '7'));
                }
                else {
                    if (char1 <= ' ') {
                        continue;
                    }
                    throw DbException.get(22018, s);
                }
            }
            if (++n3 == 16) {
                n2 = n;
                n = 0L;
            }
        }
        if (n3 != 32) {
            throw DbException.get(22018, s);
        }
        return get(n2, n);
    }
    
    @Override
    public StringBuilder getSQL(final StringBuilder sb, final int n) {
        return this.addString(sb.append("UUID '")).append('\'');
    }
    
    @Override
    public TypeInfo getType() {
        return TypeInfo.TYPE_UUID;
    }
    
    @Override
    public int getMemory() {
        return 32;
    }
    
    @Override
    public int getValueType() {
        return 39;
    }
    
    @Override
    public String getString() {
        return this.addString(new StringBuilder(36)).toString();
    }
    
    @Override
    public byte[] getBytes() {
        return Bits.uuidToBytes(this.high, this.low);
    }
    
    private StringBuilder addString(final StringBuilder sb) {
        StringUtils.appendHex(sb, this.high >> 32, 4).append('-');
        StringUtils.appendHex(sb, this.high >> 16, 2).append('-');
        StringUtils.appendHex(sb, this.high, 2).append('-');
        StringUtils.appendHex(sb, this.low >> 48, 2).append('-');
        return StringUtils.appendHex(sb, this.low, 6);
    }
    
    @Override
    public int compareTypeSafe(final Value value, final CompareMode compareMode, final CastDataProvider castDataProvider) {
        if (value == this) {
            return 0;
        }
        final ValueUuid valueUuid = (ValueUuid)value;
        final int compareUnsigned = Long.compareUnsigned(this.high, valueUuid.high);
        return (compareUnsigned != 0) ? compareUnsigned : Long.compareUnsigned(this.low, valueUuid.low);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (!(o instanceof ValueUuid)) {
            return false;
        }
        final ValueUuid valueUuid = (ValueUuid)o;
        return this.high == valueUuid.high && this.low == valueUuid.low;
    }
    
    public UUID getUuid() {
        return new UUID(this.high, this.low);
    }
    
    public long getHigh() {
        return this.high;
    }
    
    public long getLow() {
        return this.low;
    }
    
    @Override
    public long charLength() {
        return 36L;
    }
    
    @Override
    public long octetLength() {
        return 16L;
    }
}
