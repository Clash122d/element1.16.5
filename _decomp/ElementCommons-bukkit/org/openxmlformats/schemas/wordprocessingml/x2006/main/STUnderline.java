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

public interface STUnderline extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stunderlinef416type");
    public static final Enum SINGLE = Enum.forString("single");
    public static final Enum WORDS = Enum.forString("words");
    public static final Enum DOUBLE = Enum.forString("double");
    public static final Enum THICK = Enum.forString("thick");
    public static final Enum DOTTED = Enum.forString("dotted");
    public static final Enum DOTTED_HEAVY = Enum.forString("dottedHeavy");
    public static final Enum DASH = Enum.forString("dash");
    public static final Enum DASHED_HEAVY = Enum.forString("dashedHeavy");
    public static final Enum DASH_LONG = Enum.forString("dashLong");
    public static final Enum DASH_LONG_HEAVY = Enum.forString("dashLongHeavy");
    public static final Enum DOT_DASH = Enum.forString("dotDash");
    public static final Enum DASH_DOT_HEAVY = Enum.forString("dashDotHeavy");
    public static final Enum DOT_DOT_DASH = Enum.forString("dotDotDash");
    public static final Enum DASH_DOT_DOT_HEAVY = Enum.forString("dashDotDotHeavy");
    public static final Enum WAVE = Enum.forString("wave");
    public static final Enum WAVY_HEAVY = Enum.forString("wavyHeavy");
    public static final Enum WAVY_DOUBLE = Enum.forString("wavyDouble");
    public static final Enum NONE = Enum.forString("none");
    public static final int INT_SINGLE = 1;
    public static final int INT_WORDS = 2;
    public static final int INT_DOUBLE = 3;
    public static final int INT_THICK = 4;
    public static final int INT_DOTTED = 5;
    public static final int INT_DOTTED_HEAVY = 6;
    public static final int INT_DASH = 7;
    public static final int INT_DASHED_HEAVY = 8;
    public static final int INT_DASH_LONG = 9;
    public static final int INT_DASH_LONG_HEAVY = 10;
    public static final int INT_DOT_DASH = 11;
    public static final int INT_DASH_DOT_HEAVY = 12;
    public static final int INT_DOT_DOT_DASH = 13;
    public static final int INT_DASH_DOT_DOT_HEAVY = 14;
    public static final int INT_WAVE = 15;
    public static final int INT_WAVY_HEAVY = 16;
    public static final int INT_WAVY_DOUBLE = 17;
    public static final int INT_NONE = 18;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_SINGLE = 1;
        static final int INT_WORDS = 2;
        static final int INT_DOUBLE = 3;
        static final int INT_THICK = 4;
        static final int INT_DOTTED = 5;
        static final int INT_DOTTED_HEAVY = 6;
        static final int INT_DASH = 7;
        static final int INT_DASHED_HEAVY = 8;
        static final int INT_DASH_LONG = 9;
        static final int INT_DASH_LONG_HEAVY = 10;
        static final int INT_DOT_DASH = 11;
        static final int INT_DASH_DOT_HEAVY = 12;
        static final int INT_DOT_DOT_DASH = 13;
        static final int INT_DASH_DOT_DOT_HEAVY = 14;
        static final int INT_WAVE = 15;
        static final int INT_WAVY_HEAVY = 16;
        static final int INT_WAVY_DOUBLE = 17;
        static final int INT_NONE = 18;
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
            table = new Table(new Enum[] { new Enum("single", 1), new Enum("words", 2), new Enum("double", 3), new Enum("thick", 4), new Enum("dotted", 5), new Enum("dottedHeavy", 6), new Enum("dash", 7), new Enum("dashedHeavy", 8), new Enum("dashLong", 9), new Enum("dashLongHeavy", 10), new Enum("dotDash", 11), new Enum("dashDotHeavy", 12), new Enum("dotDotDash", 13), new Enum("dashDotDotHeavy", 14), new Enum("wave", 15), new Enum("wavyHeavy", 16), new Enum("wavyDouble", 17), new Enum("none", 18) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STUnderline newValue(final Object obj) {
            return (STUnderline)STUnderline.type.newValue(obj);
        }
        
        public static STUnderline newInstance() {
            return (STUnderline)getTypeLoader().newInstance(STUnderline.type, null);
        }
        
        public static STUnderline newInstance(final XmlOptions options) {
            return (STUnderline)getTypeLoader().newInstance(STUnderline.type, options);
        }
        
        public static STUnderline parse(final String xmlAsString) throws XmlException {
            return (STUnderline)getTypeLoader().parse(xmlAsString, STUnderline.type, null);
        }
        
        public static STUnderline parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STUnderline)getTypeLoader().parse(xmlAsString, STUnderline.type, options);
        }
        
        public static STUnderline parse(final File file) throws XmlException, IOException {
            return (STUnderline)getTypeLoader().parse(file, STUnderline.type, null);
        }
        
        public static STUnderline parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STUnderline)getTypeLoader().parse(file, STUnderline.type, options);
        }
        
        public static STUnderline parse(final URL u) throws XmlException, IOException {
            return (STUnderline)getTypeLoader().parse(u, STUnderline.type, null);
        }
        
        public static STUnderline parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STUnderline)getTypeLoader().parse(u, STUnderline.type, options);
        }
        
        public static STUnderline parse(final InputStream is) throws XmlException, IOException {
            return (STUnderline)getTypeLoader().parse(is, STUnderline.type, null);
        }
        
        public static STUnderline parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STUnderline)getTypeLoader().parse(is, STUnderline.type, options);
        }
        
        public static STUnderline parse(final Reader r) throws XmlException, IOException {
            return (STUnderline)getTypeLoader().parse(r, STUnderline.type, null);
        }
        
        public static STUnderline parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STUnderline)getTypeLoader().parse(r, STUnderline.type, options);
        }
        
        public static STUnderline parse(final XMLStreamReader sr) throws XmlException {
            return (STUnderline)getTypeLoader().parse(sr, STUnderline.type, null);
        }
        
        public static STUnderline parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STUnderline)getTypeLoader().parse(sr, STUnderline.type, options);
        }
        
        public static STUnderline parse(final Node node) throws XmlException {
            return (STUnderline)getTypeLoader().parse(node, STUnderline.type, null);
        }
        
        public static STUnderline parse(final Node node, final XmlOptions options) throws XmlException {
            return (STUnderline)getTypeLoader().parse(node, STUnderline.type, options);
        }
        
        private Factory() {
        }
    }
}
