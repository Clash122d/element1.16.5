// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.util.geometry;

import org.locationtech.jts.geom.LinearRing;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import org.locationtech.jts.geom.CoordinateSequenceFactory;
import org.locationtech.jts.geom.impl.CoordinateArraySequenceFactory;
import org.locationtech.jts.geom.impl.PackedCoordinateSequenceFactory;
import org.locationtech.jts.geom.PrecisionModel;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.CoordinateSequence;
import org.locationtech.jts.geom.MultiPolygon;
import org.locationtech.jts.geom.MultiLineString;
import org.locationtech.jts.geom.MultiPoint;
import org.locationtech.jts.geom.GeometryCollection;
import org.locationtech.jts.geom.Polygon;
import org.locationtech.jts.geom.LineString;
import org.locationtech.jts.geom.Point;
import java.io.ByteArrayOutputStream;
import org.locationtech.jts.geom.Geometry;

public final class JTSUtils
{
    public static Geometry ewkb2geometry(final byte[] array) {
        return ewkb2geometry(array, EWKBUtils.getDimensionSystem(array));
    }
    
    public static Geometry ewkb2geometry(final byte[] array, final int n) {
        final GeometryTarget geometryTarget = new GeometryTarget(n);
        EWKBUtils.parseEWKB(array, geometryTarget);
        return geometryTarget.getGeometry();
    }
    
    public static byte[] geometry2ewkb(final Geometry geometry) {
        return geometry2ewkb(geometry, getDimensionSystem(geometry));
    }
    
    public static byte[] geometry2ewkb(final Geometry geometry, final int n) {
        final ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        parseGeometry(geometry, new EWKBUtils.EWKBTarget(byteArrayOutputStream, n));
        return byteArrayOutputStream.toByteArray();
    }
    
    public static void parseGeometry(final Geometry geometry, final GeometryUtils.Target target) {
        parseGeometry(geometry, target, 0);
    }
    
    private static void parseGeometry(final Geometry geometry, final GeometryUtils.Target target, final int n) {
        if (n == 0) {
            target.init(geometry.getSRID());
        }
        if (geometry instanceof Point) {
            if (n != 0 && n != 4 && n != 7) {
                throw new IllegalArgumentException();
            }
            target.startPoint();
            final Point point = (Point)geometry;
            if (point.isEmpty()) {
                target.addCoordinate(Double.NaN, Double.NaN, Double.NaN, Double.NaN, 0, 1);
            }
            else {
                addCoordinate(point.getCoordinateSequence(), target, 0, 1);
            }
            target.endObject(1);
        }
        else if (geometry instanceof LineString) {
            if (n != 0 && n != 5 && n != 7) {
                throw new IllegalArgumentException();
            }
            final CoordinateSequence coordinateSequence = ((LineString)geometry).getCoordinateSequence();
            final int size = coordinateSequence.size();
            if (size == 1) {
                throw new IllegalArgumentException();
            }
            target.startLineString(size);
            for (int i = 0; i < size; ++i) {
                addCoordinate(coordinateSequence, target, i, size);
            }
            target.endObject(2);
        }
        else if (geometry instanceof Polygon) {
            if (n != 0 && n != 6 && n != 7) {
                throw new IllegalArgumentException();
            }
            final Polygon polygon = (Polygon)geometry;
            final int numInteriorRing = polygon.getNumInteriorRing();
            final CoordinateSequence coordinateSequence2 = polygon.getExteriorRing().getCoordinateSequence();
            final int size2 = coordinateSequence2.size();
            if (size2 >= 1 && size2 <= 3) {
                throw new IllegalArgumentException();
            }
            if (size2 == 0 && numInteriorRing > 0) {
                throw new IllegalArgumentException();
            }
            target.startPolygon(numInteriorRing, size2);
            if (size2 > 0) {
                addRing(coordinateSequence2, target, size2);
                for (int j = 0; j < numInteriorRing; ++j) {
                    final CoordinateSequence coordinateSequence3 = polygon.getInteriorRingN(j).getCoordinateSequence();
                    final int size3 = coordinateSequence3.size();
                    if (size3 >= 1 && size3 <= 3) {
                        throw new IllegalArgumentException();
                    }
                    target.startPolygonInner(size3);
                    addRing(coordinateSequence3, target, size3);
                }
                target.endNonEmptyPolygon();
            }
            target.endObject(3);
        }
        else {
            if (!(geometry instanceof GeometryCollection)) {
                throw new IllegalArgumentException();
            }
            if (n != 0 && n != 7) {
                throw new IllegalArgumentException();
            }
            final GeometryCollection collection = (GeometryCollection)geometry;
            int n2;
            if (collection instanceof MultiPoint) {
                n2 = 4;
            }
            else if (collection instanceof MultiLineString) {
                n2 = 5;
            }
            else if (collection instanceof MultiPolygon) {
                n2 = 6;
            }
            else {
                n2 = 7;
            }
            final int numGeometries = collection.getNumGeometries();
            target.startCollection(n2, numGeometries);
            for (int k = 0; k < numGeometries; ++k) {
                final GeometryUtils.Target startCollectionItem = target.startCollectionItem(k, numGeometries);
                parseGeometry(collection.getGeometryN(k), startCollectionItem, n2);
                target.endCollectionItem(startCollectionItem, n2, k, numGeometries);
            }
            target.endObject(n2);
        }
    }
    
