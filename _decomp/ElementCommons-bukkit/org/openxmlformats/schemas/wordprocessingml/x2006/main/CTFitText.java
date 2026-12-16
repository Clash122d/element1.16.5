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
import java.math.BigInteger;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STTwipsMeasure;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTFitText extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctfittexta474type");
    
    Object getVal();
    
    STTwipsMeasure xgetVal();
    
    void setVal(final Object p0);
    
    void xsetVal(final STTwipsMeasure p0);
    
    BigInteger getId();
    
    STDecimalNumber xgetId();
    
    boolean isSetId();
    
    void setId(final BigInteger p0);
    
    void xsetId(final STDecimalNumber p0);
    
    void unsetId();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTFitText newInstance() {
            return (CTFitText)getTypeLoader().newInstance(CTFitText.type, null);
        }
        
        public static CTFitText newInstance(final XmlOptions options) {
            return (CTFitText)getTypeLoader().newInstance(CTFitText.type, options);
        }
        
        public static CTFitText parse(final String xmlAsString) throws XmlException {
            return (CTFitText)getTypeLoader().parse(xmlAsString, CTFitText.type, null);
        }
        
        public static CTFitText parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTFitText)getTypeLoader().parse(xmlAsString, CTFitText.type, options);
        }
        
        public static CTFitText parse(final File file) throws XmlException, IOException {
            return (CTFitText)getTypeLoader().parse(file, CTFitText.type, null);
        }
        
        public static CTFitText parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTFitText)getTypeLoader().parse(file, CTFitText.type, options);
        }
        
        public static CTFitText parse(final URL u) throws XmlException, IOException {
            return (CTFitText)getTypeLoader().parse(u, CTFitText.type, null);
        }
        
        public static CTFitText parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTFitText)getTypeLoader().parse(u, CTFitText.type, options);
        }
        
        public static CTFitText parse(final InputStream is) throws XmlException, IOException {
            return (CTFitText)getTypeLoader().parse(is, CTFitText.type, null);
        }
        
        public static CTFitText parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTFitText)getTypeLoader().parse(is, CTFitText.type, options);
        }
        
        public static CTFitText parse(final Reader r) throws XmlException, IOException {
            return (CTFitText)getTypeLoader().parse(r, CTFitText.type, null);
        }
        
        public static CTFitText parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTFitText)getTypeLoader().parse(r, CTFitText.type, options);
        }
        
        public static CTFitText parse(final XMLStreamReader sr) throws XmlException {
            return (CTFitText)getTypeLoader().parse(sr, CTFitText.type, null);
        }
        
        public static CTFitText parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTFitText)getTypeLoader().parse(sr, CTFitText.type, options);
        }
        
        public static CTFitText parse(final Node node) throws XmlException {
            return (CTFitText)getTypeLoader().parse(node, CTFitText.type, null);
        }
        
        public static CTFitText parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTFitText)getTypeLoader().parse(node, CTFitText.type, options);
        }
        
        private Factory() {
        }
    }
}
