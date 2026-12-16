// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.graphics.blend;

public abstract class SeparableBlendMode extends BlendMode
{
    SeparableBlendMode() {
    }
    
    public abstract float blendChannel(final float p0, final float p1);
}
