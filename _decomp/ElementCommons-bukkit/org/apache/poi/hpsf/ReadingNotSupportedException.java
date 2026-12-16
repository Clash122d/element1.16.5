// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.hpsf;

public class ReadingNotSupportedException extends UnsupportedVariantTypeException
{
    public ReadingNotSupportedException(final long variantType, final Object value) {
        super(variantType, value);
    }
}
