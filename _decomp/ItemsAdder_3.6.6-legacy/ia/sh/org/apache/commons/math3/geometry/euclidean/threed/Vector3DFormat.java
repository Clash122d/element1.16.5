// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.geometry.euclidean.threed;

import ia.sh.org.apache.commons.math3.exception.MathParseException;
import java.text.ParsePosition;
import java.text.FieldPosition;
import ia.sh.org.apache.commons.math3.geometry.Vector;
import java.util.Locale;
import java.text.NumberFormat;
import ia.sh.org.apache.commons.math3.util.CompositeFormat;
import ia.sh.org.apache.commons.math3.geometry.VectorFormat;

public class Vector3DFormat extends VectorFormat<Euclidean3D>
{
    public Vector3DFormat() {
        super("{", "}", "; ", CompositeFormat.getDefaultNumberFormat());
    }
    
    public Vector3DFormat(final NumberFormat numberFormat) {
        super("{", "}", "; ", numberFormat);
    }
    
    public Vector3DFormat(final String s, final String s2, final String s3) {
        super(s, s2, s3, CompositeFormat.getDefaultNumberFormat());
    }
    
    public Vector3DFormat(final String s, final String s2, final String s3, final NumberFormat numberFormat) {
        super(s, s2, s3, numberFormat);
    }
    
    public static Vector3DFormat getInstance() {
        return getInstance(Locale.getDefault());
    }
    
    public static Vector3DFormat getInstance(final Locale locale) {
        return new Vector3DFormat(CompositeFormat.getDefaultNumberFormat(locale));
    }
    
    @Override
    public StringBuffer format(final Vector<Euclidean3D> vector, final StringBuffer sb, final FieldPosition fieldPosition) {
        final Vector3D vector3D = (Vector3D)vector;
        return this.format(sb, fieldPosition, vector3D.getX(), vector3D.getY(), vector3D.getZ());
    }
    
    @Override
    public Vector3D parse(final String s) {
        final ParsePosition parsePosition = new ParsePosition(0);
        final Vector3D parse = this.parse(s, parsePosition);
        if (parsePosition.getIndex() == 0) {
            throw new MathParseException(s, parsePosition.getErrorIndex(), Vector3D.class);
        }
        return parse;
    }
    
    @Override
    public Vector3D parse(final String s, final ParsePosition parsePosition) {
        final double[] coordinates = this.parseCoordinates(3, s, parsePosition);
        if (coordinates == null) {
            return null;
        }
        return new Vector3D(coordinates[0], coordinates[1], coordinates[2]);
    }
}
