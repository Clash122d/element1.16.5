// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.extension.svg;

import org.apache.batik.bridge.SVGUtilities;
import java.awt.Shape;
import java.awt.geom.GeneralPath;
import org.apache.batik.bridge.BridgeException;
import org.apache.batik.bridge.UnitProcessor;
import org.apache.batik.gvt.ShapeNode;
import org.w3c.dom.Element;
import org.apache.batik.bridge.BridgeContext;
import org.apache.batik.bridge.Bridge;
import org.apache.batik.bridge.SVGDecoratedShapeElementBridge;

public class BatikStarElementBridge extends SVGDecoratedShapeElementBridge implements BatikExtConstants
{
    @Override
    public String getNamespaceURI() {
        return "http://xml.apache.org/batik/ext";
    }
    
    @Override
    public String getLocalName() {
        return "star";
    }
    
    @Override
    public Bridge getInstance() {
        return new BatikStarElementBridge();
    }
    
    @Override
    protected void buildShape(final BridgeContext ctx, final Element e, final ShapeNode shapeNode) {
        final org.apache.batik.parser.UnitProcessor.Context uctx = UnitProcessor.createContext(ctx, e);
        String s = e.getAttributeNS(null, "cx");
        float cx = 0.0f;
        if (s.length() != 0) {
            cx = UnitProcessor.svgHorizontalCoordinateToUserSpace(s, "cx", uctx);
        }
        s = e.getAttributeNS(null, "cy");
        float cy = 0.0f;
        if (s.length() != 0) {
            cy = UnitProcessor.svgVerticalCoordinateToUserSpace(s, "cy", uctx);
        }
        s = e.getAttributeNS(null, "r");
        if (s.length() == 0) {
            throw new BridgeException(ctx, e, "attribute.missing", new Object[] { "r", s });
        }
        final float r = UnitProcessor.svgOtherLengthToUserSpace(s, "r", uctx);
        s = e.getAttributeNS(null, "ir");
        if (s.length() == 0) {
            throw new BridgeException(ctx, e, "attribute.missing", new Object[] { "ir", s });
        }
        final float ir = UnitProcessor.svgOtherLengthToUserSpace(s, "ir", uctx);
        final int sides = convertSides(e, "sides", 3, ctx);
        final GeneralPath gp = new GeneralPath();
        final double SECTOR = 6.283185307179586 / sides;
        final double HALF_PI = 1.5707963267948966;
        for (int i = 0; i < sides; ++i) {
            double angle = i * SECTOR - 1.5707963267948966;
            double x = cx + ir * Math.cos(angle);
            double y = cy - ir * Math.sin(angle);
            if (i == 0) {
                gp.moveTo((float)x, (float)y);
            }
            else {
                gp.lineTo((float)x, (float)y);
            }
            angle = (i + 0.5) * SECTOR - 1.5707963267948966;
            x = cx + r * Math.cos(angle);
            y = cy - r * Math.sin(angle);
            gp.lineTo((float)x, (float)y);
        }
        gp.closePath();
        shapeNode.setShape(gp);
    }
    
    protected static int convertSides(final Element filterElement, final String attrName, final int defaultValue, final BridgeContext ctx) {
        final String s = filterElement.getAttributeNS(null, attrName);
        if (s.length() == 0) {
            return defaultValue;
        }
        int ret = 0;
        try {
            ret = SVGUtilities.convertSVGInteger(s);
        }
        catch (final NumberFormatException nfEx) {
            throw new BridgeException(ctx, filterElement, nfEx, "attribute.malformed", new Object[] { attrName, s });
        }
        if (ret < 3) {
            throw new BridgeException(ctx, filterElement, "attribute.malformed", new Object[] { attrName, s });
        }
        return ret;
    }
}
