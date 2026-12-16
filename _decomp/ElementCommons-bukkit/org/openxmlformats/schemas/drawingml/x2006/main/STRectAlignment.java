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

public interface STRectAlignment extends XmlToken
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("strectalignmentd400type");
    public static final Enum TL = Enum.forString("tl");
    public static final Enum T = Enum.forString("t");
    public static final Enum TR = Enum.forString("tr");
    public static final Enum L = Enum.forString("l");
    public static final Enum CTR = Enum.forString("ctr");
    public static final Enum R = Enum.forString("r");
    public static final Enum BL = Enum.forString("bl");
    public static final Enum B = Enum.forString("b");
    public static final Enum BR = Enum.forString("br");
    public static final int INT_TL = 1;
    public static final int INT_T = 2;
    public static final int INT_TR = 3;
    public static final int INT_L = 4;
    public static final int INT_CTR = 5;
    public static final int INT_R = 6;
    public static final int INT_BL = 7;
    public static final int INT_B = 8;
    public static final int INT_BR = 9;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_TL = 1;
        static final int INT_T = 2;
        static final int INT_TR = 3;
        static final int INT_L = 4;
        static final int INT_CTR = 5;
        static final int INT_R = 6;
        static final int INT_BL = 7;
        static final int INT_B = 8;
        static final int INT_BR = 9;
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
            table = new Table(new Enum[] { new Enum("tl", 1), new Enum("t", 2), new Enum("tr", 3), new Enum("l", 4), new Enum("ctr", 5), new Enum("r", 6), new Enum("bl", 7), new Enum("b", 8), new Enum("br", 9) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STRectAlignment newValue(final Object obj) {
            return (STRectAlignment)STRectAlignment.type.newValue(obj);
        }
        
        public static STRectAlignment newInstance() {
            return (STRectAlignment)getTypeLoader().newInstance(STRectAlignment.type, null);
        }
        
        public static STRectAlignment newInstance(final XmlOptions options) {
            return (STRectAlignment)getTypeLoader().newInstance(STRectAlignment.type, options);
        }
        
        public static STRectAlignment parse(final String xmlAsString) throws XmlException {
            return (STRectAlignment)getTypeLoader().parse(xmlAsString, STRectAlignment.type, null);
        }
        
        public static STRectAlignment parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STRectAlignment)getTypeLoader().parse(xmlAsString, STRectAlignment.type, options);
        }
        
        public static STRectAlignment parse(final File file) throws XmlException, IOException {
            return (STRectAlignment)getTypeLoader().parse(file, STRectAlignment.type, null);
        }
        
        public static STRectAlignment parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STRectAlignment)getTypeLoader().parse(file, STRectAlignment.type, options);
        }
        
        public static STRectAlignment parse(final URL u) throws XmlException, IOException {
            return (STRectAlignment)getTypeLoader().parse(u, STRectAlignment.type, null);
        }
        
        public static STRectAlignment parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STRectAlignment)getTypeLoader().parse(u, STRectAlignment.type, options);
        }
        
        public static STRectAlignment parse(final InputStream is) throws XmlException, IOException {
            return (STRectAlignment)getTypeLoader().parse(is, STRectAlignment.type, null);
        }
        
        public static STRectAlignment parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STRectAlignment)getTypeLoader().parse(is, STRectAlignment.type, options);
        }
        
        public static STRectAlignment parse(final Reader r) throws XmlException, IOException {
            return (STRectAlignment)getTypeLoader().parse(r, STRectAlignment.type, null);
        }
        
        public static STRectAlignment parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STRectAlignment)getTypeLoader().parse(r, STRectAlignment.type, options);
        }
        
        public static STRectAlignment parse(final XMLStreamReader sr) throws XmlException {
            return (STRectAlignment)getTypeLoader().parse(sr, STRectAlignment.type, null);
        }
        
        public static STRectAlignment parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STRectAlignment)getTypeLoader().parse(sr, STRectAlignment.type, options);
        }
        
        public static STRectAlignment parse(final Node node) throws XmlException {
            return (STRectAlignment)getTypeLoader().parse(node, STRectAlignment.type, null);
        }
        
        public static STRectAlignment parse(final Node node, final XmlOptions options) throws XmlException {
            return (STRectAlignment)getTypeLoader().parse(node, STRectAlignment.type, options);
        }
        
        private Factory() {
        }
    }
}