    private static void addRing(final CoordinateSequence coordinateSequence, final GeometryUtils.Target target, final int n) {
        if (n >= 4) {
            final double canonicalDouble = GeometryUtils.toCanonicalDouble(coordinateSequence.getX(0));
            final double canonicalDouble2 = GeometryUtils.toCanonicalDouble(coordinateSequence.getY(0));
            addCoordinate(coordinateSequence, target, 0, n, canonicalDouble, canonicalDouble2);
            for (int i = 1; i < n - 1; ++i) {
                addCoordinate(coordinateSequence, target, i, n);
            }
            final double canonicalDouble3 = GeometryUtils.toCanonicalDouble(coordinateSequence.getX(n - 1));
            final double canonicalDouble4 = GeometryUtils.toCanonicalDouble(coordinateSequence.getY(n - 1));
            if (canonicalDouble != canonicalDouble3 || canonicalDouble2 != canonicalDouble4) {
                throw new IllegalArgumentException();
            }
            addCoordinate(coordinateSequence, target, n - 1, n, canonicalDouble3, canonicalDouble4);
        }
    }
    
    private static void addCoordinate(final CoordinateSequence coordinateSequence, final GeometryUtils.Target target, final int n, final int n2) {
        addCoordinate(coordinateSequence, target, n, n2, GeometryUtils.toCanonicalDouble(coordinateSequence.getX(n)), GeometryUtils.toCanonicalDouble(coordinateSequence.getY(n)));
    }
    
    private static void addCoordinate(final CoordinateSequence coordinateSequence, final GeometryUtils.Target target, final int n, final int n2, final double n3, final double n4) {
        target.addCoordinate(n3, n4, GeometryUtils.toCanonicalDouble(coordinateSequence.getZ(n)), GeometryUtils.toCanonicalDouble(coordinateSequence.getM(n)), n, n2);
    }
    
    public static int getDimensionSystem(final Geometry geometry) {
        final int dimensionSystem1 = getDimensionSystem1(geometry);
        return (dimensionSystem1 >= 0) ? dimensionSystem1 : false;
    }
    
    private static int getDimensionSystem1(final Geometry geometry) {
        int n;
        if (geometry instanceof Point) {
            n = getDimensionSystemFromSequence(((Point)geometry).getCoordinateSequence());
        }
        else if (geometry instanceof LineString) {
            n = getDimensionSystemFromSequence(((LineString)geometry).getCoordinateSequence());
        }
        else if (geometry instanceof Polygon) {
            n = getDimensionSystemFromSequence(((Polygon)geometry).getExteriorRing().getCoordinateSequence());
        }
        else {
            if (!(geometry instanceof GeometryCollection)) {
                throw new IllegalArgumentException();
            }
            n = -1;
            final GeometryCollection collection = (GeometryCollection)geometry;
            for (int i = 0; i < collection.getNumGeometries(); ++i) {
                n = getDimensionSystem1(collection.getGeometryN(i));
                if (n >= 0) {
                    break;
                }
            }
        }
        return n;
    }
    
    private static int getDimensionSystemFromSequence(final CoordinateSequence coordinateSequence) {
        final int size = coordinateSequence.size();
        if (size > 0) {
            for (int i = 0; i < size; ++i) {
                final int dimensionSystemFromCoordinate = getDimensionSystemFromCoordinate(coordinateSequence, i);
                if (dimensionSystemFromCoordinate >= 0) {
                    return dimensionSystemFromCoordinate;
                }
            }
        }
        return (coordinateSequence.hasZ() ? 1 : 0) | (coordinateSequence.hasM() ? 2 : 0);
    }
    
    private static int getDimensionSystemFromCoordinate(final CoordinateSequence coordinateSequence, final int n) {
        if (Double.isNaN(coordinateSequence.getX(n))) {
            return -1;
        }
        return (Double.isNaN(coordinateSequence.getZ(n)) ? 0 : 1) | (Double.isNaN(coordinateSequence.getM(n)) ? 0 : 2);
    }
    
    private JTSUtils() {
    }
    
    public static final class GeometryTarget extends GeometryUtils.Target
    {
        private final int dimensionSystem;
        private GeometryFactory factory;
        private int type;
        private CoordinateSequence coordinates;
        private CoordinateSequence[] innerCoordinates;
        private int innerOffset;
        private Geometry[] subgeometries;
        
        public GeometryTarget(final int dimensionSystem) {
            this.dimensionSystem = dimensionSystem;
        }
        
        private GeometryTarget(final int dimensionSystem, final GeometryFactory factory) {
            this.dimensionSystem = dimensionSystem;
            this.factory = factory;
        }
        
