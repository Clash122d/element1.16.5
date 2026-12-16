// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.officeDocument.x2006.sharedTypes;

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

public interface STTrueFalseBlank extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("sttruefalseblank5459type");
    public static final Enum T = Enum.forString("t");
    public static final Enum F = Enum.forString("f");
    public static final Enum TRUE = Enum.forString("true");
    public static final Enum FALSE = Enum.forString("false");
    public static final Enum X = Enum.forString("");
    public static final Enum TRUE_2 = Enum.forString("True");
    public static final Enum FALSE_2 = Enum.forString("False");
    public static final int INT_T = 1;
    public static final int INT_F = 2;
    public static final int INT_TRUE = 3;
    public static final int INT_FALSE = 4;
    public static final int INT_X = 5;
    public static final int INT_TRUE_2 = 6;
    public static final int INT_FALSE_2 = 7;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_T = 1;
        static final int INT_F = 2;
        static final int INT_TRUE = 3;
        static final int INT_FALSE = 4;
        static final int INT_X = 5;
        static final int INT_TRUE_2 = 6;
        static final int INT_FALSE_2 = 7;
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
            table = new Table(new Enum[] { new Enum("t", 1), new Enum("f", 2), new Enum("true", 3), new Enum("false", 4), new Enum("", 5), new Enum("True", 6), new Enum("False", 7) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STTrueFalseBlank newValue(final Object obj) {
            return (STTrueFalseBlank)STTrueFalseBlank.type.newValue(obj);
        }
        
        public static STTrueFalseBlank newInstance() {
            return (STTrueFalseBlank)getTypeLoader().newInstance(STTrueFalseBlank.type, null);
        }
        
        public static STTrueFalseBlank newInstance(final XmlOptions options) {
            return (STTrueFalseBlank)getTypeLoader().newInstance(STTrueFalseBlank.type, options);
        }
        
        public static STTrueFalseBlank parse(final String xmlAsString) throws XmlException {
            return (STTrueFalseBlank)getTypeLoader().parse(xmlAsString, STTrueFalseBlank.type, null);
        }
        
        public static STTrueFalseBlank parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STTrueFalseBlank)getTypeLoader().parse(xmlAsString, STTrueFalseBlank.type, options);
        }
        
        public static STTrueFalseBlank parse(final File file) throws XmlException, IOException {
            return (STTrueFalseBlank)getTypeLoader().parse(file, STTrueFalseBlank.type, null);
        }
        
        public static STTrueFalseBlank parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STTrueFalseBlank)getTypeLoader().parse(file, STTrueFalseBlank.type, options);
        }
        
        public static STTrueFalseBlank parse(final URL u) throws XmlException, IOException {
            return (STTrueFalseBlank)getTypeLoader().parse(u, STTrueFalseBlank.type, null);
        }
        
        public static STTrueFalseBlank parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STTrueFalseBlank)getTypeLoader().parse(u, STTrueFalseBlank.type, options);
        }
        
        public static STTrueFalseBlank parse(final InputStream is) throws XmlException, IOException {
            return (STTrueFalseBlank)getTypeLoader().parse(is, STTrueFalseBlank.type, null);
        }
        
        public static STTrueFalseBlank parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STTrueFalseBlank)getTypeLoader().parse(is, STTrueFalseBlank.type, options);
        }
        
        public static STTrueFalseBlank parse(final Reader r) throws XmlException, IOException {
            return (STTrueFalseBlank)getTypeLoader().parse(r, STTrueFalseBlank.type, null);
        }
        
        public static STTrueFalseBlank parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STTrueFalseBlank)getTypeLoader().parse(r, STTrueFalseBlank.type, options);
        }
        
        public static STTrueFalseBlank parse(final XMLStreamReader sr) throws XmlException {
            return (STTrueFalseBlank)getTypeLoader().parse(sr, STTrueFalseBlank.type, null);
        }
        
        public static STTrueFalseBlank parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STTrueFalseBlank)getTypeLoader().parse(sr, STTrueFalseBlank.type, options);
        }
        
        public static STTrueFalseBlank parse(final Node node) throws XmlException {
            return (STTrueFalseBlank)getTypeLoader().parse(node, STTrueFalseBlank.type, null);
        }
        
        public static STTrueFalseBlank parse(final Node node, final XmlOptions options) throws XmlException {
            return (STTrueFalseBlank)getTypeLoader().parse(node, STTrueFalseBlank.type, options);
        }
        
        private Factory() {
        }
    }
}
