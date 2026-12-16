// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.extension.svg;

import org.apache.batik.dom.AbstractDocument;
import org.w3c.dom.Element;
import org.w3c.dom.Document;
import org.apache.batik.dom.ExtensibleDOMImplementation;
import org.apache.batik.dom.DomExtension;

public class BatikDomExtension implements DomExtension, BatikExtConstants
{
    @Override
    public float getPriority() {
        return 1.0f;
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
    public void registerTags(final ExtensibleDOMImplementation di) {
        di.registerCustomElementFactory("http://xml.apache.org/batik/ext", "regularPolygon", new BatikRegularPolygonElementFactory());
        di.registerCustomElementFactory("http://xml.apache.org/batik/ext", "star", new BatikStarElementFactory());
        di.registerCustomElementFactory("http://xml.apache.org/batik/ext", "histogramNormalization", new BatikHistogramNormalizationElementFactory());
        di.registerCustomElementFactory("http://xml.apache.org/batik/ext", "colorSwitch", new ColorSwitchElementFactory());
        di.registerCustomElementFactory("http://xml.apache.org/batik/ext", "flowText", new FlowTextElementFactory());
        di.registerCustomElementFactory("http://xml.apache.org/batik/ext", "flowDiv", new FlowDivElementFactory());
        di.registerCustomElementFactory("http://xml.apache.org/batik/ext", "flowPara", new FlowParaElementFactory());
        di.registerCustomElementFactory("http://xml.apache.org/batik/ext", "flowRegionBreak", new FlowRegionBreakElementFactory());
        di.registerCustomElementFactory("http://xml.apache.org/batik/ext", "flowRegion", new FlowRegionElementFactory());
        di.registerCustomElementFactory("http://xml.apache.org/batik/ext", "flowLine", new FlowLineElementFactory());
        di.registerCustomElementFactory("http://xml.apache.org/batik/ext", "flowSpan", new FlowSpanElementFactory());
    }
    
    protected static class BatikRegularPolygonElementFactory implements ExtensibleDOMImplementation.ElementFactory
    {
        public BatikRegularPolygonElementFactory() {
        }
        
        @Override
        public Element create(final String prefix, final Document doc) {
            return new BatikRegularPolygonElement(prefix, (AbstractDocument)doc);
        }
    }
    
    protected static class BatikStarElementFactory implements ExtensibleDOMImplementation.ElementFactory
    {
        public BatikStarElementFactory() {
        }
        
        @Override
        public Element create(final String prefix, final Document doc) {
            return new BatikStarElement(prefix, (AbstractDocument)doc);
        }
    }
    
    protected static class BatikHistogramNormalizationElementFactory implements ExtensibleDOMImplementation.ElementFactory
    {
        public BatikHistogramNormalizationElementFactory() {
        }
        
        @Override
        public Element create(final String prefix, final Document doc) {
            return new BatikHistogramNormalizationElement(prefix, (AbstractDocument)doc);
        }
    }
    
    protected static class ColorSwitchElementFactory implements ExtensibleDOMImplementation.ElementFactory
    {
        public ColorSwitchElementFactory() {
        }
        
        @Override
        public Element create(final String prefix, final Document doc) {
            return new ColorSwitchElement(prefix, (AbstractDocument)doc);
        }
    }
    
    protected static class FlowTextElementFactory implements ExtensibleDOMImplementation.ElementFactory
    {
        public FlowTextElementFactory() {
        }
        
        @Override
        public Element create(final String prefix, final Document doc) {
            return new FlowTextElement(prefix, (AbstractDocument)doc);
        }
    }
    
    protected static class FlowDivElementFactory implements ExtensibleDOMImplementation.ElementFactory
    {
        public FlowDivElementFactory() {
        }
        
        @Override
        public Element create(final String prefix, final Document doc) {
            return new FlowDivElement(prefix, (AbstractDocument)doc);
        }
    }
    
    protected static class FlowParaElementFactory implements ExtensibleDOMImplementation.ElementFactory
    {
        public FlowParaElementFactory() {
        }
        
        @Override
        public Element create(final String prefix, final Document doc) {
            return new FlowParaElement(prefix, (AbstractDocument)doc);
        }
    }
    
    protected static class FlowRegionBreakElementFactory implements ExtensibleDOMImplementation.ElementFactory
    {
        public FlowRegionBreakElementFactory() {
        }
        
        @Override
        public Element create(final String prefix, final Document doc) {
            return new FlowRegionBreakElement(prefix, (AbstractDocument)doc);
        }
    }
    
    protected static class FlowRegionElementFactory implements ExtensibleDOMImplementation.ElementFactory
    {
        public FlowRegionElementFactory() {
        }
        
        @Override
        public Element create(final String prefix, final Document doc) {
            return new FlowRegionElement(prefix, (AbstractDocument)doc);
        }
    }
    
    protected static class FlowLineElementFactory implements ExtensibleDOMImplementation.ElementFactory
    {
        public FlowLineElementFactory() {
        }
        
        @Override
        public Element create(final String prefix, final Document doc) {
            return new FlowLineElement(prefix, (AbstractDocument)doc);
        }
    }
    
    protected static class FlowSpanElementFactory implements ExtensibleDOMImplementation.ElementFactory
    {
        public FlowSpanElementFactory() {
        }
        
        @Override
        public Element create(final String prefix, final Document doc) {
            return new FlowSpanElement(prefix, (AbstractDocument)doc);
        }
    }
}
