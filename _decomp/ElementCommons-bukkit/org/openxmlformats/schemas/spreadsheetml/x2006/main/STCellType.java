// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main;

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

public interface STCellType extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stcelltypebf95type");
    public static final Enum B = Enum.forString("b");
    public static final Enum N = Enum.forString("n");
    public static final Enum E = Enum.forString("e");
    public static final Enum S = Enum.forString("s");
    public static final Enum STR = Enum.forString("str");
    public static final Enum INLINE_STR = Enum.forString("inlineStr");
    public static final int INT_B = 1;
    public static final int INT_N = 2;
    public static final int INT_E = 3;
    public static final int INT_S = 4;
    public static final int INT_STR = 5;
    public static final int INT_INLINE_STR = 6;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_B = 1;
        static final int INT_N = 2;
        static final int INT_E = 3;
        static final int INT_S = 4;
        static final int INT_STR = 5;
        static final int INT_INLINE_STR = 6;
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
            table = new Table(new Enum[] { new Enum("b", 1), new Enum("n", 2), new Enum("e", 3), new Enum("s", 4), new Enum("str", 5), new Enum("inlineStr", 6) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STCellType newValue(final Object obj) {
            return (STCellType)STCellType.type.newValue(obj);
        }
        
        public static STCellType newInstance() {
            return (STCellType)getTypeLoader().newInstance(STCellType.type, null);
        }
        
        public static STCellType newInstance(final XmlOptions options) {
            return (STCellType)getTypeLoader().newInstance(STCellType.type, options);
        }
        
        public static STCellType parse(final String xmlAsString) throws XmlException {
            return (STCellType)getTypeLoader().parse(xmlAsString, STCellType.type, null);
        }
        
        public static STCellType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STCellType)getTypeLoader().parse(xmlAsString, STCellType.type, options);
        }
        
        public static STCellType parse(final File file) throws XmlException, IOException {
            return (STCellType)getTypeLoader().parse(file, STCellType.type, null);
        }
        
        public static STCellType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STCellType)getTypeLoader().parse(file, STCellType.type, options);
        }
        
        public static STCellType parse(final URL u) throws XmlException, IOException {
            return (STCellType)getTypeLoader().parse(u, STCellType.type, null);
        }
        
        public static STCellType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STCellType)getTypeLoader().parse(u, STCellType.type, options);
        }
        
        public static STCellType parse(final InputStream is) throws XmlException, IOException {
            return (STCellType)getTypeLoader().parse(is, STCellType.type, null);
        }
        
        public static STCellType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STCellType)getTypeLoader().parse(is, STCellType.type, options);
        }
        
        public static STCellType parse(final Reader r) throws XmlException, IOException {
            return (STCellType)getTypeLoader().parse(r, STCellType.type, null);
        }
        
        public static STCellType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STCellType)getTypeLoader().parse(r, STCellType.type, options);
        }
        
        public static STCellType parse(final XMLStreamReader sr) throws XmlException {
            return (STCellType)getTypeLoader().parse(sr, STCellType.type, null);
        }
        
        public static STCellType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STCellType)getTypeLoader().parse(sr, STCellType.type, options);
        }
        
        public static STCellType parse(final Node node) throws XmlException {
            return (STCellType)getTypeLoader().parse(node, STCellType.type, null);
        }
        
        public static STCellType parse(final Node node, final XmlOptions options) throws XmlException {
            return (STCellType)getTypeLoader().parse(node, STCellType.type, options);
        }
        
        private Factory() {
        }
    }
}
