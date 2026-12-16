// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.util.geometry;

import java.math.BigDecimal;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.util.json.JSONNumber;
import ru.elementcraft.commons.__libraries__.h2.util.json.JSONArray;
import ru.elementcraft.commons.__libraries__.h2.util.json.JSONString;
import ru.elementcraft.commons.__libraries__.h2.util.json.JSONObject;
import ru.elementcraft.commons.__libraries__.h2.util.json.JSONNull;
import java.io.ByteArrayOutputStream;
import ru.elementcraft.commons.__libraries__.h2.util.json.JSONTarget;
import ru.elementcraft.commons.__libraries__.h2.util.json.JSONBytesSource;
import ru.elementcraft.commons.__libraries__.h2.util.json.JSONValueTarget;
import ru.elementcraft.commons.__libraries__.h2.util.json.JSONValue;
import ru.elementcraft.commons.__libraries__.h2.util.json.JSONByteArrayTarget;

public final class GeoJsonUtils
{
    static final String[] TYPES;
    
    public static byte[] ewkbToGeoJson(final byte[] array, final int n) {
        final JSONByteArrayTarget jsonByteArrayTarget = new JSONByteArrayTarget();
        EWKBUtils.parseEWKB(array, new GeoJsonTarget(jsonByteArrayTarget, n));
        return jsonByteArrayTarget.getResult();
    }
    
    public static byte[] geoJsonToEwkb(final byte[] array, final int n) {
        final JSONValue jsonValue = JSONBytesSource.parse(array, (JSONTarget<JSONValue>)new JSONValueTarget());
        final GeometryUtils.DimensionSystemTarget dimensionSystemTarget = new GeometryUtils.DimensionSystemTarget();
        parse(jsonValue, dimensionSystemTarget);
        final ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        final EWKBUtils.EWKBTarget ewkbTarget = new EWKBUtils.EWKBTarget(byteArrayOutputStream, dimensionSystemTarget.getDimensionSystem());
        ewkbTarget.init(n);
        parse(jsonValue, ewkbTarget);
        return byteArrayOutputStream.toByteArray();
    }
    
    private static void parse(final JSONValue jsonValue, final GeometryUtils.Target target) {
        if (jsonValue instanceof JSONNull) {
            target.startPoint();
            target.addCoordinate(Double.NaN, Double.NaN, Double.NaN, Double.NaN, 0, 1);
            target.endObject(1);
        }
        else {
            if (!(jsonValue instanceof JSONObject)) {
                throw new IllegalArgumentException();
            }
            final JSONObject jsonObject = (JSONObject)jsonValue;
            final JSONValue first = jsonObject.getFirst("type");
            if (!(first instanceof JSONString)) {
                throw new IllegalArgumentException();
            }
            final String string = ((JSONString)first).getString();
            switch (string) {
                case "Point": {
                    parse(jsonObject, target, 1);
                    break;
                }
                case "LineString": {
                    parse(jsonObject, target, 2);
                    break;
                }
                case "Polygon": {
                    parse(jsonObject, target, 3);
                    break;
                }
                case "MultiPoint": {
                    parse(jsonObject, target, 4);
                    break;
                }
                case "MultiLineString": {
                    parse(jsonObject, target, 5);
                    break;
                }
                case "MultiPolygon": {
                    parse(jsonObject, target, 6);
                    break;
                }
                case "GeometryCollection": {
                    parseGeometryCollection(jsonObject, target);
                    break;
                }
                default: {
                    throw new IllegalArgumentException();
                }
            }
        }
    }
    
