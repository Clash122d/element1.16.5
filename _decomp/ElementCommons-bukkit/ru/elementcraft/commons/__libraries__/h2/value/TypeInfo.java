// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.value;

import ru.elementcraft.commons.__libraries__.h2.api.IntervalQualifier;
import java.util.Iterator;
import java.util.Set;
import java.util.Map;
import java.util.LinkedHashMap;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;

public class TypeInfo extends ExtTypeInfo implements Typed
{
    public static final TypeInfo TYPE_UNKNOWN;
    public static final TypeInfo TYPE_NULL;
    public static final TypeInfo TYPE_CHAR;
    public static final TypeInfo TYPE_VARCHAR;
    public static final TypeInfo TYPE_VARCHAR_IGNORECASE;
    public static final TypeInfo TYPE_CLOB;
    public static final TypeInfo TYPE_BINARY;
    public static final TypeInfo TYPE_VARBINARY;
    public static final TypeInfo TYPE_BLOB;
    public static final TypeInfo TYPE_BOOLEAN;
    public static final TypeInfo TYPE_TINYINT;
    public static final TypeInfo TYPE_SMALLINT;
    public static final TypeInfo TYPE_INTEGER;
    public static final TypeInfo TYPE_BIGINT;
    public static final TypeInfo TYPE_NUMERIC_SCALE_0;
    public static final TypeInfo TYPE_NUMERIC_BIGINT;
    public static final TypeInfo TYPE_NUMERIC_FLOATING_POINT;
    public static final TypeInfo TYPE_REAL;
    public static final TypeInfo TYPE_DOUBLE;
    public static final TypeInfo TYPE_DECFLOAT;
    public static final TypeInfo TYPE_DECFLOAT_BIGINT;
    public static final TypeInfo TYPE_DATE;
    public static final TypeInfo TYPE_TIME;
    public static final TypeInfo TYPE_TIME_TZ;
    public static final TypeInfo TYPE_TIMESTAMP;
    public static final TypeInfo TYPE_TIMESTAMP_TZ;
    public static final TypeInfo TYPE_INTERVAL_DAY;
    public static final TypeInfo TYPE_INTERVAL_YEAR_TO_MONTH;
    public static final TypeInfo TYPE_INTERVAL_DAY_TO_SECOND;
    public static final TypeInfo TYPE_INTERVAL_HOUR_TO_SECOND;
    public static final TypeInfo TYPE_JAVA_OBJECT;
    public static final TypeInfo TYPE_ENUM_UNDEFINED;
    public static final TypeInfo TYPE_GEOMETRY;
    public static final TypeInfo TYPE_JSON;
    public static final TypeInfo TYPE_UUID;
    public static final TypeInfo TYPE_ARRAY_UNKNOWN;
    public static final TypeInfo TYPE_ROW_EMPTY;
    private static final TypeInfo[] TYPE_INFOS_BY_VALUE_TYPE;
    private final int valueType;
    private final long precision;
    private final int scale;
    private final ExtTypeInfo extTypeInfo;
    
    public static TypeInfo getTypeInfo(final int n) {
        if (n == -1) {
            throw DbException.get(50004, "?");
        }
        if (n >= 0 && n < 42) {
            final TypeInfo typeInfo = TypeInfo.TYPE_INFOS_BY_VALUE_TYPE[n];
            if (typeInfo != null) {
                return typeInfo;
            }
        }
        return TypeInfo.TYPE_NULL;
    }
    
