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

public interface STTblWidth extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("sttblwidth3a30type");
    public static final Enum NIL = Enum.forString("nil");
    public static final Enum PCT = Enum.forString("pct");
    public static final Enum DXA = Enum.forString("dxa");
    public static final Enum AUTO = Enum.forString("auto");
    public static final int INT_NIL = 1;
    public static final int INT_PCT = 2;
    public static final int INT_DXA = 3;
    public static final int INT_AUTO = 4;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_NIL = 1;
        static final int INT_PCT = 2;
        static final int INT_DXA = 3;
        static final int INT_AUTO = 4;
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
            table = new Table(new Enum[] { new Enum("nil", 1), new Enum("pct", 2), new Enum("dxa", 3), new Enum("auto", 4) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STTblWidth newValue(final Object obj) {
            return (STTblWidth)STTblWidth.type.newValue(obj);
        }
        
        public static STTblWidth newInstance() {
            return (STTblWidth)getTypeLoader().newInstance(STTblWidth.type, null);
        }
        
        public static STTblWidth newInstance(final XmlOptions options) {
            return (STTblWidth)getTypeLoader().newInstance(STTblWidth.type, options);
        }
        
        public static STTblWidth parse(final String xmlAsString) throws XmlException {
            return (STTblWidth)getTypeLoader().parse(xmlAsString, STTblWidth.type, null);
        }
        
        public static STTblWidth parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STTblWidth)getTypeLoader().parse(xmlAsString, STTblWidth.type, options);
        }
        
        public static STTblWidth parse(final File file) throws XmlException, IOException {
            return (STTblWidth)getTypeLoader().parse(file, STTblWidth.type, null);
        }
        
        public static STTblWidth parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STTblWidth)getTypeLoader().parse(file, STTblWidth.type, options);
        }
        
        public static STTblWidth parse(final URL u) throws XmlException, IOException {
            return (STTblWidth)getTypeLoader().parse(u, STTblWidth.type, null);
        }
        
        public static STTblWidth parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STTblWidth)getTypeLoader().parse(u, STTblWidth.type, options);
        }
        
        public static STTblWidth parse(final InputStream is) throws XmlException, IOException {
            return (STTblWidth)getTypeLoader().parse(is, STTblWidth.type, null);
        }
        
        public static STTblWidth parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STTblWidth)getTypeLoader().parse(is, STTblWidth.type, options);
        }
        
        public static STTblWidth parse(final Reader r) throws XmlException, IOException {
            return (STTblWidth)getTypeLoader().parse(r, STTblWidth.type, null);
        }
        
        public static STTblWidth parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STTblWidth)getTypeLoader().parse(r, STTblWidth.type, options);
        }
        
        public static STTblWidth parse(final XMLStreamReader sr) throws XmlException {
            return (STTblWidth)getTypeLoader().parse(sr, STTblWidth.type, null);
        }
        
        public static STTblWidth parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STTblWidth)getTypeLoader().parse(sr, STTblWidth.type, options);
        }
        
        public static STTblWidth parse(final Node node) throws XmlException {
            return (STTblWidth)getTypeLoader().parse(node, STTblWidth.type, null);
        }
        
        public static STTblWidth parse(final Node node, final XmlOptions options) throws XmlException {
            return (STTblWidth)getTypeLoader().parse(node, STTblWidth.type, options);
        }
        
        private Factory() {
        }
    }
}
