// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.extension.svg;

import org.w3c.dom.Element;
import org.apache.batik.bridge.Bridge;
import org.apache.batik.bridge.BridgeContext;
import java.util.List;
import java.util.Collections;
import java.util.Arrays;
import java.util.Iterator;
import org.apache.batik.bridge.BridgeExtension;

public class BatikBridgeExtension implements BridgeExtension
{
    @Override
    public float getPriority() {
        return 1.0f;
    }
    
    @Override
    public Iterator getImplementedExtensions() {
        final String[] extensions = { "http://xml.apache.org/batik/ext/poly/1.0", "http://xml.apache.org/batik/ext/star/1.0", "http://xml.apache.org/batik/ext/histogramNormalization/1.0", "http://xml.apache.org/batik/ext/colorSwitch/1.0", "http://xml.apache.org/batik/ext/flowText/1.0" };
        final List v = Arrays.asList(extensions);
        return Collections.unmodifiableList((List<?>)v).iterator();
    }
    
    @Override
    public String getAuthor() {
        return "Thomas DeWeese";
    }
    
    @Override
    public String getContactAddress() {
        return "deweese@apache.org";
    }
    
    @Override
    public String getURL() {
        return "http://xml.apache.org/batik";
    }
    
    @Override
    public String getDescription() {
        return "Example extension to standard SVG shape tags";
    }
    
    @Override
    public void registerTags(final BridgeContext ctx) {
        ctx.putBridge(new BatikRegularPolygonElementBridge());
        ctx.putBridge(new BatikStarElementBridge());
        ctx.putBridge(new BatikHistogramNormalizationElementBridge());
        ctx.putBridge(new BatikFlowTextElementBridge());
        ctx.putBridge(new ColorSwitchBridge());
    }
    
    @Override
    public boolean isDynamicElement(final Element e) {
        return false;
    }
}
