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

public interface CTDecimalNumber extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctdecimalnumbera518type");
    
    BigInteger getVal();
    
    STDecimalNumber xgetVal();
    
    void setVal(final BigInteger p0);
    
    void xsetVal(final STDecimalNumber p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTDecimalNumber newInstance() {
            return (CTDecimalNumber)getTypeLoader().newInstance(CTDecimalNumber.type, null);
        }
        
        public static CTDecimalNumber newInstance(final XmlOptions options) {
            return (CTDecimalNumber)getTypeLoader().newInstance(CTDecimalNumber.type, options);
        }
        
        public static CTDecimalNumber parse(final String xmlAsString) throws XmlException {
            return (CTDecimalNumber)getTypeLoader().parse(xmlAsString, CTDecimalNumber.type, null);
        }
        
        public static CTDecimalNumber parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTDecimalNumber)getTypeLoader().parse(xmlAsString, CTDecimalNumber.type, options);
        }
        
        public static CTDecimalNumber parse(final File file) throws XmlException, IOException {
            return (CTDecimalNumber)getTypeLoader().parse(file, CTDecimalNumber.type, null);
        }
        
        public static CTDecimalNumber parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTDecimalNumber)getTypeLoader().parse(file, CTDecimalNumber.type, options);
        }
        
        public static CTDecimalNumber parse(final URL u) throws XmlException, IOException {
            return (CTDecimalNumber)getTypeLoader().parse(u, CTDecimalNumber.type, null);
        }
        
        public static CTDecimalNumber parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTDecimalNumber)getTypeLoader().parse(u, CTDecimalNumber.type, options);
        }
        
        public static CTDecimalNumber parse(final InputStream is) throws XmlException, IOException {
            return (CTDecimalNumber)getTypeLoader().parse(is, CTDecimalNumber.type, null);
        }
        
        public static CTDecimalNumber parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTDecimalNumber)getTypeLoader().parse(is, CTDecimalNumber.type, options);
        }
        
        public static CTDecimalNumber parse(final Reader r) throws XmlException, IOException {
            return (CTDecimalNumber)getTypeLoader().parse(r, CTDecimalNumber.type, null);
        }
        
        public static CTDecimalNumber parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTDecimalNumber)getTypeLoader().parse(r, CTDecimalNumber.type, options);
        }
        
        public static CTDecimalNumber parse(final XMLStreamReader sr) throws XmlException {
            return (CTDecimalNumber)getTypeLoader().parse(sr, CTDecimalNumber.type, null);
        }
        
        public static CTDecimalNumber parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTDecimalNumber)getTypeLoader().parse(sr, CTDecimalNumber.type, options);
        }
        
        public static CTDecimalNumber parse(final Node node) throws XmlException {
            return (CTDecimalNumber)getTypeLoader().parse(node, CTDecimalNumber.type, null);
        }
        
        public static CTDecimalNumber parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTDecimalNumber)getTypeLoader().parse(node, CTDecimalNumber.type, options);
        }
        
        private Factory() {
        }
    }
}
