// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.swing.gvt;

import java.awt.event.ComponentEvent;

public interface JGVTComponentListener
{
    public static final int COMPONENT_TRANSFORM_CHANGED = 1337;
    
    void componentTransformChanged(final ComponentEvent p0);
}
