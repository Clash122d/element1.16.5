// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.cos;

import java.io.OutputStream;
import java.io.IOException;
import java.math.BigDecimal;

public class COSFloat extends COSNumber
{
    private BigDecimal value;
    private String valueAsString;
    
    public COSFloat(final float aFloat) {
        this.value = new BigDecimal(String.valueOf(aFloat));
        this.valueAsString = this.removeNullDigits(this.value.toPlainString());
    }
    
    public COSFloat(final String aFloat) throws IOException {
        try {
            this.valueAsString = aFloat;
            this.value = new BigDecimal(this.valueAsString);
            this.checkMinMaxValues();
        }
        catch (final NumberFormatException e) {
            if (aFloat.startsWith("--")) {
                this.valueAsString = aFloat.substring(1);
            }
            else {
                if (!aFloat.matches("^0\\.0*\\-\\d+")) {
                    throw new IOException("Error expected floating point number actual='" + aFloat + "'", e);
                }
                this.valueAsString = "-" + this.valueAsString.replaceFirst("\\-", "");
            }
            try {
                this.value = new BigDecimal(this.valueAsString);
                this.checkMinMaxValues();
            }
            catch (final NumberFormatException e2) {
                throw new IOException("Error expected floating point number actual='" + aFloat + "'", e2);
            }
        }
    }
    
    private void checkMinMaxValues() {
        float floatValue = this.value.floatValue();
        final double doubleValue = this.value.doubleValue();
        boolean valueReplaced = false;
        if (floatValue == Float.NEGATIVE_INFINITY || floatValue == Float.POSITIVE_INFINITY) {
            if (Math.abs(doubleValue) > 3.4028234663852886E38) {
                floatValue = Float.MAX_VALUE * ((floatValue == Float.POSITIVE_INFINITY) ? 1 : -1);
                valueReplaced = true;
            }
        }
        else if (floatValue == 0.0f && doubleValue != 0.0 && Math.abs(doubleValue) < 1.1754943508222875E-38) {
            valueReplaced = true;
        }
        if (valueReplaced) {
            this.value = BigDecimal.valueOf(floatValue);
            this.valueAsString = this.removeNullDigits(this.value.toPlainString());
        }
    }
    
    private String removeNullDigits(String plainStringValue) {
        if (plainStringValue.indexOf(46) > -1 && !plainStringValue.endsWith(".0")) {
            while (plainStringValue.endsWith("0") && !plainStringValue.endsWith(".0")) {
                plainStringValue = plainStringValue.substring(0, plainStringValue.length() - 1);
            }
        }
        return plainStringValue;
    }
    
    @Override
    public float floatValue() {
        return this.value.floatValue();
    }
    
    @Override
    @Deprecated
    public double doubleValue() {
        return this.value.doubleValue();
    }
    
    @Override
    public long longValue() {
        return this.value.longValue();
    }
    
    @Override
    public int intValue() {
        return this.value.intValue();
    }
    
    @Override
    public boolean equals(final Object o) {
        return o instanceof COSFloat && Float.floatToIntBits(((COSFloat)o).value.floatValue()) == Float.floatToIntBits(this.value.floatValue());
    }
    
    @Override
    public int hashCode() {
        return this.value.hashCode();
    }
    
    @Override
    public String toString() {
        return "COSFloat{" + this.valueAsString + "}";
    }
    
    @Override
    public Object accept(final ICOSVisitor visitor) throws IOException {
        return visitor.visitFromFloat(this);
    }
    
    public void writePDF(final OutputStream output) throws IOException {
        output.write(this.valueAsString.getBytes("ISO-8859-1"));
    }
}
