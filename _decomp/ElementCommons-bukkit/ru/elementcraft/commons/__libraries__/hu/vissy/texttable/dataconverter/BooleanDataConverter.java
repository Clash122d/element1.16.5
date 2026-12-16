// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.hu.vissy.texttable.dataconverter;

public class BooleanDataConverter implements DataConverter<Boolean>
{
    private String trueValue;
    private String falseValue;
    
    public BooleanDataConverter() {
        this.trueValue = "true";
        this.falseValue = "false";
    }
    
    public BooleanDataConverter(final String trueValue, final String falseValue) {
        this.trueValue = "true";
        this.falseValue = "false";
        this.trueValue = trueValue;
        this.falseValue = falseValue;
    }
    
    @Override
    public String convert(final Boolean data) {
        if (data == null) {
            return null;
        }
        return data ? this.trueValue : this.falseValue;
    }
    
    public String getTrueValue() {
        return this.trueValue;
    }
    
    public String getFalseValue() {
        return this.falseValue;
    }
}
