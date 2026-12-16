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

public interface STJc extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stjc977ftype");
    public static final Enum START = Enum.forString("start");
    public static final Enum CENTER = Enum.forString("center");
    public static final Enum END = Enum.forString("end");
    public static final Enum BOTH = Enum.forString("both");
    public static final Enum MEDIUM_KASHIDA = Enum.forString("mediumKashida");
    public static final Enum DISTRIBUTE = Enum.forString("distribute");
    public static final Enum NUM_TAB = Enum.forString("numTab");
    public static final Enum HIGH_KASHIDA = Enum.forString("highKashida");
    public static final Enum LOW_KASHIDA = Enum.forString("lowKashida");
    public static final Enum THAI_DISTRIBUTE = Enum.forString("thaiDistribute");
    public static final Enum LEFT = Enum.forString("left");
    public static final Enum RIGHT = Enum.forString("right");
    public static final int INT_START = 1;
    public static final int INT_CENTER = 2;
    public static final int INT_END = 3;
    public static final int INT_BOTH = 4;
    public static final int INT_MEDIUM_KASHIDA = 5;
    public static final int INT_DISTRIBUTE = 6;
    public static final int INT_NUM_TAB = 7;
    public static final int INT_HIGH_KASHIDA = 8;
    public static final int INT_LOW_KASHIDA = 9;
    public static final int INT_THAI_DISTRIBUTE = 10;
    public static final int INT_LEFT = 11;
    public static final int INT_RIGHT = 12;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_START = 1;
        static final int INT_CENTER = 2;
        static final int INT_END = 3;
        static final int INT_BOTH = 4;
        static final int INT_MEDIUM_KASHIDA = 5;
        static final int INT_DISTRIBUTE = 6;
        static final int INT_NUM_TAB = 7;
        static final int INT_HIGH_KASHIDA = 8;
        static final int INT_LOW_KASHIDA = 9;
        static final int INT_THAI_DISTRIBUTE = 10;
        static final int INT_LEFT = 11;
        static final int INT_RIGHT = 12;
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
            table = new Table(new Enum[] { new Enum("start", 1), new Enum("center", 2), new Enum("end", 3), new Enum("both", 4), new Enum("mediumKashida", 5), new Enum("distribute", 6), new Enum("numTab", 7), new Enum("highKashida", 8), new Enum("lowKashida", 9), new Enum("thaiDistribute", 10), new Enum("left", 11), new Enum("right", 12) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STJc newValue(final Object obj) {
            return (STJc)STJc.type.newValue(obj);
        }
        
        public static STJc newInstance() {
            return (STJc)getTypeLoader().newInstance(STJc.type, null);
        }
        
        public static STJc newInstance(final XmlOptions options) {
            return (STJc)getTypeLoader().newInstance(STJc.type, options);
        }
        
        public static STJc parse(final String xmlAsString) throws XmlException {
            return (STJc)getTypeLoader().parse(xmlAsString, STJc.type, null);
        }
        
        public static STJc parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STJc)getTypeLoader().parse(xmlAsString, STJc.type, options);
        }
        
        public static STJc parse(final File file) throws XmlException, IOException {
            return (STJc)getTypeLoader().parse(file, STJc.type, null);
        }
        
        public static STJc parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STJc)getTypeLoader().parse(file, STJc.type, options);
        }
        
        public static STJc parse(final URL u) throws XmlException, IOException {
            return (STJc)getTypeLoader().parse(u, STJc.type, null);
        }
        
        public static STJc parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STJc)getTypeLoader().parse(u, STJc.type, options);
        }
        
        public static STJc parse(final InputStream is) throws XmlException, IOException {
            return (STJc)getTypeLoader().parse(is, STJc.type, null);
        }
        
        public static STJc parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STJc)getTypeLoader().parse(is, STJc.type, options);
        }
        
        public static STJc parse(final Reader r) throws XmlException, IOException {
            return (STJc)getTypeLoader().parse(r, STJc.type, null);
        }
        
        public static STJc parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STJc)getTypeLoader().parse(r, STJc.type, options);
        }
        
        public static STJc parse(final XMLStreamReader sr) throws XmlException {
            return (STJc)getTypeLoader().parse(sr, STJc.type, null);
        }
        
        public static STJc parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STJc)getTypeLoader().parse(sr, STJc.type, options);
        }
        
        public static STJc parse(final Node node) throws XmlException {
            return (STJc)getTypeLoader().parse(node, STJc.type, null);
        }
        
        public static STJc parse(final Node node, final XmlOptions options) throws XmlException {
            return (STJc)getTypeLoader().parse(node, STJc.type, options);
        }
        
        private Factory() {
        }
    }
}