    public static TypeInfo getTypeInfo(final int n, long n2, int n3, final ExtTypeInfo extTypeInfo) {
        switch (n) {
            case 0:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 17:
            case 39: {
                return TypeInfo.TYPE_INFOS_BY_VALUE_TYPE[n];
            }
            case -1: {
                return TypeInfo.TYPE_UNKNOWN;
            }
            case 1: {
                if (n2 < 1L) {
                    return TypeInfo.TYPE_CHAR;
                }
                if (n2 > 1000000000L) {
                    n2 = 1000000000L;
                }
                return new TypeInfo(1, n2);
            }
            case 2: {
                if (n2 < 1L || n2 >= 1000000000L) {
                    if (n2 != 0L) {
                        return TypeInfo.TYPE_VARCHAR;
                    }
                    n2 = 1L;
                }
                return new TypeInfo(2, n2);
            }
            case 3: {
                if (n2 < 1L) {
                    return TypeInfo.TYPE_CLOB;
                }
                return new TypeInfo(3, n2);
            }
            case 4: {
                if (n2 < 1L || n2 >= 1000000000L) {
                    if (n2 != 0L) {
                        return TypeInfo.TYPE_VARCHAR_IGNORECASE;
                    }
                    n2 = 1L;
                }
                return new TypeInfo(4, n2);
            }
            case 5: {
                if (n2 < 1L) {
                    return TypeInfo.TYPE_BINARY;
                }
                if (n2 > 1000000000L) {
                    n2 = 1000000000L;
                }
                return new TypeInfo(5, n2);
            }
            case 6: {
                if (n2 < 1L || n2 >= 1000000000L) {
                    if (n2 != 0L) {
                        return TypeInfo.TYPE_VARBINARY;
                    }
                    n2 = 1L;
                }
                return new TypeInfo(6, n2);
            }
            case 7: {
                if (n2 < 1L) {
                    return TypeInfo.TYPE_BLOB;
                }
                return new TypeInfo(7, n2);
            }
            case 13: {
                if (n2 < 1L) {
                    n2 = -1L;
                }
                else if (n2 > 100000L) {
                    n2 = 100000L;
                }
                if (n3 < 0) {
                    n3 = -1;
                }
                else if (n3 > 100000) {
                    n3 = 100000;
                }
                return new TypeInfo(13, n2, n3, (extTypeInfo instanceof ExtTypeInfoNumeric) ? extTypeInfo : null);
            }
            case 14: {
                if (n2 >= 1L && n2 <= 24L) {
                    return new TypeInfo(14, n2, -1, extTypeInfo);
                }
                return TypeInfo.TYPE_REAL;
            }
            case 15: {
                if (n2 == 0L || (n2 >= 25L && n2 <= 53L)) {
                    return new TypeInfo(15, n2, -1, extTypeInfo);
                }
                return TypeInfo.TYPE_DOUBLE;
            }
            case 16: {
                if (n2 < 1L) {
                    n2 = -1L;
                }
                else if (n2 >= 100000L) {
                    return TypeInfo.TYPE_DECFLOAT;
                }
                return new TypeInfo(16, n2, -1, null);
            }
            case 18: {
                if (n3 < 0) {
                    n3 = -1;
                }
                else if (n3 >= 9) {
                    return TypeInfo.TYPE_TIME;
                }
                return new TypeInfo(18, n3);
            }
            case 19: {
                if (n3 < 0) {
                    n3 = -1;
                }
                else if (n3 >= 9) {
                    return TypeInfo.TYPE_TIME_TZ;
                }
                return new TypeInfo(19, n3);
            }
            case 20: {
                if (n3 < 0) {
                    n3 = -1;
                }
                else if (n3 >= 9) {
                    return TypeInfo.TYPE_TIMESTAMP;
                }
                return new TypeInfo(20, n3);
            }
            case 21: {
                if (n3 < 0) {
                    n3 = -1;
                }
                else if (n3 >= 9) {
                    return TypeInfo.TYPE_TIMESTAMP_TZ;
                }
                return new TypeInfo(21, n3);
            }
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 28:
            case 29:
            case 30:
            case 32: {
                if (n2 < 1L) {
                    n2 = -1L;
                }
                else if (n2 > 18L) {
                    n2 = 18L;
                }
                return new TypeInfo(n, n2);
            }
            case 27:
            case 31:
            case 33:
            case 34: {
                if (n2 < 1L) {
                    n2 = -1L;
                }
                else if (n2 > 18L) {
                    n2 = 18L;
                }
                if (n3 < 0) {
                    n3 = -1;
                }
                else if (n3 > 9) {
                    n3 = 9;
                }
                return new TypeInfo(n, n2, n3, null);
            }
            case 35: {
                if (n2 < 1L) {
                    return TypeInfo.TYPE_JAVA_OBJECT;
                }
                if (n2 > 1000000000L) {
                    n2 = 1000000000L;
                }
                return new TypeInfo(35, n2);
            }
            case 36: {
                if (extTypeInfo instanceof ExtTypeInfoEnum) {
                    return ((ExtTypeInfoEnum)extTypeInfo).getType();
                }
                return TypeInfo.TYPE_ENUM_UNDEFINED;
            }
            case 37: {
                if (extTypeInfo instanceof ExtTypeInfoGeometry) {
                    return new TypeInfo(37, -1L, -1, extTypeInfo);
                }
                return TypeInfo.TYPE_GEOMETRY;
            }
            case 38: {
                if (n2 < 1L) {
                    return TypeInfo.TYPE_JSON;
                }
                if (n2 > 1000000000L) {
                    n2 = 1000000000L;
                }
                return new TypeInfo(38, n2);
            }
            case 40: {
                if (!(extTypeInfo instanceof TypeInfo)) {
                    throw new IllegalArgumentException();
                }
                if (n2 < 0L || n2 >= 65536L) {
                    n2 = -1L;
                }
                return new TypeInfo(40, n2, -1, extTypeInfo);
            }
            case 41: {
                if (!(extTypeInfo instanceof ExtTypeInfoRow)) {
                    throw new IllegalArgumentException();
                }
                return new TypeInfo(41, -1L, -1, extTypeInfo);
            }
            default: {
                return TypeInfo.TYPE_NULL;
            }
        }
    }
    
    public static TypeInfo getHigherType(final Typed[] array) {
        final int length = array.length;
        TypeInfo typeInfo;
        if (length == 0) {
            typeInfo = TypeInfo.TYPE_NULL;
        }
        else {
            typeInfo = array[0].getType();
            boolean b = false;
            boolean b2 = false;
            switch (typeInfo.getValueType()) {
                case -1: {
                    b = true;
                    break;
                }
                case 0: {
                    b2 = true;
                    break;
                }
            }
            for (int i = 1; i < length; ++i) {
                final TypeInfo type = array[i].getType();
                switch (type.getValueType()) {
                    case -1: {
                        b = true;
                        break;
                    }
                    case 0: {
                        b2 = true;
                        break;
                    }
                    default: {
                        typeInfo = getHigherType(typeInfo, type);
                        break;
                    }
                }
            }
            if (typeInfo.getValueType() <= 0 && b) {
                throw DbException.get(50004, b2 ? "NULL, ?" : "?");
            }
        }
        return typeInfo;
    }
    
