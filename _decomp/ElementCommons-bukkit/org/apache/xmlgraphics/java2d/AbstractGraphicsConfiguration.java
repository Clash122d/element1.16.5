// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.java2d;

import java.awt.image.VolatileImage;
import java.awt.GraphicsConfiguration;

public abstract class AbstractGraphicsConfiguration extends GraphicsConfiguration
{
    @Override
    public VolatileImage createCompatibleVolatileImage(final int width, final int height) {
        return null;
    }
    
    @Override
    public VolatileImage createCompatibleVolatileImage(final int width, final int height, final int transparency) {
        return null;
    }
}
