// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.value;

import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;

abstract class ValueStringBase extends Value
{
    String value;
    private TypeInfo type;
    
    ValueStringBase(final String value) {
        final int length = value.length();
        if (length > 1000000000) {
            throw DbException.getValueTooLongException(Value.getTypeName(this.getValueType()), value, length);
        }
        this.value = value;
    }
    
    @Override
    public final TypeInfo getType() {
        TypeInfo type = this.type;
        if (type == null) {
            type = (this.type = new TypeInfo(this.getValueType(), this.value.length(), 0, null));
        }
        return type;
    }
    
    @Override
    public int compareTypeSafe(final Value value, final CompareMode compareMode, final CastDataProvider castDataProvider) {
        return compareMode.compareString(this.value, ((ValueStringBase)value).value, false);
    }
    
    @Override
    public int hashCode() {
        return this.getClass().hashCode() ^ this.value.hashCode();
    }
    
    @Override
    public final String getString() {
        return this.value;
    }
    
    @Override
    public final byte[] getBytes() {
        return this.value.getBytes(StandardCharsets.UTF_8);
    }
    
    @Override
    public final boolean getBoolean() {
        final String trim = this.value.trim();
        if (trim.equalsIgnoreCase("true") || trim.equalsIgnoreCase("t") || trim.equalsIgnoreCase("yes") || trim.equalsIgnoreCase("y")) {
            return true;
        }
        if (trim.equalsIgnoreCase("false") || trim.equalsIgnoreCase("f") || trim.equalsIgnoreCase("no") || trim.equalsIgnoreCase("n")) {
            return false;
        }
        try {
            return new BigDecimal(trim).signum() != 0;
        }
        catch (final NumberFormatException ex) {
            throw this.getDataConversionError(8);
        }
    }
    
    @Override
    public final byte getByte() {
        try {
            return Byte.parseByte(this.value.trim());
        }
        catch (final NumberFormatException ex) {
            throw DbException.get(22018, ex, this.value);
        }
    }
    
    @Override
    public final short getShort() {
        try {
            return Short.parseShort(this.value.trim());
        }
        catch (final NumberFormatException ex) {
            throw DbException.get(22018, ex, this.value);
        }
    }
    
    @Override
    public final int getInt() {
        try {
            return Integer.parseInt(this.value.trim());
        }
        catch (final NumberFormatException ex) {
            throw DbException.get(22018, ex, this.value);
        }
    }
    
    @Override
    public final long getLong() {
        try {
            return Long.parseLong(this.value.trim());
        }
        catch (final NumberFormatException ex) {
            throw DbException.get(22018, ex, this.value);
        }
    }
    
    @Override
    public final BigDecimal getBigDecimal() {
        try {
            return new BigDecimal(this.value.trim());
        }
        catch (final NumberFormatException ex) {
            throw DbException.get(22018, ex, this.value);
        }
    }
    
    @Override
    public final float getFloat() {
        try {
            return Float.parseFloat(this.value.trim());
        }
        catch (final NumberFormatException ex) {
            throw DbException.get(22018, ex, this.value);
        }
    }
    
    @Override
    public final double getDouble() {
        try {
            return Double.parseDouble(this.value.trim());
        }
        catch (final NumberFormatException ex) {
            throw DbException.get(22018, ex, this.value);
        }
    }
    
    @Override
    public final int getMemory() {
        return this.value.length() * 2 + 94;
    }
    
    @Override
    public boolean equals(final Object o) {
        return o != null && this.getClass() == o.getClass() && this.value.equals(((ValueStringBase)o).value);
    }
}
