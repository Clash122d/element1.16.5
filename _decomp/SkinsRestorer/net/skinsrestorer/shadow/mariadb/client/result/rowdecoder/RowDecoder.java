// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.mariadb.client.result.rowdecoder;

import java.sql.Timestamp;
import java.sql.Time;
import java.sql.Date;
import net.skinsrestorer.shadow.mariadb.Configuration;
import java.sql.SQLException;
import java.util.Calendar;
import net.skinsrestorer.shadow.mariadb.plugin.Codec;
import net.skinsrestorer.shadow.mariadb.client.ColumnDecoder;
import net.skinsrestorer.shadow.mariadb.client.impl.StandardReadableByteBuf;
import net.skinsrestorer.shadow.mariadb.client.util.MutableInt;

public interface RowDecoder
{
    boolean wasNull(final byte[] p0, final MutableInt p1, final MutableInt p2);
    
    int setPosition(final int p0, final MutableInt p1, final int p2, final StandardReadableByteBuf p3, final byte[] p4, final ColumnDecoder[] p5);
    
     <T> T decode(final Codec<T> p0, final Calendar p1, final StandardReadableByteBuf p2, final MutableInt p3, final ColumnDecoder[] p4, final MutableInt p5) throws SQLException;
    
    Object defaultDecode(final Configuration p0, final ColumnDecoder[] p1, final MutableInt p2, final StandardReadableByteBuf p3, final MutableInt p4) throws SQLException;
    
    byte decodeByte(final ColumnDecoder[] p0, final MutableInt p1, final StandardReadableByteBuf p2, final MutableInt p3) throws SQLException;
    
    boolean decodeBoolean(final ColumnDecoder[] p0, final MutableInt p1, final StandardReadableByteBuf p2, final MutableInt p3) throws SQLException;
    
    Date decodeDate(final ColumnDecoder[] p0, final MutableInt p1, final StandardReadableByteBuf p2, final MutableInt p3, final Calendar p4) throws SQLException;
    
    Time decodeTime(final ColumnDecoder[] p0, final MutableInt p1, final StandardReadableByteBuf p2, final MutableInt p3, final Calendar p4) throws SQLException;
    
    Timestamp decodeTimestamp(final ColumnDecoder[] p0, final MutableInt p1, final StandardReadableByteBuf p2, final MutableInt p3, final Calendar p4) throws SQLException;
    
    short decodeShort(final ColumnDecoder[] p0, final MutableInt p1, final StandardReadableByteBuf p2, final MutableInt p3) throws SQLException;
    
    int decodeInt(final ColumnDecoder[] p0, final MutableInt p1, final StandardReadableByteBuf p2, final MutableInt p3) throws SQLException;
    
    String decodeString(final ColumnDecoder[] p0, final MutableInt p1, final StandardReadableByteBuf p2, final MutableInt p3) throws SQLException;
    
    long decodeLong(final ColumnDecoder[] p0, final MutableInt p1, final StandardReadableByteBuf p2, final MutableInt p3) throws SQLException;
    
    float decodeFloat(final ColumnDecoder[] p0, final MutableInt p1, final StandardReadableByteBuf p2, final MutableInt p3) throws SQLException;
    
    double decodeDouble(final ColumnDecoder[] p0, final MutableInt p1, final StandardReadableByteBuf p2, final MutableInt p3) throws SQLException;
}