    public static TypeInfo getHigherType(TypeInfo numericType, TypeInfo numericType2) {
        int valueType = numericType.getValueType();
        int valueType2 = numericType2.getValueType();
        int higherOrderKnown;
        if (valueType == valueType2) {
            if (valueType == -1) {
                throw DbException.get(50004, "?, ?");
            }
            higherOrderKnown = valueType;
        }
        else {
            if (valueType < valueType2) {
                final int n = valueType;
                valueType = valueType2;
                valueType2 = n;
                final TypeInfo typeInfo = numericType;
                numericType = numericType2;
                numericType2 = typeInfo;
            }
            if (valueType == -1) {
                if (valueType2 == 0) {
                    throw DbException.get(50004, "?, NULL");
                }
                return numericType2;
            }
            else if (valueType2 == -1) {
                if (valueType == 0) {
                    throw DbException.get(50004, "NULL, ?");
                }
                return numericType;
            }
            else {
                if (valueType2 == 0) {
                    return numericType;
                }
                higherOrderKnown = Value.getHigherOrderKnown(valueType, valueType2);
            }
        }
        long max = 0L;
        switch (higherOrderKnown) {
            case 13: {
                numericType = numericType.toNumericType();
                numericType2 = numericType2.toNumericType();
                long precision = numericType.getPrecision();
                long precision2 = numericType2.getPrecision();
                final int scale = numericType.getScale();
                final int scale2 = numericType2.getScale();
                int n2;
                if (scale < scale2) {
                    precision += scale2 - scale;
                    n2 = scale2;
                }
                else {
                    precision2 += scale - scale2;
                    n2 = scale;
                }
                return getTypeInfo(13, Math.max(precision, precision2), n2, null);
            }
            case 14:
            case 15: {
                max = -1L;
                break;
            }
            case 37: {
                return getHigherGeometry(numericType, numericType2);
            }
            case 40: {
                return getHigherArray(numericType, numericType2, dimensions(numericType), dimensions(numericType2));
            }
            case 41: {
                return getHigherRow(numericType, numericType2);
            }
            default: {
                max = Math.max(numericType.getPrecision(), numericType2.getPrecision());
                break;
            }
        }
        final ExtTypeInfo extTypeInfo = numericType.extTypeInfo;
        return getTypeInfo(higherOrderKnown, max, Math.max(numericType.getScale(), numericType2.getScale()), (higherOrderKnown == valueType && extTypeInfo != null) ? extTypeInfo : ((higherOrderKnown == valueType2) ? numericType2.extTypeInfo : null));
    }
    
    private static TypeInfo getHigherGeometry(final TypeInfo typeInfo, final TypeInfo typeInfo2) {
        final ExtTypeInfo extTypeInfo = typeInfo.getExtTypeInfo();
        final ExtTypeInfo extTypeInfo2 = typeInfo2.getExtTypeInfo();
        if (extTypeInfo instanceof ExtTypeInfoGeometry) {
            if (extTypeInfo2 instanceof ExtTypeInfoGeometry) {
                final ExtTypeInfoGeometry extTypeInfoGeometry = (ExtTypeInfoGeometry)extTypeInfo;
                final ExtTypeInfoGeometry extTypeInfoGeometry2 = (ExtTypeInfoGeometry)extTypeInfo2;
                int type = extTypeInfoGeometry.getType();
                Integer srid = extTypeInfoGeometry.getSrid();
                final int type2 = extTypeInfoGeometry2.getType();
                final Integer srid2 = extTypeInfoGeometry2.getSrid();
                if (Objects.equals(srid, srid2)) {
                    if (type == type2) {
                        return typeInfo;
                    }
                    if (srid == null) {
                        return TypeInfo.TYPE_GEOMETRY;
                    }
                    type = 0;
                }
                else {
                    if (srid != null && srid2 != null) {
                        throw DbException.get(90110, typeInfo.getTraceSQL(), typeInfo2.getTraceSQL());
                    }
                    if (type == 0 || type != type2) {
                        return TypeInfo.TYPE_GEOMETRY;
                    }
                    srid = null;
                }
                return new TypeInfo(37, -1L, -1, new ExtTypeInfoGeometry(type, srid));
            }
            return (typeInfo2.getValueType() == 37) ? TypeInfo.TYPE_GEOMETRY : typeInfo;
        }
        else {
            if (extTypeInfo2 instanceof ExtTypeInfoGeometry) {
                return (typeInfo.getValueType() == 37) ? TypeInfo.TYPE_GEOMETRY : typeInfo2;
            }
            return TypeInfo.TYPE_GEOMETRY;
        }
    }
    
    private static int dimensions(TypeInfo typeInfo) {
        int n;
        for (n = 0; typeInfo.getValueType() == 40; typeInfo = (TypeInfo)typeInfo.extTypeInfo, ++n) {}
        return n;
    }
    
