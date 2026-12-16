// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.value;

import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import java.math.BigDecimal;

public final class ValueBoolean extends Value
{
    public static final int PRECISION = 1;
    public static final int DISPLAY_SIZE = 5;
    public static final ValueBoolean TRUE;
    public static final ValueBoolean FALSE;
    private final boolean value;
    
    private ValueBoolean(final boolean value) {
        this.value = value;
    }
    
    @Override
    public TypeInfo getType() {
        return TypeInfo.TYPE_BOOLEAN;
    }
    
    @Override
    public int getValueType() {
        return 8;
    }
    
    @Override
    public int getMemory() {
        return 0;
    }
    
    @Override
    public StringBuilder getSQL(final StringBuilder sb, final int n) {
        return sb.append(this.getString());
    }
    
    @Override
    public String getString() {
        return this.value ? "TRUE" : "FALSE";
    }
    
    @Override
    public boolean getBoolean() {
        return this.value;
    }
    
    @Override
    public byte getByte() {
        return (byte)(this.value ? 1 : 0);
    }
    
    @Override
    public short getShort() {
        return (short)(this.value ? 1 : 0);
    }
    
    @Override
    public int getInt() {
        return this.value ? 1 : 0;
    }
    
    @Override
    public long getLong() {
        return this.value ? 1 : 0;
    }
    
    @Override
    public BigDecimal getBigDecimal() {
        return this.value ? BigDecimal.ONE : BigDecimal.ZERO;
    }
    
    @Override
    public float getFloat() {
        return this.value ? 1.0f : 0.0f;
    }
    
    @Override
    public double getDouble() {
        return this.value ? 1.0 : 0.0;
    }
    
    @Override
    public Value negate() {
        return this.value ? ValueBoolean.FALSE : ValueBoolean.TRUE;
    }
    
    @Override
    public int compareTypeSafe(final Value value, final CompareMode compareMode, final CastDataProvider castDataProvider) {
        return Boolean.compare(this.value, ((ValueBoolean)value).value);
    }
    
    @Override
    public int hashCode() {
        return this.value ? 1 : 0;
    }
    
    public static ValueBoolean get(final boolean b) {
        return b ? ValueBoolean.TRUE : ValueBoolean.FALSE;
    }
    
    @Override
    public boolean equals(final Object o) {
        return this == o;
    }
    
    static {
        TRUE = new ValueBoolean(true);
        FALSE = new ValueBoolean(false);
    }
}
