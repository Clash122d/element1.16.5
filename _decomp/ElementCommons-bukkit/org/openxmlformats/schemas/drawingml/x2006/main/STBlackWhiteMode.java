// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main;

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
import org.apache.xmlbeans.XmlToken;

public interface STBlackWhiteMode extends XmlToken
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stblackwhitemode0558type");
    public static final Enum CLR = Enum.forString("clr");
    public static final Enum AUTO = Enum.forString("auto");
    public static final Enum GRAY = Enum.forString("gray");
    public static final Enum LT_GRAY = Enum.forString("ltGray");
    public static final Enum INV_GRAY = Enum.forString("invGray");
    public static final Enum GRAY_WHITE = Enum.forString("grayWhite");
    public static final Enum BLACK_GRAY = Enum.forString("blackGray");
    public static final Enum BLACK_WHITE = Enum.forString("blackWhite");
    public static final Enum BLACK = Enum.forString("black");
    public static final Enum WHITE = Enum.forString("white");
    public static final Enum HIDDEN = Enum.forString("hidden");
    public static final int INT_CLR = 1;
    public static final int INT_AUTO = 2;
    public static final int INT_GRAY = 3;
    public static final int INT_LT_GRAY = 4;
    public static final int INT_INV_GRAY = 5;
    public static final int INT_GRAY_WHITE = 6;
    public static final int INT_BLACK_GRAY = 7;
    public static final int INT_BLACK_WHITE = 8;
    public static final int INT_BLACK = 9;
    public static final int INT_WHITE = 10;
    public static final int INT_HIDDEN = 11;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_CLR = 1;
        static final int INT_AUTO = 2;
        static final int INT_GRAY = 3;
        static final int INT_LT_GRAY = 4;
        static final int INT_INV_GRAY = 5;
        static final int INT_GRAY_WHITE = 6;
        static final int INT_BLACK_GRAY = 7;
        static final int INT_BLACK_WHITE = 8;
        static final int INT_BLACK = 9;
        static final int INT_WHITE = 10;
        static final int INT_HIDDEN = 11;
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
            table = new Table(new Enum[] { new Enum("clr", 1), new Enum("auto", 2), new Enum("gray", 3), new Enum("ltGray", 4), new Enum("invGray", 5), new Enum("grayWhite", 6), new Enum("blackGray", 7), new Enum("blackWhite", 8), new Enum("black", 9), new Enum("white", 10), new Enum("hidden", 11) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STBlackWhiteMode newValue(final Object obj) {
            return (STBlackWhiteMode)STBlackWhiteMode.type.newValue(obj);
        }
        
        public static STBlackWhiteMode newInstance() {
            return (STBlackWhiteMode)getTypeLoader().newInstance(STBlackWhiteMode.type, null);
        }
        
        public static STBlackWhiteMode newInstance(final XmlOptions options) {
            return (STBlackWhiteMode)getTypeLoader().newInstance(STBlackWhiteMode.type, options);
        }
        
        public static STBlackWhiteMode parse(final String xmlAsString) throws XmlException {
            return (STBlackWhiteMode)getTypeLoader().parse(xmlAsString, STBlackWhiteMode.type, null);
        }
        
        public static STBlackWhiteMode parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STBlackWhiteMode)getTypeLoader().parse(xmlAsString, STBlackWhiteMode.type, options);
        }
        
        public static STBlackWhiteMode parse(final File file) throws XmlException, IOException {
            return (STBlackWhiteMode)getTypeLoader().parse(file, STBlackWhiteMode.type, null);
        }
        
        public static STBlackWhiteMode parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STBlackWhiteMode)getTypeLoader().parse(file, STBlackWhiteMode.type, options);
        }
        
        public static STBlackWhiteMode parse(final URL u) throws XmlException, IOException {
            return (STBlackWhiteMode)getTypeLoader().parse(u, STBlackWhiteMode.type, null);
        }
        
        public static STBlackWhiteMode parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STBlackWhiteMode)getTypeLoader().parse(u, STBlackWhiteMode.type, options);
        }
        
        public static STBlackWhiteMode parse(final InputStream is) throws XmlException, IOException {
            return (STBlackWhiteMode)getTypeLoader().parse(is, STBlackWhiteMode.type, null);
        }
        
        public static STBlackWhiteMode parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STBlackWhiteMode)getTypeLoader().parse(is, STBlackWhiteMode.type, options);
        }
        
        public static STBlackWhiteMode parse(final Reader r) throws XmlException, IOException {
            return (STBlackWhiteMode)getTypeLoader().parse(r, STBlackWhiteMode.type, null);
        }
        
        public static STBlackWhiteMode parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STBlackWhiteMode)getTypeLoader().parse(r, STBlackWhiteMode.type, options);
        }
        
        public static STBlackWhiteMode parse(final XMLStreamReader sr) throws XmlException {
            return (STBlackWhiteMode)getTypeLoader().parse(sr, STBlackWhiteMode.type, null);
        }
        
        public static STBlackWhiteMode parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STBlackWhiteMode)getTypeLoader().parse(sr, STBlackWhiteMode.type, options);
        }
        
        public static STBlackWhiteMode parse(final Node node) throws XmlException {
            return (STBlackWhiteMode)getTypeLoader().parse(node, STBlackWhiteMode.type, null);
        }
        
        public static STBlackWhiteMode parse(final Node node, final XmlOptions options) throws XmlException {
            return (STBlackWhiteMode)getTypeLoader().parse(node, STBlackWhiteMode.type, options);
        }
        
        private Factory() {
        }
    }
}
