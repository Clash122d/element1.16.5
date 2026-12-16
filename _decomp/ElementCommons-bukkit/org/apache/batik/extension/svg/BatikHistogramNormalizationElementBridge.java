// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.extension.svg;

import org.apache.batik.ext.awt.image.renderable.PadRable8Bit;
import org.apache.batik.ext.awt.image.PadMode;
import org.apache.batik.bridge.BridgeException;
import org.apache.batik.bridge.SVGUtilities;
import java.util.Map;
import java.awt.geom.Rectangle2D;
import org.apache.batik.ext.awt.image.renderable.Filter;
import org.apache.batik.gvt.GraphicsNode;
import org.w3c.dom.Element;
import org.apache.batik.bridge.BridgeContext;
import org.apache.batik.bridge.Bridge;
import org.apache.batik.bridge.AbstractSVGFilterPrimitiveElementBridge;

public class BatikHistogramNormalizationElementBridge extends AbstractSVGFilterPrimitiveElementBridge implements BatikExtConstants
{
    @Override
    public String getNamespaceURI() {
        return "http://xml.apache.org/batik/ext";
    }
    
    @Override
    public String getLocalName() {
        return "histogramNormalization";
    }
    
    @Override
    public Bridge getInstance() {
        return new BatikHistogramNormalizationElementBridge();
    }
    
    @Override
    public Filter createFilter(final BridgeContext ctx, final Element filterElement, final Element filteredElement, final GraphicsNode filteredNode, final Filter inputFilter, final Rectangle2D filterRegion, final Map filterMap) {
        final Filter in = AbstractSVGFilterPrimitiveElementBridge.getIn(filterElement, filteredElement, filteredNode, inputFilter, filterMap, ctx);
        if (in == null) {
            return null;
        }
        final Filter sourceGraphics = filterMap.get("SourceGraphic");
        Rectangle2D defaultRegion;
        if (in == sourceGraphics) {
            defaultRegion = filterRegion;
        }
        else {
            defaultRegion = in.getBounds2D();
        }
        final Rectangle2D primitiveRegion = SVGUtilities.convertFilterPrimitiveRegion(filterElement, filteredElement, filteredNode, defaultRegion, filterRegion, ctx);
        float trim = 1.0f;
        final String s = filterElement.getAttributeNS(null, "trim");
        if (s.length() != 0) {
            try {
                trim = SVGUtilities.convertSVGNumber(s);
            }
            catch (final NumberFormatException nfEx) {
                throw new BridgeException(ctx, filterElement, nfEx, "attribute.malformed", new Object[] { "trim", s });
            }
        }
        if (trim < 0.0f) {
            trim = 0.0f;
        }
        else if (trim > 100.0f) {
            trim = 100.0f;
        }
        Filter filter = in;
        filter = new BatikHistogramNormalizationFilter8Bit(filter, trim / 100.0f);
        filter = new PadRable8Bit(filter, primitiveRegion, PadMode.ZERO_PAD);
        AbstractSVGFilterPrimitiveElementBridge.updateFilterMap(filterElement, filter, filterMap);
        AbstractSVGFilterPrimitiveElementBridge.handleColorInterpolationFilters(filter, filterElement);
        return filter;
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
