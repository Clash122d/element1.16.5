// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.value;

import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import java.math.BigDecimal;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;

public class ValueEnumBase extends Value
{
    final String label;
    private final int ordinal;
    
    protected ValueEnumBase(final String label, final int ordinal) {
        this.label = label;
        this.ordinal = ordinal;
    }
    
    @Override
    public Value add(final Value value) {
        return this.convertToInt(null).add(value.convertToInt(null));
    }
    
    @Override
    public int compareTypeSafe(final Value value, final CompareMode compareMode, final CastDataProvider castDataProvider) {
        return Integer.compare(this.getInt(), value.getInt());
    }
    
    @Override
    public Value divide(final Value value, final TypeInfo typeInfo) {
        return this.convertToInt(null).divide(value.convertToInt(null), typeInfo);
    }
    
    @Override
    public boolean equals(final Object o) {
        return o instanceof ValueEnumBase && this.getInt() == ((ValueEnumBase)o).getInt();
    }
    
    public static ValueEnumBase get(final String s, final int n) {
        return new ValueEnumBase(s, n);
    }
    
    @Override
    public int getInt() {
        return this.ordinal;
    }
    
    @Override
    public long getLong() {
        return this.ordinal;
    }
    
    @Override
    public BigDecimal getBigDecimal() {
        return BigDecimal.valueOf(this.ordinal);
    }
    
    @Override
    public float getFloat() {
        return (float)this.ordinal;
    }
    
    @Override
    public double getDouble() {
        return this.ordinal;
    }
    
    @Override
    public int getSignum() {
        return Integer.signum(this.ordinal);
    }
    
    @Override
    public StringBuilder getSQL(final StringBuilder sb, final int n) {
        return StringUtils.quoteStringSQL(sb, this.label);
    }
    
    @Override
    public String getString() {
        return this.label;
    }
    
    @Override
    public TypeInfo getType() {
        return TypeInfo.TYPE_ENUM_UNDEFINED;
    }
    
    @Override
    public int getValueType() {
        return 36;
    }
    
    @Override
    public int getMemory() {
        return 120;
    }
    
    @Override
    public int hashCode() {
        return 31 + this.getString().hashCode() + this.getInt();
    }
    
    @Override
    public Value modulus(final Value value) {
        return this.convertToInt(null).modulus(value.convertToInt(null));
    }
    
    @Override
    public Value multiply(final Value value) {
        return this.convertToInt(null).multiply(value.convertToInt(null));
    }
    
    @Override
    public Value subtract(final Value value) {
        return this.convertToInt(null).subtract(value.convertToInt(null));
    }
}
