// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.result;

import ru.elementcraft.commons.__libraries__.h2.engine.Session;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.value.ValueVarchar;
import ru.elementcraft.commons.__libraries__.h2.util.MathUtils;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.h2.value.Value;

public class ResultWithPaddedStrings implements ResultInterface
{
    private final ResultInterface source;
    
    public static ResultInterface get(final ResultInterface resultInterface) {
        for (int visibleColumnCount = resultInterface.getVisibleColumnCount(), i = 0; i < visibleColumnCount; ++i) {
            if (resultInterface.getColumnType(i).getValueType() == 1) {
                return new ResultWithPaddedStrings(resultInterface);
            }
        }
        return resultInterface;
    }
    
    private ResultWithPaddedStrings(final ResultInterface source) {
        this.source = source;
    }
    
    @Override
    public void reset() {
        this.source.reset();
    }
    
    @Override
    public Value[] currentRow() {
        final int visibleColumnCount = this.source.getVisibleColumnCount();
        final Value[] array = Arrays.copyOf(this.source.currentRow(), visibleColumnCount);
        for (int i = 0; i < visibleColumnCount; ++i) {
            final TypeInfo columnType = this.source.getColumnType(i);
            if (columnType.getValueType() == 1) {
                long precision = columnType.getPrecision();
                if (precision == 2147483647L) {
                    precision = 1L;
                }
                final String string = array[i].getString();
                if (string != null && string.length() < precision) {
                    array[i] = ValueVarchar.get(rightPadWithSpaces(string, MathUtils.convertLongToInt(precision)));
                }
            }
        }
        return array;
    }
    
    private static String rightPadWithSpaces(final String s, final int toIndex) {
        final int length = s.length();
        if (toIndex <= length) {
            return s;
        }
        final char[] value = new char[toIndex];
        s.getChars(0, length, value, 0);
        Arrays.fill(value, length, toIndex, ' ');
        return new String(value);
    }
    
    @Override
    public boolean next() {
        return this.source.next();
    }
    
    @Override
    public long getRowId() {
        return this.source.getRowId();
    }
    
    @Override
    public boolean isAfterLast() {
        return this.source.isAfterLast();
    }
    
    @Override
    public int getVisibleColumnCount() {
        return this.source.getVisibleColumnCount();
    }
    
    @Override
    public long getRowCount() {
        return this.source.getRowCount();
    }
    
    @Override
    public boolean hasNext() {
        return this.source.hasNext();
    }
    
    @Override
    public boolean needToClose() {
        return this.source.needToClose();
    }
    
    @Override
    public void close() {
        this.source.close();
    }
    
    @Override
    public String getAlias(final int n) {
        return this.source.getAlias(n);
    }
    
    @Override
    public String getSchemaName(final int n) {
        return this.source.getSchemaName(n);
    }
    
    @Override
    public String getTableName(final int n) {
        return this.source.getTableName(n);
    }
    
    @Override
    public String getColumnName(final int n) {
        return this.source.getColumnName(n);
    }
    
    @Override
    public TypeInfo getColumnType(final int n) {
        return this.source.getColumnType(n);
    }
    
    @Override
    public boolean isIdentity(final int n) {
        return this.source.isIdentity(n);
    }
    
    @Override
    public int getNullable(final int n) {
        return this.source.getNullable(n);
    }
    
    @Override
    public void setFetchSize(final int fetchSize) {
        this.source.setFetchSize(fetchSize);
    }
    
    @Override
    public int getFetchSize() {
        return this.source.getFetchSize();
    }
    
    @Override
    public boolean isLazy() {
        return this.source.isLazy();
    }
    
    @Override
    public boolean isClosed() {
        return this.source.isClosed();
    }
    
    @Override
    public ResultInterface createShallowCopy(final Session session) {
        final ResultInterface shallowCopy = this.source.createShallowCopy(session);
        return (shallowCopy != null) ? new ResultWithPaddedStrings(shallowCopy) : null;
    }
}
