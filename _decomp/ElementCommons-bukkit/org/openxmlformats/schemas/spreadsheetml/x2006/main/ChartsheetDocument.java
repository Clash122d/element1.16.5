// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main;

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

public interface ChartsheetDocument extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("chartsheet99dedoctype");
    
    CTChartsheet getChartsheet();
    
    void setChartsheet(final CTChartsheet p0);
    
    CTChartsheet addNewChartsheet();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static ChartsheetDocument newInstance() {
            return (ChartsheetDocument)getTypeLoader().newInstance(ChartsheetDocument.type, null);
        }
        
        public static ChartsheetDocument newInstance(final XmlOptions options) {
            return (ChartsheetDocument)getTypeLoader().newInstance(ChartsheetDocument.type, options);
        }
        
        public static ChartsheetDocument parse(final String xmlAsString) throws XmlException {
            return (ChartsheetDocument)getTypeLoader().parse(xmlAsString, ChartsheetDocument.type, null);
        }
        
        public static ChartsheetDocument parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (ChartsheetDocument)getTypeLoader().parse(xmlAsString, ChartsheetDocument.type, options);
        }
        
        public static ChartsheetDocument parse(final File file) throws XmlException, IOException {
            return (ChartsheetDocument)getTypeLoader().parse(file, ChartsheetDocument.type, null);
        }
        
        public static ChartsheetDocument parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (ChartsheetDocument)getTypeLoader().parse(file, ChartsheetDocument.type, options);
        }
        
        public static ChartsheetDocument parse(final URL u) throws XmlException, IOException {
            return (ChartsheetDocument)getTypeLoader().parse(u, ChartsheetDocument.type, null);
        }
        
        public static ChartsheetDocument parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (ChartsheetDocument)getTypeLoader().parse(u, ChartsheetDocument.type, options);
        }
        
        public static ChartsheetDocument parse(final InputStream is) throws XmlException, IOException {
            return (ChartsheetDocument)getTypeLoader().parse(is, ChartsheetDocument.type, null);
        }
        
        public static ChartsheetDocument parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (ChartsheetDocument)getTypeLoader().parse(is, ChartsheetDocument.type, options);
        }
        
        public static ChartsheetDocument parse(final Reader r) throws XmlException, IOException {
            return (ChartsheetDocument)getTypeLoader().parse(r, ChartsheetDocument.type, null);
        }
        
        public static ChartsheetDocument parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (ChartsheetDocument)getTypeLoader().parse(r, ChartsheetDocument.type, options);
        }
        
        public static ChartsheetDocument parse(final XMLStreamReader sr) throws XmlException {
            return (ChartsheetDocument)getTypeLoader().parse(sr, ChartsheetDocument.type, null);
        }
        
        public static ChartsheetDocument parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (ChartsheetDocument)getTypeLoader().parse(sr, ChartsheetDocument.type, options);
        }
        
        public static ChartsheetDocument parse(final Node node) throws XmlException {
            return (ChartsheetDocument)getTypeLoader().parse(node, ChartsheetDocument.type, null);
        }
        
        public static ChartsheetDocument parse(final Node node, final XmlOptions options) throws XmlException {
            return (ChartsheetDocument)getTypeLoader().parse(node, ChartsheetDocument.type, options);
        }
        
        private Factory() {
        }
    }
}
