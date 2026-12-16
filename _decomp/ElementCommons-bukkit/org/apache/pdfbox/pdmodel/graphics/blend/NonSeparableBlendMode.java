// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.graphics.blend;

public abstract class NonSeparableBlendMode extends BlendMode
{
    NonSeparableBlendMode() {
    }
    
    public abstract void blend(final float[] p0, final float[] p1, final float[] p2);
}
