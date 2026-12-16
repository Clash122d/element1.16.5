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

public interface STTextAlignType extends XmlToken
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("sttextaligntypebc93type");
    public static final Enum L = Enum.forString("l");
    public static final Enum CTR = Enum.forString("ctr");
    public static final Enum R = Enum.forString("r");
    public static final Enum JUST = Enum.forString("just");
    public static final Enum JUST_LOW = Enum.forString("justLow");
    public static final Enum DIST = Enum.forString("dist");
    public static final Enum THAI_DIST = Enum.forString("thaiDist");
    public static final int INT_L = 1;
    public static final int INT_CTR = 2;
    public static final int INT_R = 3;
    public static final int INT_JUST = 4;
    public static final int INT_JUST_LOW = 5;
    public static final int INT_DIST = 6;
    public static final int INT_THAI_DIST = 7;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_L = 1;
        static final int INT_CTR = 2;
        static final int INT_R = 3;
        static final int INT_JUST = 4;
        static final int INT_JUST_LOW = 5;
        static final int INT_DIST = 6;
        static final int INT_THAI_DIST = 7;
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
            table = new Table(new Enum[] { new Enum("l", 1), new Enum("ctr", 2), new Enum("r", 3), new Enum("just", 4), new Enum("justLow", 5), new Enum("dist", 6), new Enum("thaiDist", 7) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STTextAlignType newValue(final Object obj) {
            return (STTextAlignType)STTextAlignType.type.newValue(obj);
        }
        
        public static STTextAlignType newInstance() {
            return (STTextAlignType)getTypeLoader().newInstance(STTextAlignType.type, null);
        }
        
        public static STTextAlignType newInstance(final XmlOptions options) {
            return (STTextAlignType)getTypeLoader().newInstance(STTextAlignType.type, options);
        }
        
        public static STTextAlignType parse(final String xmlAsString) throws XmlException {
            return (STTextAlignType)getTypeLoader().parse(xmlAsString, STTextAlignType.type, null);
        }
        
        public static STTextAlignType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STTextAlignType)getTypeLoader().parse(xmlAsString, STTextAlignType.type, options);
        }
        
        public static STTextAlignType parse(final File file) throws XmlException, IOException {
            return (STTextAlignType)getTypeLoader().parse(file, STTextAlignType.type, null);
        }
        
        public static STTextAlignType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STTextAlignType)getTypeLoader().parse(file, STTextAlignType.type, options);
        }
        
        public static STTextAlignType parse(final URL u) throws XmlException, IOException {
            return (STTextAlignType)getTypeLoader().parse(u, STTextAlignType.type, null);
        }
        
        public static STTextAlignType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STTextAlignType)getTypeLoader().parse(u, STTextAlignType.type, options);
        }
        
        public static STTextAlignType parse(final InputStream is) throws XmlException, IOException {
            return (STTextAlignType)getTypeLoader().parse(is, STTextAlignType.type, null);
        }
        
        public static STTextAlignType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STTextAlignType)getTypeLoader().parse(is, STTextAlignType.type, options);
        }
        
        public static STTextAlignType parse(final Reader r) throws XmlException, IOException {
            return (STTextAlignType)getTypeLoader().parse(r, STTextAlignType.type, null);
        }
        
        public static STTextAlignType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STTextAlignType)getTypeLoader().parse(r, STTextAlignType.type, options);
        }
        
        public static STTextAlignType parse(final XMLStreamReader sr) throws XmlException {
            return (STTextAlignType)getTypeLoader().parse(sr, STTextAlignType.type, null);
        }
        
        public static STTextAlignType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STTextAlignType)getTypeLoader().parse(sr, STTextAlignType.type, options);
        }
        
        public static STTextAlignType parse(final Node node) throws XmlException {
            return (STTextAlignType)getTypeLoader().parse(node, STTextAlignType.type, null);
        }
        
        public static STTextAlignType parse(final Node node, final XmlOptions options) throws XmlException {
            return (STTextAlignType)getTypeLoader().parse(node, STTextAlignType.type, options);
        }
        
        private Factory() {
        }
    }
}
