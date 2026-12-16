// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.ss.usermodel;

public interface DifferentialStyleProvider
{
    BorderFormatting getBorderFormatting();
    
    FontFormatting getFontFormatting();
    
    ExcelNumberFormat getNumberFormat();
    
    PatternFormatting getPatternFormatting();
    
    int getStripeSize();
}
