// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.value;

import ru.elementcraft.commons.__libraries__.h2.util.geometry.GeometryUtils;
import ru.elementcraft.commons.__libraries__.h2.util.geometry.EWKTUtils;
import ru.elementcraft.commons.__libraries__.h2.util.geometry.JTSUtils;
import org.locationtech.jts.geom.Geometry;
import ru.elementcraft.commons.__libraries__.h2.util.geometry.EWKBUtils;
import ru.elementcraft.commons.__libraries__.h2.util.Bits;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;

public final class ValueGeometry extends ValueBytesBase
{
    private static final double[] UNKNOWN_ENVELOPE;
    private final int typeAndDimensionSystem;
    private final int srid;
    private double[] envelope;
    private Object geometry;
    
    private ValueGeometry(final byte[] value, final double[] envelope) {
        super(value);
        if (value.length < 9 || value[0] != 0) {
            throw DbException.get(22018, StringUtils.convertBytesToHex(value));
        }
        this.value = value;
        this.envelope = envelope;
        final int int1 = Bits.readInt(value, 1);
        this.srid = (((int1 & 0x20000000) != 0x0) ? Bits.readInt(value, 5) : 0);
        this.typeAndDimensionSystem = (int1 & 0xFFFF) % 1000 + EWKBUtils.type2dimensionSystem(int1) * 1000;
    }
    
    public static ValueGeometry getFromGeometry(final Object obj) {
        try {
            return (ValueGeometry)Value.cache(new ValueGeometry(JTSUtils.geometry2ewkb((Geometry)obj), ValueGeometry.UNKNOWN_ENVELOPE));
        }
        catch (final RuntimeException ex) {
            throw DbException.get(22018, String.valueOf(obj));
        }
    }
    
    public static ValueGeometry get(final String s) {
        try {
            return (ValueGeometry)Value.cache(new ValueGeometry(EWKTUtils.ewkt2ewkb(s), ValueGeometry.UNKNOWN_ENVELOPE));
        }
        catch (final RuntimeException ex) {
            throw DbException.get(22018, s);
        }
    }
    
    public static ValueGeometry get(final byte[] array) {
        return (ValueGeometry)Value.cache(new ValueGeometry(array, ValueGeometry.UNKNOWN_ENVELOPE));
    }
    
    public static ValueGeometry getFromEWKB(final byte[] array) {
        try {
            return (ValueGeometry)Value.cache(new ValueGeometry(EWKBUtils.ewkb2ewkb(array), ValueGeometry.UNKNOWN_ENVELOPE));
        }
        catch (final RuntimeException ex) {
            throw DbException.get(22018, StringUtils.convertBytesToHex(array));
        }
    }
    
    public static Value fromEnvelope(final double[] array) {
        return (array != null) ? Value.cache(new ValueGeometry(EWKBUtils.envelope2wkb(array), array)) : ValueNull.INSTANCE;
    }
    
    public Geometry getGeometry() {
        if (this.geometry == null) {
            try {
                this.geometry = JTSUtils.ewkb2geometry(this.value, this.getDimensionSystem());
            }
            catch (final RuntimeException ex) {
                throw DbException.convert(ex);
            }
        }
        return ((Geometry)this.geometry).copy();
    }
    
    public int getTypeAndDimensionSystem() {
        return this.typeAndDimensionSystem;
    }
    
    public int getGeometryType() {
        return this.typeAndDimensionSystem % 1000;
    }
    
    public int getDimensionSystem() {
        return this.typeAndDimensionSystem / 1000;
    }
    
    public int getSRID() {
        return this.srid;
    }
    
    public double[] getEnvelopeNoCopy() {
        if (this.envelope == ValueGeometry.UNKNOWN_ENVELOPE) {
            final GeometryUtils.EnvelopeTarget envelopeTarget = new GeometryUtils.EnvelopeTarget();
            EWKBUtils.parseEWKB(this.value, envelopeTarget);
            this.envelope = envelopeTarget.getEnvelope();
        }
        return this.envelope;
    }
    
    public boolean intersectsBoundingBox(final ValueGeometry valueGeometry) {
        return GeometryUtils.intersects(this.getEnvelopeNoCopy(), valueGeometry.getEnvelopeNoCopy());
    }
    
    public Value getEnvelopeUnion(final ValueGeometry valueGeometry) {
        return fromEnvelope(GeometryUtils.union(this.getEnvelopeNoCopy(), valueGeometry.getEnvelopeNoCopy()));
    }
    
    @Override
    public TypeInfo getType() {
        return TypeInfo.TYPE_GEOMETRY;
    }
    
    @Override
    public int getValueType() {
        return 37;
    }
    
    @Override
    public StringBuilder getSQL(final StringBuilder sb, final int n) {
        sb.append("GEOMETRY ");
        if ((n & 0x8) != 0x0) {
            EWKBUtils.parseEWKB(this.value, new EWKTUtils.EWKTTarget(sb.append('\''), this.getDimensionSystem()));
            sb.append('\'');
        }
        else {
            super.getSQL(sb, 0);
        }
        return sb;
    }
    
    @Override
    public String getString() {
        return EWKTUtils.ewkb2ewkt(this.value, this.getDimensionSystem());
    }
    
    @Override
    public int getMemory() {
        return this.value.length * 20 + 24;
    }
    
    static {
        UNKNOWN_ENVELOPE = new double[0];
    }
}
