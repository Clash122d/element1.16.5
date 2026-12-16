// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.util.geometry;

import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import ru.elementcraft.commons.__libraries__.h2.util.Bits;
import java.io.ByteArrayOutputStream;

public final class EWKBUtils
{
    public static final int EWKB_Z = Integer.MIN_VALUE;
    public static final int EWKB_M = 1073741824;
    public static final int EWKB_SRID = 536870912;
    
    public static byte[] ewkb2ewkb(final byte[] array) {
        return ewkb2ewkb(array, getDimensionSystem(array));
    }
    
    public static byte[] ewkb2ewkb(final byte[] array, final int n) {
        final ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        parseEWKB(array, new EWKBTarget(byteArrayOutputStream, n));
        return byteArrayOutputStream.toByteArray();
    }
    
    public static void parseEWKB(final byte[] array, final GeometryUtils.Target target) {
        try {
            parseEWKB(new EWKBSource(array), target, 0);
        }
        catch (final ArrayIndexOutOfBoundsException ex) {
            throw new IllegalArgumentException();
        }
    }
    
    public static int type2dimensionSystem(int n) {
        boolean b = (n & Integer.MIN_VALUE) != 0x0;
        boolean b2 = (n & 0x40000000) != 0x0;
        n &= 0xFFFF;
        switch (n / 1000) {
            case 1: {
                b = true;
                break;
            }
            case 3: {
                b = true;
            }
            case 2: {
                b2 = true;
                break;
            }
        }
        return (b ? 1 : 0) | (b2 ? 2 : 0);
    }
    
    private static void parseEWKB(final EWKBSource ewkbSource, final GeometryUtils.Target target, final int n) {
        switch (ewkbSource.readByte()) {
            case 0: {
                ewkbSource.bigEndian = true;
                break;
            }
            case 1: {
                ewkbSource.bigEndian = false;
                break;
            }
            default: {
                throw new IllegalArgumentException();
            }
        }
        final int int1 = ewkbSource.readInt();
        int n2 = ((int1 & Integer.MIN_VALUE) != 0x0) ? 1 : 0;
        boolean b = (int1 & 0x40000000) != 0x0;
        final int n3 = ((int1 & 0x20000000) != 0x0) ? ewkbSource.readInt() : 0;
        if (n == 0) {
            target.init(n3);
        }
        final int n4 = int1 & 0xFFFF;
        switch (n4 / 1000) {
            case 1: {
                n2 = 1;
                break;
            }
            case 3: {
                n2 = 1;
            }
            case 2: {
                b = true;
                break;
            }
        }
        target.dimensionSystem(n2 | (b ? 2 : 0));
        final int n5 = n4 % 1000;
        switch (n5) {
            case 1: {
                if (n != 0 && n != 4 && n != 7) {
                    throw new IllegalArgumentException();
                }
                target.startPoint();
                addCoordinate(ewkbSource, target, (boolean)(n2 != 0), b, 0, 1);
                break;
            }
            case 2: {
                if (n != 0 && n != 5 && n != 7) {
                    throw new IllegalArgumentException();
                }
                final int int2 = ewkbSource.readInt();
                if (int2 < 0 || int2 == 1) {
                    throw new IllegalArgumentException();
                }
                target.startLineString(int2);
                for (int i = 0; i < int2; ++i) {
                    addCoordinate(ewkbSource, target, (boolean)(n2 != 0), b, i, int2);
                }
                break;
            }
            case 3: {
                if (n != 0 && n != 6 && n != 7) {
                    throw new IllegalArgumentException();
                }
                int int3 = ewkbSource.readInt();
                if (int3 == 0) {
                    target.startPolygon(0, 0);
                    break;
                }
                if (int3 < 0) {
                    throw new IllegalArgumentException();
                }
                --int3;
                final int int4 = ewkbSource.readInt();
                if (int4 < 0 || (int4 >= 1 && int4 <= 3)) {
                    throw new IllegalArgumentException();
                }
                if (int4 == 0 && int3 > 0) {
                    throw new IllegalArgumentException();
                }
                target.startPolygon(int3, int4);
                if (int4 > 0) {
                    addRing(ewkbSource, target, (boolean)(n2 != 0), b, int4);
                    for (int j = 0; j < int3; ++j) {
                        final int int5 = ewkbSource.readInt();
                        if (int5 < 0 || (int5 >= 1 && int5 <= 3)) {
                            throw new IllegalArgumentException();
                        }
                        target.startPolygonInner(int5);
                        addRing(ewkbSource, target, (boolean)(n2 != 0), b, int5);
                    }
                    target.endNonEmptyPolygon();
                    break;
                }
                break;
            }
            case 4:
            case 5:
            case 6:
            case 7: {
                if (n != 0 && n != 7) {
                    throw new IllegalArgumentException();
                }
                final int int6 = ewkbSource.readInt();
                if (int6 < 0) {
                    throw new IllegalArgumentException();
                }
                target.startCollection(n5, int6);
                for (int k = 0; k < int6; ++k) {
                    final GeometryUtils.Target startCollectionItem = target.startCollectionItem(k, int6);
                    parseEWKB(ewkbSource, startCollectionItem, n5);
                    target.endCollectionItem(startCollectionItem, n5, k, int6);
                }
                break;
            }
            default: {
                throw new IllegalArgumentException();
            }
        }
        target.endObject(n5);
    }
    
