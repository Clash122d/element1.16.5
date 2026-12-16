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

public interface STBrType extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stbrtypeb52etype");
    public static final Enum PAGE = Enum.forString("page");
    public static final Enum COLUMN = Enum.forString("column");
    public static final Enum TEXT_WRAPPING = Enum.forString("textWrapping");
    public static final int INT_PAGE = 1;
    public static final int INT_COLUMN = 2;
    public static final int INT_TEXT_WRAPPING = 3;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_PAGE = 1;
        static final int INT_COLUMN = 2;
        static final int INT_TEXT_WRAPPING = 3;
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
            table = new Table(new Enum[] { new Enum("page", 1), new Enum("column", 2), new Enum("textWrapping", 3) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STBrType newValue(final Object obj) {
            return (STBrType)STBrType.type.newValue(obj);
        }
        
        public static STBrType newInstance() {
            return (STBrType)getTypeLoader().newInstance(STBrType.type, null);
        }
        
        public static STBrType newInstance(final XmlOptions options) {
            return (STBrType)getTypeLoader().newInstance(STBrType.type, options);
        }
        
        public static STBrType parse(final String xmlAsString) throws XmlException {
            return (STBrType)getTypeLoader().parse(xmlAsString, STBrType.type, null);
        }
        
        public static STBrType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STBrType)getTypeLoader().parse(xmlAsString, STBrType.type, options);
        }
        
        public static STBrType parse(final File file) throws XmlException, IOException {
            return (STBrType)getTypeLoader().parse(file, STBrType.type, null);
        }
        
        public static STBrType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STBrType)getTypeLoader().parse(file, STBrType.type, options);
        }
        
        public static STBrType parse(final URL u) throws XmlException, IOException {
            return (STBrType)getTypeLoader().parse(u, STBrType.type, null);
        }
        
        public static STBrType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STBrType)getTypeLoader().parse(u, STBrType.type, options);
        }
        
        public static STBrType parse(final InputStream is) throws XmlException, IOException {
            return (STBrType)getTypeLoader().parse(is, STBrType.type, null);
        }
        
        public static STBrType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STBrType)getTypeLoader().parse(is, STBrType.type, options);
        }
        
        public static STBrType parse(final Reader r) throws XmlException, IOException {
            return (STBrType)getTypeLoader().parse(r, STBrType.type, null);
        }
        
        public static STBrType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STBrType)getTypeLoader().parse(r, STBrType.type, options);
        }
        
        public static STBrType parse(final XMLStreamReader sr) throws XmlException {
            return (STBrType)getTypeLoader().parse(sr, STBrType.type, null);
        }
        
        public static STBrType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STBrType)getTypeLoader().parse(sr, STBrType.type, options);
        }
        
        public static STBrType parse(final Node node) throws XmlException {
            return (STBrType)getTypeLoader().parse(node, STBrType.type, null);
        }
        
        public static STBrType parse(final Node node, final XmlOptions options) throws XmlException {
            return (STBrType)getTypeLoader().parse(node, STBrType.type, options);
        }
        
        private Factory() {
        }
    }
}
