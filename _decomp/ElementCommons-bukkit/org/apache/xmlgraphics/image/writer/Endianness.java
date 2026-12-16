// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.writer;

public enum Endianness
{
    DEFAULT, 
    LITTLE_ENDIAN, 
    BIG_ENDIAN;
    
    public static Endianness getEndianType(final String value) {
        if (value != null) {
            for (final Endianness endianValue : values()) {
                if (endianValue.toString().equalsIgnoreCase(value)) {
                    return endianValue;
                }
            }
        }
        return null;
    }
}
