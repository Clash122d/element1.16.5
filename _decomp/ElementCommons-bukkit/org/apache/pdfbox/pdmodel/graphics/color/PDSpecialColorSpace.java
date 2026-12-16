// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.graphics.color;

import org.apache.pdfbox.cos.COSBase;

public abstract class PDSpecialColorSpace extends PDColorSpace
{
    @Override
    public COSBase getCOSObject() {
        return this.array;
    }
}