        @Override
        protected void init(final int n) {
            this.factory = new GeometryFactory(new PrecisionModel(), n, (CoordinateSequenceFactory)(((this.dimensionSystem & 0x2) != 0x0) ? PackedCoordinateSequenceFactory.DOUBLE_FACTORY : CoordinateArraySequenceFactory.instance()));
        }
        
        @Override
        protected void startPoint() {
            this.initCoordinates(this.type = 1);
            this.innerOffset = -1;
        }
        
        @Override
        protected void startLineString(final int n) {
            this.type = 2;
            this.initCoordinates(n);
            this.innerOffset = -1;
        }
        
        @Override
        protected void startPolygon(final int n, final int n2) {
            this.type = 3;
            this.initCoordinates(n2);
            this.innerCoordinates = new CoordinateSequence[n];
            this.innerOffset = -1;
        }
        
        @Override
        protected void startPolygonInner(final int n) {
            this.innerCoordinates[++this.innerOffset] = this.createCoordinates(n);
        }
        
        @Override
        protected void startCollection(final int type, final int n) {
            switch (this.type = type) {
                case 4: {
                    this.subgeometries = (Geometry[])new Point[n];
                    break;
                }
                case 5: {
                    this.subgeometries = (Geometry[])new LineString[n];
                    break;
                }
                case 6: {
                    this.subgeometries = (Geometry[])new Polygon[n];
                    break;
                }
                case 7: {
                    this.subgeometries = new Geometry[n];
                    break;
                }
                default: {
                    throw new IllegalArgumentException();
                }
            }
        }
        
        @Override
        protected GeometryUtils.Target startCollectionItem(final int n, final int n2) {
            return new GeometryTarget(this.dimensionSystem, this.factory);
        }
        
        @Override
        protected void endCollectionItem(final GeometryUtils.Target target, final int n, final int n2, final int n3) {
            this.subgeometries[n2] = ((GeometryTarget)target).getGeometry();
        }
        
        private void initCoordinates(final int n) {
            this.coordinates = this.createCoordinates(n);
        }
        
        private CoordinateSequence createCoordinates(final int n) {
            int n2 = 0;
            int n3 = 0;
            switch (this.dimensionSystem) {
                case 0: {
                    n2 = 2;
                    n3 = 0;
                    break;
                }
                case 1: {
                    n2 = 3;
                    n3 = 0;
                    break;
                }
                case 2: {
                    n2 = 3;
                    n3 = 1;
                    break;
                }
                case 3: {
                    n2 = 4;
                    n3 = 1;
                    break;
                }
                default: {
                    throw DbException.getInternalError();
                }
            }
            return this.factory.getCoordinateSequenceFactory().create(n, n2, n3);
        }
        
        @Override
        protected void addCoordinate(final double v, final double v2, final double v3, final double v4, final int n, final int n2) {
            if (this.type == 1 && Double.isNaN(v) && Double.isNaN(v2) && Double.isNaN(v3) && Double.isNaN(v4)) {
                this.coordinates = this.createCoordinates(0);
                return;
            }
            final CoordinateSequence coordinateSequence = (this.innerOffset < 0) ? this.coordinates : this.innerCoordinates[this.innerOffset];
            coordinateSequence.setOrdinate(n, 0, GeometryUtils.checkFinite(v));
            coordinateSequence.setOrdinate(n, 1, GeometryUtils.checkFinite(v2));
            switch (this.dimensionSystem) {
                case 3: {
                    coordinateSequence.setOrdinate(n, 3, GeometryUtils.checkFinite(v4));
                }
                case 1: {
                    coordinateSequence.setOrdinate(n, 2, GeometryUtils.checkFinite(v3));
                    break;
                }
                case 2: {
                    coordinateSequence.setOrdinate(n, 2, GeometryUtils.checkFinite(v4));
                    break;
                }
            }
        }
        
        Geometry getGeometry() {
            switch (this.type) {
                case 1: {
                    return (Geometry)new Point(this.coordinates, this.factory);
                }
                case 2: {
                    return (Geometry)new LineString(this.coordinates, this.factory);
                }
                case 3: {
                    final LinearRing linearRing = new LinearRing(this.coordinates, this.factory);
                    final int length = this.innerCoordinates.length;
                    final LinearRing[] array = new LinearRing[length];
                    for (int i = 0; i < length; ++i) {
                        array[i] = new LinearRing(this.innerCoordinates[i], this.factory);
                    }
                    return (Geometry)new Polygon(linearRing, array, this.factory);
                }
                case 4: {
                    return (Geometry)new MultiPoint((Point[])this.subgeometries, this.factory);
                }
                case 5: {
                    return (Geometry)new MultiLineString((LineString[])this.subgeometries, this.factory);
                }
                case 6: {
                    return (Geometry)new MultiPolygon((Polygon[])this.subgeometries, this.factory);
                }
                case 7: {
                    return (Geometry)new GeometryCollection(this.subgeometries, this.factory);
                }
                default: {
                    throw new IllegalStateException();
                }
            }
        }
    }
}
