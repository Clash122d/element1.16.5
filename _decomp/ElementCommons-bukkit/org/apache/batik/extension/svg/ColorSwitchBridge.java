// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.extension.svg;

import org.apache.batik.bridge.Bridge;
import org.w3c.dom.Node;
import java.awt.Color;
import org.apache.batik.bridge.SVGUtilities;
import java.awt.Paint;
import org.apache.batik.gvt.GraphicsNode;
import org.w3c.dom.Element;
import org.apache.batik.bridge.BridgeContext;
import org.apache.batik.bridge.PaintBridge;
import org.apache.batik.bridge.AbstractSVGBridge;

public class ColorSwitchBridge extends AbstractSVGBridge implements PaintBridge, BatikExtConstants
{
    @Override
    public String getNamespaceURI() {
        return "http://xml.apache.org/batik/ext";
    }
    
    @Override
    public String getLocalName() {
        return "colorSwitch";
    }
    
    @Override
    public Paint createPaint(final BridgeContext ctx, final Element paintElement, final Element paintedElement, final GraphicsNode paintedNode, final float opacity) {
        Element clrDef = null;
        for (Node n = paintElement.getFirstChild(); n != null; n = n.getNextSibling()) {
            if (n.getNodeType() == 1) {
                final Element ref = (Element)n;
                if (SVGUtilities.matchUserAgent(ref, ctx.getUserAgent())) {
                    clrDef = ref;
                    break;
                }
            }
        }
        if (clrDef == null) {
            return Color.black;
        }
        final Bridge bridge = ctx.getBridge(clrDef);
        if (bridge == null || !(bridge instanceof PaintBridge)) {
            return Color.black;
        }
        return ((PaintBridge)bridge).createPaint(ctx, clrDef, paintedElement, paintedNode, opacity);
    }
}
