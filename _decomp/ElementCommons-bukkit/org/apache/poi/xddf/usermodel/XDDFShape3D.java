// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.xddf.usermodel;

import org.apache.poi.util.Internal;
import org.openxmlformats.schemas.drawingml.x2006.main.CTShape3D;

public class XDDFShape3D
{
    private CTShape3D shape;
    
    protected XDDFShape3D(final CTShape3D shape) {
        this.shape = shape;
    }
    
    @Internal
    public CTShape3D getXmlObject() {
        return this.shape;
    }
}
