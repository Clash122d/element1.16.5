// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.swing.svg;

import org.apache.batik.gvt.GraphicsNode;
import java.util.EventObject;

public class GVTTreeBuilderEvent extends EventObject
{
    protected GraphicsNode gvtRoot;
    
    public GVTTreeBuilderEvent(final Object source, final GraphicsNode root) {
        super(source);
        this.gvtRoot = root;
    }
    
    public GraphicsNode getGVTRoot() {
        return this.gvtRoot;
    }
}
