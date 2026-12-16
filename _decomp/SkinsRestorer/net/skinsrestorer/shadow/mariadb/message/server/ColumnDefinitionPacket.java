// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.mariadb.message.server;

import java.util.Objects;
import net.skinsrestorer.shadow.mariadb.util.CharsetEncodingLength;
import net.skinsrestorer.shadow.mariadb.client.ReadableByteBuf;
import net.skinsrestorer.shadow.mariadb.client.DataType;
import net.skinsrestorer.shadow.mariadb.message.ServerMessage;
import net.skinsrestorer.shadow.mariadb.client.Column;

public class ColumnDefinitionPacket implements Column, ServerMessage
{
    protected final int charset;
    protected final long columnLength;
    protected final DataType dataType;
    protected final byte decimals;
    protected final String extTypeName;
    protected final String extTypeFormat;
    private final ReadableByteBuf buf;
    private final int flags;
    private final int[] stringPos;
    private final boolean useAliasAsName;
    
    public ColumnDefinitionPacket(final ReadableByteBuf buf, final int charset, final long columnLength, final DataType dataType, final byte decimals, final int flags, final int[] stringPos, final String extTypeName, final String extTypeFormat, final boolean useAliasAsName) {
        this.buf = buf;
        this.charset = charset;
        this.columnLength = columnLength;
        this.dataType = dataType;
        this.decimals = decimals;
        this.flags = flags;
        this.stringPos = stringPos;
        this.extTypeName = extTypeName;
        this.extTypeFormat = extTypeFormat;
        this.useAliasAsName = useAliasAsName;
    }
    
    protected ColumnDefinitionPacket(final ColumnDefinitionPacket prev, final boolean useAliasAsName) {
        this.buf = prev.buf;
        this.charset = prev.charset;
        this.columnLength = prev.columnLength;
        this.dataType = prev.dataType;
        this.decimals = prev.decimals;
        this.flags = prev.flags;
        this.stringPos = prev.stringPos;
        this.extTypeName = prev.extTypeName;
        this.extTypeFormat = prev.extTypeFormat;
        this.useAliasAsName = useAliasAsName;
    }
    
    @Override
    public String getCatalog() {
        return "def";
    }
    
    @Override
    public String getSchema() {
        this.buf.pos(this.stringPos[0]);
        return this.buf.readString(this.buf.readIntLengthEncodedNotNull());
    }
    
    @Override
    public String getTableAlias() {
        this.buf.pos(this.stringPos[1]);
        return this.buf.readString(this.buf.readIntLengthEncodedNotNull());
    }
    
    @Override
    public String getTable() {
        this.buf.pos(this.stringPos[this.useAliasAsName ? 1 : 2]);
        return this.buf.readString(this.buf.readIntLengthEncodedNotNull());
    }
    
    @Override
    public String getColumnAlias() {
        this.buf.pos(this.stringPos[3]);
        return this.buf.readString(this.buf.readIntLengthEncodedNotNull());
    }
    
    @Override
    public String getColumnName() {
        this.buf.pos(this.stringPos[4]);
        return this.buf.readString(this.buf.readIntLengthEncodedNotNull());
    }
    
    @Override
    public long getColumnLength() {
        return this.columnLength;
    }
    
    @Override
    public DataType getType() {
        return this.dataType;
    }
    
    @Override
    public byte getDecimals() {
        return this.decimals;
    }
    
    @Override
    public boolean isSigned() {
        return (this.flags & 0x20) == 0x0;
    }
    
    @Override
    public int getDisplaySize() {
        if (this.isBinary() || (this.dataType != DataType.VARCHAR && this.dataType != DataType.JSON && this.dataType != DataType.ENUM && this.dataType != DataType.SET && this.dataType != DataType.VARSTRING && this.dataType != DataType.STRING && this.dataType != DataType.BLOB && this.dataType != DataType.TINYBLOB && this.dataType != DataType.MEDIUMBLOB && this.dataType != DataType.LONGBLOB)) {
            return (int)this.columnLength;
        }
        final Integer maxWidth = CharsetEncodingLength.maxCharlen.get(this.charset);
        if (maxWidth != null) {
            return (int)(this.columnLength / maxWidth);
        }
        return (int)(this.columnLength / 4L);
    }
    
    @Override
    public boolean isPrimaryKey() {
        return (this.flags & 0x2) > 0;
    }
    
    @Override
    public boolean isAutoIncrement() {
        return (this.flags & 0x200) > 0;
    }
    
    @Override
    public boolean hasDefault() {
        return (this.flags & 0x1000) == 0x0;
    }
    
    @Override
    public boolean isBinary() {
        return this.charset == 63;
    }
    
    @Override
    public int getFlags() {
        return this.flags;
    }
    
    @Override
    public String getExtTypeName() {
        return this.extTypeName;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ColumnDefinitionPacket that = (ColumnDefinitionPacket)o;
        return this.charset == that.charset && this.columnLength == that.columnLength && this.dataType == that.dataType && this.decimals == that.decimals && this.flags == that.flags;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.charset, this.columnLength, this.dataType, this.decimals, this.flags);
    }
}
