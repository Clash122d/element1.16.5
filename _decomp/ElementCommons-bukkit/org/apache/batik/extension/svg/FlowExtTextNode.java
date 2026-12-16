// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.extension.svg;

import org.apache.batik.bridge.TextPainter;
import org.apache.batik.bridge.TextNode;

public class FlowExtTextNode extends TextNode
{
    public FlowExtTextNode() {
        this.textPainter = FlowExtTextPainter.getInstance();
    }
    
    @Override
    public void setTextPainter(final TextPainter textPainter) {
        if (textPainter == null) {
            this.textPainter = FlowExtTextPainter.getInstance();
        }
        else {
            this.textPainter = textPainter;
        }
    }
}