    private static void addRing(final EWKBSource ewkbSource, final GeometryUtils.Target target, final boolean b, final boolean b2, final int n) {
        if (n >= 4) {
            final double coordinate = ewkbSource.readCoordinate();
            final double coordinate2 = ewkbSource.readCoordinate();
            target.addCoordinate(coordinate, coordinate2, b ? ewkbSource.readCoordinate() : Double.NaN, b2 ? ewkbSource.readCoordinate() : Double.NaN, 0, n);
            for (int i = 1; i < n - 1; ++i) {
                addCoordinate(ewkbSource, target, b, b2, i, n);
            }
            final double coordinate3 = ewkbSource.readCoordinate();
            final double coordinate4 = ewkbSource.readCoordinate();
            if (coordinate != coordinate3 || coordinate2 != coordinate4) {
                throw new IllegalArgumentException();
            }
            target.addCoordinate(coordinate3, coordinate4, b ? ewkbSource.readCoordinate() : Double.NaN, b2 ? ewkbSource.readCoordinate() : Double.NaN, n - 1, n);
        }
    }
    
    private static void addCoordinate(final EWKBSource ewkbSource, final GeometryUtils.Target target, final boolean b, final boolean b2, final int n, final int n2) {
        target.addCoordinate(ewkbSource.readCoordinate(), ewkbSource.readCoordinate(), b ? ewkbSource.readCoordinate() : Double.NaN, b2 ? ewkbSource.readCoordinate() : Double.NaN, n, n2);
    }
    
    public static int getDimensionSystem(final byte[] array) {
        final EWKBSource ewkbSource = new EWKBSource(array);
        switch (ewkbSource.readByte()) {
            case 0: {
                ewkbSource.bigEndian = true;
                break;
            }
            case 1: {
                ewkbSource.bigEndian = false;
                break;
            }
            default: {
                throw new IllegalArgumentException();
            }
        }
        return type2dimensionSystem(ewkbSource.readInt());
    }
    
    public static byte[] envelope2wkb(final double[] array) {
        if (array == null) {
            return null;
        }
        final double n = array[0];
        final double n2 = array[1];
        final double n3 = array[2];
        final double n4 = array[3];
        byte[] array2;
        if (n == n2 && n3 == n4) {
            array2 = new byte[21];
            array2[4] = 1;
            Bits.writeDouble(array2, 5, n);
            Bits.writeDouble(array2, 13, n3);
        }
        else if (n == n2 || n3 == n4) {
            array2 = new byte[41];
            array2[8] = (array2[4] = 2);
            Bits.writeDouble(array2, 9, n);
            Bits.writeDouble(array2, 17, n3);
            Bits.writeDouble(array2, 25, n2);
            Bits.writeDouble(array2, 33, n4);
        }
        else {
            array2 = new byte[93];
            array2[4] = 3;
            array2[8] = 1;
            array2[12] = 5;
            Bits.writeDouble(array2, 13, n);
            Bits.writeDouble(array2, 21, n3);
            Bits.writeDouble(array2, 29, n);
            Bits.writeDouble(array2, 37, n4);
            Bits.writeDouble(array2, 45, n2);
            Bits.writeDouble(array2, 53, n4);
            Bits.writeDouble(array2, 61, n2);
            Bits.writeDouble(array2, 69, n3);
            Bits.writeDouble(array2, 77, n);
            Bits.writeDouble(array2, 85, n3);
        }
        return array2;
    }
    
    private EWKBUtils() {
    }
    
