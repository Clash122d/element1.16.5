// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.codec;

import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.type.Point;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.socket.Writer;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.Column;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.type.Geometry;
import java.sql.SQLDataException;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.Context;
import java.util.Calendar;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.util.MutableInt;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ReadableByteBuf;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.DataType;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ColumnDecoder;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.type.LineString;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.Codec;

public class LineStringCodec implements Codec<LineString>
{
    public static final LineStringCodec INSTANCE;
    
    @Override
    public String className() {
        return LineString.class.getName();
    }
    
    @Override
    public boolean canDecode(final ColumnDecoder column, final Class<?> type) {
        return column.getType() == DataType.GEOMETRY && type.isAssignableFrom(LineString.class);
    }
    
    @Override
    public boolean canEncode(final Object value) {
        return value instanceof LineString;
    }
    
    @Override
    public LineString decodeText(final ReadableByteBuf buf, final MutableInt length, final ColumnDecoder column, final Calendar cal, final Context context) throws SQLDataException {
        return this.decodeBinary(buf, length, column, cal, context);
    }
    
    @Override
    public LineString decodeBinary(final ReadableByteBuf buf, final MutableInt length, final ColumnDecoder column, final Calendar cal, final Context context) throws SQLDataException {
        if (column.getType() != DataType.GEOMETRY) {
            buf.skip(length.get());
            throw new SQLDataException(String.format("Data type %s cannot be decoded as LineString", column.getType()));
        }
        buf.skip(4);
        final Geometry geo = Geometry.getGeometry(buf, length.get() - 4, column);
        if (geo instanceof LineString) {
            return (LineString)geo;
        }
        throw new SQLDataException(String.format("Geometric type %s cannot be decoded as LineString", geo.getClass().getName()));
    }
    
    @Override
    public void encodeText(final Writer encoder, final Context context, final Object value, final Calendar cal, final Long maxLength) throws IOException {
        encoder.writeBytes(("ST_LineFromText('" + value.toString() + "')").getBytes());
    }
    
    @Override
    public void encodeBinary(final Writer encoder, final Context context, final Object value, final Calendar cal, final Long maxLength) throws IOException {
        final LineString line = (LineString)value;
        encoder.writeLength(13L + line.getPoints().length * 16L);
        encoder.writeInt(0);
        encoder.writeByte(1);
        encoder.writeInt(2);
        encoder.writeInt(line.getPoints().length);
        for (final Point pt : line.getPoints()) {
            encoder.writeDouble(pt.getX());
            encoder.writeDouble(pt.getY());
        }
    }
    
    @Override
    public int getBinaryEncodeType() {
        return DataType.BLOB.get();
    }
    
    static {
        INSTANCE = new LineStringCodec();
    }
}
