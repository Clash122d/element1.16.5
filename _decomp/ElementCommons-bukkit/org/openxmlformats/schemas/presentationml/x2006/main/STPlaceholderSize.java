// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.presentationml.x2006.main;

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

public interface STPlaceholderSize extends XmlToken
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stplaceholdersize914btype");
    public static final Enum FULL = Enum.forString("full");
    public static final Enum HALF = Enum.forString("half");
    public static final Enum QUARTER = Enum.forString("quarter");
    public static final int INT_FULL = 1;
    public static final int INT_HALF = 2;
    public static final int INT_QUARTER = 3;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_FULL = 1;
        static final int INT_HALF = 2;
        static final int INT_QUARTER = 3;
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
            table = new Table(new Enum[] { new Enum("full", 1), new Enum("half", 2), new Enum("quarter", 3) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STPlaceholderSize newValue(final Object obj) {
            return (STPlaceholderSize)STPlaceholderSize.type.newValue(obj);
        }
        
        public static STPlaceholderSize newInstance() {
            return (STPlaceholderSize)getTypeLoader().newInstance(STPlaceholderSize.type, null);
        }
        
        public static STPlaceholderSize newInstance(final XmlOptions options) {
            return (STPlaceholderSize)getTypeLoader().newInstance(STPlaceholderSize.type, options);
        }
        
        public static STPlaceholderSize parse(final String xmlAsString) throws XmlException {
            return (STPlaceholderSize)getTypeLoader().parse(xmlAsString, STPlaceholderSize.type, null);
        }
        
        public static STPlaceholderSize parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STPlaceholderSize)getTypeLoader().parse(xmlAsString, STPlaceholderSize.type, options);
        }
        
        public static STPlaceholderSize parse(final File file) throws XmlException, IOException {
            return (STPlaceholderSize)getTypeLoader().parse(file, STPlaceholderSize.type, null);
        }
        
        public static STPlaceholderSize parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STPlaceholderSize)getTypeLoader().parse(file, STPlaceholderSize.type, options);
        }
        
        public static STPlaceholderSize parse(final URL u) throws XmlException, IOException {
            return (STPlaceholderSize)getTypeLoader().parse(u, STPlaceholderSize.type, null);
        }
        
        public static STPlaceholderSize parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STPlaceholderSize)getTypeLoader().parse(u, STPlaceholderSize.type, options);
        }
        
        public static STPlaceholderSize parse(final InputStream is) throws XmlException, IOException {
            return (STPlaceholderSize)getTypeLoader().parse(is, STPlaceholderSize.type, null);
        }
        
        public static STPlaceholderSize parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STPlaceholderSize)getTypeLoader().parse(is, STPlaceholderSize.type, options);
        }
        
        public static STPlaceholderSize parse(final Reader r) throws XmlException, IOException {
            return (STPlaceholderSize)getTypeLoader().parse(r, STPlaceholderSize.type, null);
        }
        
        public static STPlaceholderSize parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STPlaceholderSize)getTypeLoader().parse(r, STPlaceholderSize.type, options);
        }
        
        public static STPlaceholderSize parse(final XMLStreamReader sr) throws XmlException {
            return (STPlaceholderSize)getTypeLoader().parse(sr, STPlaceholderSize.type, null);
        }
        
        public static STPlaceholderSize parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STPlaceholderSize)getTypeLoader().parse(sr, STPlaceholderSize.type, options);
        }
        
        public static STPlaceholderSize parse(final Node node) throws XmlException {
            return (STPlaceholderSize)getTypeLoader().parse(node, STPlaceholderSize.type, null);
        }
        
        public static STPlaceholderSize parse(final Node node, final XmlOptions options) throws XmlException {
            return (STPlaceholderSize)getTypeLoader().parse(node, STPlaceholderSize.type, options);
        }
        
        private Factory() {
        }
    }
}
