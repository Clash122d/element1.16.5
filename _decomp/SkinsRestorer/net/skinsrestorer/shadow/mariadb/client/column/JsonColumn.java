// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.mariadb.client.column;

import net.skinsrestorer.shadow.mariadb.Configuration;
import net.skinsrestorer.shadow.mariadb.client.DataType;
import net.skinsrestorer.shadow.mariadb.client.ReadableByteBuf;
import net.skinsrestorer.shadow.mariadb.client.ColumnDecoder;

public class JsonColumn extends StringColumn implements ColumnDecoder
{
    public JsonColumn(final ReadableByteBuf buf, final int charset, final long length, final DataType dataType, final byte decimals, final int flags, final int[] stringPos, final String extTypeName, final String extTypeFormat) {
        super(buf, charset, length, dataType, decimals, flags, stringPos, extTypeName, extTypeFormat);
    }
    
    protected JsonColumn(final JsonColumn prev) {
        super(prev);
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
