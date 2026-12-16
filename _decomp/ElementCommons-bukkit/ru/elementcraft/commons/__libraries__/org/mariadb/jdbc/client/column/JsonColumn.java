// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.column;

import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.Configuration;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.util.CharsetEncodingLength;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.DataType;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ReadableByteBuf;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ColumnDecoder;

public class JsonColumn extends StringColumn implements ColumnDecoder
{
    public JsonColumn(final ReadableByteBuf buf, final int charset, final long length, final DataType dataType, final byte decimals, final int flags, final int[] stringPos, final String extTypeName, final String extTypeFormat) {
        super(buf, charset, length, dataType, decimals, flags, stringPos, extTypeName, extTypeFormat);
    }
    
    protected JsonColumn(final JsonColumn prev) {
        super(prev);
    }
    
    @Override
    public int getDisplaySize() {
        if (this.charset == 63) {
            return (int)this.columnLength;
        }
        final Integer maxWidth = CharsetEncodingLength.maxCharlen.get(this.charset);
        if (maxWidth != null) {
            return (int)(this.columnLength / maxWidth);
        }
        return (int)(this.columnLength / 4L);
    }
    
    @Override
    public JsonColumn useAliasAsName() {
        return new JsonColumn(this);
    }
    
    @Override
    public String defaultClassname(final Configuration conf) {
        return String.class.getName();
    }
    
    @Override
    public int getColumnType(final Configuration conf) {
        return -1;
    }
    
    @Override
    public String getColumnTypeName(final Configuration conf) {
        return "JSON";
    }
}
