// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.value;

import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.h2.util.Bits;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import ru.elementcraft.commons.__libraries__.h2.util.Utils;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;

abstract class ValueBytesBase extends Value
{
    byte[] value;
    int hash;
    
    ValueBytesBase(final byte[] value) {
        final int length = value.length;
        if (length > 1000000000) {
            throw DbException.getValueTooLongException(Value.getTypeName(this.getValueType()), StringUtils.convertBytesToHex(value, 41), length);
        }
        this.value = value;
    }
    
    @Override
    public final byte[] getBytes() {
        return Utils.cloneByteArray(this.value);
    }
    
    @Override
    public final byte[] getBytesNoCopy() {
        return this.value;
    }
    
    @Override
    public final int compareTypeSafe(final Value value, final CompareMode compareMode, final CastDataProvider castDataProvider) {
        return Bits.compareNotNullUnsigned(this.value, ((ValueBytesBase)value).value);
    }
    
    @Override
    public StringBuilder getSQL(final StringBuilder sb, final int n) {
        return StringUtils.convertBytesToHex(sb.append("X'"), this.value).append('\'');
    }
    
    @Override
    public final int hashCode() {
        int hash = this.hash;
        if (hash == 0) {
            hash = (this.getClass().hashCode() ^ Utils.getByteArrayHash(this.value));
            if (hash == 0) {
                hash = 1234570417;
            }
            this.hash = hash;
        }
        return hash;
    }
    
    @Override
    public int getMemory() {
        return this.value.length + 24;
    }
    
    @Override
    public final boolean equals(final Object o) {
        return o != null && this.getClass() == o.getClass() && Arrays.equals(this.value, ((ValueBytesBase)o).value);
    }
}
