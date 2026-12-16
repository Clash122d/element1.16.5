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

public interface STOrientation extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("storientation3c9ftype");
    public static final Enum DEFAULT = Enum.forString("default");
    public static final Enum PORTRAIT = Enum.forString("portrait");
    public static final Enum LANDSCAPE = Enum.forString("landscape");
    public static final int INT_DEFAULT = 1;
    public static final int INT_PORTRAIT = 2;
    public static final int INT_LANDSCAPE = 3;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_DEFAULT = 1;
        static final int INT_PORTRAIT = 2;
        static final int INT_LANDSCAPE = 3;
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
            table = new Table(new Enum[] { new Enum("default", 1), new Enum("portrait", 2), new Enum("landscape", 3) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STOrientation newValue(final Object obj) {
            return (STOrientation)STOrientation.type.newValue(obj);
        }
        
        public static STOrientation newInstance() {
            return (STOrientation)getTypeLoader().newInstance(STOrientation.type, null);
        }
        
        public static STOrientation newInstance(final XmlOptions options) {
            return (STOrientation)getTypeLoader().newInstance(STOrientation.type, options);
        }
        
        public static STOrientation parse(final String xmlAsString) throws XmlException {
            return (STOrientation)getTypeLoader().parse(xmlAsString, STOrientation.type, null);
        }
        
        public static STOrientation parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STOrientation)getTypeLoader().parse(xmlAsString, STOrientation.type, options);
        }
        
        public static STOrientation parse(final File file) throws XmlException, IOException {
            return (STOrientation)getTypeLoader().parse(file, STOrientation.type, null);
        }
        
        public static STOrientation parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STOrientation)getTypeLoader().parse(file, STOrientation.type, options);
        }
        
        public static STOrientation parse(final URL u) throws XmlException, IOException {
            return (STOrientation)getTypeLoader().parse(u, STOrientation.type, null);
        }
        
        public static STOrientation parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STOrientation)getTypeLoader().parse(u, STOrientation.type, options);
        }
        
        public static STOrientation parse(final InputStream is) throws XmlException, IOException {
            return (STOrientation)getTypeLoader().parse(is, STOrientation.type, null);
        }
        
        public static STOrientation parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STOrientation)getTypeLoader().parse(is, STOrientation.type, options);
        }
        
        public static STOrientation parse(final Reader r) throws XmlException, IOException {
            return (STOrientation)getTypeLoader().parse(r, STOrientation.type, null);
        }
        
        public static STOrientation parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STOrientation)getTypeLoader().parse(r, STOrientation.type, options);
        }
        
        public static STOrientation parse(final XMLStreamReader sr) throws XmlException {
            return (STOrientation)getTypeLoader().parse(sr, STOrientation.type, null);
        }
        
        public static STOrientation parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STOrientation)getTypeLoader().parse(sr, STOrientation.type, options);
        }
        
        public static STOrientation parse(final Node node) throws XmlException {
            return (STOrientation)getTypeLoader().parse(node, STOrientation.type, null);
        }
        
        public static STOrientation parse(final Node node, final XmlOptions options) throws XmlException {
            return (STOrientation)getTypeLoader().parse(node, STOrientation.type, options);
        }
        
        private Factory() {
        }
    }
}
