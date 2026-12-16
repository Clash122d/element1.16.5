// 
// Decompiled by Procyon v0.6.0
// 

package org.w3c.dom.svg;

public interface SVGTests
{
    SVGStringList getRequiredFeatures();
    
    SVGStringList getRequiredExtensions();
    
    SVGStringList getSystemLanguage();
    
    boolean hasExtension(final String p0);
}
