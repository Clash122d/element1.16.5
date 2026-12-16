// 
// Decompiled by Procyon v0.6.0
// 

package org.codehaus.jettison.mapped;

public class DefaultConverter implements TypeConverter
{
    private static final String ENFORCE_32BIT_INTEGER_KEY = "jettison.mapped.typeconverter.enforce_32bit_integer";
    public static final boolean ENFORCE_32BIT_INTEGER;
    private boolean enforce32BitInt;
    
    static {
        ENFORCE_32BIT_INTEGER = Boolean.getBoolean("jettison.mapped.typeconverter.enforce_32bit_integer");
    }
    
    public DefaultConverter() {
        this.enforce32BitInt = DefaultConverter.ENFORCE_32BIT_INTEGER;
    }
    
    public void setEnforce32BitInt(final boolean enforce32BitInt) {
        this.enforce32BitInt = enforce32BitInt;
    }
    
    @Override
    public Object convertToJSONPrimitive(final String text) {
        if (text == null) {
            return text;
        }
        Object primitive = null;
        try {
            primitive = (this.enforce32BitInt ? Integer.valueOf(text) : ((long)Long.valueOf(text)));
        }
        catch (final Exception ex) {}
        if (primitive == null) {
            try {
                final Double v = Double.valueOf(text);
                if (!v.isInfinite() && !v.isNaN()) {
                    primitive = v;
                }
                else {
                    primitive = text;
                }
            }
            catch (final Exception ex2) {}
        }
        if (primitive == null && (text.trim().equalsIgnoreCase("true") || text.trim().equalsIgnoreCase("false"))) {
            primitive = Boolean.valueOf(text);
        }
        if (primitive == null || !primitive.toString().equals(text)) {
            primitive = text;
        }
        return primitive;
    }
}
