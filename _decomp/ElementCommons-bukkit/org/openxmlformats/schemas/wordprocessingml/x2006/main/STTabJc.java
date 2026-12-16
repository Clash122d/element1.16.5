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

public interface STTabJc extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("sttabjc10f4type");
    public static final Enum CLEAR = Enum.forString("clear");
    public static final Enum START = Enum.forString("start");
    public static final Enum CENTER = Enum.forString("center");
    public static final Enum END = Enum.forString("end");
    public static final Enum DECIMAL = Enum.forString("decimal");
    public static final Enum BAR = Enum.forString("bar");
    public static final Enum NUM = Enum.forString("num");
    public static final Enum LEFT = Enum.forString("left");
    public static final Enum RIGHT = Enum.forString("right");
    public static final int INT_CLEAR = 1;
    public static final int INT_START = 2;
    public static final int INT_CENTER = 3;
    public static final int INT_END = 4;
    public static final int INT_DECIMAL = 5;
    public static final int INT_BAR = 6;
    public static final int INT_NUM = 7;
    public static final int INT_LEFT = 8;
    public static final int INT_RIGHT = 9;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_CLEAR = 1;
        static final int INT_START = 2;
        static final int INT_CENTER = 3;
        static final int INT_END = 4;
        static final int INT_DECIMAL = 5;
        static final int INT_BAR = 6;
        static final int INT_NUM = 7;
        static final int INT_LEFT = 8;
        static final int INT_RIGHT = 9;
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
            table = new Table(new Enum[] { new Enum("clear", 1), new Enum("start", 2), new Enum("center", 3), new Enum("end", 4), new Enum("decimal", 5), new Enum("bar", 6), new Enum("num", 7), new Enum("left", 8), new Enum("right", 9) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STTabJc newValue(final Object obj) {
            return (STTabJc)STTabJc.type.newValue(obj);
        }
        
        public static STTabJc newInstance() {
            return (STTabJc)getTypeLoader().newInstance(STTabJc.type, null);
        }
        
        public static STTabJc newInstance(final XmlOptions options) {
            return (STTabJc)getTypeLoader().newInstance(STTabJc.type, options);
        }
        
        public static STTabJc parse(final String xmlAsString) throws XmlException {
            return (STTabJc)getTypeLoader().parse(xmlAsString, STTabJc.type, null);
        }
        
        public static STTabJc parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STTabJc)getTypeLoader().parse(xmlAsString, STTabJc.type, options);
        }
        
        public static STTabJc parse(final File file) throws XmlException, IOException {
            return (STTabJc)getTypeLoader().parse(file, STTabJc.type, null);
        }
        
        public static STTabJc parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STTabJc)getTypeLoader().parse(file, STTabJc.type, options);
        }
        
        public static STTabJc parse(final URL u) throws XmlException, IOException {
            return (STTabJc)getTypeLoader().parse(u, STTabJc.type, null);
        }
        
        public static STTabJc parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STTabJc)getTypeLoader().parse(u, STTabJc.type, options);
        }
        
        public static STTabJc parse(final InputStream is) throws XmlException, IOException {
            return (STTabJc)getTypeLoader().parse(is, STTabJc.type, null);
        }
        
        public static STTabJc parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STTabJc)getTypeLoader().parse(is, STTabJc.type, options);
        }
        
        public static STTabJc parse(final Reader r) throws XmlException, IOException {
            return (STTabJc)getTypeLoader().parse(r, STTabJc.type, null);
        }
        
        public static STTabJc parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STTabJc)getTypeLoader().parse(r, STTabJc.type, options);
        }
        
        public static STTabJc parse(final XMLStreamReader sr) throws XmlException {
            return (STTabJc)getTypeLoader().parse(sr, STTabJc.type, null);
        }
        
        public static STTabJc parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STTabJc)getTypeLoader().parse(sr, STTabJc.type, options);
        }
        
        public static STTabJc parse(final Node node) throws XmlException {
            return (STTabJc)getTypeLoader().parse(node, STTabJc.type, null);
        }
        
        public static STTabJc parse(final Node node, final XmlOptions options) throws XmlException {
            return (STTabJc)getTypeLoader().parse(node, STTabJc.type, options);
        }
        
        private Factory() {
        }
    }
}
