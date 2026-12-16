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
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlString;

public interface STFldCharType extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stfldchartype1eb4type");
    public static final Enum BEGIN = Enum.forString("begin");
    public static final Enum SEPARATE = Enum.forString("separate");
    public static final Enum END = Enum.forString("end");
    public static final int INT_BEGIN = 1;
    public static final int INT_SEPARATE = 2;
    public static final int INT_END = 3;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_BEGIN = 1;
        static final int INT_SEPARATE = 2;
        static final int INT_END = 3;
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
            table = new Table(new Enum[] { new Enum("begin", 1), new Enum("separate", 2), new Enum("end", 3) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STFldCharType newValue(final Object obj) {
            return (STFldCharType)STFldCharType.type.newValue(obj);
        }
        
        public static STFldCharType newInstance() {
            return (STFldCharType)getTypeLoader().newInstance(STFldCharType.type, null);
        }
        
        public static STFldCharType newInstance(final XmlOptions options) {
            return (STFldCharType)getTypeLoader().newInstance(STFldCharType.type, options);
        }
        
        public static STFldCharType parse(final String xmlAsString) throws XmlException {
            return (STFldCharType)getTypeLoader().parse(xmlAsString, STFldCharType.type, null);
        }
        
        public static STFldCharType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STFldCharType)getTypeLoader().parse(xmlAsString, STFldCharType.type, options);
        }
        
        public static STFldCharType parse(final File file) throws XmlException, IOException {
            return (STFldCharType)getTypeLoader().parse(file, STFldCharType.type, null);
        }
        
        public static STFldCharType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STFldCharType)getTypeLoader().parse(file, STFldCharType.type, options);
        }
        
        public static STFldCharType parse(final URL u) throws XmlException, IOException {
            return (STFldCharType)getTypeLoader().parse(u, STFldCharType.type, null);
        }
        
        public static STFldCharType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STFldCharType)getTypeLoader().parse(u, STFldCharType.type, options);
        }
        
        public static STFldCharType parse(final InputStream is) throws XmlException, IOException {
            return (STFldCharType)getTypeLoader().parse(is, STFldCharType.type, null);
        }
        
        public static STFldCharType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STFldCharType)getTypeLoader().parse(is, STFldCharType.type, options);
        }
        
        public static STFldCharType parse(final Reader r) throws XmlException, IOException {
            return (STFldCharType)getTypeLoader().parse(r, STFldCharType.type, null);
        }
        
        public static STFldCharType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STFldCharType)getTypeLoader().parse(r, STFldCharType.type, options);
        }
        
        public static STFldCharType parse(final XMLStreamReader sr) throws XmlException {
            return (STFldCharType)getTypeLoader().parse(sr, STFldCharType.type, null);
        }
        
        public static STFldCharType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STFldCharType)getTypeLoader().parse(sr, STFldCharType.type, options);
        }
        
        public static STFldCharType parse(final Node node) throws XmlException {
            return (STFldCharType)getTypeLoader().parse(node, STFldCharType.type, null);
        }
        
        public static STFldCharType parse(final Node node, final XmlOptions options) throws XmlException {
            return (STFldCharType)getTypeLoader().parse(node, STFldCharType.type, options);
        }
        
        private Factory() {
        }
    }
}
