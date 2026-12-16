// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.image;

import java.awt.Composite;
import java.awt.AlphaComposite;
import java.awt.RenderingHints;
import java.awt.Graphics2D;
import java.awt.Graphics;

public final class GraphicsUtil
{
    public static void enableAA(final Graphics graphics) {
        ((Graphics2D)graphics).setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
    }
    
    public static void setAlpha(final Graphics graphics, final float alpha) {
        ((Graphics2D)graphics).setComposite(AlphaComposite.getInstance(3, alpha));
    }
}
