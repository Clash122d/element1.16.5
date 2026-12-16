// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.svggen;

import java.util.List;
import java.awt.Rectangle;
import java.awt.image.BufferedImageOp;

public interface SVGFilterConverter extends SVGSyntax
{
    SVGFilterDescriptor toSVG(final BufferedImageOp p0, final Rectangle p1);
    
    List getDefinitionSet();
}
