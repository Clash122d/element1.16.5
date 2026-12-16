// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.mariadb.plugin.codec;

import net.skinsrestorer.shadow.mariadb.type.Point;
import net.skinsrestorer.shadow.mariadb.type.LineString;
import java.io.IOException;
import net.skinsrestorer.shadow.mariadb.client.Context;
import net.skinsrestorer.shadow.mariadb.client.socket.Writer;
import net.skinsrestorer.shadow.mariadb.client.Column;
import net.skinsrestorer.shadow.mariadb.type.Geometry;
import java.sql.SQLDataException;
import java.util.Calendar;
import net.skinsrestorer.shadow.mariadb.client.util.MutableInt;
import net.skinsrestorer.shadow.mariadb.client.ReadableByteBuf;
import net.skinsrestorer.shadow.mariadb.client.DataType;
import net.skinsrestorer.shadow.mariadb.client.ColumnDecoder;
import net.skinsrestorer.shadow.mariadb.type.Polygon;
import net.skinsrestorer.shadow.mariadb.plugin.Codec;

public class PolygonCodec implements Codec<Polygon>
{
    public static final PolygonCodec INSTANCE;
    
    @Override
    public String className() {
        return Polygon.class.getName();
    }
    
    @Override
    public boolean canDecode(final ColumnDecoder column, final Class<?> type) {
        return column.getType() == DataType.GEOMETRY && type.isAssignableFrom(Polygon.class);
    }
    
    @Override
    public boolean canEncode(final Object value) {
        return value instanceof Polygon;
    }
    
    @Override
    public Polygon decodeText(final ReadableByteBuf buf, final MutableInt length, final ColumnDecoder column, final Calendar cal) throws SQLDataException {
        return this.decodeBinary(buf, length, column, cal);
    }
    
    @Override
    public Polygon decodeBinary(final ReadableByteBuf buf, final MutableInt length, final ColumnDecoder column, final Calendar cal) throws SQLDataException {
        if (column.getType() != DataType.GEOMETRY) {
            buf.skip(length.get());
            throw new SQLDataException(String.format("Data type %s cannot be decoded as Polygon", column.getType()));
        }
        buf.skip(4);
        final Geometry geo = Geometry.getGeometry(buf, length.get() - 4, column);
        if (geo instanceof Polygon) {
            return (Polygon)geo;
        }
        throw new SQLDataException(String.format("Geometric type %s cannot be decoded as Polygon", geo.getClass().getName()));
    }
    
    @Override
    public void encodeText(final Writer encoder, final Context context, final Object value, final Calendar cal, final Long maxLength) throws IOException {
        encoder.writeBytes(("ST_PolyFromText('" + value.toString() + "')").getBytes());
    }
    
    @Override
    public void encodeBinary(final Writer encoder, final Object value, final Calendar cal, final Long maxLength) throws IOException {
        final Polygon poly = (Polygon)value;
        int length = 13;
        for (final LineString ls : poly.getLines()) {
            length += 4 + ls.getPoints().length * 16;
        }
        encoder.writeLength(length);
        encoder.writeInt(0);
        encoder.writeByte(1);
        encoder.writeInt(3);
        encoder.writeInt(poly.getLines().length);
        for (final LineString ls : poly.getLines()) {
            encoder.writeInt(ls.getPoints().length);
            for (final Point pt : ls.getPoints()) {
                encoder.writeDouble(pt.getX());
                encoder.writeDouble(pt.getY());
            }
        }
    }
    
    @Override
    public int getBinaryEncodeType() {
        return DataType.BLOB.get();
    }
    
    static {
        INSTANCE = new PolygonCodec();
    }
}
