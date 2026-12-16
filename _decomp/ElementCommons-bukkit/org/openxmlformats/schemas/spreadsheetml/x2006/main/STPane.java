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

public interface STPane extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stpane2ac1type");
    public static final Enum BOTTOM_RIGHT = Enum.forString("bottomRight");
    public static final Enum TOP_RIGHT = Enum.forString("topRight");
    public static final Enum BOTTOM_LEFT = Enum.forString("bottomLeft");
    public static final Enum TOP_LEFT = Enum.forString("topLeft");
    public static final int INT_BOTTOM_RIGHT = 1;
    public static final int INT_TOP_RIGHT = 2;
    public static final int INT_BOTTOM_LEFT = 3;
    public static final int INT_TOP_LEFT = 4;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_BOTTOM_RIGHT = 1;
        static final int INT_TOP_RIGHT = 2;
        static final int INT_BOTTOM_LEFT = 3;
        static final int INT_TOP_LEFT = 4;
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
            table = new Table(new Enum[] { new Enum("bottomRight", 1), new Enum("topRight", 2), new Enum("bottomLeft", 3), new Enum("topLeft", 4) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STPane newValue(final Object obj) {
            return (STPane)STPane.type.newValue(obj);
        }
        
        public static STPane newInstance() {
            return (STPane)getTypeLoader().newInstance(STPane.type, null);
        }
        
        public static STPane newInstance(final XmlOptions options) {
            return (STPane)getTypeLoader().newInstance(STPane.type, options);
        }
        
        public static STPane parse(final String xmlAsString) throws XmlException {
            return (STPane)getTypeLoader().parse(xmlAsString, STPane.type, null);
        }
        
        public static STPane parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STPane)getTypeLoader().parse(xmlAsString, STPane.type, options);
        }
        
        public static STPane parse(final File file) throws XmlException, IOException {
            return (STPane)getTypeLoader().parse(file, STPane.type, null);
        }
        
        public static STPane parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STPane)getTypeLoader().parse(file, STPane.type, options);
        }
        
        public static STPane parse(final URL u) throws XmlException, IOException {
            return (STPane)getTypeLoader().parse(u, STPane.type, null);
        }
        
        public static STPane parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STPane)getTypeLoader().parse(u, STPane.type, options);
        }
        
        public static STPane parse(final InputStream is) throws XmlException, IOException {
            return (STPane)getTypeLoader().parse(is, STPane.type, null);
        }
        
        public static STPane parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STPane)getTypeLoader().parse(is, STPane.type, options);
        }
        
        public static STPane parse(final Reader r) throws XmlException, IOException {
            return (STPane)getTypeLoader().parse(r, STPane.type, null);
        }
        
        public static STPane parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STPane)getTypeLoader().parse(r, STPane.type, options);
        }
        
        public static STPane parse(final XMLStreamReader sr) throws XmlException {
            return (STPane)getTypeLoader().parse(sr, STPane.type, null);
        }
        
        public static STPane parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STPane)getTypeLoader().parse(sr, STPane.type, options);
        }
        
        public static STPane parse(final Node node) throws XmlException {
            return (STPane)getTypeLoader().parse(node, STPane.type, null);
        }
        
        public static STPane parse(final Node node, final XmlOptions options) throws XmlException {
            return (STPane)getTypeLoader().parse(node, STPane.type, options);
        }
        
        private Factory() {
        }
    }
}
