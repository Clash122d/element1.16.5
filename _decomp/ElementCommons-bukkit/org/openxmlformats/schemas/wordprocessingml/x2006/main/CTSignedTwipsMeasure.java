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

public interface CTSignedTwipsMeasure extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctsignedtwipsmeasure1037type");
    
    Object getVal();
    
    STSignedTwipsMeasure xgetVal();
    
    void setVal(final Object p0);
    
    void xsetVal(final STSignedTwipsMeasure p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTSignedTwipsMeasure newInstance() {
            return (CTSignedTwipsMeasure)getTypeLoader().newInstance(CTSignedTwipsMeasure.type, null);
        }
        
        public static CTSignedTwipsMeasure newInstance(final XmlOptions options) {
            return (CTSignedTwipsMeasure)getTypeLoader().newInstance(CTSignedTwipsMeasure.type, options);
        }
        
        public static CTSignedTwipsMeasure parse(final String xmlAsString) throws XmlException {
            return (CTSignedTwipsMeasure)getTypeLoader().parse(xmlAsString, CTSignedTwipsMeasure.type, null);
        }
        
        public static CTSignedTwipsMeasure parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTSignedTwipsMeasure)getTypeLoader().parse(xmlAsString, CTSignedTwipsMeasure.type, options);
        }
        
        public static CTSignedTwipsMeasure parse(final File file) throws XmlException, IOException {
            return (CTSignedTwipsMeasure)getTypeLoader().parse(file, CTSignedTwipsMeasure.type, null);
        }
        
        public static CTSignedTwipsMeasure parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTSignedTwipsMeasure)getTypeLoader().parse(file, CTSignedTwipsMeasure.type, options);
        }
        
        public static CTSignedTwipsMeasure parse(final URL u) throws XmlException, IOException {
            return (CTSignedTwipsMeasure)getTypeLoader().parse(u, CTSignedTwipsMeasure.type, null);
        }
        
        public static CTSignedTwipsMeasure parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTSignedTwipsMeasure)getTypeLoader().parse(u, CTSignedTwipsMeasure.type, options);
        }
        
        public static CTSignedTwipsMeasure parse(final InputStream is) throws XmlException, IOException {
            return (CTSignedTwipsMeasure)getTypeLoader().parse(is, CTSignedTwipsMeasure.type, null);
        }
        
        public static CTSignedTwipsMeasure parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTSignedTwipsMeasure)getTypeLoader().parse(is, CTSignedTwipsMeasure.type, options);
        }
        
        public static CTSignedTwipsMeasure parse(final Reader r) throws XmlException, IOException {
            return (CTSignedTwipsMeasure)getTypeLoader().parse(r, CTSignedTwipsMeasure.type, null);
        }
        
        public static CTSignedTwipsMeasure parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTSignedTwipsMeasure)getTypeLoader().parse(r, CTSignedTwipsMeasure.type, options);
        }
        
        public static CTSignedTwipsMeasure parse(final XMLStreamReader sr) throws XmlException {
            return (CTSignedTwipsMeasure)getTypeLoader().parse(sr, CTSignedTwipsMeasure.type, null);
        }
        
        public static CTSignedTwipsMeasure parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTSignedTwipsMeasure)getTypeLoader().parse(sr, CTSignedTwipsMeasure.type, options);
        }
        
        public static CTSignedTwipsMeasure parse(final Node node) throws XmlException {
            return (CTSignedTwipsMeasure)getTypeLoader().parse(node, CTSignedTwipsMeasure.type, null);
        }
        
        public static CTSignedTwipsMeasure parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTSignedTwipsMeasure)getTypeLoader().parse(node, CTSignedTwipsMeasure.type, options);
        }
        
        private Factory() {
        }
    }
}
