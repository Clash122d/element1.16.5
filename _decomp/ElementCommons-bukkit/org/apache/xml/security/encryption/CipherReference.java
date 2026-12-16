// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.encryption;

import org.w3c.dom.Attr;

public interface CipherReference
{
    String getURI();
    
    Attr getURIAsAttr();
    
    Transforms getTransforms();
    
    void setTransforms(final Transforms p0);
}
