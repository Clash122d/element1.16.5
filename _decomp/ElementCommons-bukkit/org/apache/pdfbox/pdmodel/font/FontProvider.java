// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.font;

import java.util.List;

public abstract class FontProvider
{
    public abstract String toDebugString();
    
    public abstract List<? extends FontInfo> getFontInfo();
}
