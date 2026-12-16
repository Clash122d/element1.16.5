// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.xddf.usermodel.chart;

public interface XDDFNumericalDataSource<T extends Number> extends XDDFDataSource<T>
{
    void setFormatCode(final String p0);
    
    default boolean isLiteral() {
        return false;
    }
}
