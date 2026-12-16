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

public interface STAlgClass extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stalgclassc7f6type");
    public static final Enum HASH = Enum.forString("hash");
    public static final Enum CUSTOM = Enum.forString("custom");
    public static final int INT_HASH = 1;
    public static final int INT_CUSTOM = 2;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_HASH = 1;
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
            table = new Table(new Enum[] { new Enum("hash", 1), new Enum("custom", 2) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STAlgClass newValue(final Object obj) {
            return (STAlgClass)STAlgClass.type.newValue(obj);
        }
        
        public static STAlgClass newInstance() {
            return (STAlgClass)getTypeLoader().newInstance(STAlgClass.type, null);
        }
        
        public static STAlgClass newInstance(final XmlOptions options) {
            return (STAlgClass)getTypeLoader().newInstance(STAlgClass.type, options);
        }
        
        public static STAlgClass parse(final String xmlAsString) throws XmlException {
            return (STAlgClass)getTypeLoader().parse(xmlAsString, STAlgClass.type, null);
        }
        
        public static STAlgClass parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STAlgClass)getTypeLoader().parse(xmlAsString, STAlgClass.type, options);
        }
        
        public static STAlgClass parse(final File file) throws XmlException, IOException {
            return (STAlgClass)getTypeLoader().parse(file, STAlgClass.type, null);
        }
        
        public static STAlgClass parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STAlgClass)getTypeLoader().parse(file, STAlgClass.type, options);
        }
        
        public static STAlgClass parse(final URL u) throws XmlException, IOException {
            return (STAlgClass)getTypeLoader().parse(u, STAlgClass.type, null);
        }
        
        public static STAlgClass parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STAlgClass)getTypeLoader().parse(u, STAlgClass.type, options);
        }
        
        public static STAlgClass parse(final InputStream is) throws XmlException, IOException {
            return (STAlgClass)getTypeLoader().parse(is, STAlgClass.type, null);
        }
        
        public static STAlgClass parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STAlgClass)getTypeLoader().parse(is, STAlgClass.type, options);
        }
        
        public static STAlgClass parse(final Reader r) throws XmlException, IOException {
            return (STAlgClass)getTypeLoader().parse(r, STAlgClass.type, null);
        }
        
        public static STAlgClass parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STAlgClass)getTypeLoader().parse(r, STAlgClass.type, options);
        }
        
        public static STAlgClass parse(final XMLStreamReader sr) throws XmlException {
            return (STAlgClass)getTypeLoader().parse(sr, STAlgClass.type, null);
        }
        
        public static STAlgClass parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STAlgClass)getTypeLoader().parse(sr, STAlgClass.type, options);
        }
        
        public static STAlgClass parse(final Node node) throws XmlException {
            return (STAlgClass)getTypeLoader().parse(node, STAlgClass.type, null);
        }
        
        public static STAlgClass parse(final Node node, final XmlOptions options) throws XmlException {
            return (STAlgClass)getTypeLoader().parse(node, STAlgClass.type, options);
        }
        
        private Factory() {
        }
    }
}