    public static final class EWKBTarget extends GeometryUtils.Target
    {
        private final ByteArrayOutputStream output;
        private final int dimensionSystem;
        private final byte[] buf;
        private int type;
        private int srid;
        
        public EWKBTarget(final ByteArrayOutputStream output, final int dimensionSystem) {
            this.buf = new byte[8];
            this.output = output;
            this.dimensionSystem = dimensionSystem;
        }
        
        @Override
        protected void init(final int srid) {
            this.srid = srid;
        }
        
        @Override
        protected void startPoint() {
            this.writeHeader(1);
        }
        
        @Override
        protected void startLineString(final int n) {
            this.writeHeader(2);
            this.writeInt(n);
        }
        
        @Override
        protected void startPolygon(final int n, final int n2) {
            this.writeHeader(3);
            if (n == 0 && n2 == 0) {
                this.writeInt(0);
            }
            else {
                this.writeInt(n + 1);
                this.writeInt(n2);
            }
        }
        
        @Override
        protected void startPolygonInner(final int n) {
            this.writeInt(n);
        }
        
        @Override
        protected void startCollection(final int n, final int n2) {
            this.writeHeader(n);
            this.writeInt(n2);
        }
        
        private void writeHeader(int type) {
            this.type = type;
            switch (this.dimensionSystem) {
                case 1: {
                    type |= Integer.MIN_VALUE;
                    break;
                }
                case 3: {
                    type |= Integer.MIN_VALUE;
                }
                case 2: {
                    type |= 0x40000000;
                    break;
                }
            }
            if (this.srid != 0) {
                type |= 0x20000000;
            }
            this.output.write(0);
            this.writeInt(type);
            if (this.srid != 0) {
                this.writeInt(this.srid);
                this.srid = 0;
            }
        }
        
        @Override
        protected GeometryUtils.Target startCollectionItem(final int n, final int n2) {
            return this;
        }
        
        @Override
        protected void addCoordinate(final double v, final double v2, final double n, final double n2, final int n3, final int n4) {
            final boolean b = this.type != 1 || !Double.isNaN(v) || !Double.isNaN(v2) || !Double.isNaN(n) || !Double.isNaN(n2);
            if (b) {
                GeometryUtils.checkFinite(v);
                GeometryUtils.checkFinite(v2);
            }
            this.writeDouble(v);
            this.writeDouble(v2);
            if ((this.dimensionSystem & 0x1) != 0x0) {
                this.writeDouble(b ? GeometryUtils.checkFinite(n) : n);
            }
            else if (b && !Double.isNaN(n)) {
                throw new IllegalArgumentException();
            }
            if ((this.dimensionSystem & 0x2) != 0x0) {
                this.writeDouble(b ? GeometryUtils.checkFinite(n2) : n2);
            }
            else if (b && !Double.isNaN(n2)) {
                throw new IllegalArgumentException();
            }
        }
        
        private void writeInt(final int n) {
            Bits.writeInt(this.buf, 0, n);
            this.output.write(this.buf, 0, 4);
        }
        
        private void writeDouble(double canonicalDouble) {
            canonicalDouble = GeometryUtils.toCanonicalDouble(canonicalDouble);
            Bits.writeDouble(this.buf, 0, canonicalDouble);
            this.output.write(this.buf, 0, 8);
        }
    }
    
    private static final class EWKBSource
    {
        private final byte[] ewkb;
        private int offset;
        boolean bigEndian;
        
        EWKBSource(final byte[] ewkb) {
            this.ewkb = ewkb;
        }
        
        byte readByte() {
            return this.ewkb[this.offset++];
        }
        
        int readInt() {
            final int n = this.bigEndian ? Bits.readInt(this.ewkb, this.offset) : Bits.readIntLE(this.ewkb, this.offset);
            this.offset += 4;
            return n;
        }
        
        double readCoordinate() {
            final double n = this.bigEndian ? Bits.readDouble(this.ewkb, this.offset) : Bits.readDoubleLE(this.ewkb, this.offset);
            this.offset += 8;
            return GeometryUtils.toCanonicalDouble(n);
        }
        
        @Override
        public String toString() {
            final String convertBytesToHex = StringUtils.convertBytesToHex(this.ewkb);
            final int n = this.offset * 2;
            return new StringBuilder(convertBytesToHex.length() + 3).append(convertBytesToHex, 0, n).append("<*>").append(convertBytesToHex, n, convertBytesToHex.length()).toString();
        }
    }
}