    private static TypeInfo getHigherArray(TypeInfo typeInfo, TypeInfo typeInfo2, int n, int n2) {
        long n3;
        if (n > n2) {
            --n;
            n3 = Math.max(typeInfo.getPrecision(), 1L);
            typeInfo = (TypeInfo)typeInfo.extTypeInfo;
        }
        else if (n < n2) {
            --n2;
            n3 = Math.max(1L, typeInfo2.getPrecision());
            typeInfo2 = (TypeInfo)typeInfo2.extTypeInfo;
        }
        else {
            if (n <= 0) {
                return getHigherType(typeInfo, typeInfo2);
            }
            --n;
            --n2;
            n3 = Math.max(typeInfo.getPrecision(), typeInfo2.getPrecision());
            typeInfo = (TypeInfo)typeInfo.extTypeInfo;
            typeInfo2 = (TypeInfo)typeInfo2.extTypeInfo;
        }
        return getTypeInfo(40, n3, 0, getHigherArray(typeInfo, typeInfo2, n, n2));
    }
    
    private static TypeInfo getHigherRow(TypeInfo typeToRow, TypeInfo typeToRow2) {
        if (typeToRow.getValueType() != 41) {
            typeToRow = typeToRow(typeToRow);
        }
        if (typeToRow2.getValueType() != 41) {
            typeToRow2 = typeToRow(typeToRow2);
        }
        final ExtTypeInfoRow extTypeInfoRow = (ExtTypeInfoRow)typeToRow.getExtTypeInfo();
        final ExtTypeInfoRow extTypeInfoRow2 = (ExtTypeInfoRow)typeToRow2.getExtTypeInfo();
        if (extTypeInfoRow.equals(extTypeInfoRow2)) {
            return typeToRow;
        }
        final Set<Map.Entry<String, TypeInfo>> fields = extTypeInfoRow.getFields();
        final Set<Map.Entry<String, TypeInfo>> fields2 = extTypeInfoRow2.getFields();
        final int size = fields.size();
        if (fields2.size() != size) {
            throw DbException.get(21002);
        }
        final LinkedHashMap linkedHashMap = new LinkedHashMap<Object, TypeInfo>((int)Math.ceil(size / 0.75));
        final Iterator iterator = fields.iterator();
        final Iterator iterator2 = fields2.iterator();
        while (iterator.hasNext()) {
            final Map.Entry entry = (Map.Entry)iterator.next();
            linkedHashMap.put(entry.getKey(), getHigherType((TypeInfo)entry.getValue(), ((Map.Entry<K, TypeInfo>)iterator2.next()).getValue()));
        }
        return getTypeInfo(41, 0L, 0, new ExtTypeInfoRow((LinkedHashMap<String, TypeInfo>)linkedHashMap));
    }
    
    private static TypeInfo typeToRow(final TypeInfo value) {
        final LinkedHashMap linkedHashMap = new LinkedHashMap(2);
        linkedHashMap.put("C1", value);
        return getTypeInfo(41, 0L, 0, new ExtTypeInfoRow(linkedHashMap));
    }
    
    public static boolean areSameTypes(TypeInfo typeInfo, TypeInfo typeInfo2) {
        while (true) {
            final int valueType = typeInfo.getValueType();
            if (valueType != typeInfo2.getValueType()) {
                return false;
            }
            final ExtTypeInfo extTypeInfo = typeInfo.getExtTypeInfo();
            final ExtTypeInfo extTypeInfo2 = typeInfo2.getExtTypeInfo();
            if (valueType != 40) {
                return Objects.equals(extTypeInfo, extTypeInfo2);
            }
            typeInfo = (TypeInfo)extTypeInfo;
            typeInfo2 = (TypeInfo)extTypeInfo2;
        }
    }
    
    public static void checkComparable(final TypeInfo typeInfo, final TypeInfo typeInfo2) {
        if (!areComparable(typeInfo, typeInfo2)) {
            throw DbException.get(90110, typeInfo.getTraceSQL(), typeInfo2.getTraceSQL());
        }
    }
    
    private static boolean areComparable(TypeInfo unwrapRow, TypeInfo unwrapRow2) {
        int valueType = (unwrapRow = unwrapRow.unwrapRow()).getValueType();
        int valueType2 = (unwrapRow2 = unwrapRow2.unwrapRow()).getValueType();
        if (valueType > valueType2) {
            final int n = valueType;
            valueType = valueType2;
            valueType2 = n;
            final TypeInfo typeInfo = unwrapRow;
            unwrapRow = unwrapRow2;
            unwrapRow2 = typeInfo;
        }
        if (valueType <= 0) {
            return true;
        }
        if (valueType == valueType2) {
            switch (valueType) {
                case 40: {
                    return areComparable((TypeInfo)unwrapRow.getExtTypeInfo(), (TypeInfo)unwrapRow2.getExtTypeInfo());
                }
                case 41: {
                    final Set<Map.Entry<String, TypeInfo>> fields = ((ExtTypeInfoRow)unwrapRow.getExtTypeInfo()).getFields();
                    final Set<Map.Entry<String, TypeInfo>> fields2 = ((ExtTypeInfoRow)unwrapRow2.getExtTypeInfo()).getFields();
                    if (fields2.size() != fields.size()) {
                        return false;
                    }
                    final Iterator<Map.Entry<String, TypeInfo>> iterator = fields.iterator();
                    final Iterator<Map.Entry<String, TypeInfo>> iterator2 = fields2.iterator();
                    while (iterator.hasNext()) {
                        if (!areComparable(((Map.Entry<K, TypeInfo>)iterator.next()).getValue(), ((Map.Entry<K, TypeInfo>)iterator2.next()).getValue())) {
                            return false;
                        }
                    }
                    break;
                }
            }
            return true;
        }
        final byte b = Value.GROUPS[valueType];
        final byte b2 = Value.GROUPS[valueType2];
        if (b == b2) {
            switch (b) {
                default: {
                    return true;
                }
                case 5: {
                    return valueType != 17 || (valueType2 != 18 && valueType2 != 19);
                }
                case 8:
                case 9: {
                    return false;
                }
            }
        }
        else {
            switch (b) {
                case 1: {
                    switch (b2) {
                        case 4:
                        case 5:
                        case 6:
                        case 7: {
                            return true;
                        }
                        case 8: {
                            switch (valueType2) {
                                case 36:
                                case 37:
                                case 38:
                                case 39: {
                                    return true;
                                }
                                default: {
                                    return false;
                                }
                            }
                            break;
                        }
                        default: {
                            return false;
                        }
                    }
                    break;
                }
                case 2: {
                    switch (valueType2) {
                        case 35:
                        case 37:
                        case 38:
                        case 39: {
                            return true;
                        }
                        default: {
                            return false;
                        }
                    }
                    break;
                }
                default: {
                    return false;
                }
            }
        }
    }
    
