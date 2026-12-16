// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.codec;

import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.type.MultiPolygon;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.type.MultiLineString;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.type.MultiPoint;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.type.Polygon;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.type.LineString;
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
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.type.GeometryCollection;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.Codec;

public class GeometryCollectionCodec implements Codec<GeometryCollection>
{
    public static final GeometryCollectionCodec INSTANCE;
    
    @Override
    public String className() {
        return GeometryCollection.class.getName();
    }
    
    @Override
    public boolean canDecode(final ColumnDecoder column, final Class<?> type) {
        return column.getType() == DataType.GEOMETRY && type.isAssignableFrom(GeometryCollection.class);
    }
    
    @Override
    public boolean canEncode(final Object value) {
        return value instanceof GeometryCollection;
    }
    
    @Override
    public GeometryCollection decodeText(final ReadableByteBuf buf, final MutableInt length, final ColumnDecoder column, final Calendar cal, final Context context) throws SQLDataException {
        return this.decodeBinary(buf, length, column, cal, context);
    }
    
    @Override
    public GeometryCollection decodeBinary(final ReadableByteBuf buf, final MutableInt length, final ColumnDecoder column, final Calendar cal, final Context context) throws SQLDataException {
        if (column.getType() != DataType.GEOMETRY) {
            buf.skip(length.get());
            throw new SQLDataException(String.format("Data type %s cannot be decoded as GeometryCollection", column.getType()));
        }
        buf.skip(4);
        final Geometry geo = Geometry.getGeometry(buf, length.get() - 4, column);
        if (geo instanceof GeometryCollection) {
            return (GeometryCollection)geo;
        }
        throw new SQLDataException(String.format("Geometric type %s cannot be decoded as GeometryCollection", geo.getClass().getName()));
    }
    
    @Override
    public void encodeText(final Writer encoder, final Context context, final Object value, final Calendar cal, final Long maxLength) throws IOException {
        encoder.writeBytes(("ST_GeomCollFromText('" + value.toString() + "')").getBytes());
    }
    
    @Override
    public void encodeBinary(final Writer encoder, final Context context, final Object value, final Calendar cal, final Long maxLength) throws IOException {
        final GeometryCollection geometryCollection = (GeometryCollection)value;
        int length = 13;
        for (final Geometry geo : geometryCollection.getGeometries()) {
            if (geo instanceof Point) {
                length += 21;
            }
            else if (geo instanceof LineString) {
                length += 9 + ((LineString)geo).getPoints().length * 16;
            }
            else if (geo instanceof Polygon) {
                length += 9;
                for (final LineString ls : ((Polygon)geo).getLines()) {
                    length += 4 + ls.getPoints().length * 16;
                }
            }
            else if (geo instanceof MultiPoint) {
                length += 9 + ((MultiPoint)geo).getPoints().length * 21;
            }
            else if (geo instanceof MultiLineString) {
                length += 9;
                for (final LineString ls : ((MultiLineString)geo).getLines()) {
                    length += 9 + ls.getPoints().length * 16;
                }
            }
            else if (geo instanceof MultiPolygon) {
                length += 9;
                for (final Polygon poly : ((MultiPolygon)geo).getPolygons()) {
                    length += 9;
                    for (final LineString ls2 : poly.getLines()) {
                        length += 4 + ls2.getPoints().length * 16;
                    }
                }
            }
        }
        encoder.writeLength(length);
        encoder.writeInt(0);
        encoder.writeByte(1);
        encoder.writeInt(7);
        encoder.writeInt(geometryCollection.getGeometries().length);
        for (final Geometry geo : geometryCollection.getGeometries()) {
            if (geo instanceof Point) {
                final Point pt = (Point)geo;
                encoder.writeByte(1);
                encoder.writeInt(1);
                encoder.writeDouble(pt.getX());
                encoder.writeDouble(pt.getY());
            }
            else if (geo instanceof LineString) {
                final LineString ls3 = (LineString)geo;
                encoder.writeByte(1);
                encoder.writeInt(2);
                encoder.writeInt(ls3.getPoints().length);
                for (final Point pt2 : ls3.getPoints()) {
                    encoder.writeDouble(pt2.getX());
                    encoder.writeDouble(pt2.getY());
                }
            }
            else if (geo instanceof Polygon) {
                final Polygon poly2 = (Polygon)geo;
                encoder.writeByte(1);
                encoder.writeInt(3);
                encoder.writeInt(poly2.getLines().length);
                for (final LineString ls4 : poly2.getLines()) {
                    encoder.writeInt(ls4.getPoints().length);
                    for (final Point pt3 : ls4.getPoints()) {
                        encoder.writeDouble(pt3.getX());
                        encoder.writeDouble(pt3.getY());
                    }
                }
            }
            else if (geo instanceof MultiPoint) {
                final MultiPoint mp = (MultiPoint)geo;
                encoder.writeByte(1);
                encoder.writeInt(4);
                encoder.writeInt(mp.getPoints().length);
                for (final Point pt2 : mp.getPoints()) {
                    encoder.writeByte(1);
                    encoder.writeInt(1);
                    encoder.writeDouble(pt2.getX());
                    encoder.writeDouble(pt2.getY());
                }
            }
            else if (geo instanceof MultiLineString) {
                final MultiLineString mlines = (MultiLineString)geo;
                encoder.writeByte(1);
                encoder.writeInt(5);
                encoder.writeInt(mlines.getLines().length);
                for (final LineString ls4 : mlines.getLines()) {
                    encoder.writeByte(1);
                    encoder.writeInt(2);
                    encoder.writeInt(ls4.getPoints().length);
                    for (final Point pt3 : ls4.getPoints()) {
                        encoder.writeDouble(pt3.getX());
                        encoder.writeDouble(pt3.getY());
                    }
                }
            }
            else if (geo instanceof MultiPolygon) {
                final MultiPolygon multiPolygon = (MultiPolygon)geo;
                encoder.writeByte(1);
                encoder.writeInt(6);
                encoder.writeInt(multiPolygon.getPolygons().length);
                for (final Polygon poly3 : multiPolygon.getPolygons()) {
                    encoder.writeByte(1);
                    encoder.writeInt(3);
                    encoder.writeInt(poly3.getLines().length);
                    for (final LineString ls5 : poly3.getLines()) {
                        encoder.writeInt(ls5.getPoints().length);
                        for (final Point pt4 : ls5.getPoints()) {
                            encoder.writeDouble(pt4.getX());
                            encoder.writeDouble(pt4.getY());
                        }
                    }
                }
            }
        }
    }
    
    @Override
    public int getBinaryEncodeType() {
        return DataType.BLOB.get();
    }
    
    static {
        INSTANCE = new GeometryCollectionCodec();
    }
}
