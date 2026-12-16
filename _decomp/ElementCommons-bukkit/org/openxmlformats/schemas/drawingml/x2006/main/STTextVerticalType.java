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

public interface STTextVerticalType extends XmlToken
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("sttextverticaltyped988type");
    public static final Enum HORZ = Enum.forString("horz");
    public static final Enum VERT = Enum.forString("vert");
    public static final Enum VERT_270 = Enum.forString("vert270");
    public static final Enum WORD_ART_VERT = Enum.forString("wordArtVert");
    public static final Enum EA_VERT = Enum.forString("eaVert");
    public static final Enum MONGOLIAN_VERT = Enum.forString("mongolianVert");
    public static final Enum WORD_ART_VERT_RTL = Enum.forString("wordArtVertRtl");
    public static final int INT_HORZ = 1;
    public static final int INT_VERT = 2;
    public static final int INT_VERT_270 = 3;
    public static final int INT_WORD_ART_VERT = 4;
    public static final int INT_EA_VERT = 5;
    public static final int INT_MONGOLIAN_VERT = 6;
    public static final int INT_WORD_ART_VERT_RTL = 7;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_HORZ = 1;
        static final int INT_VERT = 2;
        static final int INT_VERT_270 = 3;
        static final int INT_WORD_ART_VERT = 4;
        static final int INT_EA_VERT = 5;
        static final int INT_MONGOLIAN_VERT = 6;
        static final int INT_WORD_ART_VERT_RTL = 7;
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
            table = new Table(new Enum[] { new Enum("horz", 1), new Enum("vert", 2), new Enum("vert270", 3), new Enum("wordArtVert", 4), new Enum("eaVert", 5), new Enum("mongolianVert", 6), new Enum("wordArtVertRtl", 7) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STTextVerticalType newValue(final Object obj) {
            return (STTextVerticalType)STTextVerticalType.type.newValue(obj);
        }
        
        public static STTextVerticalType newInstance() {
            return (STTextVerticalType)getTypeLoader().newInstance(STTextVerticalType.type, null);
        }
        
        public static STTextVerticalType newInstance(final XmlOptions options) {
            return (STTextVerticalType)getTypeLoader().newInstance(STTextVerticalType.type, options);
        }
        
        public static STTextVerticalType parse(final String xmlAsString) throws XmlException {
            return (STTextVerticalType)getTypeLoader().parse(xmlAsString, STTextVerticalType.type, null);
        }
        
        public static STTextVerticalType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STTextVerticalType)getTypeLoader().parse(xmlAsString, STTextVerticalType.type, options);
        }
        
        public static STTextVerticalType parse(final File file) throws XmlException, IOException {
            return (STTextVerticalType)getTypeLoader().parse(file, STTextVerticalType.type, null);
        }
        
        public static STTextVerticalType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STTextVerticalType)getTypeLoader().parse(file, STTextVerticalType.type, options);
        }
        
        public static STTextVerticalType parse(final URL u) throws XmlException, IOException {
            return (STTextVerticalType)getTypeLoader().parse(u, STTextVerticalType.type, null);
        }
        
        public static STTextVerticalType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STTextVerticalType)getTypeLoader().parse(u, STTextVerticalType.type, options);
        }
        
        public static STTextVerticalType parse(final InputStream is) throws XmlException, IOException {
            return (STTextVerticalType)getTypeLoader().parse(is, STTextVerticalType.type, null);
        }
        
        public static STTextVerticalType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STTextVerticalType)getTypeLoader().parse(is, STTextVerticalType.type, options);
        }
        
        public static STTextVerticalType parse(final Reader r) throws XmlException, IOException {
            return (STTextVerticalType)getTypeLoader().parse(r, STTextVerticalType.type, null);
        }
        
        public static STTextVerticalType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STTextVerticalType)getTypeLoader().parse(r, STTextVerticalType.type, options);
        }
        
        public static STTextVerticalType parse(final XMLStreamReader sr) throws XmlException {
            return (STTextVerticalType)getTypeLoader().parse(sr, STTextVerticalType.type, null);
        }
        
        public static STTextVerticalType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STTextVerticalType)getTypeLoader().parse(sr, STTextVerticalType.type, options);
        }
        
        public static STTextVerticalType parse(final Node node) throws XmlException {
            return (STTextVerticalType)getTypeLoader().parse(node, STTextVerticalType.type, null);
        }
        
        public static STTextVerticalType parse(final Node node, final XmlOptions options) throws XmlException {
            return (STTextVerticalType)getTypeLoader().parse(node, STTextVerticalType.type, options);
        }
        
        private Factory() {
        }
    }
}
