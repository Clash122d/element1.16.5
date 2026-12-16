// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main;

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

public interface STTextAlignment extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("sttextalignment316ctype");
    public static final Enum TOP = Enum.forString("top");
    public static final Enum CENTER = Enum.forString("center");
    public static final Enum BASELINE = Enum.forString("baseline");
    public static final Enum BOTTOM = Enum.forString("bottom");
    public static final Enum AUTO = Enum.forString("auto");
    public static final int INT_TOP = 1;
    public static final int INT_CENTER = 2;
    public static final int INT_BASELINE = 3;
    public static final int INT_BOTTOM = 4;
    public static final int INT_AUTO = 5;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_TOP = 1;
        static final int INT_CENTER = 2;
        static final int INT_BASELINE = 3;
        static final int INT_BOTTOM = 4;
        static final int INT_AUTO = 5;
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
            table = new Table(new Enum[] { new Enum("top", 1), new Enum("center", 2), new Enum("baseline", 3), new Enum("bottom", 4), new Enum("auto", 5) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STTextAlignment newValue(final Object obj) {
            return (STTextAlignment)STTextAlignment.type.newValue(obj);
        }
        
        public static STTextAlignment newInstance() {
            return (STTextAlignment)getTypeLoader().newInstance(STTextAlignment.type, null);
        }
        
        public static STTextAlignment newInstance(final XmlOptions options) {
            return (STTextAlignment)getTypeLoader().newInstance(STTextAlignment.type, options);
        }
        
        public static STTextAlignment parse(final String xmlAsString) throws XmlException {
            return (STTextAlignment)getTypeLoader().parse(xmlAsString, STTextAlignment.type, null);
        }
        
        public static STTextAlignment parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STTextAlignment)getTypeLoader().parse(xmlAsString, STTextAlignment.type, options);
        }
        
        public static STTextAlignment parse(final File file) throws XmlException, IOException {
            return (STTextAlignment)getTypeLoader().parse(file, STTextAlignment.type, null);
        }
        
        public static STTextAlignment parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STTextAlignment)getTypeLoader().parse(file, STTextAlignment.type, options);
        }
        
        public static STTextAlignment parse(final URL u) throws XmlException, IOException {
            return (STTextAlignment)getTypeLoader().parse(u, STTextAlignment.type, null);
        }
        
        public static STTextAlignment parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STTextAlignment)getTypeLoader().parse(u, STTextAlignment.type, options);
        }
        
        public static STTextAlignment parse(final InputStream is) throws XmlException, IOException {
            return (STTextAlignment)getTypeLoader().parse(is, STTextAlignment.type, null);
        }
        
        public static STTextAlignment parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STTextAlignment)getTypeLoader().parse(is, STTextAlignment.type, options);
        }
        
        public static STTextAlignment parse(final Reader r) throws XmlException, IOException {
            return (STTextAlignment)getTypeLoader().parse(r, STTextAlignment.type, null);
        }
        
        public static STTextAlignment parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STTextAlignment)getTypeLoader().parse(r, STTextAlignment.type, options);
        }
        
        public static STTextAlignment parse(final XMLStreamReader sr) throws XmlException {
            return (STTextAlignment)getTypeLoader().parse(sr, STTextAlignment.type, null);
        }
        
        public static STTextAlignment parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STTextAlignment)getTypeLoader().parse(sr, STTextAlignment.type, options);
        }
        
        public static STTextAlignment parse(final Node node) throws XmlException {
            return (STTextAlignment)getTypeLoader().parse(node, STTextAlignment.type, null);
        }
        
        public static STTextAlignment parse(final Node node, final XmlOptions options) throws XmlException {
            return (STTextAlignment)getTypeLoader().parse(node, STTextAlignment.type, options);
        }
        
        private Factory() {
        }
    }
}
