// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.officeDocument.x2006.sharedTypes;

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
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlString;

public interface STCryptProv extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stcryptprov36a7type");
    public static final Enum RSA_AES = Enum.forString("rsaAES");
    public static final Enum RSA_FULL = Enum.forString("rsaFull");
    public static final Enum CUSTOM = Enum.forString("custom");
    public static final int INT_RSA_AES = 1;
    public static final int INT_RSA_FULL = 2;
    public static final int INT_CUSTOM = 3;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_RSA_AES = 1;
        static final int INT_RSA_FULL = 2;
        static final int INT_CUSTOM = 3;
        public static final Table table;
        private static final long serialVersionUID = 1L;
        
        public static Enum forString(final String s) {
            return (Enum)Enum.table.forString(s);
        }
        
        public static Enum forInt(final int i) {
            return (Enum)Enum.table.forInt(i);
        }
        
        private Enum(final String s, final int i) {
            super(s, i);
        }
        
        private Object readResolve() {
            return forInt(this.intValue());
        }
        
        static {
            table = new Table(new Enum[] { new Enum("rsaAES", 1), new Enum("rsaFull", 2), new Enum("custom", 3) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STCryptProv newValue(final Object obj) {
            return (STCryptProv)STCryptProv.type.newValue(obj);
        }
        
        public static STCryptProv newInstance() {
            return (STCryptProv)getTypeLoader().newInstance(STCryptProv.type, null);
        }
        
        public static STCryptProv newInstance(final XmlOptions options) {
            return (STCryptProv)getTypeLoader().newInstance(STCryptProv.type, options);
        }
        
        public static STCryptProv parse(final String xmlAsString) throws XmlException {
            return (STCryptProv)getTypeLoader().parse(xmlAsString, STCryptProv.type, null);
        }
        
        public static STCryptProv parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STCryptProv)getTypeLoader().parse(xmlAsString, STCryptProv.type, options);
        }
        
        public static STCryptProv parse(final File file) throws XmlException, IOException {
            return (STCryptProv)getTypeLoader().parse(file, STCryptProv.type, null);
        }
        
        public static STCryptProv parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STCryptProv)getTypeLoader().parse(file, STCryptProv.type, options);
        }
        
        public static STCryptProv parse(final URL u) throws XmlException, IOException {
            return (STCryptProv)getTypeLoader().parse(u, STCryptProv.type, null);
        }
        
        public static STCryptProv parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STCryptProv)getTypeLoader().parse(u, STCryptProv.type, options);
        }
        
        public static STCryptProv parse(final InputStream is) throws XmlException, IOException {
            return (STCryptProv)getTypeLoader().parse(is, STCryptProv.type, null);
        }
        
        public static STCryptProv parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STCryptProv)getTypeLoader().parse(is, STCryptProv.type, options);
        }
        
        public static STCryptProv parse(final Reader r) throws XmlException, IOException {
            return (STCryptProv)getTypeLoader().parse(r, STCryptProv.type, null);
        }
        
        public static STCryptProv parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STCryptProv)getTypeLoader().parse(r, STCryptProv.type, options);
        }
        
        public static STCryptProv parse(final XMLStreamReader sr) throws XmlException {
            return (STCryptProv)getTypeLoader().parse(sr, STCryptProv.type, null);
        }
        
        public static STCryptProv parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STCryptProv)getTypeLoader().parse(sr, STCryptProv.type, options);
        }
        
        public static STCryptProv parse(final Node node) throws XmlException {
            return (STCryptProv)getTypeLoader().parse(node, STCryptProv.type, null);
        }
        
        public static STCryptProv parse(final Node node, final XmlOptions options) throws XmlException {
            return (STCryptProv)getTypeLoader().parse(node, STCryptProv.type, options);
        }
        
        private Factory() {
        }
    }
}
