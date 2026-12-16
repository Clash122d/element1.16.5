// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.value;

import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import java.math.BigDecimal;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import java.io.InputStream;
import java.io.Reader;

public final class ValueNull extends Value
{
    public static final ValueNull INSTANCE;
    static final int PRECISION = 1;
    static final int DISPLAY_SIZE = 4;
    
    private ValueNull() {
    }
    
    @Override
    public StringBuilder getSQL(final StringBuilder sb, final int n) {
        return sb.append("NULL");
    }
    
    @Override
    public TypeInfo getType() {
        return TypeInfo.TYPE_NULL;
    }
    
    @Override
    public int getValueType() {
        return 0;
    }
    
    @Override
    public int getMemory() {
        return 0;
    }
    
    @Override
    public String getString() {
        return null;
    }
    
    @Override
    public Reader getReader() {
        return null;
    }
    
    @Override
    public Reader getReader(final long n, final long n2) {
        return null;
    }
    
    @Override
    public byte[] getBytes() {
        return null;
    }
    
    @Override
    public InputStream getInputStream() {
        return null;
    }
    
    @Override
    public InputStream getInputStream(final long n, final long n2) {
        return null;
    }
    
    @Override
    public boolean getBoolean() {
        throw DbException.getInternalError();
    }
    
    @Override
    public byte getByte() {
        throw DbException.getInternalError();
    }
    
    @Override
    public short getShort() {
        throw DbException.getInternalError();
    }
    
    @Override
    public int getInt() {
        throw DbException.getInternalError();
    }
    
    @Override
    public long getLong() {
        throw DbException.getInternalError();
    }
    
    @Override
    public BigDecimal getBigDecimal() {
        return null;
    }
    
    @Override
    public float getFloat() {
        throw DbException.getInternalError();
    }
    
    @Override
    public double getDouble() {
        throw DbException.getInternalError();
    }
    
    @Override
    public int compareTypeSafe(final Value value, final CompareMode compareMode, final CastDataProvider castDataProvider) {
        throw DbException.getInternalError("compare null");
    }
    
    @Override
    public boolean containsNull() {
        return true;
    }
    
    @Override
    public int hashCode() {
        return 0;
    }
    
    @Override
    public boolean equals(final Object o) {
        return o == this;
    }
    
    static {
        INSTANCE = new ValueNull();
    }
}
