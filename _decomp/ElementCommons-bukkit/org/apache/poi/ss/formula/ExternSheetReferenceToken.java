// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.ss.formula;

public interface ExternSheetReferenceToken
{
    int getExternSheetIndex();
    
    String format2DRefAsString();
}
