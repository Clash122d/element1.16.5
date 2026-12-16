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

public interface STPathShadeType extends XmlToken
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stpathshadetype93c3type");
    public static final Enum SHAPE = Enum.forString("shape");
    public static final Enum CIRCLE = Enum.forString("circle");
    public static final Enum RECT = Enum.forString("rect");
    public static final int INT_SHAPE = 1;
    public static final int INT_CIRCLE = 2;
    public static final int INT_RECT = 3;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_SHAPE = 1;
        static final int INT_CIRCLE = 2;
        static final int INT_RECT = 3;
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
            table = new Table(new Enum[] { new Enum("shape", 1), new Enum("circle", 2), new Enum("rect", 3) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STPathShadeType newValue(final Object obj) {
            return (STPathShadeType)STPathShadeType.type.newValue(obj);
        }
        
        public static STPathShadeType newInstance() {
            return (STPathShadeType)getTypeLoader().newInstance(STPathShadeType.type, null);
        }
        
        public static STPathShadeType newInstance(final XmlOptions options) {
            return (STPathShadeType)getTypeLoader().newInstance(STPathShadeType.type, options);
        }
        
        public static STPathShadeType parse(final String xmlAsString) throws XmlException {
            return (STPathShadeType)getTypeLoader().parse(xmlAsString, STPathShadeType.type, null);
        }
        
        public static STPathShadeType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STPathShadeType)getTypeLoader().parse(xmlAsString, STPathShadeType.type, options);
        }
        
        public static STPathShadeType parse(final File file) throws XmlException, IOException {
            return (STPathShadeType)getTypeLoader().parse(file, STPathShadeType.type, null);
        }
        
        public static STPathShadeType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STPathShadeType)getTypeLoader().parse(file, STPathShadeType.type, options);
        }
        
        public static STPathShadeType parse(final URL u) throws XmlException, IOException {
            return (STPathShadeType)getTypeLoader().parse(u, STPathShadeType.type, null);
        }
        
        public static STPathShadeType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STPathShadeType)getTypeLoader().parse(u, STPathShadeType.type, options);
        }
        
        public static STPathShadeType parse(final InputStream is) throws XmlException, IOException {
            return (STPathShadeType)getTypeLoader().parse(is, STPathShadeType.type, null);
        }
        
        public static STPathShadeType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STPathShadeType)getTypeLoader().parse(is, STPathShadeType.type, options);
        }
        
        public static STPathShadeType parse(final Reader r) throws XmlException, IOException {
            return (STPathShadeType)getTypeLoader().parse(r, STPathShadeType.type, null);
        }
        
        public static STPathShadeType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STPathShadeType)getTypeLoader().parse(r, STPathShadeType.type, options);
        }
        
        public static STPathShadeType parse(final XMLStreamReader sr) throws XmlException {
            return (STPathShadeType)getTypeLoader().parse(sr, STPathShadeType.type, null);
        }
        
        public static STPathShadeType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STPathShadeType)getTypeLoader().parse(sr, STPathShadeType.type, options);
        }
        
        public static STPathShadeType parse(final Node node) throws XmlException {
            return (STPathShadeType)getTypeLoader().parse(node, STPathShadeType.type, null);
        }
        
        public static STPathShadeType parse(final Node node, final XmlOptions options) throws XmlException {
            return (STPathShadeType)getTypeLoader().parse(node, STPathShadeType.type, options);
        }
        
        private Factory() {
        }
    }
}
