// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main;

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

public interface CTSignedHpsMeasure extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctsignedhpsmeasure3099type");
    
    Object getVal();
    
    STSignedHpsMeasure xgetVal();
    
    void setVal(final Object p0);
    
    void xsetVal(final STSignedHpsMeasure p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTSignedHpsMeasure newInstance() {
            return (CTSignedHpsMeasure)getTypeLoader().newInstance(CTSignedHpsMeasure.type, null);
        }
        
        public static CTSignedHpsMeasure newInstance(final XmlOptions options) {
            return (CTSignedHpsMeasure)getTypeLoader().newInstance(CTSignedHpsMeasure.type, options);
        }
        
        public static CTSignedHpsMeasure parse(final String xmlAsString) throws XmlException {
            return (CTSignedHpsMeasure)getTypeLoader().parse(xmlAsString, CTSignedHpsMeasure.type, null);
        }
        
        public static CTSignedHpsMeasure parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTSignedHpsMeasure)getTypeLoader().parse(xmlAsString, CTSignedHpsMeasure.type, options);
        }
        
        public static CTSignedHpsMeasure parse(final File file) throws XmlException, IOException {
            return (CTSignedHpsMeasure)getTypeLoader().parse(file, CTSignedHpsMeasure.type, null);
        }
        
        public static CTSignedHpsMeasure parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTSignedHpsMeasure)getTypeLoader().parse(file, CTSignedHpsMeasure.type, options);
        }
        
        public static CTSignedHpsMeasure parse(final URL u) throws XmlException, IOException {
            return (CTSignedHpsMeasure)getTypeLoader().parse(u, CTSignedHpsMeasure.type, null);
        }
        
        public static CTSignedHpsMeasure parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTSignedHpsMeasure)getTypeLoader().parse(u, CTSignedHpsMeasure.type, options);
        }
        
        public static CTSignedHpsMeasure parse(final InputStream is) throws XmlException, IOException {
            return (CTSignedHpsMeasure)getTypeLoader().parse(is, CTSignedHpsMeasure.type, null);
        }
        
        public static CTSignedHpsMeasure parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTSignedHpsMeasure)getTypeLoader().parse(is, CTSignedHpsMeasure.type, options);
        }
        
        public static CTSignedHpsMeasure parse(final Reader r) throws XmlException, IOException {
            return (CTSignedHpsMeasure)getTypeLoader().parse(r, CTSignedHpsMeasure.type, null);
        }
        
        public static CTSignedHpsMeasure parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTSignedHpsMeasure)getTypeLoader().parse(r, CTSignedHpsMeasure.type, options);
        }
        
        public static CTSignedHpsMeasure parse(final XMLStreamReader sr) throws XmlException {
            return (CTSignedHpsMeasure)getTypeLoader().parse(sr, CTSignedHpsMeasure.type, null);
        }
        
        public static CTSignedHpsMeasure parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTSignedHpsMeasure)getTypeLoader().parse(sr, CTSignedHpsMeasure.type, options);
        }
        
        public static CTSignedHpsMeasure parse(final Node node) throws XmlException {
            return (CTSignedHpsMeasure)getTypeLoader().parse(node, CTSignedHpsMeasure.type, null);
        }
        
        public static CTSignedHpsMeasure parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTSignedHpsMeasure)getTypeLoader().parse(node, CTSignedHpsMeasure.type, options);
        }
        
        private Factory() {
        }
    }
}
