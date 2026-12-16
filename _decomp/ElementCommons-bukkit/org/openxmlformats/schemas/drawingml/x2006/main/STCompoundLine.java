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

public interface STCompoundLine extends XmlToken
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stcompoundline712atype");
    public static final Enum SNG = Enum.forString("sng");
    public static final Enum DBL = Enum.forString("dbl");
    public static final Enum THICK_THIN = Enum.forString("thickThin");
    public static final Enum THIN_THICK = Enum.forString("thinThick");
    public static final Enum TRI = Enum.forString("tri");
    public static final int INT_SNG = 1;
    public static final int INT_DBL = 2;
    public static final int INT_THICK_THIN = 3;
    public static final int INT_THIN_THICK = 4;
    public static final int INT_TRI = 5;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_SNG = 1;
        static final int INT_DBL = 2;
        static final int INT_THICK_THIN = 3;
        static final int INT_THIN_THICK = 4;
        static final int INT_TRI = 5;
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
            table = new Table(new Enum[] { new Enum("sng", 1), new Enum("dbl", 2), new Enum("thickThin", 3), new Enum("thinThick", 4), new Enum("tri", 5) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STCompoundLine newValue(final Object obj) {
            return (STCompoundLine)STCompoundLine.type.newValue(obj);
        }
        
        public static STCompoundLine newInstance() {
            return (STCompoundLine)getTypeLoader().newInstance(STCompoundLine.type, null);
        }
        
        public static STCompoundLine newInstance(final XmlOptions options) {
            return (STCompoundLine)getTypeLoader().newInstance(STCompoundLine.type, options);
        }
        
        public static STCompoundLine parse(final String xmlAsString) throws XmlException {
            return (STCompoundLine)getTypeLoader().parse(xmlAsString, STCompoundLine.type, null);
        }
        
        public static STCompoundLine parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STCompoundLine)getTypeLoader().parse(xmlAsString, STCompoundLine.type, options);
        }
        
        public static STCompoundLine parse(final File file) throws XmlException, IOException {
            return (STCompoundLine)getTypeLoader().parse(file, STCompoundLine.type, null);
        }
        
        public static STCompoundLine parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STCompoundLine)getTypeLoader().parse(file, STCompoundLine.type, options);
        }
        
        public static STCompoundLine parse(final URL u) throws XmlException, IOException {
            return (STCompoundLine)getTypeLoader().parse(u, STCompoundLine.type, null);
        }
        
        public static STCompoundLine parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STCompoundLine)getTypeLoader().parse(u, STCompoundLine.type, options);
        }
        
        public static STCompoundLine parse(final InputStream is) throws XmlException, IOException {
            return (STCompoundLine)getTypeLoader().parse(is, STCompoundLine.type, null);
        }
        
        public static STCompoundLine parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STCompoundLine)getTypeLoader().parse(is, STCompoundLine.type, options);
        }
        
        public static STCompoundLine parse(final Reader r) throws XmlException, IOException {
            return (STCompoundLine)getTypeLoader().parse(r, STCompoundLine.type, null);
        }
        
        public static STCompoundLine parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STCompoundLine)getTypeLoader().parse(r, STCompoundLine.type, options);
        }
        
        public static STCompoundLine parse(final XMLStreamReader sr) throws XmlException {
            return (STCompoundLine)getTypeLoader().parse(sr, STCompoundLine.type, null);
        }
        
        public static STCompoundLine parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STCompoundLine)getTypeLoader().parse(sr, STCompoundLine.type, options);
        }
        
        public static STCompoundLine parse(final Node node) throws XmlException {
            return (STCompoundLine)getTypeLoader().parse(node, STCompoundLine.type, null);
        }
        
        public static STCompoundLine parse(final Node node, final XmlOptions options) throws XmlException {
            return (STCompoundLine)getTypeLoader().parse(node, STCompoundLine.type, options);
        }
        
        private Factory() {
        }
    }
}
