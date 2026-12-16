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

public interface CTGapAmount extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctgapamountdd98type");
    
    Object getVal();
    
    STGapAmount xgetVal();
    
    boolean isSetVal();
    
    void setVal(final Object p0);
    
    void xsetVal(final STGapAmount p0);
    
    void unsetVal();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTGapAmount newInstance() {
            return (CTGapAmount)getTypeLoader().newInstance(CTGapAmount.type, null);
        }
        
        public static CTGapAmount newInstance(final XmlOptions options) {
            return (CTGapAmount)getTypeLoader().newInstance(CTGapAmount.type, options);
        }
        
        public static CTGapAmount parse(final String xmlAsString) throws XmlException {
            return (CTGapAmount)getTypeLoader().parse(xmlAsString, CTGapAmount.type, null);
        }
        
        public static CTGapAmount parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTGapAmount)getTypeLoader().parse(xmlAsString, CTGapAmount.type, options);
        }
        
        public static CTGapAmount parse(final File file) throws XmlException, IOException {
            return (CTGapAmount)getTypeLoader().parse(file, CTGapAmount.type, null);
        }
        
        public static CTGapAmount parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTGapAmount)getTypeLoader().parse(file, CTGapAmount.type, options);
        }
        
        public static CTGapAmount parse(final URL u) throws XmlException, IOException {
            return (CTGapAmount)getTypeLoader().parse(u, CTGapAmount.type, null);
        }
        
        public static CTGapAmount parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTGapAmount)getTypeLoader().parse(u, CTGapAmount.type, options);
        }
        
        public static CTGapAmount parse(final InputStream is) throws XmlException, IOException {
            return (CTGapAmount)getTypeLoader().parse(is, CTGapAmount.type, null);
        }
        
        public static CTGapAmount parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTGapAmount)getTypeLoader().parse(is, CTGapAmount.type, options);
        }
        
        public static CTGapAmount parse(final Reader r) throws XmlException, IOException {
            return (CTGapAmount)getTypeLoader().parse(r, CTGapAmount.type, null);
        }
        
        public static CTGapAmount parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTGapAmount)getTypeLoader().parse(r, CTGapAmount.type, options);
        }
        
        public static CTGapAmount parse(final XMLStreamReader sr) throws XmlException {
            return (CTGapAmount)getTypeLoader().parse(sr, CTGapAmount.type, null);
        }
        
        public static CTGapAmount parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTGapAmount)getTypeLoader().parse(sr, CTGapAmount.type, options);
        }
        
        public static CTGapAmount parse(final Node node) throws XmlException {
            return (CTGapAmount)getTypeLoader().parse(node, CTGapAmount.type, null);
        }
        
        public static CTGapAmount parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTGapAmount)getTypeLoader().parse(node, CTGapAmount.type, options);
        }
        
        private Factory() {
        }
    }
}
