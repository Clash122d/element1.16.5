// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.measurement;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;

public class PDRectlinearMeasureDictionary extends PDMeasureDictionary
{
    public static final String SUBTYPE = "RL";
    
    public PDRectlinearMeasureDictionary() {
        this.setSubtype("RL");
    }
    
    public PDRectlinearMeasureDictionary(final COSDictionary dictionary) {
        super(dictionary);
    }
    
    public String getScaleRatio() {
        return this.getCOSObject().getString(COSName.R);
    }
    
    public void setScaleRatio(final String scaleRatio) {
        this.getCOSObject().setString(COSName.R, scaleRatio);
    }
    
    public PDNumberFormatDictionary[] getChangeXs() {
        final COSArray x = (COSArray)this.getCOSObject().getDictionaryObject("X");
        if (x != null) {
            final PDNumberFormatDictionary[] retval = new PDNumberFormatDictionary[x.size()];
            for (int i = 0; i < x.size(); ++i) {
                final COSDictionary dic = (COSDictionary)x.get(i);
                retval[i] = new PDNumberFormatDictionary(dic);
            }
            return retval;
        }
        return null;
    }
    
    public void setChangeXs(final PDNumberFormatDictionary[] changeXs) {
        final COSArray array = new COSArray();
        for (final PDNumberFormatDictionary changeX : changeXs) {
            array.add(changeX);
        }
        this.getCOSObject().setItem("X", array);
    }
    
    public PDNumberFormatDictionary[] getChangeYs() {
        final COSArray y = (COSArray)this.getCOSObject().getDictionaryObject("Y");
        if (y != null) {
            final PDNumberFormatDictionary[] retval = new PDNumberFormatDictionary[y.size()];
            for (int i = 0; i < y.size(); ++i) {
                final COSDictionary dic = (COSDictionary)y.get(i);
                retval[i] = new PDNumberFormatDictionary(dic);
            }
            return retval;
        }
        return null;
    }
    
    public void setChangeYs(final PDNumberFormatDictionary[] changeYs) {
        final COSArray array = new COSArray();
        for (final PDNumberFormatDictionary changeY : changeYs) {
            array.add(changeY);
        }
        this.getCOSObject().setItem("Y", array);
    }
    
    public PDNumberFormatDictionary[] getDistances() {
        final COSArray d = (COSArray)this.getCOSObject().getDictionaryObject("D");
        if (d != null) {
            final PDNumberFormatDictionary[] retval = new PDNumberFormatDictionary[d.size()];
            for (int i = 0; i < d.size(); ++i) {
                final COSDictionary dic = (COSDictionary)d.get(i);
                retval[i] = new PDNumberFormatDictionary(dic);
            }
            return retval;
        }
        return null;
    }
    
    public void setDistances(final PDNumberFormatDictionary[] distances) {
        final COSArray array = new COSArray();
        for (final PDNumberFormatDictionary distance : distances) {
            array.add(distance);
        }
        this.getCOSObject().setItem("D", array);
    }
    
    public PDNumberFormatDictionary[] getAreas() {
        final COSArray a = (COSArray)this.getCOSObject().getDictionaryObject(COSName.A);
        if (a != null) {
            final PDNumberFormatDictionary[] retval = new PDNumberFormatDictionary[a.size()];
            for (int i = 0; i < a.size(); ++i) {
                final COSDictionary dic = (COSDictionary)a.get(i);
                retval[i] = new PDNumberFormatDictionary(dic);
            }
            return retval;
        }
        return null;
    }
    
    public void setAreas(final PDNumberFormatDictionary[] areas) {
        final COSArray array = new COSArray();
        for (final PDNumberFormatDictionary area : areas) {
            array.add(area);
        }
        this.getCOSObject().setItem(COSName.A, array);
    }
    
    public PDNumberFormatDictionary[] getAngles() {
        final COSArray t = (COSArray)this.getCOSObject().getDictionaryObject("T");
        if (t != null) {
            final PDNumberFormatDictionary[] retval = new PDNumberFormatDictionary[t.size()];
            for (int i = 0; i < t.size(); ++i) {
                final COSDictionary dic = (COSDictionary)t.get(i);
                retval[i] = new PDNumberFormatDictionary(dic);
            }
            return retval;
        }
        return null;
    }
    
    public void setAngles(final PDNumberFormatDictionary[] angles) {
        final COSArray array = new COSArray();
        for (final PDNumberFormatDictionary angle : angles) {
            array.add(angle);
        }
        this.getCOSObject().setItem("T", array);
    }
    
    public PDNumberFormatDictionary[] getLineSloaps() {
        final COSArray s = (COSArray)this.getCOSObject().getDictionaryObject("S");
        if (s != null) {
            final PDNumberFormatDictionary[] retval = new PDNumberFormatDictionary[s.size()];
            for (int i = 0; i < s.size(); ++i) {
                final COSDictionary dic = (COSDictionary)s.get(i);
                retval[i] = new PDNumberFormatDictionary(dic);
            }
            return retval;
        }
        return null;
    }
    
    public void setLineSloaps(final PDNumberFormatDictionary[] lineSloaps) {
        final COSArray array = new COSArray();
        for (final PDNumberFormatDictionary lineSloap : lineSloaps) {
            array.add(lineSloap);
        }
        this.getCOSObject().setItem("S", array);
    }
    
    public float[] getCoordSystemOrigin() {
        final COSArray o = (COSArray)this.getCOSObject().getDictionaryObject("O");
        if (o != null) {
            return o.toFloatArray();
        }
        return null;
    }
    
    public void setCoordSystemOrigin(final float[] coordSystemOrigin) {
        final COSArray array = new COSArray();
        array.setFloatArray(coordSystemOrigin);
        this.getCOSObject().setItem("O", array);
    }
    
    public float getCYX() {
        return this.getCOSObject().getFloat("CYX");
    }
    
    public void setCYX(final float cyx) {
        this.getCOSObject().setFloat("CYX", cyx);
    }
}
