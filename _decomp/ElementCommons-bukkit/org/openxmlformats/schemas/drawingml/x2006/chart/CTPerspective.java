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

public interface CTPerspective extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctperspectivefd2atype");
    
    short getVal();
    
    STPerspective xgetVal();
    
    boolean isSetVal();
    
    void setVal(final short p0);
    
    void xsetVal(final STPerspective p0);
    
    void unsetVal();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTPerspective newInstance() {
            return (CTPerspective)getTypeLoader().newInstance(CTPerspective.type, null);
        }
        
        public static CTPerspective newInstance(final XmlOptions options) {
            return (CTPerspective)getTypeLoader().newInstance(CTPerspective.type, options);
        }
        
        public static CTPerspective parse(final String xmlAsString) throws XmlException {
            return (CTPerspective)getTypeLoader().parse(xmlAsString, CTPerspective.type, null);
        }
        
        public static CTPerspective parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTPerspective)getTypeLoader().parse(xmlAsString, CTPerspective.type, options);
        }
        
        public static CTPerspective parse(final File file) throws XmlException, IOException {
            return (CTPerspective)getTypeLoader().parse(file, CTPerspective.type, null);
        }
        
        public static CTPerspective parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTPerspective)getTypeLoader().parse(file, CTPerspective.type, options);
        }
        
        public static CTPerspective parse(final URL u) throws XmlException, IOException {
            return (CTPerspective)getTypeLoader().parse(u, CTPerspective.type, null);
        }
        
        public static CTPerspective parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTPerspective)getTypeLoader().parse(u, CTPerspective.type, options);
        }
        
        public static CTPerspective parse(final InputStream is) throws XmlException, IOException {
            return (CTPerspective)getTypeLoader().parse(is, CTPerspective.type, null);
        }
        
        public static CTPerspective parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTPerspective)getTypeLoader().parse(is, CTPerspective.type, options);
        }
        
        public static CTPerspective parse(final Reader r) throws XmlException, IOException {
            return (CTPerspective)getTypeLoader().parse(r, CTPerspective.type, null);
        }
        
        public static CTPerspective parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTPerspective)getTypeLoader().parse(r, CTPerspective.type, options);
        }
        
        public static CTPerspective parse(final XMLStreamReader sr) throws XmlException {
            return (CTPerspective)getTypeLoader().parse(sr, CTPerspective.type, null);
        }
        
        public static CTPerspective parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTPerspective)getTypeLoader().parse(sr, CTPerspective.type, options);
        }
        
        public static CTPerspective parse(final Node node) throws XmlException {
            return (CTPerspective)getTypeLoader().parse(node, CTPerspective.type, null);
        }
        
        public static CTPerspective parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTPerspective)getTypeLoader().parse(node, CTPerspective.type, options);
        }
        
        private Factory() {
        }
    }
}
