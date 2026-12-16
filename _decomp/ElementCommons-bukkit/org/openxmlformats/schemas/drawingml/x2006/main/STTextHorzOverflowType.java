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

public interface STTextHorzOverflowType extends XmlToken
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("sttexthorzoverflowtype6003type");
    public static final Enum OVERFLOW = Enum.forString("overflow");
    public static final Enum CLIP = Enum.forString("clip");
    public static final int INT_OVERFLOW = 1;
    public static final int INT_CLIP = 2;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_OVERFLOW = 1;
        static final int INT_CLIP = 2;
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
            table = new Table(new Enum[] { new Enum("overflow", 1), new Enum("clip", 2) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STTextHorzOverflowType newValue(final Object obj) {
            return (STTextHorzOverflowType)STTextHorzOverflowType.type.newValue(obj);
        }
        
        public static STTextHorzOverflowType newInstance() {
            return (STTextHorzOverflowType)getTypeLoader().newInstance(STTextHorzOverflowType.type, null);
        }
        
        public static STTextHorzOverflowType newInstance(final XmlOptions options) {
            return (STTextHorzOverflowType)getTypeLoader().newInstance(STTextHorzOverflowType.type, options);
        }
        
        public static STTextHorzOverflowType parse(final String xmlAsString) throws XmlException {
            return (STTextHorzOverflowType)getTypeLoader().parse(xmlAsString, STTextHorzOverflowType.type, null);
        }
        
        public static STTextHorzOverflowType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STTextHorzOverflowType)getTypeLoader().parse(xmlAsString, STTextHorzOverflowType.type, options);
        }
        
        public static STTextHorzOverflowType parse(final File file) throws XmlException, IOException {
            return (STTextHorzOverflowType)getTypeLoader().parse(file, STTextHorzOverflowType.type, null);
        }
        
        public static STTextHorzOverflowType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STTextHorzOverflowType)getTypeLoader().parse(file, STTextHorzOverflowType.type, options);
        }
        
        public static STTextHorzOverflowType parse(final URL u) throws XmlException, IOException {
            return (STTextHorzOverflowType)getTypeLoader().parse(u, STTextHorzOverflowType.type, null);
        }
        
        public static STTextHorzOverflowType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STTextHorzOverflowType)getTypeLoader().parse(u, STTextHorzOverflowType.type, options);
        }
        
        public static STTextHorzOverflowType parse(final InputStream is) throws XmlException, IOException {
            return (STTextHorzOverflowType)getTypeLoader().parse(is, STTextHorzOverflowType.type, null);
        }
        
        public static STTextHorzOverflowType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STTextHorzOverflowType)getTypeLoader().parse(is, STTextHorzOverflowType.type, options);
        }
        
        public static STTextHorzOverflowType parse(final Reader r) throws XmlException, IOException {
            return (STTextHorzOverflowType)getTypeLoader().parse(r, STTextHorzOverflowType.type, null);
        }
        
        public static STTextHorzOverflowType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STTextHorzOverflowType)getTypeLoader().parse(r, STTextHorzOverflowType.type, options);
        }
        
        public static STTextHorzOverflowType parse(final XMLStreamReader sr) throws XmlException {
            return (STTextHorzOverflowType)getTypeLoader().parse(sr, STTextHorzOverflowType.type, null);
        }
        
        public static STTextHorzOverflowType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STTextHorzOverflowType)getTypeLoader().parse(sr, STTextHorzOverflowType.type, options);
        }
        
        public static STTextHorzOverflowType parse(final Node node) throws XmlException {
            return (STTextHorzOverflowType)getTypeLoader().parse(node, STTextHorzOverflowType.type, null);
        }
        
        public static STTextHorzOverflowType parse(final Node node, final XmlOptions options) throws XmlException {
            return (STTextHorzOverflowType)getTypeLoader().parse(node, STTextHorzOverflowType.type, options);
        }
        
        private Factory() {
        }
    }
}
