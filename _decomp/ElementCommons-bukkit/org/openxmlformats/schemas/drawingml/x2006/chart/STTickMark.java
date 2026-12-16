// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.chart;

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

public interface STTickMark extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("sttickmark69e2type");
    public static final Enum CROSS = Enum.forString("cross");
    public static final Enum IN = Enum.forString("in");
    public static final Enum NONE = Enum.forString("none");
    public static final Enum OUT = Enum.forString("out");
    public static final int INT_CROSS = 1;
    public static final int INT_IN = 2;
    public static final int INT_NONE = 3;
    public static final int INT_OUT = 4;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_CROSS = 1;
        static final int INT_IN = 2;
        static final int INT_NONE = 3;
        static final int INT_OUT = 4;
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
            table = new Table(new Enum[] { new Enum("cross", 1), new Enum("in", 2), new Enum("none", 3), new Enum("out", 4) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STTickMark newValue(final Object obj) {
            return (STTickMark)STTickMark.type.newValue(obj);
        }
        
        public static STTickMark newInstance() {
            return (STTickMark)getTypeLoader().newInstance(STTickMark.type, null);
        }
        
        public static STTickMark newInstance(final XmlOptions options) {
            return (STTickMark)getTypeLoader().newInstance(STTickMark.type, options);
        }
        
        public static STTickMark parse(final String xmlAsString) throws XmlException {
            return (STTickMark)getTypeLoader().parse(xmlAsString, STTickMark.type, null);
        }
        
        public static STTickMark parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STTickMark)getTypeLoader().parse(xmlAsString, STTickMark.type, options);
        }
        
        public static STTickMark parse(final File file) throws XmlException, IOException {
            return (STTickMark)getTypeLoader().parse(file, STTickMark.type, null);
        }
        
        public static STTickMark parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STTickMark)getTypeLoader().parse(file, STTickMark.type, options);
        }
        
        public static STTickMark parse(final URL u) throws XmlException, IOException {
            return (STTickMark)getTypeLoader().parse(u, STTickMark.type, null);
        }
        
        public static STTickMark parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STTickMark)getTypeLoader().parse(u, STTickMark.type, options);
        }
        
        public static STTickMark parse(final InputStream is) throws XmlException, IOException {
            return (STTickMark)getTypeLoader().parse(is, STTickMark.type, null);
        }
        
        public static STTickMark parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STTickMark)getTypeLoader().parse(is, STTickMark.type, options);
        }
        
        public static STTickMark parse(final Reader r) throws XmlException, IOException {
            return (STTickMark)getTypeLoader().parse(r, STTickMark.type, null);
        }
        
        public static STTickMark parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STTickMark)getTypeLoader().parse(r, STTickMark.type, options);
        }
        
        public static STTickMark parse(final XMLStreamReader sr) throws XmlException {
            return (STTickMark)getTypeLoader().parse(sr, STTickMark.type, null);
        }
        
        public static STTickMark parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STTickMark)getTypeLoader().parse(sr, STTickMark.type, options);
        }
        
        public static STTickMark parse(final Node node) throws XmlException {
            return (STTickMark)getTypeLoader().parse(node, STTickMark.type, null);
        }
        
        public static STTickMark parse(final Node node, final XmlOptions options) throws XmlException {
            return (STTickMark)getTypeLoader().parse(node, STTickMark.type, options);
        }
        
        private Factory() {
        }
    }
}
