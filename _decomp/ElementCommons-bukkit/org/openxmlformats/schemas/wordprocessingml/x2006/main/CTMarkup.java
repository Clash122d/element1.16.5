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
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTMarkup extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctmarkup2d80type");
    
    BigInteger getId();
    
    STDecimalNumber xgetId();
    
    void setId(final BigInteger p0);
    
    void xsetId(final STDecimalNumber p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTMarkup newInstance() {
            return (CTMarkup)getTypeLoader().newInstance(CTMarkup.type, null);
        }
        
        public static CTMarkup newInstance(final XmlOptions options) {
            return (CTMarkup)getTypeLoader().newInstance(CTMarkup.type, options);
        }
        
        public static CTMarkup parse(final String xmlAsString) throws XmlException {
            return (CTMarkup)getTypeLoader().parse(xmlAsString, CTMarkup.type, null);
        }
        
        public static CTMarkup parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTMarkup)getTypeLoader().parse(xmlAsString, CTMarkup.type, options);
        }
        
        public static CTMarkup parse(final File file) throws XmlException, IOException {
            return (CTMarkup)getTypeLoader().parse(file, CTMarkup.type, null);
        }
        
        public static CTMarkup parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTMarkup)getTypeLoader().parse(file, CTMarkup.type, options);
        }
        
        public static CTMarkup parse(final URL u) throws XmlException, IOException {
            return (CTMarkup)getTypeLoader().parse(u, CTMarkup.type, null);
        }
        
        public static CTMarkup parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTMarkup)getTypeLoader().parse(u, CTMarkup.type, options);
        }
        
        public static CTMarkup parse(final InputStream is) throws XmlException, IOException {
            return (CTMarkup)getTypeLoader().parse(is, CTMarkup.type, null);
        }
        
        public static CTMarkup parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTMarkup)getTypeLoader().parse(is, CTMarkup.type, options);
        }
        
        public static CTMarkup parse(final Reader r) throws XmlException, IOException {
            return (CTMarkup)getTypeLoader().parse(r, CTMarkup.type, null);
        }
        
        public static CTMarkup parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTMarkup)getTypeLoader().parse(r, CTMarkup.type, options);
        }
        
        public static CTMarkup parse(final XMLStreamReader sr) throws XmlException {
            return (CTMarkup)getTypeLoader().parse(sr, CTMarkup.type, null);
        }
        
        public static CTMarkup parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTMarkup)getTypeLoader().parse(sr, CTMarkup.type, options);
        }
        
        public static CTMarkup parse(final Node node) throws XmlException {
            return (CTMarkup)getTypeLoader().parse(node, CTMarkup.type, null);
        }
        
        public static CTMarkup parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTMarkup)getTypeLoader().parse(node, CTMarkup.type, options);
        }
        
        private Factory() {
        }
    }
}