    private static void parse(final JSONObject jsonObject, final GeometryUtils.Target target, final int n) {
        final JSONValue first = jsonObject.getFirst("coordinates");
        if (!(first instanceof JSONArray)) {
            throw new IllegalArgumentException();
        }
        final JSONArray jsonArray = (JSONArray)first;
        switch (n) {
            case 1: {
                target.startPoint();
                parseCoordinate(jsonArray, target, 0, 1);
                target.endObject(1);
                break;
            }
            case 2: {
                parseLineString(jsonArray, target);
                break;
            }
            case 3: {
                parsePolygon(jsonArray, target);
                break;
            }
            case 4: {
                final JSONValue[] array = jsonArray.getArray();
                final int length = array.length;
                target.startCollection(4, length);
                for (int i = 0; i < length; ++i) {
                    target.startPoint();
                    parseCoordinate(array[i], target, 0, 1);
                    target.endObject(1);
                    target.endCollectionItem(target, 4, i, length);
                }
                target.endObject(4);
                break;
            }
            case 5: {
                final JSONValue[] array2 = jsonArray.getArray();
                final int length2 = array2.length;
                target.startCollection(5, length2);
                for (int j = 0; j < length2; ++j) {
                    final JSONValue jsonValue = array2[j];
                    if (!(jsonValue instanceof JSONArray)) {
                        throw new IllegalArgumentException();
                    }
                    parseLineString((JSONArray)jsonValue, target);
                    target.endCollectionItem(target, 5, j, length2);
                }
                target.endObject(5);
                break;
            }
            case 6: {
                final JSONValue[] array3 = jsonArray.getArray();
                final int length3 = array3.length;
                target.startCollection(6, length3);
                for (int k = 0; k < length3; ++k) {
                    final JSONValue jsonValue2 = array3[k];
                    if (!(jsonValue2 instanceof JSONArray)) {
                        throw new IllegalArgumentException();
                    }
                    parsePolygon((JSONArray)jsonValue2, target);
                    target.endCollectionItem(target, 6, k, length3);
                }
                target.endObject(6);
                break;
            }
            default: {
                throw new IllegalArgumentException();
            }
        }
    }
    
    private static void parseGeometryCollection(final JSONObject jsonObject, final GeometryUtils.Target target) {
        final JSONValue first = jsonObject.getFirst("geometries");
        if (!(first instanceof JSONArray)) {
            throw new IllegalArgumentException();
        }
        final JSONValue[] array = ((JSONArray)first).getArray();
        final int length = array.length;
        target.startCollection(7, length);
        for (int i = 0; i < length; ++i) {
            parse(array[i], target);
            target.endCollectionItem(target, 7, i, length);
        }
        target.endObject(7);
    }
    
    private static void parseLineString(final JSONArray jsonArray, final GeometryUtils.Target target) {
        final JSONValue[] array = jsonArray.getArray();
        final int length = array.length;
        target.startLineString(length);
        for (int i = 0; i < length; ++i) {
            parseCoordinate(array[i], target, i, length);
        }
        target.endObject(2);
    }
    
    private static void parsePolygon(final JSONArray jsonArray, final GeometryUtils.Target target) {
        final JSONValue[] array = jsonArray.getArray();
        final int length = array.length;
        if (length == 0) {
            target.startPolygon(0, 0);
        }
        else {
            final JSONValue jsonValue = array[0];
            if (!(jsonValue instanceof JSONArray)) {
                throw new IllegalArgumentException();
            }
            final JSONValue[] array2 = ((JSONArray)jsonValue).getArray();
            target.startPolygon(length - 1, array2.length);
            parseRing(array2, target);
            for (int i = 1; i < length; ++i) {
                final JSONValue jsonValue2 = array[i];
                if (!(jsonValue2 instanceof JSONArray)) {
                    throw new IllegalArgumentException();
                }
                final JSONValue[] array3 = ((JSONArray)jsonValue2).getArray();
                target.startPolygonInner(array3.length);
                parseRing(array3, target);
            }
            target.endNonEmptyPolygon();
        }
        target.endObject(3);
    }
    
    private static void parseRing(final JSONValue[] array, final GeometryUtils.Target target) {
        for (int length = array.length, i = 0; i < length; ++i) {
            parseCoordinate(array[i], target, i, length);
        }
    }
    
    private static void parseCoordinate(final JSONValue jsonValue, final GeometryUtils.Target target, final int n, final int n2) {
        if (jsonValue instanceof JSONNull) {
            target.addCoordinate(Double.NaN, Double.NaN, Double.NaN, Double.NaN, 0, 1);
            return;
        }
        if (!(jsonValue instanceof JSONArray)) {
            throw new IllegalArgumentException();
        }
        final JSONValue[] array = ((JSONArray)jsonValue).getArray();
        if (array.length < 2) {
            throw new IllegalArgumentException();
        }
        target.addCoordinate(readCoordinate(array, 0), readCoordinate(array, 1), readCoordinate(array, 2), readCoordinate(array, 3), n, n2);
    }
    
