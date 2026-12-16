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

public interface STTheme extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("sttheme58b9type");
    public static final Enum MAJOR_EAST_ASIA = Enum.forString("majorEastAsia");
    public static final Enum MAJOR_BIDI = Enum.forString("majorBidi");
    public static final Enum MAJOR_ASCII = Enum.forString("majorAscii");
    public static final Enum MAJOR_H_ANSI = Enum.forString("majorHAnsi");
    public static final Enum MINOR_EAST_ASIA = Enum.forString("minorEastAsia");
    public static final Enum MINOR_BIDI = Enum.forString("minorBidi");
    public static final Enum MINOR_ASCII = Enum.forString("minorAscii");
    public static final Enum MINOR_H_ANSI = Enum.forString("minorHAnsi");
    public static final int INT_MAJOR_EAST_ASIA = 1;
    public static final int INT_MAJOR_BIDI = 2;
    public static final int INT_MAJOR_ASCII = 3;
    public static final int INT_MAJOR_H_ANSI = 4;
    public static final int INT_MINOR_EAST_ASIA = 5;
    public static final int INT_MINOR_BIDI = 6;
    public static final int INT_MINOR_ASCII = 7;
    public static final int INT_MINOR_H_ANSI = 8;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_MAJOR_EAST_ASIA = 1;
        static final int INT_MAJOR_BIDI = 2;
        static final int INT_MAJOR_ASCII = 3;
        static final int INT_MAJOR_H_ANSI = 4;
        static final int INT_MINOR_EAST_ASIA = 5;
        static final int INT_MINOR_BIDI = 6;
        static final int INT_MINOR_ASCII = 7;
        static final int INT_MINOR_H_ANSI = 8;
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
            table = new Table(new Enum[] { new Enum("majorEastAsia", 1), new Enum("majorBidi", 2), new Enum("majorAscii", 3), new Enum("majorHAnsi", 4), new Enum("minorEastAsia", 5), new Enum("minorBidi", 6), new Enum("minorAscii", 7), new Enum("minorHAnsi", 8) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STTheme newValue(final Object obj) {
            return (STTheme)STTheme.type.newValue(obj);
        }
        
        public static STTheme newInstance() {
            return (STTheme)getTypeLoader().newInstance(STTheme.type, null);
        }
        
        public static STTheme newInstance(final XmlOptions options) {
            return (STTheme)getTypeLoader().newInstance(STTheme.type, options);
        }
        
        public static STTheme parse(final String xmlAsString) throws XmlException {
            return (STTheme)getTypeLoader().parse(xmlAsString, STTheme.type, null);
        }
        
        public static STTheme parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STTheme)getTypeLoader().parse(xmlAsString, STTheme.type, options);
        }
        
        public static STTheme parse(final File file) throws XmlException, IOException {
            return (STTheme)getTypeLoader().parse(file, STTheme.type, null);
        }
        
        public static STTheme parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STTheme)getTypeLoader().parse(file, STTheme.type, options);
        }
        
        public static STTheme parse(final URL u) throws XmlException, IOException {
            return (STTheme)getTypeLoader().parse(u, STTheme.type, null);
        }
        
        public static STTheme parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STTheme)getTypeLoader().parse(u, STTheme.type, options);
        }
        
        public static STTheme parse(final InputStream is) throws XmlException, IOException {
            return (STTheme)getTypeLoader().parse(is, STTheme.type, null);
        }
        
        public static STTheme parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STTheme)getTypeLoader().parse(is, STTheme.type, options);
        }
        
        public static STTheme parse(final Reader r) throws XmlException, IOException {
            return (STTheme)getTypeLoader().parse(r, STTheme.type, null);
        }
        
        public static STTheme parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STTheme)getTypeLoader().parse(r, STTheme.type, options);
        }
        
        public static STTheme parse(final XMLStreamReader sr) throws XmlException {
            return (STTheme)getTypeLoader().parse(sr, STTheme.type, null);
        }
        
        public static STTheme parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STTheme)getTypeLoader().parse(sr, STTheme.type, options);
        }
        
        public static STTheme parse(final Node node) throws XmlException {
            return (STTheme)getTypeLoader().parse(node, STTheme.type, null);
        }
        
        public static STTheme parse(final Node node, final XmlOptions options) throws XmlException {
            return (STTheme)getTypeLoader().parse(node, STTheme.type, options);
        }
        
        private Factory() {
        }
    }
}
