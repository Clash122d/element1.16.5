// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.loader.impl;

import java.awt.Toolkit;
import java.awt.GraphicsEnvironment;
import org.apache.xmlgraphics.image.loader.ImageContext;

public class DefaultImageContext implements ImageContext
{
    private final float sourceResolution;
    
    public DefaultImageContext() {
        if (GraphicsEnvironment.isHeadless()) {
            this.sourceResolution = 72.0f;
        }
        else {
            this.sourceResolution = (float)Toolkit.getDefaultToolkit().getScreenResolution();
        }
    }
    
    @Override
    public float getSourceResolution() {
        return this.sourceResolution;
    }
}
