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

public interface CTAxisUnit extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctaxisunitead7type");
    
    double getVal();
    
    STAxisUnit xgetVal();
    
    void setVal(final double p0);
    
    void xsetVal(final STAxisUnit p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTAxisUnit newInstance() {
            return (CTAxisUnit)getTypeLoader().newInstance(CTAxisUnit.type, null);
        }
        
        public static CTAxisUnit newInstance(final XmlOptions options) {
            return (CTAxisUnit)getTypeLoader().newInstance(CTAxisUnit.type, options);
        }
        
        public static CTAxisUnit parse(final String xmlAsString) throws XmlException {
            return (CTAxisUnit)getTypeLoader().parse(xmlAsString, CTAxisUnit.type, null);
        }
        
        public static CTAxisUnit parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTAxisUnit)getTypeLoader().parse(xmlAsString, CTAxisUnit.type, options);
        }
        
        public static CTAxisUnit parse(final File file) throws XmlException, IOException {
            return (CTAxisUnit)getTypeLoader().parse(file, CTAxisUnit.type, null);
        }
        
        public static CTAxisUnit parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTAxisUnit)getTypeLoader().parse(file, CTAxisUnit.type, options);
        }
        
        public static CTAxisUnit parse(final URL u) throws XmlException, IOException {
            return (CTAxisUnit)getTypeLoader().parse(u, CTAxisUnit.type, null);
        }
        
        public static CTAxisUnit parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTAxisUnit)getTypeLoader().parse(u, CTAxisUnit.type, options);
        }
        
        public static CTAxisUnit parse(final InputStream is) throws XmlException, IOException {
            return (CTAxisUnit)getTypeLoader().parse(is, CTAxisUnit.type, null);
        }
        
        public static CTAxisUnit parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTAxisUnit)getTypeLoader().parse(is, CTAxisUnit.type, options);
        }
        
        public static CTAxisUnit parse(final Reader r) throws XmlException, IOException {
            return (CTAxisUnit)getTypeLoader().parse(r, CTAxisUnit.type, null);
        }
        
        public static CTAxisUnit parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTAxisUnit)getTypeLoader().parse(r, CTAxisUnit.type, options);
        }
        
        public static CTAxisUnit parse(final XMLStreamReader sr) throws XmlException {
            return (CTAxisUnit)getTypeLoader().parse(sr, CTAxisUnit.type, null);
        }
        
        public static CTAxisUnit parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTAxisUnit)getTypeLoader().parse(sr, CTAxisUnit.type, options);
        }
        
        public static CTAxisUnit parse(final Node node) throws XmlException {
            return (CTAxisUnit)getTypeLoader().parse(node, CTAxisUnit.type, null);
        }
        
        public static CTAxisUnit parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTAxisUnit)getTypeLoader().parse(node, CTAxisUnit.type, options);
        }
        
        private Factory() {
        }
    }
}
