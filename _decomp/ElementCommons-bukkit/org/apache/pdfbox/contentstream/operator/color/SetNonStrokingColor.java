// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.contentstream.operator.color;

import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace;
import org.apache.pdfbox.pdmodel.graphics.color.PDColor;

public class SetNonStrokingColor extends SetColor
{
    @Override
    protected PDColor getColor() {
        return this.context.getGraphicsState().getNonStrokingColor();
    }
    
    @Override
    protected void setColor(final PDColor color) {
        this.context.getGraphicsState().setNonStrokingColor(color);
    }
    
    @Override
    protected PDColorSpace getColorSpace() {
        return this.context.getGraphicsState().getNonStrokingColorSpace();
    }
    
    @Override
    public String getName() {
        return "sc";
    }
}
