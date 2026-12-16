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

public interface STTextCapsType extends XmlToken
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("sttextcapstyped233type");
    public static final Enum NONE = Enum.forString("none");
    public static final Enum SMALL = Enum.forString("small");
    public static final Enum ALL = Enum.forString("all");
    public static final int INT_NONE = 1;
    public static final int INT_SMALL = 2;
    public static final int INT_ALL = 3;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_NONE = 1;
        static final int INT_SMALL = 2;
        static final int INT_ALL = 3;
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
            table = new Table(new Enum[] { new Enum("none", 1), new Enum("small", 2), new Enum("all", 3) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STTextCapsType newValue(final Object obj) {
            return (STTextCapsType)STTextCapsType.type.newValue(obj);
        }
        
        public static STTextCapsType newInstance() {
            return (STTextCapsType)getTypeLoader().newInstance(STTextCapsType.type, null);
        }
        
        public static STTextCapsType newInstance(final XmlOptions options) {
            return (STTextCapsType)getTypeLoader().newInstance(STTextCapsType.type, options);
        }
        
        public static STTextCapsType parse(final String xmlAsString) throws XmlException {
            return (STTextCapsType)getTypeLoader().parse(xmlAsString, STTextCapsType.type, null);
        }
        
        public static STTextCapsType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STTextCapsType)getTypeLoader().parse(xmlAsString, STTextCapsType.type, options);
        }
        
        public static STTextCapsType parse(final File file) throws XmlException, IOException {
            return (STTextCapsType)getTypeLoader().parse(file, STTextCapsType.type, null);
        }
        
        public static STTextCapsType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STTextCapsType)getTypeLoader().parse(file, STTextCapsType.type, options);
        }
        
        public static STTextCapsType parse(final URL u) throws XmlException, IOException {
            return (STTextCapsType)getTypeLoader().parse(u, STTextCapsType.type, null);
        }
        
        public static STTextCapsType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STTextCapsType)getTypeLoader().parse(u, STTextCapsType.type, options);
        }
        
        public static STTextCapsType parse(final InputStream is) throws XmlException, IOException {
            return (STTextCapsType)getTypeLoader().parse(is, STTextCapsType.type, null);
        }
        
        public static STTextCapsType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STTextCapsType)getTypeLoader().parse(is, STTextCapsType.type, options);
        }
        
        public static STTextCapsType parse(final Reader r) throws XmlException, IOException {
            return (STTextCapsType)getTypeLoader().parse(r, STTextCapsType.type, null);
        }
        
        public static STTextCapsType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STTextCapsType)getTypeLoader().parse(r, STTextCapsType.type, options);
        }
        
        public static STTextCapsType parse(final XMLStreamReader sr) throws XmlException {
            return (STTextCapsType)getTypeLoader().parse(sr, STTextCapsType.type, null);
        }
        
        public static STTextCapsType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STTextCapsType)getTypeLoader().parse(sr, STTextCapsType.type, options);
        }
        
        public static STTextCapsType parse(final Node node) throws XmlException {
            return (STTextCapsType)getTypeLoader().parse(node, STTextCapsType.type, null);
        }
        
        public static STTextCapsType parse(final Node node, final XmlOptions options) throws XmlException {
            return (STTextCapsType)getTypeLoader().parse(node, STTextCapsType.type, options);
        }
        
        private Factory() {
        }
    }
}
