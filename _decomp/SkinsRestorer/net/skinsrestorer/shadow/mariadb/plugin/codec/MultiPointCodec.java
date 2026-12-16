// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.mariadb.plugin.codec;

import net.skinsrestorer.shadow.mariadb.type.Point;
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
import net.skinsrestorer.shadow.mariadb.type.MultiPoint;
import net.skinsrestorer.shadow.mariadb.plugin.Codec;

public class MultiPointCodec implements Codec<MultiPoint>
{
    public static final MultiPointCodec INSTANCE;
    
    @Override
    public String className() {
        return MultiPoint.class.getName();
    }
    
    @Override
    public boolean canDecode(final ColumnDecoder column, final Class<?> type) {
        return column.getType() == DataType.GEOMETRY && type.isAssignableFrom(MultiPoint.class);
    }
    
    @Override
    public boolean canEncode(final Object value) {
        return value instanceof MultiPoint;
    }
    
    @Override
    public MultiPoint decodeText(final ReadableByteBuf buf, final MutableInt length, final ColumnDecoder column, final Calendar cal) throws SQLDataException {
        return this.decodeBinary(buf, length, column, cal);
    }
    
    @Override
    public MultiPoint decodeBinary(final ReadableByteBuf buf, final MutableInt length, final ColumnDecoder column, final Calendar cal) throws SQLDataException {
        if (column.getType() != DataType.GEOMETRY) {
            buf.skip(length.get());
            throw new SQLDataException(String.format("Data type %s cannot be decoded as MultiPoint", column.getType()));
        }
        buf.skip(4);
        final Geometry geo = Geometry.getGeometry(buf, length.get() - 4, column);
        if (geo instanceof MultiPoint) {
            return (MultiPoint)geo;
        }
        throw new SQLDataException(String.format("Geometric type %s cannot be decoded as MultiPoint", geo.getClass().getName()));
    }
    
    @Override
    public void encodeText(final Writer encoder, final Context context, final Object value, final Calendar cal, final Long maxLength) throws IOException {
        encoder.writeBytes(("ST_MPointFromText('" + value.toString() + "')").getBytes());
    }
    
    @Override
    public void encodeBinary(final Writer encoder, final Object value, final Calendar cal, final Long maxLength) throws IOException {
        final MultiPoint mp = (MultiPoint)value;
        encoder.writeLength(13L + mp.getPoints().length * 21L);
        encoder.writeInt(0);
        encoder.writeByte(1);
        encoder.writeInt(4);
        encoder.writeInt(mp.getPoints().length);
        for (final Point pt : mp.getPoints()) {
            encoder.writeByte(1);
            encoder.writeInt(1);
            encoder.writeDouble(pt.getX());
            encoder.writeDouble(pt.getY());
        }
    }
    
    @Override
    public int getBinaryEncodeType() {
        return DataType.BLOB.get();
    }
    
    static {
        INSTANCE = new MultiPointCodec();
    }
}
