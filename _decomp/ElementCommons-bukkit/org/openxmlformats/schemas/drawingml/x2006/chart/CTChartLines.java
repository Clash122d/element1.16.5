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
import org.openxmlformats.schemas.drawingml.x2006.main.CTShapeProperties;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTChartLines extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctchartlines979btype");
    
    CTShapeProperties getSpPr();
    
    boolean isSetSpPr();
    
    void setSpPr(final CTShapeProperties p0);
    
    CTShapeProperties addNewSpPr();
    
    void unsetSpPr();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTChartLines newInstance() {
            return (CTChartLines)getTypeLoader().newInstance(CTChartLines.type, null);
        }
        
        public static CTChartLines newInstance(final XmlOptions options) {
            return (CTChartLines)getTypeLoader().newInstance(CTChartLines.type, options);
        }
        
        public static CTChartLines parse(final String xmlAsString) throws XmlException {
            return (CTChartLines)getTypeLoader().parse(xmlAsString, CTChartLines.type, null);
        }
        
        public static CTChartLines parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTChartLines)getTypeLoader().parse(xmlAsString, CTChartLines.type, options);
        }
        
        public static CTChartLines parse(final File file) throws XmlException, IOException {
            return (CTChartLines)getTypeLoader().parse(file, CTChartLines.type, null);
        }
        
        public static CTChartLines parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTChartLines)getTypeLoader().parse(file, CTChartLines.type, options);
        }
        
        public static CTChartLines parse(final URL u) throws XmlException, IOException {
            return (CTChartLines)getTypeLoader().parse(u, CTChartLines.type, null);
        }
        
        public static CTChartLines parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTChartLines)getTypeLoader().parse(u, CTChartLines.type, options);
        }
        
        public static CTChartLines parse(final InputStream is) throws XmlException, IOException {
            return (CTChartLines)getTypeLoader().parse(is, CTChartLines.type, null);
        }
        
        public static CTChartLines parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTChartLines)getTypeLoader().parse(is, CTChartLines.type, options);
        }
        
        public static CTChartLines parse(final Reader r) throws XmlException, IOException {
            return (CTChartLines)getTypeLoader().parse(r, CTChartLines.type, null);
        }
        
        public static CTChartLines parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTChartLines)getTypeLoader().parse(r, CTChartLines.type, options);
        }
        
        public static CTChartLines parse(final XMLStreamReader sr) throws XmlException {
            return (CTChartLines)getTypeLoader().parse(sr, CTChartLines.type, null);
        }
        
        public static CTChartLines parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTChartLines)getTypeLoader().parse(sr, CTChartLines.type, options);
        }
        
        public static CTChartLines parse(final Node node) throws XmlException {
            return (CTChartLines)getTypeLoader().parse(node, CTChartLines.type, null);
        }
        
        public static CTChartLines parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTChartLines)getTypeLoader().parse(node, CTChartLines.type, options);
        }
        
        private Factory() {
        }
    }
}
