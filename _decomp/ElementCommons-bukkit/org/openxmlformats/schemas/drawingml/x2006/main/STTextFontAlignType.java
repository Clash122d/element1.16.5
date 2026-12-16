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

public interface STTextFontAlignType extends XmlToken
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("sttextfontaligntypecb44type");
    public static final Enum AUTO = Enum.forString("auto");
    public static final Enum T = Enum.forString("t");
    public static final Enum CTR = Enum.forString("ctr");
    public static final Enum BASE = Enum.forString("base");
    public static final Enum B = Enum.forString("b");
    public static final int INT_AUTO = 1;
    public static final int INT_T = 2;
    public static final int INT_CTR = 3;
    public static final int INT_BASE = 4;
    public static final int INT_B = 5;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_AUTO = 1;
        static final int INT_T = 2;
        static final int INT_CTR = 3;
        static final int INT_BASE = 4;
        static final int INT_B = 5;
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
            table = new Table(new Enum[] { new Enum("auto", 1), new Enum("t", 2), new Enum("ctr", 3), new Enum("base", 4), new Enum("b", 5) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STTextFontAlignType newValue(final Object obj) {
            return (STTextFontAlignType)STTextFontAlignType.type.newValue(obj);
        }
        
        public static STTextFontAlignType newInstance() {
            return (STTextFontAlignType)getTypeLoader().newInstance(STTextFontAlignType.type, null);
        }
        
        public static STTextFontAlignType newInstance(final XmlOptions options) {
            return (STTextFontAlignType)getTypeLoader().newInstance(STTextFontAlignType.type, options);
        }
        
        public static STTextFontAlignType parse(final String xmlAsString) throws XmlException {
            return (STTextFontAlignType)getTypeLoader().parse(xmlAsString, STTextFontAlignType.type, null);
        }
        
        public static STTextFontAlignType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STTextFontAlignType)getTypeLoader().parse(xmlAsString, STTextFontAlignType.type, options);
        }
        
        public static STTextFontAlignType parse(final File file) throws XmlException, IOException {
            return (STTextFontAlignType)getTypeLoader().parse(file, STTextFontAlignType.type, null);
        }
        
        public static STTextFontAlignType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STTextFontAlignType)getTypeLoader().parse(file, STTextFontAlignType.type, options);
        }
        
        public static STTextFontAlignType parse(final URL u) throws XmlException, IOException {
            return (STTextFontAlignType)getTypeLoader().parse(u, STTextFontAlignType.type, null);
        }
        
        public static STTextFontAlignType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STTextFontAlignType)getTypeLoader().parse(u, STTextFontAlignType.type, options);
        }
        
        public static STTextFontAlignType parse(final InputStream is) throws XmlException, IOException {
            return (STTextFontAlignType)getTypeLoader().parse(is, STTextFontAlignType.type, null);
        }
        
        public static STTextFontAlignType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STTextFontAlignType)getTypeLoader().parse(is, STTextFontAlignType.type, options);
        }
        
        public static STTextFontAlignType parse(final Reader r) throws XmlException, IOException {
            return (STTextFontAlignType)getTypeLoader().parse(r, STTextFontAlignType.type, null);
        }
        
        public static STTextFontAlignType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STTextFontAlignType)getTypeLoader().parse(r, STTextFontAlignType.type, options);
        }
        
        public static STTextFontAlignType parse(final XMLStreamReader sr) throws XmlException {
            return (STTextFontAlignType)getTypeLoader().parse(sr, STTextFontAlignType.type, null);
        }
        
        public static STTextFontAlignType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STTextFontAlignType)getTypeLoader().parse(sr, STTextFontAlignType.type, options);
        }
        
        public static STTextFontAlignType parse(final Node node) throws XmlException {
            return (STTextFontAlignType)getTypeLoader().parse(node, STTextFontAlignType.type, null);
        }
        
        public static STTextFontAlignType parse(final Node node, final XmlOptions options) throws XmlException {
            return (STTextFontAlignType)getTypeLoader().parse(node, STTextFontAlignType.type, options);
        }
        
        private Factory() {
        }
    }
}
