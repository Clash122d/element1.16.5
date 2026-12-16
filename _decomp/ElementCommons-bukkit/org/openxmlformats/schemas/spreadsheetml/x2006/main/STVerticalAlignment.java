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

public interface STVerticalAlignment extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stverticalalignmentd35ctype");
    public static final Enum TOP = Enum.forString("top");
    public static final Enum CENTER = Enum.forString("center");
    public static final Enum BOTTOM = Enum.forString("bottom");
    public static final Enum JUSTIFY = Enum.forString("justify");
    public static final Enum DISTRIBUTED = Enum.forString("distributed");
    public static final int INT_TOP = 1;
    public static final int INT_CENTER = 2;
    public static final int INT_BOTTOM = 3;
    public static final int INT_JUSTIFY = 4;
    public static final int INT_DISTRIBUTED = 5;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_TOP = 1;
        static final int INT_CENTER = 2;
        static final int INT_BOTTOM = 3;
        static final int INT_JUSTIFY = 4;
        static final int INT_DISTRIBUTED = 5;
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
            table = new Table(new Enum[] { new Enum("top", 1), new Enum("center", 2), new Enum("bottom", 3), new Enum("justify", 4), new Enum("distributed", 5) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STVerticalAlignment newValue(final Object obj) {
            return (STVerticalAlignment)STVerticalAlignment.type.newValue(obj);
        }
        
        public static STVerticalAlignment newInstance() {
            return (STVerticalAlignment)getTypeLoader().newInstance(STVerticalAlignment.type, null);
        }
        
        public static STVerticalAlignment newInstance(final XmlOptions options) {
            return (STVerticalAlignment)getTypeLoader().newInstance(STVerticalAlignment.type, options);
        }
        
        public static STVerticalAlignment parse(final String xmlAsString) throws XmlException {
            return (STVerticalAlignment)getTypeLoader().parse(xmlAsString, STVerticalAlignment.type, null);
        }
        
        public static STVerticalAlignment parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STVerticalAlignment)getTypeLoader().parse(xmlAsString, STVerticalAlignment.type, options);
        }
        
        public static STVerticalAlignment parse(final File file) throws XmlException, IOException {
            return (STVerticalAlignment)getTypeLoader().parse(file, STVerticalAlignment.type, null);
        }
        
        public static STVerticalAlignment parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STVerticalAlignment)getTypeLoader().parse(file, STVerticalAlignment.type, options);
        }
        
        public static STVerticalAlignment parse(final URL u) throws XmlException, IOException {
            return (STVerticalAlignment)getTypeLoader().parse(u, STVerticalAlignment.type, null);
        }
        
        public static STVerticalAlignment parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STVerticalAlignment)getTypeLoader().parse(u, STVerticalAlignment.type, options);
        }
        
        public static STVerticalAlignment parse(final InputStream is) throws XmlException, IOException {
            return (STVerticalAlignment)getTypeLoader().parse(is, STVerticalAlignment.type, null);
        }
        
        public static STVerticalAlignment parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STVerticalAlignment)getTypeLoader().parse(is, STVerticalAlignment.type, options);
        }
        
        public static STVerticalAlignment parse(final Reader r) throws XmlException, IOException {
            return (STVerticalAlignment)getTypeLoader().parse(r, STVerticalAlignment.type, null);
        }
        
        public static STVerticalAlignment parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STVerticalAlignment)getTypeLoader().parse(r, STVerticalAlignment.type, options);
        }
        
        public static STVerticalAlignment parse(final XMLStreamReader sr) throws XmlException {
            return (STVerticalAlignment)getTypeLoader().parse(sr, STVerticalAlignment.type, null);
        }
        
        public static STVerticalAlignment parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STVerticalAlignment)getTypeLoader().parse(sr, STVerticalAlignment.type, options);
        }
        
        public static STVerticalAlignment parse(final Node node) throws XmlException {
            return (STVerticalAlignment)getTypeLoader().parse(node, STVerticalAlignment.type, null);
        }
        
        public static STVerticalAlignment parse(final Node node, final XmlOptions options) throws XmlException {
            return (STVerticalAlignment)getTypeLoader().parse(node, STVerticalAlignment.type, options);
        }
        
        private Factory() {
        }
    }
}
