// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.xddf.usermodel;

import org.apache.poi.util.Internal;
import org.openxmlformats.schemas.drawingml.x2006.main.CTConnectionSite;

public class XDDFConnectionSite
{
    private CTConnectionSite site;
    
    @Internal
    protected XDDFConnectionSite(final CTConnectionSite site) {
        this.site = site;
    }
    
    @Internal
    public CTConnectionSite getXmlObject() {
        return this.site;
    }
}