    public static boolean haveSameOrdering(TypeInfo unwrapRow, TypeInfo unwrapRow2) {
        int valueType = (unwrapRow = unwrapRow.unwrapRow()).getValueType();
        int valueType2 = (unwrapRow2 = unwrapRow2.unwrapRow()).getValueType();
        if (valueType > valueType2) {
            final int n = valueType;
            valueType = valueType2;
            valueType2 = n;
            final TypeInfo typeInfo = unwrapRow;
            unwrapRow = unwrapRow2;
            unwrapRow2 = typeInfo;
        }
        if (valueType <= 0) {
            return true;
        }
        if (valueType == valueType2) {
            switch (valueType) {
                case 40: {
                    return haveSameOrdering((TypeInfo)unwrapRow.getExtTypeInfo(), (TypeInfo)unwrapRow2.getExtTypeInfo());
                }
                case 41: {
                    final Set<Map.Entry<String, TypeInfo>> fields = ((ExtTypeInfoRow)unwrapRow.getExtTypeInfo()).getFields();
                    final Set<Map.Entry<String, TypeInfo>> fields2 = ((ExtTypeInfoRow)unwrapRow2.getExtTypeInfo()).getFields();
                    if (fields2.size() != fields.size()) {
                        return false;
                    }
                    final Iterator<Map.Entry<String, TypeInfo>> iterator = fields.iterator();
                    final Iterator<Map.Entry<String, TypeInfo>> iterator2 = fields2.iterator();
                    while (iterator.hasNext()) {
                        if (!haveSameOrdering(((Map.Entry<K, TypeInfo>)iterator.next()).getValue(), ((Map.Entry<K, TypeInfo>)iterator2.next()).getValue())) {
                            return false;
                        }
                    }
                    break;
                }
            }
            return true;
        }
        final byte b = Value.GROUPS[valueType];
        if (b == Value.GROUPS[valueType2]) {
            switch (b) {
                default: {
                    return true;
                }
                case 1: {
                    return valueType == 4 == (valueType2 == 4);
                }
                case 5: {
                    switch (valueType) {
                        case 17: {
                            return valueType2 == 20 || valueType2 == 21;
                        }
                        case 18:
                        case 19: {
                            return valueType2 == 18 || valueType2 == 19;
                        }
                        default: {
                            return true;
                        }
                    }
                    break;
                }
                case 8:
                case 9: {
                    return false;
                }
            }
        }
        else {
            if (b != 2) {
                return false;
            }
            switch (valueType2) {
                case 35:
                case 37:
                case 38:
                case 39: {
                    return true;
                }
                default: {
                    return false;
                }
            }
        }
    }
    
    private TypeInfo(final int valueType) {
        this.valueType = valueType;
        this.precision = -1L;
        this.scale = -1;
        this.extTypeInfo = null;
    }
    
    private TypeInfo(final int valueType, final long precision) {
        this.valueType = valueType;
        this.precision = precision;
        this.scale = -1;
        this.extTypeInfo = null;
    }
    
    private TypeInfo(final int valueType, final int scale) {
        this.valueType = valueType;
        this.precision = -1L;
        this.scale = scale;
        this.extTypeInfo = null;
    }
    
    public TypeInfo(final int valueType, final long precision, final int scale, final ExtTypeInfo extTypeInfo) {
        this.valueType = valueType;
        this.precision = precision;
        this.scale = scale;
        this.extTypeInfo = extTypeInfo;
    }
    
    @Override
    public TypeInfo getType() {
        return this;
    }
    
    public int getValueType() {
        return this.valueType;
    }
    
