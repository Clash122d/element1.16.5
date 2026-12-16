// 
// Decompiled by Procyon v0.6.0
// 

package com.microsoft.schemas.office.excel;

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

public interface STObjectType extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stobjecttype97a7type");
    public static final Enum BUTTON = Enum.forString("Button");
    public static final Enum CHECKBOX = Enum.forString("Checkbox");
    public static final Enum DIALOG = Enum.forString("Dialog");
    public static final Enum DROP = Enum.forString("Drop");
    public static final Enum EDIT = Enum.forString("Edit");
    public static final Enum G_BOX = Enum.forString("GBox");
    public static final Enum LABEL = Enum.forString("Label");
    public static final Enum LINE_A = Enum.forString("LineA");
    public static final Enum LIST = Enum.forString("List");
    public static final Enum MOVIE = Enum.forString("Movie");
    public static final Enum NOTE = Enum.forString("Note");
    public static final Enum PICT = Enum.forString("Pict");
    public static final Enum RADIO = Enum.forString("Radio");
    public static final Enum RECT_A = Enum.forString("RectA");
    public static final Enum SCROLL = Enum.forString("Scroll");
    public static final Enum SPIN = Enum.forString("Spin");
    public static final Enum SHAPE = Enum.forString("Shape");
    public static final Enum GROUP = Enum.forString("Group");
    public static final Enum RECT = Enum.forString("Rect");
    public static final int INT_BUTTON = 1;
    public static final int INT_CHECKBOX = 2;
    public static final int INT_DIALOG = 3;
    public static final int INT_DROP = 4;
    public static final int INT_EDIT = 5;
    public static final int INT_G_BOX = 6;
    public static final int INT_LABEL = 7;
    public static final int INT_LINE_A = 8;
    public static final int INT_LIST = 9;
    public static final int INT_MOVIE = 10;
    public static final int INT_NOTE = 11;
    public static final int INT_PICT = 12;
    public static final int INT_RADIO = 13;
    public static final int INT_RECT_A = 14;
    public static final int INT_SCROLL = 15;
    public static final int INT_SPIN = 16;
    public static final int INT_SHAPE = 17;
    public static final int INT_GROUP = 18;
    public static final int INT_RECT = 19;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_BUTTON = 1;
        static final int INT_CHECKBOX = 2;
        static final int INT_DIALOG = 3;
        static final int INT_DROP = 4;
        static final int INT_EDIT = 5;
        static final int INT_G_BOX = 6;
        static final int INT_LABEL = 7;
        static final int INT_LINE_A = 8;
        static final int INT_LIST = 9;
        static final int INT_MOVIE = 10;
        static final int INT_NOTE = 11;
        static final int INT_PICT = 12;
        static final int INT_RADIO = 13;
        static final int INT_RECT_A = 14;
        static final int INT_SCROLL = 15;
        static final int INT_SPIN = 16;
        static final int INT_SHAPE = 17;
        static final int INT_GROUP = 18;
        static final int INT_RECT = 19;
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
            table = new Table(new Enum[] { new Enum("Button", 1), new Enum("Checkbox", 2), new Enum("Dialog", 3), new Enum("Drop", 4), new Enum("Edit", 5), new Enum("GBox", 6), new Enum("Label", 7), new Enum("LineA", 8), new Enum("List", 9), new Enum("Movie", 10), new Enum("Note", 11), new Enum("Pict", 12), new Enum("Radio", 13), new Enum("RectA", 14), new Enum("Scroll", 15), new Enum("Spin", 16), new Enum("Shape", 17), new Enum("Group", 18), new Enum("Rect", 19) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STObjectType newValue(final Object obj) {
            return (STObjectType)STObjectType.type.newValue(obj);
        }
        
        public static STObjectType newInstance() {
            return (STObjectType)getTypeLoader().newInstance(STObjectType.type, null);
        }
        
        public static STObjectType newInstance(final XmlOptions options) {
            return (STObjectType)getTypeLoader().newInstance(STObjectType.type, options);
        }
        
        public static STObjectType parse(final String xmlAsString) throws XmlException {
            return (STObjectType)getTypeLoader().parse(xmlAsString, STObjectType.type, null);
        }
        
        public static STObjectType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STObjectType)getTypeLoader().parse(xmlAsString, STObjectType.type, options);
        }
        
        public static STObjectType parse(final File file) throws XmlException, IOException {
            return (STObjectType)getTypeLoader().parse(file, STObjectType.type, null);
        }
        
        public static STObjectType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STObjectType)getTypeLoader().parse(file, STObjectType.type, options);
        }
        
        public static STObjectType parse(final URL u) throws XmlException, IOException {
            return (STObjectType)getTypeLoader().parse(u, STObjectType.type, null);
        }
        
        public static STObjectType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STObjectType)getTypeLoader().parse(u, STObjectType.type, options);
        }
        
        public static STObjectType parse(final InputStream is) throws XmlException, IOException {
            return (STObjectType)getTypeLoader().parse(is, STObjectType.type, null);
        }
        
        public static STObjectType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STObjectType)getTypeLoader().parse(is, STObjectType.type, options);
        }
        
        public static STObjectType parse(final Reader r) throws XmlException, IOException {
            return (STObjectType)getTypeLoader().parse(r, STObjectType.type, null);
        }
        
        public static STObjectType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STObjectType)getTypeLoader().parse(r, STObjectType.type, options);
        }
        
        public static STObjectType parse(final XMLStreamReader sr) throws XmlException {
            return (STObjectType)getTypeLoader().parse(sr, STObjectType.type, null);
        }
        
        public static STObjectType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STObjectType)getTypeLoader().parse(sr, STObjectType.type, options);
        }
        
        public static STObjectType parse(final Node node) throws XmlException {
            return (STObjectType)getTypeLoader().parse(node, STObjectType.type, null);
        }
        
        public static STObjectType parse(final Node node, final XmlOptions options) throws XmlException {
            return (STObjectType)getTypeLoader().parse(node, STObjectType.type, options);
        }
        
        private Factory() {
        }
    }
}
