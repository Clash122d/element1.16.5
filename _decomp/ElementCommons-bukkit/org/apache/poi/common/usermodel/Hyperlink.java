// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.common.usermodel;

public interface Hyperlink
{
    String getAddress();
    
    void setAddress(final String p0);
    
    String getLabel();
    
    void setLabel(final String p0);
    
    HyperlinkType getType();
}
