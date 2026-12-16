// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.type;

import java.sql.SQLDataException;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.Column;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ReadableByteBuf;

public interface Geometry
{
    default Point parsePoint(final boolean littleEndian, final ReadableByteBuf buf) {
        final double x = littleEndian ? buf.readDouble() : buf.readDoubleBE();
        final double y = littleEndian ? buf.readDouble() : buf.readDoubleBE();
        return new Point(x, y);
    }
    
    default Geometry getGeometry(final ReadableByteBuf buf, final int length, final Column column) throws SQLDataException {
        if (length == 0) {
            return null;
        }
        final boolean littleEndian = buf.readByte() == 1;
        final int dataType = littleEndian ? buf.readInt() : buf.readIntBE();
        switch (dataType) {
            case 1: {
                return parsePoint(littleEndian, buf);
            }
            case 2: {
                final int pointNumber = littleEndian ? buf.readInt() : buf.readIntBE();
                final Point[] points = new Point[pointNumber];
                for (int i = 0; i < pointNumber; ++i) {
                    points[i] = parsePoint(littleEndian, buf);
                }
                return new LineString(points, true);
            }
            case 3: {
                final int numRings = littleEndian ? buf.readInt() : buf.readIntBE();
                final LineString[] lines = new LineString[numRings];
                for (int j = 0; j < numRings; ++j) {
                    final int pointNb = littleEndian ? buf.readInt() : buf.readIntBE();
                    final Point[] lsPoints = new Point[pointNb];
                    for (int k = 0; k < pointNb; ++k) {
                        lsPoints[k] = parsePoint(littleEndian, buf);
                    }
                    lines[j] = new LineString(lsPoints, false);
                }
                return new Polygon(lines);
            }
            case 4: {
                final int pointNb2 = littleEndian ? buf.readInt() : buf.readIntBE();
                final Point[] pointArr = new Point[pointNb2];
                for (int l = 0; l < pointNb2; ++l) {
                    pointArr[l] = (Point)getGeometry(buf, length, column);
                }
                return new MultiPoint(pointArr);
            }
            case 5: {
                final int multiNb = littleEndian ? buf.readInt() : buf.readIntBE();
                final LineString[] multiLines = new LineString[multiNb];
                for (int m = 0; m < multiNb; ++m) {
                    multiLines[m] = (LineString)getGeometry(buf, length, column);
                }
                return new MultiLineString(multiLines);
            }
            case 6: {
                final int multiPolyNb = littleEndian ? buf.readInt() : buf.readIntBE();
                final Polygon[] multiPolygons = new Polygon[multiPolyNb];
                for (int i2 = 0; i2 < multiPolyNb; ++i2) {
                    multiPolygons[i2] = (Polygon)getGeometry(buf, length, column);
                }
                return new MultiPolygon(multiPolygons);
            }
            case 7: {
                final int multiCollNb = littleEndian ? buf.readInt() : buf.readIntBE();
                final Geometry[] multiGeos = new Geometry[multiCollNb];
                for (int i3 = 0; i3 < multiCollNb; ++i3) {
                    multiGeos[i3] = getGeometry(buf, length, column);
                }
                return new GeometryCollection(multiGeos);
            }
            default: {
                buf.skip(length - 5);
                throw new SQLDataException(String.format("Data type %s cannot be decoded as Geometry", column.getType()));
            }
        }
    }
}
