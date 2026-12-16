// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main;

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

public interface STColorSchemeIndex extends XmlToken
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stcolorschemeindexe6f5type");
    public static final Enum DK_1 = Enum.forString("dk1");
    public static final Enum LT_1 = Enum.forString("lt1");
    public static final Enum DK_2 = Enum.forString("dk2");
    public static final Enum LT_2 = Enum.forString("lt2");
    public static final Enum ACCENT_1 = Enum.forString("accent1");
    public static final Enum ACCENT_2 = Enum.forString("accent2");
    public static final Enum ACCENT_3 = Enum.forString("accent3");
    public static final Enum ACCENT_4 = Enum.forString("accent4");
    public static final Enum ACCENT_5 = Enum.forString("accent5");
    public static final Enum ACCENT_6 = Enum.forString("accent6");
    public static final Enum HLINK = Enum.forString("hlink");
    public static final Enum FOL_HLINK = Enum.forString("folHlink");
    public static final int INT_DK_1 = 1;
    public static final int INT_LT_1 = 2;
    public static final int INT_DK_2 = 3;
    public static final int INT_LT_2 = 4;
    public static final int INT_ACCENT_1 = 5;
    public static final int INT_ACCENT_2 = 6;
    public static final int INT_ACCENT_3 = 7;
    public static final int INT_ACCENT_4 = 8;
    public static final int INT_ACCENT_5 = 9;
    public static final int INT_ACCENT_6 = 10;
    public static final int INT_HLINK = 11;
    public static final int INT_FOL_HLINK = 12;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_DK_1 = 1;
        static final int INT_LT_1 = 2;
        static final int INT_DK_2 = 3;
        static final int INT_LT_2 = 4;
        static final int INT_ACCENT_1 = 5;
        static final int INT_ACCENT_2 = 6;
        static final int INT_ACCENT_3 = 7;
        static final int INT_ACCENT_4 = 8;
        static final int INT_ACCENT_5 = 9;
        static final int INT_ACCENT_6 = 10;
        static final int INT_HLINK = 11;
        static final int INT_FOL_HLINK = 12;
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
            table = new Table(new Enum[] { new Enum("dk1", 1), new Enum("lt1", 2), new Enum("dk2", 3), new Enum("lt2", 4), new Enum("accent1", 5), new Enum("accent2", 6), new Enum("accent3", 7), new Enum("accent4", 8), new Enum("accent5", 9), new Enum("accent6", 10), new Enum("hlink", 11), new Enum("folHlink", 12) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STColorSchemeIndex newValue(final Object obj) {
            return (STColorSchemeIndex)STColorSchemeIndex.type.newValue(obj);
        }
        
        public static STColorSchemeIndex newInstance() {
            return (STColorSchemeIndex)getTypeLoader().newInstance(STColorSchemeIndex.type, null);
        }
        
        public static STColorSchemeIndex newInstance(final XmlOptions options) {
            return (STColorSchemeIndex)getTypeLoader().newInstance(STColorSchemeIndex.type, options);
        }
        
        public static STColorSchemeIndex parse(final String xmlAsString) throws XmlException {
            return (STColorSchemeIndex)getTypeLoader().parse(xmlAsString, STColorSchemeIndex.type, null);
        }
        
        public static STColorSchemeIndex parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STColorSchemeIndex)getTypeLoader().parse(xmlAsString, STColorSchemeIndex.type, options);
        }
        
        public static STColorSchemeIndex parse(final File file) throws XmlException, IOException {
            return (STColorSchemeIndex)getTypeLoader().parse(file, STColorSchemeIndex.type, null);
        }
        
        public static STColorSchemeIndex parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STColorSchemeIndex)getTypeLoader().parse(file, STColorSchemeIndex.type, options);
        }
        
        public static STColorSchemeIndex parse(final URL u) throws XmlException, IOException {
            return (STColorSchemeIndex)getTypeLoader().parse(u, STColorSchemeIndex.type, null);
        }
        
        public static STColorSchemeIndex parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STColorSchemeIndex)getTypeLoader().parse(u, STColorSchemeIndex.type, options);
        }
        
        public static STColorSchemeIndex parse(final InputStream is) throws XmlException, IOException {
            return (STColorSchemeIndex)getTypeLoader().parse(is, STColorSchemeIndex.type, null);
        }
        
        public static STColorSchemeIndex parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STColorSchemeIndex)getTypeLoader().parse(is, STColorSchemeIndex.type, options);
        }
        
        public static STColorSchemeIndex parse(final Reader r) throws XmlException, IOException {
            return (STColorSchemeIndex)getTypeLoader().parse(r, STColorSchemeIndex.type, null);
        }
        
        public static STColorSchemeIndex parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STColorSchemeIndex)getTypeLoader().parse(r, STColorSchemeIndex.type, options);
        }
        
        public static STColorSchemeIndex parse(final XMLStreamReader sr) throws XmlException {
            return (STColorSchemeIndex)getTypeLoader().parse(sr, STColorSchemeIndex.type, null);
        }
        
        public static STColorSchemeIndex parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STColorSchemeIndex)getTypeLoader().parse(sr, STColorSchemeIndex.type, options);
        }
        
        public static STColorSchemeIndex parse(final Node node) throws XmlException {
            return (STColorSchemeIndex)getTypeLoader().parse(node, STColorSchemeIndex.type, null);
        }
        
        public static STColorSchemeIndex parse(final Node node, final XmlOptions options) throws XmlException {
            return (STColorSchemeIndex)getTypeLoader().parse(node, STColorSchemeIndex.type, options);
        }
        
        private Factory() {
        }
    }
}
