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

public interface STTextVertOverflowType extends XmlToken
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("sttextvertoverflowtype2725type");
    public static final Enum OVERFLOW = Enum.forString("overflow");
    public static final Enum ELLIPSIS = Enum.forString("ellipsis");
    public static final Enum CLIP = Enum.forString("clip");
    public static final int INT_OVERFLOW = 1;
    public static final int INT_ELLIPSIS = 2;
    public static final int INT_CLIP = 3;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_OVERFLOW = 1;
        static final int INT_ELLIPSIS = 2;
        static final int INT_CLIP = 3;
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
            table = new Table(new Enum[] { new Enum("overflow", 1), new Enum("ellipsis", 2), new Enum("clip", 3) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STTextVertOverflowType newValue(final Object obj) {
            return (STTextVertOverflowType)STTextVertOverflowType.type.newValue(obj);
        }
        
        public static STTextVertOverflowType newInstance() {
            return (STTextVertOverflowType)getTypeLoader().newInstance(STTextVertOverflowType.type, null);
        }
        
        public static STTextVertOverflowType newInstance(final XmlOptions options) {
            return (STTextVertOverflowType)getTypeLoader().newInstance(STTextVertOverflowType.type, options);
        }
        
        public static STTextVertOverflowType parse(final String xmlAsString) throws XmlException {
            return (STTextVertOverflowType)getTypeLoader().parse(xmlAsString, STTextVertOverflowType.type, null);
        }
        
        public static STTextVertOverflowType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STTextVertOverflowType)getTypeLoader().parse(xmlAsString, STTextVertOverflowType.type, options);
        }
        
        public static STTextVertOverflowType parse(final File file) throws XmlException, IOException {
            return (STTextVertOverflowType)getTypeLoader().parse(file, STTextVertOverflowType.type, null);
        }
        
        public static STTextVertOverflowType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STTextVertOverflowType)getTypeLoader().parse(file, STTextVertOverflowType.type, options);
        }
        
        public static STTextVertOverflowType parse(final URL u) throws XmlException, IOException {
            return (STTextVertOverflowType)getTypeLoader().parse(u, STTextVertOverflowType.type, null);
        }
        
        public static STTextVertOverflowType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STTextVertOverflowType)getTypeLoader().parse(u, STTextVertOverflowType.type, options);
        }
        
        public static STTextVertOverflowType parse(final InputStream is) throws XmlException, IOException {
            return (STTextVertOverflowType)getTypeLoader().parse(is, STTextVertOverflowType.type, null);
        }
        
        public static STTextVertOverflowType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STTextVertOverflowType)getTypeLoader().parse(is, STTextVertOverflowType.type, options);
        }
        
        public static STTextVertOverflowType parse(final Reader r) throws XmlException, IOException {
            return (STTextVertOverflowType)getTypeLoader().parse(r, STTextVertOverflowType.type, null);
        }
        
        public static STTextVertOverflowType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STTextVertOverflowType)getTypeLoader().parse(r, STTextVertOverflowType.type, options);
        }
        
        public static STTextVertOverflowType parse(final XMLStreamReader sr) throws XmlException {
            return (STTextVertOverflowType)getTypeLoader().parse(sr, STTextVertOverflowType.type, null);
        }
        
        public static STTextVertOverflowType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STTextVertOverflowType)getTypeLoader().parse(sr, STTextVertOverflowType.type, options);
        }
        
        public static STTextVertOverflowType parse(final Node node) throws XmlException {
            return (STTextVertOverflowType)getTypeLoader().parse(node, STTextVertOverflowType.type, null);
        }
        
        public static STTextVertOverflowType parse(final Node node, final XmlOptions options) throws XmlException {
            return (STTextVertOverflowType)getTypeLoader().parse(node, STTextVertOverflowType.type, options);
        }
        
        private Factory() {
        }
    }
}
