// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.graphics.color;

import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSBase;

public abstract class PDDeviceColorSpace extends PDColorSpace
{
    @Override
    public String toString() {
        return this.getName();
    }
    
    @Override
    public COSBase getCOSObject() {
        return COSName.getPDFName(this.getName());
    }
}
