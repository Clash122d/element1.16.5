// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.util;

import java.util.Locale;
import java.awt.geom.AffineTransform;

public final class UnitConv
{
    public static final float IN2MM = 25.4f;
    public static final float IN2CM = 2.54f;
    public static final int IN2PT = 72;
    public static final String PICA = "pc";
    public static final String POINT = "pt";
    public static final String MM = "mm";
    public static final String CM = "cm";
    public static final String INCH = "in";
    public static final String MPT = "mpt";
    public static final String PX = "px";
    
    private UnitConv() {
    }
    
    public static double mm2pt(final double mm) {
        return mm * 72.0 / 25.399999618530273;
    }
    
    public static double mm2mpt(final double mm) {
        return mm * 1000.0 * 72.0 / 25.399999618530273;
    }
    
    public static double pt2mm(final double pt) {
        return pt * 25.399999618530273 / 72.0;
    }
    
    public static double mm2in(final double mm) {
        return mm / 25.399999618530273;
    }
    
    public static double in2mm(final double in) {
        return in * 25.399999618530273;
    }
    
    public static double in2mpt(final double in) {
        return in * 72.0 * 1000.0;
    }
    
    public static double in2pt(final double in) {
        return in * 72.0;
    }
    
    public static double mpt2in(final double mpt) {
        return mpt / 72.0 / 1000.0;
    }
    
    public static double mm2px(final double mm, final int resolution) {
        return mm2in(mm) * resolution;
    }
    
    public static double mpt2px(final double mpt, final int resolution) {
        return mpt2in(mpt) * resolution;
    }
    
    public static AffineTransform mptToPt(final AffineTransform at) {
        final double[] matrix = new double[6];
        at.getMatrix(matrix);
        matrix[4] /= 1000.0;
        matrix[5] /= 1000.0;
        return new AffineTransform(matrix);
    }
    
    public static AffineTransform ptToMpt(final AffineTransform at) {
        final double[] matrix = new double[6];
        at.getMatrix(matrix);
        matrix[4] *= 1000.0;
        matrix[5] *= 1000.0;
        return new AffineTransform(matrix);
    }
    
    public static int convert(final String value) {
        double retValue = 0.0;
        if (value != null) {
            if (value.toLowerCase(Locale.getDefault()).indexOf("px") >= 0) {
                retValue = Double.parseDouble(value.substring(0, value.length() - 2));
                retValue *= 1000.0;
            }
            else if (value.toLowerCase(Locale.getDefault()).indexOf("in") >= 0) {
                retValue = Double.parseDouble(value.substring(0, value.length() - 2));
                retValue *= 72000.0;
            }
            else if (value.toLowerCase(Locale.getDefault()).indexOf("cm") >= 0) {
                retValue = Double.parseDouble(value.substring(0, value.length() - 2));
                retValue *= 28346.4567;
            }
            else if (value.toLowerCase(Locale.getDefault()).indexOf("mm") >= 0) {
                retValue = Double.parseDouble(value.substring(0, value.length() - 2));
                retValue *= 2834.64567;
            }
            else if (value.toLowerCase(Locale.getDefault()).indexOf("mpt") >= 0) {
                retValue = Double.parseDouble(value.substring(0, value.length() - 3));
            }
            else if (value.toLowerCase(Locale.getDefault()).indexOf("pt") >= 0) {
                retValue = Double.parseDouble(value.substring(0, value.length() - 2));
                retValue *= 1000.0;
            }
            else if (value.toLowerCase(Locale.getDefault()).indexOf("pc") >= 0) {
                retValue = Double.parseDouble(value.substring(0, value.length() - 2));
                retValue *= 12000.0;
            }
        }
        return (int)retValue;
    }
}
