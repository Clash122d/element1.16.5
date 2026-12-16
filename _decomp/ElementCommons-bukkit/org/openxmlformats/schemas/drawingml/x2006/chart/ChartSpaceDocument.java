// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.chart;

import org.w3c.dom.Node;
import javax.xml.stream.XMLStreamReader;
import java.io.Reader;
import java.io.InputStream;
import java.net.URL;
import java.io.IOException;
import java.io.File;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlOptions;
import org.apache.poi.schemas.ooxml.system.ooxml.TypeSystemHolder;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface ChartSpaceDocument extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("chartspace36e0doctype");
    
    CTChartSpace getChartSpace();
    
    void setChartSpace(final CTChartSpace p0);
    
    CTChartSpace addNewChartSpace();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static ChartSpaceDocument newInstance() {
            return (ChartSpaceDocument)getTypeLoader().newInstance(ChartSpaceDocument.type, null);
        }
        
        public static ChartSpaceDocument newInstance(final XmlOptions options) {
            return (ChartSpaceDocument)getTypeLoader().newInstance(ChartSpaceDocument.type, options);
        }
        
        public static ChartSpaceDocument parse(final String xmlAsString) throws XmlException {
            return (ChartSpaceDocument)getTypeLoader().parse(xmlAsString, ChartSpaceDocument.type, null);
        }
        
        public static ChartSpaceDocument parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (ChartSpaceDocument)getTypeLoader().parse(xmlAsString, ChartSpaceDocument.type, options);
        }
        
        public static ChartSpaceDocument parse(final File file) throws XmlException, IOException {
            return (ChartSpaceDocument)getTypeLoader().parse(file, ChartSpaceDocument.type, null);
        }
        
        public static ChartSpaceDocument parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (ChartSpaceDocument)getTypeLoader().parse(file, ChartSpaceDocument.type, options);
        }
        
        public static ChartSpaceDocument parse(final URL u) throws XmlException, IOException {
            return (ChartSpaceDocument)getTypeLoader().parse(u, ChartSpaceDocument.type, null);
        }
        
        public static ChartSpaceDocument parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (ChartSpaceDocument)getTypeLoader().parse(u, ChartSpaceDocument.type, options);
        }
        
        public static ChartSpaceDocument parse(final InputStream is) throws XmlException, IOException {
            return (ChartSpaceDocument)getTypeLoader().parse(is, ChartSpaceDocument.type, null);
        }
        
        public static ChartSpaceDocument parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (ChartSpaceDocument)getTypeLoader().parse(is, ChartSpaceDocument.type, options);
        }
        
        public static ChartSpaceDocument parse(final Reader r) throws XmlException, IOException {
            return (ChartSpaceDocument)getTypeLoader().parse(r, ChartSpaceDocument.type, null);
        }
        
        public static ChartSpaceDocument parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (ChartSpaceDocument)getTypeLoader().parse(r, ChartSpaceDocument.type, options);
        }
        
        public static ChartSpaceDocument parse(final XMLStreamReader sr) throws XmlException {
            return (ChartSpaceDocument)getTypeLoader().parse(sr, ChartSpaceDocument.type, null);
        }
        
        public static ChartSpaceDocument parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (ChartSpaceDocument)getTypeLoader().parse(sr, ChartSpaceDocument.type, options);
        }
        
        public static ChartSpaceDocument parse(final Node node) throws XmlException {
            return (ChartSpaceDocument)getTypeLoader().parse(node, ChartSpaceDocument.type, null);
        }
        
        public static ChartSpaceDocument parse(final Node node, final XmlOptions options) throws XmlException {
            return (ChartSpaceDocument)getTypeLoader().parse(node, ChartSpaceDocument.type, options);
        }
        
        private Factory() {
        }
    }
}