    private static double readCoordinate(final JSONValue[] array, final int n) {
        if (n >= array.length) {
            return Double.NaN;
        }
        final JSONValue jsonValue = array[n];
        if (!(jsonValue instanceof JSONNumber)) {
            throw new IllegalArgumentException();
        }
        return ((JSONNumber)jsonValue).getBigDecimal().doubleValue();
    }
    
    private GeoJsonUtils() {
    }
    
    static {
        TYPES = new String[] { "Point", "LineString", "Polygon", "MultiPoint", "MultiLineString", "MultiPolygon", "GeometryCollection" };
    }
    
    public static final class GeoJsonTarget extends GeometryUtils.Target
    {
        private final JSONByteArrayTarget output;
        private final int dimensionSystem;
        private int type;
        private boolean inMulti;
        private boolean inMultiLine;
        private boolean wasEmpty;
        
        public GeoJsonTarget(final JSONByteArrayTarget output, final int dimensionSystem) {
            if (dimensionSystem == 2) {
                throw DbException.get(22018, "M (XYM) dimension system is not supported in GeoJson");
            }
            this.output = output;
            this.dimensionSystem = dimensionSystem;
        }
        
        @Override
        protected void startPoint() {
            this.type = 1;
            this.wasEmpty = false;
        }
        
        @Override
        protected void startLineString(final int n) {
            this.writeHeader(2);
            if (n == 0) {
                this.output.endArray();
            }
        }
        
        @Override
        protected void startPolygon(final int n, final int n2) {
            this.writeHeader(3);
            if (n2 == 0) {
                this.output.endArray();
            }
            else {
                this.output.startArray();
            }
        }
        
        @Override
        protected void startPolygonInner(final int n) {
            this.output.startArray();
            if (n == 0) {
                this.output.endArray();
            }
        }
        
        @Override
        protected void endNonEmptyPolygon() {
            this.output.endArray();
        }
        
        @Override
        protected void startCollection(final int n, final int n2) {
            this.writeHeader(n);
            if (n != 7) {
                this.inMulti = true;
                if (n == 5 || n == 6) {
                    this.inMultiLine = true;
                }
            }
        }
        
        @Override
        protected GeometryUtils.Target startCollectionItem(final int n, final int n2) {
            if (this.inMultiLine) {
                this.output.startArray();
            }
            return this;
        }
        
        @Override
        protected void endObject(final int n) {
            switch (n) {
                case 4:
                case 5:
                case 6: {
                    final boolean b = false;
                    this.inMulti = b;
                    this.inMultiLine = b;
                }
                case 7: {
                    this.output.endArray();
                    break;
                }
            }
            if (!this.inMulti && !this.wasEmpty) {
                this.output.endObject();
            }
        }
        
        private void writeHeader(final int type) {
            this.type = type;
            this.wasEmpty = false;
            if (!this.inMulti) {
                this.writeStartObject(type);
            }
        }
        
        @Override
        protected void addCoordinate(final double v, final double v2, final double v3, final double v4, final int n, final int n2) {
            if (this.type == 1) {
                if (Double.isNaN(v) && Double.isNaN(v2) && Double.isNaN(v3) && Double.isNaN(v4)) {
                    this.wasEmpty = true;
                    this.output.valueNull();
                    return;
                }
                if (!this.inMulti) {
                    this.writeStartObject(1);
                }
            }
            this.output.startArray();
            this.writeDouble(v);
            this.writeDouble(v2);
            if ((this.dimensionSystem & 0x1) != 0x0) {
                this.writeDouble(v3);
            }
            if ((this.dimensionSystem & 0x2) != 0x0) {
                this.writeDouble(v4);
            }
            this.output.endArray();
            if (this.type != 1 && n + 1 == n2) {
                this.output.endArray();
            }
        }
        
        private void writeStartObject(final int n) {
            this.output.startObject();
            this.output.member("type");
            this.output.valueString(GeoJsonUtils.TYPES[n - 1]);
            this.output.member((n != 7) ? "coordinates" : "geometries");
            if (n != 1) {
                this.output.startArray();
            }
        }
        
        private void writeDouble(final double n) {
            this.output.valueNumber(BigDecimal.valueOf(GeometryUtils.checkFinite(n)).stripTrailingZeros());
        }
    }
}
