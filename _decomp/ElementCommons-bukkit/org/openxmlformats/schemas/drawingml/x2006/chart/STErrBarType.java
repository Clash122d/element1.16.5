// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.chart;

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

public interface STErrBarType extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("sterrbartypea2a4type");
    public static final Enum BOTH = Enum.forString("both");
    public static final Enum MINUS = Enum.forString("minus");
    public static final Enum PLUS = Enum.forString("plus");
    public static final int INT_BOTH = 1;
    public static final int INT_MINUS = 2;
    public static final int INT_PLUS = 3;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_BOTH = 1;
        static final int INT_MINUS = 2;
        static final int INT_PLUS = 3;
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
            table = new Table(new Enum[] { new Enum("both", 1), new Enum("minus", 2), new Enum("plus", 3) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STErrBarType newValue(final Object obj) {
            return (STErrBarType)STErrBarType.type.newValue(obj);
        }
        
        public static STErrBarType newInstance() {
            return (STErrBarType)getTypeLoader().newInstance(STErrBarType.type, null);
        }
        
        public static STErrBarType newInstance(final XmlOptions options) {
            return (STErrBarType)getTypeLoader().newInstance(STErrBarType.type, options);
        }
        
        public static STErrBarType parse(final String xmlAsString) throws XmlException {
            return (STErrBarType)getTypeLoader().parse(xmlAsString, STErrBarType.type, null);
        }
        
        public static STErrBarType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STErrBarType)getTypeLoader().parse(xmlAsString, STErrBarType.type, options);
        }
        
        public static STErrBarType parse(final File file) throws XmlException, IOException {
            return (STErrBarType)getTypeLoader().parse(file, STErrBarType.type, null);
        }
        
        public static STErrBarType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STErrBarType)getTypeLoader().parse(file, STErrBarType.type, options);
        }
        
        public static STErrBarType parse(final URL u) throws XmlException, IOException {
            return (STErrBarType)getTypeLoader().parse(u, STErrBarType.type, null);
        }
        
        public static STErrBarType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STErrBarType)getTypeLoader().parse(u, STErrBarType.type, options);
        }
        
        public static STErrBarType parse(final InputStream is) throws XmlException, IOException {
            return (STErrBarType)getTypeLoader().parse(is, STErrBarType.type, null);
        }
        
        public static STErrBarType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STErrBarType)getTypeLoader().parse(is, STErrBarType.type, options);
        }
        
        public static STErrBarType parse(final Reader r) throws XmlException, IOException {
            return (STErrBarType)getTypeLoader().parse(r, STErrBarType.type, null);
        }
        
        public static STErrBarType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STErrBarType)getTypeLoader().parse(r, STErrBarType.type, options);
        }
        
        public static STErrBarType parse(final XMLStreamReader sr) throws XmlException {
            return (STErrBarType)getTypeLoader().parse(sr, STErrBarType.type, null);
        }
        
        public static STErrBarType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STErrBarType)getTypeLoader().parse(sr, STErrBarType.type, options);
        }
        
        public static STErrBarType parse(final Node node) throws XmlException {
            return (STErrBarType)getTypeLoader().parse(node, STErrBarType.type, null);
        }
        
        public static STErrBarType parse(final Node node, final XmlOptions options) throws XmlException {
            return (STErrBarType)getTypeLoader().parse(node, STErrBarType.type, options);
        }
        
        private Factory() {
        }
    }
}
