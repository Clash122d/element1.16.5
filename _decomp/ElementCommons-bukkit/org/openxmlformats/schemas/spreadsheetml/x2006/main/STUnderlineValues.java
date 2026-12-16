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

public interface STUnderlineValues extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stunderlinevaluesb6ddtype");
    public static final Enum SINGLE = Enum.forString("single");
    public static final Enum DOUBLE = Enum.forString("double");
    public static final Enum SINGLE_ACCOUNTING = Enum.forString("singleAccounting");
    public static final Enum DOUBLE_ACCOUNTING = Enum.forString("doubleAccounting");
    public static final Enum NONE = Enum.forString("none");
    public static final int INT_SINGLE = 1;
    public static final int INT_DOUBLE = 2;
    public static final int INT_SINGLE_ACCOUNTING = 3;
    public static final int INT_DOUBLE_ACCOUNTING = 4;
    public static final int INT_NONE = 5;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_SINGLE = 1;
        static final int INT_DOUBLE = 2;
        static final int INT_SINGLE_ACCOUNTING = 3;
        static final int INT_DOUBLE_ACCOUNTING = 4;
        static final int INT_NONE = 5;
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
            table = new Table(new Enum[] { new Enum("single", 1), new Enum("double", 2), new Enum("singleAccounting", 3), new Enum("doubleAccounting", 4), new Enum("none", 5) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STUnderlineValues newValue(final Object obj) {
            return (STUnderlineValues)STUnderlineValues.type.newValue(obj);
        }
        
        public static STUnderlineValues newInstance() {
            return (STUnderlineValues)getTypeLoader().newInstance(STUnderlineValues.type, null);
        }
        
        public static STUnderlineValues newInstance(final XmlOptions options) {
            return (STUnderlineValues)getTypeLoader().newInstance(STUnderlineValues.type, options);
        }
        
        public static STUnderlineValues parse(final String xmlAsString) throws XmlException {
            return (STUnderlineValues)getTypeLoader().parse(xmlAsString, STUnderlineValues.type, null);
        }
        
        public static STUnderlineValues parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STUnderlineValues)getTypeLoader().parse(xmlAsString, STUnderlineValues.type, options);
        }
        
        public static STUnderlineValues parse(final File file) throws XmlException, IOException {
            return (STUnderlineValues)getTypeLoader().parse(file, STUnderlineValues.type, null);
        }
        
        public static STUnderlineValues parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STUnderlineValues)getTypeLoader().parse(file, STUnderlineValues.type, options);
        }
        
        public static STUnderlineValues parse(final URL u) throws XmlException, IOException {
            return (STUnderlineValues)getTypeLoader().parse(u, STUnderlineValues.type, null);
        }
        
        public static STUnderlineValues parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STUnderlineValues)getTypeLoader().parse(u, STUnderlineValues.type, options);
        }
        
        public static STUnderlineValues parse(final InputStream is) throws XmlException, IOException {
            return (STUnderlineValues)getTypeLoader().parse(is, STUnderlineValues.type, null);
        }
        
        public static STUnderlineValues parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STUnderlineValues)getTypeLoader().parse(is, STUnderlineValues.type, options);
        }
        
        public static STUnderlineValues parse(final Reader r) throws XmlException, IOException {
            return (STUnderlineValues)getTypeLoader().parse(r, STUnderlineValues.type, null);
        }
        
        public static STUnderlineValues parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STUnderlineValues)getTypeLoader().parse(r, STUnderlineValues.type, options);
        }
        
        public static STUnderlineValues parse(final XMLStreamReader sr) throws XmlException {
            return (STUnderlineValues)getTypeLoader().parse(sr, STUnderlineValues.type, null);
        }
        
        public static STUnderlineValues parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STUnderlineValues)getTypeLoader().parse(sr, STUnderlineValues.type, options);
        }
        
        public static STUnderlineValues parse(final Node node) throws XmlException {
            return (STUnderlineValues)getTypeLoader().parse(node, STUnderlineValues.type, null);
        }
        
        public static STUnderlineValues parse(final Node node, final XmlOptions options) throws XmlException {
            return (STUnderlineValues)getTypeLoader().parse(node, STUnderlineValues.type, options);
        }
        
        private Factory() {
        }
    }
}
