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

public interface STDataValidationType extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stdatavalidationtypeabf6type");
    public static final Enum NONE = Enum.forString("none");
    public static final Enum WHOLE = Enum.forString("whole");
    public static final Enum DECIMAL = Enum.forString("decimal");
    public static final Enum LIST = Enum.forString("list");
    public static final Enum DATE = Enum.forString("date");
    public static final Enum TIME = Enum.forString("time");
    public static final Enum TEXT_LENGTH = Enum.forString("textLength");
    public static final Enum CUSTOM = Enum.forString("custom");
    public static final int INT_NONE = 1;
    public static final int INT_WHOLE = 2;
    public static final int INT_DECIMAL = 3;
    public static final int INT_LIST = 4;
    public static final int INT_DATE = 5;
    public static final int INT_TIME = 6;
    public static final int INT_TEXT_LENGTH = 7;
    public static final int INT_CUSTOM = 8;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_NONE = 1;
        static final int INT_WHOLE = 2;
        static final int INT_DECIMAL = 3;
        static final int INT_LIST = 4;
        static final int INT_DATE = 5;
        static final int INT_TIME = 6;
        static final int INT_TEXT_LENGTH = 7;
        static final int INT_CUSTOM = 8;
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
            table = new Table(new Enum[] { new Enum("none", 1), new Enum("whole", 2), new Enum("decimal", 3), new Enum("list", 4), new Enum("date", 5), new Enum("time", 6), new Enum("textLength", 7), new Enum("custom", 8) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STDataValidationType newValue(final Object obj) {
            return (STDataValidationType)STDataValidationType.type.newValue(obj);
        }
        
        public static STDataValidationType newInstance() {
            return (STDataValidationType)getTypeLoader().newInstance(STDataValidationType.type, null);
        }
        
        public static STDataValidationType newInstance(final XmlOptions options) {
            return (STDataValidationType)getTypeLoader().newInstance(STDataValidationType.type, options);
        }
        
        public static STDataValidationType parse(final String xmlAsString) throws XmlException {
            return (STDataValidationType)getTypeLoader().parse(xmlAsString, STDataValidationType.type, null);
        }
        
        public static STDataValidationType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STDataValidationType)getTypeLoader().parse(xmlAsString, STDataValidationType.type, options);
        }
        
        public static STDataValidationType parse(final File file) throws XmlException, IOException {
            return (STDataValidationType)getTypeLoader().parse(file, STDataValidationType.type, null);
        }
        
        public static STDataValidationType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STDataValidationType)getTypeLoader().parse(file, STDataValidationType.type, options);
        }
        
        public static STDataValidationType parse(final URL u) throws XmlException, IOException {
            return (STDataValidationType)getTypeLoader().parse(u, STDataValidationType.type, null);
        }
        
        public static STDataValidationType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STDataValidationType)getTypeLoader().parse(u, STDataValidationType.type, options);
        }
        
        public static STDataValidationType parse(final InputStream is) throws XmlException, IOException {
            return (STDataValidationType)getTypeLoader().parse(is, STDataValidationType.type, null);
        }
        
        public static STDataValidationType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STDataValidationType)getTypeLoader().parse(is, STDataValidationType.type, options);
        }
        
        public static STDataValidationType parse(final Reader r) throws XmlException, IOException {
            return (STDataValidationType)getTypeLoader().parse(r, STDataValidationType.type, null);
        }
        
        public static STDataValidationType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STDataValidationType)getTypeLoader().parse(r, STDataValidationType.type, options);
        }
        
        public static STDataValidationType parse(final XMLStreamReader sr) throws XmlException {
            return (STDataValidationType)getTypeLoader().parse(sr, STDataValidationType.type, null);
        }
        
        public static STDataValidationType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STDataValidationType)getTypeLoader().parse(sr, STDataValidationType.type, options);
        }
        
        public static STDataValidationType parse(final Node node) throws XmlException {
            return (STDataValidationType)getTypeLoader().parse(node, STDataValidationType.type, null);
        }
        
        public static STDataValidationType parse(final Node node, final XmlOptions options) throws XmlException {
            return (STDataValidationType)getTypeLoader().parse(node, STDataValidationType.type, options);
        }
        
        private Factory() {
        }
    }
}
