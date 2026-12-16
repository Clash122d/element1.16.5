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

public interface STPatternType extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stpatterntype7939type");
    public static final Enum NONE = Enum.forString("none");
    public static final Enum SOLID = Enum.forString("solid");
    public static final Enum MEDIUM_GRAY = Enum.forString("mediumGray");
    public static final Enum DARK_GRAY = Enum.forString("darkGray");
    public static final Enum LIGHT_GRAY = Enum.forString("lightGray");
    public static final Enum DARK_HORIZONTAL = Enum.forString("darkHorizontal");
    public static final Enum DARK_VERTICAL = Enum.forString("darkVertical");
    public static final Enum DARK_DOWN = Enum.forString("darkDown");
    public static final Enum DARK_UP = Enum.forString("darkUp");
    public static final Enum DARK_GRID = Enum.forString("darkGrid");
    public static final Enum DARK_TRELLIS = Enum.forString("darkTrellis");
    public static final Enum LIGHT_HORIZONTAL = Enum.forString("lightHorizontal");
    public static final Enum LIGHT_VERTICAL = Enum.forString("lightVertical");
    public static final Enum LIGHT_DOWN = Enum.forString("lightDown");
    public static final Enum LIGHT_UP = Enum.forString("lightUp");
    public static final Enum LIGHT_GRID = Enum.forString("lightGrid");
    public static final Enum LIGHT_TRELLIS = Enum.forString("lightTrellis");
    public static final Enum GRAY_125 = Enum.forString("gray125");
    public static final Enum GRAY_0625 = Enum.forString("gray0625");
    public static final int INT_NONE = 1;
    public static final int INT_SOLID = 2;
    public static final int INT_MEDIUM_GRAY = 3;
    public static final int INT_DARK_GRAY = 4;
    public static final int INT_LIGHT_GRAY = 5;
    public static final int INT_DARK_HORIZONTAL = 6;
    public static final int INT_DARK_VERTICAL = 7;
    public static final int INT_DARK_DOWN = 8;
    public static final int INT_DARK_UP = 9;
    public static final int INT_DARK_GRID = 10;
    public static final int INT_DARK_TRELLIS = 11;
    public static final int INT_LIGHT_HORIZONTAL = 12;
    public static final int INT_LIGHT_VERTICAL = 13;
    public static final int INT_LIGHT_DOWN = 14;
    public static final int INT_LIGHT_UP = 15;
    public static final int INT_LIGHT_GRID = 16;
    public static final int INT_LIGHT_TRELLIS = 17;
    public static final int INT_GRAY_125 = 18;
    public static final int INT_GRAY_0625 = 19;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_NONE = 1;
        static final int INT_SOLID = 2;
        static final int INT_MEDIUM_GRAY = 3;
        static final int INT_DARK_GRAY = 4;
        static final int INT_LIGHT_GRAY = 5;
        static final int INT_DARK_HORIZONTAL = 6;
        static final int INT_DARK_VERTICAL = 7;
        static final int INT_DARK_DOWN = 8;
        static final int INT_DARK_UP = 9;
        static final int INT_DARK_GRID = 10;
        static final int INT_DARK_TRELLIS = 11;
        static final int INT_LIGHT_HORIZONTAL = 12;
        static final int INT_LIGHT_VERTICAL = 13;
        static final int INT_LIGHT_DOWN = 14;
        static final int INT_LIGHT_UP = 15;
        static final int INT_LIGHT_GRID = 16;
        static final int INT_LIGHT_TRELLIS = 17;
        static final int INT_GRAY_125 = 18;
        static final int INT_GRAY_0625 = 19;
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
            table = new Table(new Enum[] { new Enum("none", 1), new Enum("solid", 2), new Enum("mediumGray", 3), new Enum("darkGray", 4), new Enum("lightGray", 5), new Enum("darkHorizontal", 6), new Enum("darkVertical", 7), new Enum("darkDown", 8), new Enum("darkUp", 9), new Enum("darkGrid", 10), new Enum("darkTrellis", 11), new Enum("lightHorizontal", 12), new Enum("lightVertical", 13), new Enum("lightDown", 14), new Enum("lightUp", 15), new Enum("lightGrid", 16), new Enum("lightTrellis", 17), new Enum("gray125", 18), new Enum("gray0625", 19) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STPatternType newValue(final Object obj) {
            return (STPatternType)STPatternType.type.newValue(obj);
        }
        
        public static STPatternType newInstance() {
            return (STPatternType)getTypeLoader().newInstance(STPatternType.type, null);
        }
        
        public static STPatternType newInstance(final XmlOptions options) {
            return (STPatternType)getTypeLoader().newInstance(STPatternType.type, options);
        }
        
        public static STPatternType parse(final String xmlAsString) throws XmlException {
            return (STPatternType)getTypeLoader().parse(xmlAsString, STPatternType.type, null);
        }
        
        public static STPatternType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STPatternType)getTypeLoader().parse(xmlAsString, STPatternType.type, options);
        }
        
        public static STPatternType parse(final File file) throws XmlException, IOException {
            return (STPatternType)getTypeLoader().parse(file, STPatternType.type, null);
        }
        
        public static STPatternType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STPatternType)getTypeLoader().parse(file, STPatternType.type, options);
        }
        
        public static STPatternType parse(final URL u) throws XmlException, IOException {
            return (STPatternType)getTypeLoader().parse(u, STPatternType.type, null);
        }
        
        public static STPatternType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STPatternType)getTypeLoader().parse(u, STPatternType.type, options);
        }
        
        public static STPatternType parse(final InputStream is) throws XmlException, IOException {
            return (STPatternType)getTypeLoader().parse(is, STPatternType.type, null);
        }
        
        public static STPatternType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STPatternType)getTypeLoader().parse(is, STPatternType.type, options);
        }
        
        public static STPatternType parse(final Reader r) throws XmlException, IOException {
            return (STPatternType)getTypeLoader().parse(r, STPatternType.type, null);
        }
        
        public static STPatternType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STPatternType)getTypeLoader().parse(r, STPatternType.type, options);
        }
        
        public static STPatternType parse(final XMLStreamReader sr) throws XmlException {
            return (STPatternType)getTypeLoader().parse(sr, STPatternType.type, null);
        }
        
        public static STPatternType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STPatternType)getTypeLoader().parse(sr, STPatternType.type, options);
        }
        
        public static STPatternType parse(final Node node) throws XmlException {
            return (STPatternType)getTypeLoader().parse(node, STPatternType.type, null);
        }
        
        public static STPatternType parse(final Node node, final XmlOptions options) throws XmlException {
            return (STPatternType)getTypeLoader().parse(node, STPatternType.type, options);
        }
        
        private Factory() {
        }
    }
}
