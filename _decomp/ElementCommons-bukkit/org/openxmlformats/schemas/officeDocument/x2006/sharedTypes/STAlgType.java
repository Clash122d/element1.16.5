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

public interface STAlgType extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stalgtypecaa6type");
    public static final Enum TYPE_ANY = Enum.forString("typeAny");
    public static final Enum CUSTOM = Enum.forString("custom");
    public static final int INT_TYPE_ANY = 1;
    public static final int INT_CUSTOM = 2;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_TYPE_ANY = 1;
        static final int INT_CUSTOM = 2;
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
            table = new Table(new Enum[] { new Enum("typeAny", 1), new Enum("custom", 2) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STAlgType newValue(final Object obj) {
            return (STAlgType)STAlgType.type.newValue(obj);
        }
        
        public static STAlgType newInstance() {
            return (STAlgType)getTypeLoader().newInstance(STAlgType.type, null);
        }
        
        public static STAlgType newInstance(final XmlOptions options) {
            return (STAlgType)getTypeLoader().newInstance(STAlgType.type, options);
        }
        
        public static STAlgType parse(final String xmlAsString) throws XmlException {
            return (STAlgType)getTypeLoader().parse(xmlAsString, STAlgType.type, null);
        }
        
        public static STAlgType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STAlgType)getTypeLoader().parse(xmlAsString, STAlgType.type, options);
        }
        
        public static STAlgType parse(final File file) throws XmlException, IOException {
            return (STAlgType)getTypeLoader().parse(file, STAlgType.type, null);
        }
        
        public static STAlgType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STAlgType)getTypeLoader().parse(file, STAlgType.type, options);
        }
        
        public static STAlgType parse(final URL u) throws XmlException, IOException {
            return (STAlgType)getTypeLoader().parse(u, STAlgType.type, null);
        }
        
        public static STAlgType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STAlgType)getTypeLoader().parse(u, STAlgType.type, options);
        }
        
        public static STAlgType parse(final InputStream is) throws XmlException, IOException {
            return (STAlgType)getTypeLoader().parse(is, STAlgType.type, null);
        }
        
        public static STAlgType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STAlgType)getTypeLoader().parse(is, STAlgType.type, options);
        }
        
        public static STAlgType parse(final Reader r) throws XmlException, IOException {
            return (STAlgType)getTypeLoader().parse(r, STAlgType.type, null);
        }
        
        public static STAlgType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STAlgType)getTypeLoader().parse(r, STAlgType.type, options);
        }
        
        public static STAlgType parse(final XMLStreamReader sr) throws XmlException {
            return (STAlgType)getTypeLoader().parse(sr, STAlgType.type, null);
        }
        
        public static STAlgType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STAlgType)getTypeLoader().parse(sr, STAlgType.type, options);
        }
        
        public static STAlgType parse(final Node node) throws XmlException {
            return (STAlgType)getTypeLoader().parse(node, STAlgType.type, null);
        }
        
        public static STAlgType parse(final Node node, final XmlOptions options) throws XmlException {
            return (STAlgType)getTypeLoader().parse(node, STAlgType.type, options);
        }
        
        private Factory() {
        }
    }
}
