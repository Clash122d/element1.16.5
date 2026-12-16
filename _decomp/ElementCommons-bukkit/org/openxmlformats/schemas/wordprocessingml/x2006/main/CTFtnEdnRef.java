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
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STOnOff;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTFtnEdnRef extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctftnednref89eetype");
    
    Object getCustomMarkFollows();
    
    STOnOff xgetCustomMarkFollows();
    
    boolean isSetCustomMarkFollows();
    
    void setCustomMarkFollows(final Object p0);
    
    void xsetCustomMarkFollows(final STOnOff p0);
    
    void unsetCustomMarkFollows();
    
    BigInteger getId();
    
    STDecimalNumber xgetId();
    
    void setId(final BigInteger p0);
    
    void xsetId(final STDecimalNumber p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTFtnEdnRef newInstance() {
            return (CTFtnEdnRef)getTypeLoader().newInstance(CTFtnEdnRef.type, null);
        }
        
        public static CTFtnEdnRef newInstance(final XmlOptions options) {
            return (CTFtnEdnRef)getTypeLoader().newInstance(CTFtnEdnRef.type, options);
        }
        
        public static CTFtnEdnRef parse(final String xmlAsString) throws XmlException {
            return (CTFtnEdnRef)getTypeLoader().parse(xmlAsString, CTFtnEdnRef.type, null);
        }
        
        public static CTFtnEdnRef parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTFtnEdnRef)getTypeLoader().parse(xmlAsString, CTFtnEdnRef.type, options);
        }
        
        public static CTFtnEdnRef parse(final File file) throws XmlException, IOException {
            return (CTFtnEdnRef)getTypeLoader().parse(file, CTFtnEdnRef.type, null);
        }
        
        public static CTFtnEdnRef parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTFtnEdnRef)getTypeLoader().parse(file, CTFtnEdnRef.type, options);
        }
        
        public static CTFtnEdnRef parse(final URL u) throws XmlException, IOException {
            return (CTFtnEdnRef)getTypeLoader().parse(u, CTFtnEdnRef.type, null);
        }
        
        public static CTFtnEdnRef parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTFtnEdnRef)getTypeLoader().parse(u, CTFtnEdnRef.type, options);
        }
        
        public static CTFtnEdnRef parse(final InputStream is) throws XmlException, IOException {
            return (CTFtnEdnRef)getTypeLoader().parse(is, CTFtnEdnRef.type, null);
        }
        
        public static CTFtnEdnRef parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTFtnEdnRef)getTypeLoader().parse(is, CTFtnEdnRef.type, options);
        }
        
        public static CTFtnEdnRef parse(final Reader r) throws XmlException, IOException {
            return (CTFtnEdnRef)getTypeLoader().parse(r, CTFtnEdnRef.type, null);
        }
        
        public static CTFtnEdnRef parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTFtnEdnRef)getTypeLoader().parse(r, CTFtnEdnRef.type, options);
        }
        
        public static CTFtnEdnRef parse(final XMLStreamReader sr) throws XmlException {
            return (CTFtnEdnRef)getTypeLoader().parse(sr, CTFtnEdnRef.type, null);
        }
        
        public static CTFtnEdnRef parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTFtnEdnRef)getTypeLoader().parse(sr, CTFtnEdnRef.type, options);
        }
        
        public static CTFtnEdnRef parse(final Node node) throws XmlException {
            return (CTFtnEdnRef)getTypeLoader().parse(node, CTFtnEdnRef.type, null);
        }
        
        public static CTFtnEdnRef parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTFtnEdnRef)getTypeLoader().parse(node, CTFtnEdnRef.type, options);
        }
        
        private Factory() {
        }
    }
}