    public long getPrecision() {
        switch (this.valueType) {
            case -1: {
                return -1L;
            }
            case 0: {
                return 1L;
            }
            case 1:
            case 5: {
                return (this.precision >= 0L) ? this.precision : 1L;
            }
            case 2:
            case 4:
            case 6:
            case 35:
            case 36:
            case 37:
            case 38: {
                return (this.precision >= 0L) ? this.precision : 1000000000L;
            }
            case 3:
            case 7: {
                return (this.precision >= 0L) ? this.precision : Long.MAX_VALUE;
            }
            case 8: {
                return 1L;
            }
            case 9: {
                return 8L;
            }
            case 10: {
                return 16L;
            }
            case 11: {
                return 32L;
            }
            case 12: {
                return 64L;
            }
            case 13: {
                return (this.precision >= 0L) ? this.precision : 100000L;
            }
            case 14: {
                return 24L;
            }
            case 15: {
                return 53L;
            }
            case 16: {
                return (this.precision >= 0L) ? this.precision : 100000L;
            }
            case 17: {
                return 10L;
            }
            case 18: {
                final int n = (this.scale >= 0) ? this.scale : 0;
                return (n == 0) ? 8L : (9 + n);
            }
            case 19: {
                final int n2 = (this.scale >= 0) ? this.scale : 0;
                return (n2 == 0) ? 14L : (15 + n2);
            }
            case 20: {
                final int n3 = (this.scale >= 0) ? this.scale : 6;
                return (n3 == 0) ? 19L : (20 + n3);
            }
            case 21: {
                final int n4 = (this.scale >= 0) ? this.scale : 6;
                return (n4 == 0) ? 25L : (26 + n4);
            }
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34: {
                return (this.precision >= 0L) ? this.precision : 2L;
            }
            case 41: {
                return 2147483647L;
            }
            case 39: {
                return 16L;
            }
            case 40: {
                return (this.precision >= 0L) ? this.precision : 65536L;
            }
            default: {
                return this.precision;
            }
        }
    }
    
    public long getDeclaredPrecision() {
        return this.precision;
    }
    
    public int getScale() {
        switch (this.valueType) {
            case -1: {
                return -1;
            }
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 14:
            case 15:
            case 16:
            case 17:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 28:
            case 29:
            case 30:
            case 32:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41: {
                return 0;
            }
            case 13: {
                return (this.scale >= 0) ? this.scale : 0;
            }
            case 18:
            case 19: {
                return (this.scale >= 0) ? this.scale : 0;
            }
            case 20:
            case 21: {
                return (this.scale >= 0) ? this.scale : 6;
            }
            case 27:
            case 31:
            case 33:
            case 34: {
                return (this.scale >= 0) ? this.scale : 6;
            }
            default: {
                return this.scale;
            }
        }
    }
    
    public int getDeclaredScale() {
        return this.scale;
    }
    
    public int getDisplaySize() {
        switch (this.valueType) {
            default: {
                return -1;
            }
            case 0: {
                return 4;
            }
            case 1: {
                return (this.precision >= 0L) ? ((int)this.precision) : 1;
            }
            case 2:
            case 4:
            case 38: {
                return (this.precision >= 0L) ? ((int)this.precision) : 1000000000;
            }
            case 3: {
                return (this.precision >= 0L && this.precision <= 2147483647L) ? ((int)this.precision) : Integer.MAX_VALUE;
            }
            case 5: {
                return (this.precision >= 0L) ? ((int)this.precision * 2) : 2;
            }
            case 6:
            case 35: {
                return (this.precision >= 0L) ? ((int)this.precision * 2) : 2000000000;
            }
            case 7: {
                return (this.precision >= 0L && this.precision <= 1073741823L) ? ((int)this.precision * 2) : Integer.MAX_VALUE;
            }
            case 8: {
                return 5;
            }
            case 9: {
                return 4;
            }
            case 10: {
                return 6;
            }
            case 11: {
                return 11;
            }
            case 12: {
                return 20;
            }
            case 13: {
                return (this.precision >= 0L) ? ((int)this.precision + 2) : 100002;
            }
            case 14: {
                return 15;
            }
            case 15: {
                return 24;
            }
            case 16: {
                return (this.precision >= 0L) ? ((int)this.precision + 12) : 100012;
            }
            case 17: {
                return 10;
            }
            case 18: {
                final int n = (this.scale >= 0) ? this.scale : 0;
                return (n == 0) ? 8 : (9 + n);
            }
            case 19: {
                final int n2 = (this.scale >= 0) ? this.scale : 0;
                return (n2 == 0) ? 14 : (15 + n2);
            }
            case 20: {
                final int n3 = (this.scale >= 0) ? this.scale : 6;
                return (n3 == 0) ? 19 : (20 + n3);
            }
            case 21: {
                final int n4 = (this.scale >= 0) ? this.scale : 6;
                return (n4 == 0) ? 25 : (26 + n4);
            }
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34: {
                return ValueInterval.getDisplaySize(this.valueType, (this.precision >= 0L) ? ((int)this.precision) : 2, (this.scale >= 0) ? this.scale : 6);
            }
            case 37:
            case 40:
            case 41: {
                return Integer.MAX_VALUE;
            }
            case 36: {
                return (this.extTypeInfo != null) ? ((int)this.precision) : 1000000000;
            }
            case 39: {
                return 36;
            }
        }
    }
    
    public ExtTypeInfo getExtTypeInfo() {
        return this.extTypeInfo;
    }
    
