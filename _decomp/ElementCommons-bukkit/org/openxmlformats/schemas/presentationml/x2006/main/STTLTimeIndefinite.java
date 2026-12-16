// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.presentationml.x2006.main;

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
import org.apache.xmlbeans.XmlToken;

public interface STTLTimeIndefinite extends XmlToken
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("sttltimeindefinite369btype");
    public static final Enum INDEFINITE = Enum.forString("indefinite");
    public static final int INT_INDEFINITE = 1;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_INDEFINITE = 1;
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
            table = new Table(new Enum[] { new Enum("indefinite", 1) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STTLTimeIndefinite newValue(final Object obj) {
            return (STTLTimeIndefinite)STTLTimeIndefinite.type.newValue(obj);
        }
        
        public static STTLTimeIndefinite newInstance() {
            return (STTLTimeIndefinite)getTypeLoader().newInstance(STTLTimeIndefinite.type, null);
        }
        
        public static STTLTimeIndefinite newInstance(final XmlOptions options) {
            return (STTLTimeIndefinite)getTypeLoader().newInstance(STTLTimeIndefinite.type, options);
        }
        
        public static STTLTimeIndefinite parse(final String xmlAsString) throws XmlException {
            return (STTLTimeIndefinite)getTypeLoader().parse(xmlAsString, STTLTimeIndefinite.type, null);
        }
        
        public static STTLTimeIndefinite parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STTLTimeIndefinite)getTypeLoader().parse(xmlAsString, STTLTimeIndefinite.type, options);
        }
        
        public static STTLTimeIndefinite parse(final File file) throws XmlException, IOException {
            return (STTLTimeIndefinite)getTypeLoader().parse(file, STTLTimeIndefinite.type, null);
        }
        
        public static STTLTimeIndefinite parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STTLTimeIndefinite)getTypeLoader().parse(file, STTLTimeIndefinite.type, options);
        }
        
        public static STTLTimeIndefinite parse(final URL u) throws XmlException, IOException {
            return (STTLTimeIndefinite)getTypeLoader().parse(u, STTLTimeIndefinite.type, null);
        }
        
        public static STTLTimeIndefinite parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STTLTimeIndefinite)getTypeLoader().parse(u, STTLTimeIndefinite.type, options);
        }
        
        public static STTLTimeIndefinite parse(final InputStream is) throws XmlException, IOException {
            return (STTLTimeIndefinite)getTypeLoader().parse(is, STTLTimeIndefinite.type, null);
        }
        
        public static STTLTimeIndefinite parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STTLTimeIndefinite)getTypeLoader().parse(is, STTLTimeIndefinite.type, options);
        }
        
        public static STTLTimeIndefinite parse(final Reader r) throws XmlException, IOException {
            return (STTLTimeIndefinite)getTypeLoader().parse(r, STTLTimeIndefinite.type, null);
        }
        
        public static STTLTimeIndefinite parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STTLTimeIndefinite)getTypeLoader().parse(r, STTLTimeIndefinite.type, options);
        }
        
        public static STTLTimeIndefinite parse(final XMLStreamReader sr) throws XmlException {
            return (STTLTimeIndefinite)getTypeLoader().parse(sr, STTLTimeIndefinite.type, null);
        }
        
        public static STTLTimeIndefinite parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STTLTimeIndefinite)getTypeLoader().parse(sr, STTLTimeIndefinite.type, options);
        }
        
        public static STTLTimeIndefinite parse(final Node node) throws XmlException {
            return (STTLTimeIndefinite)getTypeLoader().parse(node, STTLTimeIndefinite.type, null);
        }
        
        public static STTLTimeIndefinite parse(final Node node, final XmlOptions options) throws XmlException {
            return (STTLTimeIndefinite)getTypeLoader().parse(node, STTLTimeIndefinite.type, options);
        }
        
        private Factory() {
        }
    }
}
