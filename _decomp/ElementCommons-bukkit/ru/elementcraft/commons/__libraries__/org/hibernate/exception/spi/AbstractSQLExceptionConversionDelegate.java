// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.exception.spi;

public abstract class AbstractSQLExceptionConversionDelegate implements SQLExceptionConversionDelegate
{
    private final ConversionContext conversionContext;
    
    protected AbstractSQLExceptionConversionDelegate(final ConversionContext conversionContext) {
        this.conversionContext = conversionContext;
    }
    
    protected ConversionContext getConversionContext() {
        return this.conversionContext;
    }
}