    @Override
    public StringBuilder getSQL(final StringBuilder sb, final int n) {
        switch (this.valueType) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 35:
            case 38: {
                sb.append(Value.getTypeName(this.valueType));
                if (this.precision >= 0L) {
                    sb.append('(').append(this.precision).append(')');
                    break;
                }
                break;
            }
            case 13: {
                if (this.extTypeInfo != null) {
                    this.extTypeInfo.getSQL(sb, n);
                }
                else {
                    sb.append("NUMERIC");
                }
                final boolean b = this.precision >= 0L;
                final boolean b2 = this.scale >= 0;
                if (b || b2) {
                    sb.append('(').append(b ? this.precision : 100000L);
                    if (b2) {
                        sb.append(", ").append(this.scale);
                    }
                    sb.append(')');
                    break;
                }
                break;
            }
            case 14:
            case 15: {
                if (this.precision < 0L) {
                    sb.append(Value.getTypeName(this.valueType));
                    break;
                }
                sb.append("FLOAT");
                if (this.precision > 0L) {
                    sb.append('(').append(this.precision).append(')');
                    break;
                }
                break;
            }
            case 16: {
                sb.append("DECFLOAT");
                if (this.precision >= 0L) {
                    sb.append('(').append(this.precision).append(')');
                    break;
                }
                break;
            }
            case 18:
            case 19: {
                sb.append("TIME");
                if (this.scale >= 0) {
                    sb.append('(').append(this.scale).append(')');
                }
                if (this.valueType == 19) {
                    sb.append(" WITH TIME ZONE");
                    break;
                }
                break;
            }
            case 20:
            case 21: {
                sb.append("TIMESTAMP");
                if (this.scale >= 0) {
                    sb.append('(').append(this.scale).append(')');
                }
                if (this.valueType == 21) {
                    sb.append(" WITH TIME ZONE");
                    break;
                }
                break;
            }
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34: {
                IntervalQualifier.valueOf(this.valueType - 22).getTypeName(sb, (int)this.precision, this.scale, false);
                break;
            }
            case 36: {
                this.extTypeInfo.getSQL(sb.append("ENUM"), n);
                break;
            }
            case 37: {
                sb.append("GEOMETRY");
                if (this.extTypeInfo != null) {
                    this.extTypeInfo.getSQL(sb, n);
                    break;
                }
                break;
            }
            case 40: {
                if (this.extTypeInfo != null) {
                    this.extTypeInfo.getSQL(sb, n).append(' ');
                }
                sb.append("ARRAY");
                if (this.precision >= 0L) {
                    sb.append('[').append(this.precision).append(']');
                    break;
                }
                break;
            }
            case 41: {
                sb.append("ROW");
                if (this.extTypeInfo != null) {
                    this.extTypeInfo.getSQL(sb, n);
                    break;
                }
                break;
            }
            default: {
                sb.append(Value.getTypeName(this.valueType));
                break;
            }
        }
        return sb;
    }
    
    @Override
    public int hashCode() {
        return 31 * (31 * (31 * (31 * 1 + this.valueType) + (int)(this.precision ^ this.precision >>> 32)) + this.scale) + ((this.extTypeInfo == null) ? 0 : this.extTypeInfo.hashCode());
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || o.getClass() != TypeInfo.class) {
            return false;
        }
        final TypeInfo typeInfo = (TypeInfo)o;
        return this.valueType == typeInfo.valueType && this.precision == typeInfo.precision && this.scale == typeInfo.scale && Objects.equals(this.extTypeInfo, typeInfo.extTypeInfo);
    }
    
    public TypeInfo toNumericType() {
        switch (this.valueType) {
            case 8:
            case 9:
            case 10:
            case 11: {
                return getTypeInfo(13, this.getDecimalPrecision(), 0, null);
            }
            case 12: {
                return TypeInfo.TYPE_NUMERIC_BIGINT;
            }
            case 13: {
                return this;
            }
            case 14: {
                return getTypeInfo(13, 85L, 46, null);
            }
            case 15: {
                return getTypeInfo(13, 634L, 325, null);
            }
            default: {
                return TypeInfo.TYPE_NUMERIC_FLOATING_POINT;
            }
        }
    }
    
    public TypeInfo toDecfloatType() {
        switch (this.valueType) {
            case 8:
            case 9:
            case 10:
            case 11: {
                return getTypeInfo(16, this.getDecimalPrecision(), 0, null);
            }
            case 12: {
                return TypeInfo.TYPE_DECFLOAT_BIGINT;
            }
            case 13: {
                return getTypeInfo(16, this.getPrecision(), 0, null);
            }
            case 14: {
                return getTypeInfo(16, 7L, 0, null);
            }
            case 15: {
                return getTypeInfo(16, 7L, 0, null);
            }
            case 16: {
                return this;
            }
            default: {
                return TypeInfo.TYPE_DECFLOAT;
            }
        }
    }
    
    public TypeInfo unwrapRow() {
        if (this.valueType == 41) {
            final Set<Map.Entry<String, TypeInfo>> fields = ((ExtTypeInfoRow)this.extTypeInfo).getFields();
            if (fields.size() == 1) {
                return ((Map.Entry<K, TypeInfo>)fields.iterator().next()).getValue().unwrapRow();
            }
        }
        return this;
    }
    
    public long getDecimalPrecision() {
        switch (this.valueType) {
            case 9: {
                return 3L;
            }
            case 10: {
                return 5L;
            }
            case 11: {
                return 10L;
            }
            case 12: {
                return 19L;
            }
            case 14: {
                return 7L;
            }
            case 15: {
                return 17L;
            }
            default: {
                return this.precision;
            }
        }
    }
    
    public String getDeclaredTypeName() {
        switch (this.valueType) {
            case 13: {
                return (this.extTypeInfo != null) ? "DECIMAL" : "NUMERIC";
            }
            case 14:
            case 15: {
                if (this.extTypeInfo != null) {
                    return "FLOAT";
                }
                break;
            }
            case 36:
            case 37:
            case 41: {
                return this.getSQL(0);
            }
            case 40: {
                return ((TypeInfo)this.extTypeInfo).getSQL(new StringBuilder(), 0).append(" ARRAY").toString();
            }
        }
        return Value.getTypeName(this.valueType);
    }
    
    static {
        final TypeInfo[] type_INFOS_BY_VALUE_TYPE = new TypeInfo[42];
        TYPE_UNKNOWN = new TypeInfo(-1);
        type_INFOS_BY_VALUE_TYPE[0] = (TYPE_NULL = new TypeInfo(0));
        type_INFOS_BY_VALUE_TYPE[1] = (TYPE_CHAR = new TypeInfo(1, -1L));
        type_INFOS_BY_VALUE_TYPE[2] = (TYPE_VARCHAR = new TypeInfo(2));
        type_INFOS_BY_VALUE_TYPE[3] = (TYPE_CLOB = new TypeInfo(3));
        type_INFOS_BY_VALUE_TYPE[4] = (TYPE_VARCHAR_IGNORECASE = new TypeInfo(4));
        type_INFOS_BY_VALUE_TYPE[5] = (TYPE_BINARY = new TypeInfo(5, -1L));
        type_INFOS_BY_VALUE_TYPE[6] = (TYPE_VARBINARY = new TypeInfo(6));
        type_INFOS_BY_VALUE_TYPE[7] = (TYPE_BLOB = new TypeInfo(7));
        type_INFOS_BY_VALUE_TYPE[8] = (TYPE_BOOLEAN = new TypeInfo(8));
        type_INFOS_BY_VALUE_TYPE[9] = (TYPE_TINYINT = new TypeInfo(9));
        type_INFOS_BY_VALUE_TYPE[10] = (TYPE_SMALLINT = new TypeInfo(10));
        type_INFOS_BY_VALUE_TYPE[11] = (TYPE_INTEGER = new TypeInfo(11));
        type_INFOS_BY_VALUE_TYPE[12] = (TYPE_BIGINT = new TypeInfo(12));
        TYPE_NUMERIC_SCALE_0 = new TypeInfo(13, 100000L, 0, null);
        TYPE_NUMERIC_BIGINT = new TypeInfo(13, 19L, 0, null);
        type_INFOS_BY_VALUE_TYPE[13] = (TYPE_NUMERIC_FLOATING_POINT = new TypeInfo(13, 100000L, 50000, null));
        type_INFOS_BY_VALUE_TYPE[14] = (TYPE_REAL = new TypeInfo(14));
        type_INFOS_BY_VALUE_TYPE[15] = (TYPE_DOUBLE = new TypeInfo(15));
        type_INFOS_BY_VALUE_TYPE[16] = (TYPE_DECFLOAT = new TypeInfo(16));
        TYPE_DECFLOAT_BIGINT = new TypeInfo(16, 19L);
        type_INFOS_BY_VALUE_TYPE[17] = (TYPE_DATE = new TypeInfo(17));
        type_INFOS_BY_VALUE_TYPE[18] = (TYPE_TIME = new TypeInfo(18, 9));
        type_INFOS_BY_VALUE_TYPE[19] = (TYPE_TIME_TZ = new TypeInfo(19, 9));
        type_INFOS_BY_VALUE_TYPE[20] = (TYPE_TIMESTAMP = new TypeInfo(20, 9));
        type_INFOS_BY_VALUE_TYPE[21] = (TYPE_TIMESTAMP_TZ = new TypeInfo(21, 9));
        for (int i = 22; i <= 34; ++i) {
            type_INFOS_BY_VALUE_TYPE[i] = new TypeInfo(i, 18L, IntervalQualifier.valueOf(i - 22).hasSeconds() ? 9 : -1, null);
        }
        TYPE_INTERVAL_DAY = type_INFOS_BY_VALUE_TYPE[24];
        TYPE_INTERVAL_YEAR_TO_MONTH = type_INFOS_BY_VALUE_TYPE[28];
        TYPE_INTERVAL_DAY_TO_SECOND = type_INFOS_BY_VALUE_TYPE[31];
        TYPE_INTERVAL_HOUR_TO_SECOND = type_INFOS_BY_VALUE_TYPE[33];
        type_INFOS_BY_VALUE_TYPE[35] = (TYPE_JAVA_OBJECT = new TypeInfo(35));
        type_INFOS_BY_VALUE_TYPE[36] = (TYPE_ENUM_UNDEFINED = new TypeInfo(36));
        type_INFOS_BY_VALUE_TYPE[37] = (TYPE_GEOMETRY = new TypeInfo(37));
        type_INFOS_BY_VALUE_TYPE[38] = (TYPE_JSON = new TypeInfo(38));
        type_INFOS_BY_VALUE_TYPE[39] = (TYPE_UUID = new TypeInfo(39));
        type_INFOS_BY_VALUE_TYPE[40] = (TYPE_ARRAY_UNKNOWN = new TypeInfo(40));
        type_INFOS_BY_VALUE_TYPE[41] = (TYPE_ROW_EMPTY = new TypeInfo(41, -1L, -1, new ExtTypeInfoRow(new LinkedHashMap<String, TypeInfo>())));
        TYPE_INFOS_BY_VALUE_TYPE = type_INFOS_BY_VALUE_TYPE;
    }
}
