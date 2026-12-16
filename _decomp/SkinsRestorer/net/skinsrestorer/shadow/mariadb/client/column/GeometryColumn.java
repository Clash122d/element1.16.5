// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.mariadb.client.column;

import net.skinsrestorer.shadow.mariadb.client.ColumnDecoder;
import java.sql.Timestamp;
import java.util.Calendar;
import java.sql.SQLDataException;
import net.skinsrestorer.shadow.mariadb.client.Column;
import net.skinsrestorer.shadow.mariadb.type.Geometry;
import net.skinsrestorer.shadow.mariadb.client.util.MutableInt;
import java.util.Locale;
import net.skinsrestorer.shadow.mariadb.type.GeometryCollection;
import net.skinsrestorer.shadow.mariadb.type.MultiPolygon;
import net.skinsrestorer.shadow.mariadb.type.MultiLineString;
import net.skinsrestorer.shadow.mariadb.type.MultiPoint;
import net.skinsrestorer.shadow.mariadb.type.Polygon;
import net.skinsrestorer.shadow.mariadb.type.LineString;
import net.skinsrestorer.shadow.mariadb.type.Point;
import net.skinsrestorer.shadow.mariadb.Configuration;
import net.skinsrestorer.shadow.mariadb.client.DataType;
import net.skinsrestorer.shadow.mariadb.client.ReadableByteBuf;

public class GeometryColumn extends BlobColumn
{
    public GeometryColumn(final ReadableByteBuf buf, final int charset, final long length, final DataType dataType, final byte decimals, final int flags, final int[] stringPos, final String extTypeName, final String extTypeFormat) {
        super(buf, charset, length, dataType, decimals, flags, stringPos, extTypeName, extTypeFormat);
    }
    
    protected GeometryColumn(final GeometryColumn prev) {
        super(prev);
    }
    
    @Override
    public GeometryColumn useAliasAsName() {
        return new GeometryColumn(this);
    }
    
    @Override
    public String defaultClassname(final Configuration conf) {
        if (conf.geometryDefaultType() != null && "default".equals(conf.geometryDefaultType())) {
            if (this.extTypeName != null) {
                final String extTypeName = this.extTypeName;
                switch (extTypeName) {
                    case "point": {
                        return Point.class.getName();
                    }
                    case "linestring": {
                        return LineString.class.getName();
                    }
                    case "polygon": {
                        return Polygon.class.getName();
                    }
                    case "multipoint": {
                        return MultiPoint.class.getName();
                    }
                    case "multilinestring": {
                        return MultiLineString.class.getName();
                    }
                    case "multipolygon": {
                        return MultiPolygon.class.getName();
                    }
                    case "geometrycollection": {
                        return GeometryCollection.class.getName();
                    }
                }
            }
            return GeometryCollection.class.getName();
        }
        return "byte[]";
    }
    
    @Override
    public int getColumnType(final Configuration conf) {
        return -3;
    }
    
    @Override
    public String getColumnTypeName(final Configuration conf) {
        if (this.extTypeName != null) {
            return this.extTypeName.toUpperCase(Locale.ROOT);
        }
        return "GEOMETRY";
    }
    
    @Override
    public Object getDefaultText(final Configuration conf, final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        if (conf.geometryDefaultType() != null && "default".equals(conf.geometryDefaultType())) {
            buf.skip(4);
            return Geometry.getGeometry(buf, length.get() - 4, this);
        }
        final byte[] arr = new byte[length.get()];
        buf.readBytes(arr);
        return arr;
    }
    
    @Override
    public Object getDefaultBinary(final Configuration conf, final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        return this.getDefaultText(conf, buf, length);
    }
    
    @Override
    public Timestamp decodeTimestampText(final ReadableByteBuf buf, final MutableInt length, final Calendar cal) throws SQLDataException {
        buf.skip(length.get());
        throw new SQLDataException(String.format("Data type %s cannot be decoded as Timestamp", this.dataType));
    }
    
    @Override
    public Timestamp decodeTimestampBinary(final ReadableByteBuf buf, final MutableInt length, final Calendar cal) throws SQLDataException {
        buf.skip(length.get());
        throw new SQLDataException(String.format("Data type %s cannot be decoded as Timestamp", this.dataType));
    }
}
