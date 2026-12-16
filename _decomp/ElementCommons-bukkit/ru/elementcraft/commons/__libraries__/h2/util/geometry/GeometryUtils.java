// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.util.geometry;

public final class GeometryUtils
{
    public static final int POINT = 1;
    public static final int LINE_STRING = 2;
    public static final int POLYGON = 3;
    public static final int MULTI_POINT = 4;
    public static final int MULTI_LINE_STRING = 5;
    public static final int MULTI_POLYGON = 6;
    public static final int GEOMETRY_COLLECTION = 7;
    public static final int X = 0;
    public static final int Y = 1;
    public static final int Z = 2;
    public static final int M = 3;
    public static final int DIMENSION_SYSTEM_XY = 0;
    public static final int DIMENSION_SYSTEM_XYZ = 1;
    public static final int DIMENSION_SYSTEM_XYM = 2;
    public static final int DIMENSION_SYSTEM_XYZM = 3;
    public static final int MIN_X = 0;
    public static final int MAX_X = 1;
    public static final int MIN_Y = 2;
    public static final int MAX_Y = 3;
    
    public static double[] getEnvelope(final byte[] array) {
        final EnvelopeTarget envelopeTarget = new EnvelopeTarget();
        EWKBUtils.parseEWKB(array, envelopeTarget);
        return envelopeTarget.getEnvelope();
    }
    
    public static boolean intersects(final double[] array, final double[] array2) {
        return array != null && array2 != null && array[1] >= array2[0] && array[0] <= array2[1] && array[3] >= array2[2] && array[2] <= array2[3];
    }
    
    public static double[] union(final double[] array, final double[] array2) {
        if (array == null) {
            return array2;
        }
        if (array2 == null) {
            return array;
        }
        double n = array[0];
        double n2 = array[1];
        double n3 = array[2];
        double n4 = array[3];
        final double n5 = array2[0];
        final double n6 = array2[1];
        final double n7 = array2[2];
        final double n8 = array2[3];
        boolean b = false;
        if (n > n5) {
            n = n5;
            b = true;
        }
        if (n2 < n6) {
            n2 = n6;
            b = true;
        }
        if (n3 > n7) {
            n3 = n7;
            b = true;
        }
        if (n4 < n8) {
            n4 = n8;
            b = true;
        }
        return b ? new double[] { n, n2, n3, n4 } : array;
    }
    
    static double toCanonicalDouble(final double v) {
        return Double.isNaN(v) ? Double.NaN : ((v == 0.0) ? 0.0 : v);
    }
    
    static double checkFinite(final double d) {
        if (!Double.isFinite(d)) {
            throw new IllegalArgumentException();
        }
        return d;
    }
    
    private GeometryUtils() {
    }
    
    public abstract static class Target
    {
        protected void init(final int n) {
        }
        
        protected void dimensionSystem(final int n) {
        }
        
        protected void startPoint() {
        }
        
        protected void startLineString(final int n) {
        }
        
        protected void startPolygon(final int n, final int n2) {
        }
        
        protected void startPolygonInner(final int n) {
        }
        
        protected void endNonEmptyPolygon() {
        }
        
        protected void startCollection(final int n, final int n2) {
        }
        
        protected Target startCollectionItem(final int n, final int n2) {
            return this;
        }
        
        protected void endCollectionItem(final Target target, final int n, final int n2, final int n3) {
        }
        
        protected void endObject(final int n) {
        }
        
        protected abstract void addCoordinate(final double p0, final double p1, final double p2, final double p3, final int p4, final int p5);
    }
    
    public static final class EnvelopeTarget extends Target
    {
        private boolean enabled;
        private boolean set;
        private double minX;
        private double maxX;
        private double minY;
        private double maxY;
        
        @Override
        protected void startPoint() {
            this.enabled = true;
        }
        
        @Override
        protected void startLineString(final int n) {
            this.enabled = true;
        }
        
        @Override
        protected void startPolygon(final int n, final int n2) {
            this.enabled = true;
        }
        
        @Override
        protected void startPolygonInner(final int n) {
            this.enabled = false;
        }
        
        @Override
        protected void addCoordinate(final double maxX, final double maxY, final double n, final double n2, final int n3, final int n4) {
            if (this.enabled && !Double.isNaN(maxX) && !Double.isNaN(maxY)) {
                if (!this.set) {
                    this.maxX = maxX;
                    this.minX = maxX;
                    this.maxY = maxY;
                    this.minY = maxY;
                    this.set = true;
                }
                else {
                    if (this.minX > maxX) {
                        this.minX = maxX;
                    }
                    if (this.maxX < maxX) {
                        this.maxX = maxX;
                    }
                    if (this.minY > maxY) {
                        this.minY = maxY;
                    }
                    if (this.maxY < maxY) {
                        this.maxY = maxY;
                    }
                }
            }
        }
        
        public double[] getEnvelope() {
            return (double[])(this.set ? new double[] { this.minX, this.maxX, this.minY, this.maxY } : null);
        }
    }
    
    public static final class DimensionSystemTarget extends Target
    {
        private boolean hasZ;
        private boolean hasM;
        
        @Override
        protected void dimensionSystem(final int n) {
            if ((n & 0x1) != 0x0) {
                this.hasZ = true;
            }
            if ((n & 0x2) != 0x0) {
                this.hasM = true;
            }
        }
        
        @Override
        protected void addCoordinate(final double n, final double n2, final double v, final double v2, final int n3, final int n4) {
            if (!this.hasZ && !Double.isNaN(v)) {
                this.hasZ = true;
            }
            if (!this.hasM && !Double.isNaN(v2)) {
                this.hasM = true;
            }
        }
        
        public int getDimensionSystem() {
            return (this.hasZ ? 1 : 0) | (this.hasM ? 2 : 0);
        }
    }
}
