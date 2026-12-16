// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.swing.svg;

public interface SVGLoadEventDispatcherListener
{
    void svgLoadEventDispatchStarted(final SVGLoadEventDispatcherEvent p0);
    
    void svgLoadEventDispatchCompleted(final SVGLoadEventDispatcherEvent p0);
    
    void svgLoadEventDispatchCancelled(final SVGLoadEventDispatcherEvent p0);
    
    void svgLoadEventDispatchFailed(final SVGLoadEventDispatcherEvent p0);
}
