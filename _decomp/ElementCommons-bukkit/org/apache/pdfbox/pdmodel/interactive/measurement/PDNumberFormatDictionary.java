// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.measurement;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.common.COSObjectable;

public class PDNumberFormatDictionary implements COSObjectable
{
    public static final String TYPE = "NumberFormat";
    public static final String LABEL_SUFFIX_TO_VALUE = "S";
    public static final String LABEL_PREFIX_TO_VALUE = "P";
    public static final String FRACTIONAL_DISPLAY_DECIMAL = "D";
    public static final String FRACTIONAL_DISPLAY_FRACTION = "F";
    public static final String FRACTIONAL_DISPLAY_ROUND = "R";
    public static final String FRACTIONAL_DISPLAY_TRUNCATE = "T";
    private COSDictionary numberFormatDictionary;
    
    public PDNumberFormatDictionary() {
        (this.numberFormatDictionary = new COSDictionary()).setName(COSName.TYPE, "NumberFormat");
    }
    
    public PDNumberFormatDictionary(final COSDictionary dictionary) {
        this.numberFormatDictionary = dictionary;
    }
    
    @Override
    public COSDictionary getCOSObject() {
        return this.numberFormatDictionary;
    }
    
    public String getType() {
        return "NumberFormat";
    }
    
    public String getUnits() {
        return this.getCOSObject().getString("U");
    }
    
    public void setUnits(final String units) {
        this.getCOSObject().setString("U", units);
    }
    
    public float getConversionFactor() {
        return this.getCOSObject().getFloat("C");
    }
    
    public void setConversionFactor(final float conversionFactor) {
        this.getCOSObject().setFloat("C", conversionFactor);
    }
    
    public String getFractionalDisplay() {
        return this.getCOSObject().getString("F", "D");
    }
    
    public void setFractionalDisplay(final String fractionalDisplay) {
        if (fractionalDisplay == null || "D".equals(fractionalDisplay) || "F".equals(fractionalDisplay) || "R".equals(fractionalDisplay) || "T".equals(fractionalDisplay)) {
            this.getCOSObject().setString("F", fractionalDisplay);
            return;
        }
        throw new IllegalArgumentException("Value must be \"D\", \"F\", \"R\", or \"T\", (or null).");
    }
    
    public int getDenominator() {
        return this.getCOSObject().getInt("D");
    }
    
    public void setDenominator(final int denominator) {
        this.getCOSObject().setInt("D", denominator);
    }
    
    public boolean isFD() {
        return this.getCOSObject().getBoolean("FD", false);
    }
    
    public void setFD(final boolean fd) {
        this.getCOSObject().setBoolean("FD", fd);
    }
    
    public String getThousandsSeparator() {
        return this.getCOSObject().getString("RT", ",");
    }
    
    public void setThousandsSeparator(final String thousandsSeparator) {
        this.getCOSObject().setString("RT", thousandsSeparator);
    }
    
    public String getDecimalSeparator() {
        return this.getCOSObject().getString("RD", ".");
    }
    
    public void setDecimalSeparator(final String decimalSeparator) {
        this.getCOSObject().setString("RD", decimalSeparator);
    }
    
    public String getLabelPrefixString() {
        return this.getCOSObject().getString("PS", " ");
    }
    
    public void setLabelPrefixString(final String labelPrefixString) {
        this.getCOSObject().setString("PS", labelPrefixString);
    }
    
    public String getLabelSuffixString() {
        return this.getCOSObject().getString("SS", " ");
    }
    
    public void setLabelSuffixString(final String labelSuffixString) {
        this.getCOSObject().setString("SS", labelSuffixString);
    }
    
    public String getLabelPositionToValue() {
        return this.getCOSObject().getString("O", "S");
    }
    
    public void setLabelPositionToValue(final String labelPositionToValue) {
        if (labelPositionToValue == null || "P".equals(labelPositionToValue) || "S".equals(labelPositionToValue)) {
            this.getCOSObject().setString("O", labelPositionToValue);
            return;
        }
        throw new IllegalArgumentException("Value must be \"S\", or \"P\" (or null).");
    }
}
