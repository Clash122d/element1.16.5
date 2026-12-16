// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.java2d.color;

import java.awt.color.ColorSpace;

public abstract class AbstractDeviceSpecificColorSpace extends ColorSpace
{
    private static final long serialVersionUID = -4888985582872101875L;
    
    protected AbstractDeviceSpecificColorSpace(final int type, final int numcomponents) {
        super(type, numcomponents);
    }
}
