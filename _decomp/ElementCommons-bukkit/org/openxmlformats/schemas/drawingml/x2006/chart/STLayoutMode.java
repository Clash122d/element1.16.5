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

public interface STLayoutMode extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stlayoutmode19dftype");
    public static final Enum EDGE = Enum.forString("edge");
    public static final Enum FACTOR = Enum.forString("factor");
    public static final int INT_EDGE = 1;
    public static final int INT_FACTOR = 2;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_EDGE = 1;
        static final int INT_FACTOR = 2;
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
            table = new Table(new Enum[] { new Enum("edge", 1), new Enum("factor", 2) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STLayoutMode newValue(final Object obj) {
            return (STLayoutMode)STLayoutMode.type.newValue(obj);
        }
        
        public static STLayoutMode newInstance() {
            return (STLayoutMode)getTypeLoader().newInstance(STLayoutMode.type, null);
        }
        
        public static STLayoutMode newInstance(final XmlOptions options) {
            return (STLayoutMode)getTypeLoader().newInstance(STLayoutMode.type, options);
        }
        
        public static STLayoutMode parse(final String xmlAsString) throws XmlException {
            return (STLayoutMode)getTypeLoader().parse(xmlAsString, STLayoutMode.type, null);
        }
        
        public static STLayoutMode parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STLayoutMode)getTypeLoader().parse(xmlAsString, STLayoutMode.type, options);
        }
        
        public static STLayoutMode parse(final File file) throws XmlException, IOException {
            return (STLayoutMode)getTypeLoader().parse(file, STLayoutMode.type, null);
        }
        
        public static STLayoutMode parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STLayoutMode)getTypeLoader().parse(file, STLayoutMode.type, options);
        }
        
        public static STLayoutMode parse(final URL u) throws XmlException, IOException {
            return (STLayoutMode)getTypeLoader().parse(u, STLayoutMode.type, null);
        }
        
        public static STLayoutMode parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STLayoutMode)getTypeLoader().parse(u, STLayoutMode.type, options);
        }
        
        public static STLayoutMode parse(final InputStream is) throws XmlException, IOException {
            return (STLayoutMode)getTypeLoader().parse(is, STLayoutMode.type, null);
        }
        
        public static STLayoutMode parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STLayoutMode)getTypeLoader().parse(is, STLayoutMode.type, options);
        }
        
        public static STLayoutMode parse(final Reader r) throws XmlException, IOException {
            return (STLayoutMode)getTypeLoader().parse(r, STLayoutMode.type, null);
        }
        
        public static STLayoutMode parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STLayoutMode)getTypeLoader().parse(r, STLayoutMode.type, options);
        }
        
        public static STLayoutMode parse(final XMLStreamReader sr) throws XmlException {
            return (STLayoutMode)getTypeLoader().parse(sr, STLayoutMode.type, null);
        }
        
        public static STLayoutMode parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STLayoutMode)getTypeLoader().parse(sr, STLayoutMode.type, options);
        }
        
        public static STLayoutMode parse(final Node node) throws XmlException {
            return (STLayoutMode)getTypeLoader().parse(node, STLayoutMode.type, null);
        }
        
        public static STLayoutMode parse(final Node node, final XmlOptions options) throws XmlException {
            return (STLayoutMode)getTypeLoader().parse(node, STLayoutMode.type, options);
        }
        
        private Factory() {
        }
    }
}
