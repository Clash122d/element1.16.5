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

public interface STStyleType extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ststyletypec2b7type");
    public static final Enum PARAGRAPH = Enum.forString("paragraph");
    public static final Enum CHARACTER = Enum.forString("character");
    public static final Enum TABLE = Enum.forString("table");
    public static final Enum NUMBERING = Enum.forString("numbering");
    public static final int INT_PARAGRAPH = 1;
    public static final int INT_CHARACTER = 2;
    public static final int INT_TABLE = 3;
    public static final int INT_NUMBERING = 4;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_PARAGRAPH = 1;
        static final int INT_CHARACTER = 2;
        static final int INT_TABLE = 3;
        static final int INT_NUMBERING = 4;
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
            table = new Table(new Enum[] { new Enum("paragraph", 1), new Enum("character", 2), new Enum("table", 3), new Enum("numbering", 4) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STStyleType newValue(final Object obj) {
            return (STStyleType)STStyleType.type.newValue(obj);
        }
        
        public static STStyleType newInstance() {
            return (STStyleType)getTypeLoader().newInstance(STStyleType.type, null);
        }
        
        public static STStyleType newInstance(final XmlOptions options) {
            return (STStyleType)getTypeLoader().newInstance(STStyleType.type, options);
        }
        
        public static STStyleType parse(final String xmlAsString) throws XmlException {
            return (STStyleType)getTypeLoader().parse(xmlAsString, STStyleType.type, null);
        }
        
        public static STStyleType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STStyleType)getTypeLoader().parse(xmlAsString, STStyleType.type, options);
        }
        
        public static STStyleType parse(final File file) throws XmlException, IOException {
            return (STStyleType)getTypeLoader().parse(file, STStyleType.type, null);
        }
        
        public static STStyleType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STStyleType)getTypeLoader().parse(file, STStyleType.type, options);
        }
        
        public static STStyleType parse(final URL u) throws XmlException, IOException {
            return (STStyleType)getTypeLoader().parse(u, STStyleType.type, null);
        }
        
        public static STStyleType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STStyleType)getTypeLoader().parse(u, STStyleType.type, options);
        }
        
        public static STStyleType parse(final InputStream is) throws XmlException, IOException {
            return (STStyleType)getTypeLoader().parse(is, STStyleType.type, null);
        }
        
        public static STStyleType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STStyleType)getTypeLoader().parse(is, STStyleType.type, options);
        }
        
        public static STStyleType parse(final Reader r) throws XmlException, IOException {
            return (STStyleType)getTypeLoader().parse(r, STStyleType.type, null);
        }
        
        public static STStyleType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STStyleType)getTypeLoader().parse(r, STStyleType.type, options);
        }
        
        public static STStyleType parse(final XMLStreamReader sr) throws XmlException {
            return (STStyleType)getTypeLoader().parse(sr, STStyleType.type, null);
        }
        
        public static STStyleType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STStyleType)getTypeLoader().parse(sr, STStyleType.type, options);
        }
        
        public static STStyleType parse(final Node node) throws XmlException {
            return (STStyleType)getTypeLoader().parse(node, STStyleType.type, null);
        }
        
        public static STStyleType parse(final Node node, final XmlOptions options) throws XmlException {
            return (STStyleType)getTypeLoader().parse(node, STStyleType.type, options);
        }
        
        private Factory() {
        }
    }
}
