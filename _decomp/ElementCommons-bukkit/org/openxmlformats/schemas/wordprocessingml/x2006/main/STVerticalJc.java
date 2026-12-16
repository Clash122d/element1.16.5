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

public interface STVerticalJc extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stverticaljc3629type");
    public static final Enum TOP = Enum.forString("top");
    public static final Enum CENTER = Enum.forString("center");
    public static final Enum BOTH = Enum.forString("both");
    public static final Enum BOTTOM = Enum.forString("bottom");
    public static final int INT_TOP = 1;
    public static final int INT_CENTER = 2;
    public static final int INT_BOTH = 3;
    public static final int INT_BOTTOM = 4;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_TOP = 1;
        static final int INT_CENTER = 2;
        static final int INT_BOTH = 3;
        static final int INT_BOTTOM = 4;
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
            table = new Table(new Enum[] { new Enum("top", 1), new Enum("center", 2), new Enum("both", 3), new Enum("bottom", 4) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STVerticalJc newValue(final Object obj) {
            return (STVerticalJc)STVerticalJc.type.newValue(obj);
        }
        
        public static STVerticalJc newInstance() {
            return (STVerticalJc)getTypeLoader().newInstance(STVerticalJc.type, null);
        }
        
        public static STVerticalJc newInstance(final XmlOptions options) {
            return (STVerticalJc)getTypeLoader().newInstance(STVerticalJc.type, options);
        }
        
        public static STVerticalJc parse(final String xmlAsString) throws XmlException {
            return (STVerticalJc)getTypeLoader().parse(xmlAsString, STVerticalJc.type, null);
        }
        
        public static STVerticalJc parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STVerticalJc)getTypeLoader().parse(xmlAsString, STVerticalJc.type, options);
        }
        
        public static STVerticalJc parse(final File file) throws XmlException, IOException {
            return (STVerticalJc)getTypeLoader().parse(file, STVerticalJc.type, null);
        }
        
        public static STVerticalJc parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STVerticalJc)getTypeLoader().parse(file, STVerticalJc.type, options);
        }
        
        public static STVerticalJc parse(final URL u) throws XmlException, IOException {
            return (STVerticalJc)getTypeLoader().parse(u, STVerticalJc.type, null);
        }
        
        public static STVerticalJc parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STVerticalJc)getTypeLoader().parse(u, STVerticalJc.type, options);
        }
        
        public static STVerticalJc parse(final InputStream is) throws XmlException, IOException {
            return (STVerticalJc)getTypeLoader().parse(is, STVerticalJc.type, null);
        }
        
        public static STVerticalJc parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STVerticalJc)getTypeLoader().parse(is, STVerticalJc.type, options);
        }
        
        public static STVerticalJc parse(final Reader r) throws XmlException, IOException {
            return (STVerticalJc)getTypeLoader().parse(r, STVerticalJc.type, null);
        }
        
        public static STVerticalJc parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STVerticalJc)getTypeLoader().parse(r, STVerticalJc.type, options);
        }
        
        public static STVerticalJc parse(final XMLStreamReader sr) throws XmlException {
            return (STVerticalJc)getTypeLoader().parse(sr, STVerticalJc.type, null);
        }
        
        public static STVerticalJc parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STVerticalJc)getTypeLoader().parse(sr, STVerticalJc.type, options);
        }
        
        public static STVerticalJc parse(final Node node) throws XmlException {
            return (STVerticalJc)getTypeLoader().parse(node, STVerticalJc.type, null);
        }
        
        public static STVerticalJc parse(final Node node, final XmlOptions options) throws XmlException {
            return (STVerticalJc)getTypeLoader().parse(node, STVerticalJc.type, options);
        }
        
        private Factory() {
        }
    }
}
