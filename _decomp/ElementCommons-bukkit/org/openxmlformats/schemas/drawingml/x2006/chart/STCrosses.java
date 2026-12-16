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

public interface STCrosses extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stcrosses3cc8type");
    public static final Enum AUTO_ZERO = Enum.forString("autoZero");
    public static final Enum MAX = Enum.forString("max");
    public static final Enum MIN = Enum.forString("min");
    public static final int INT_AUTO_ZERO = 1;
    public static final int INT_MAX = 2;
    public static final int INT_MIN = 3;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_AUTO_ZERO = 1;
        static final int INT_MAX = 2;
        static final int INT_MIN = 3;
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
            table = new Table(new Enum[] { new Enum("autoZero", 1), new Enum("max", 2), new Enum("min", 3) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STCrosses newValue(final Object obj) {
            return (STCrosses)STCrosses.type.newValue(obj);
        }
        
        public static STCrosses newInstance() {
            return (STCrosses)getTypeLoader().newInstance(STCrosses.type, null);
        }
        
        public static STCrosses newInstance(final XmlOptions options) {
            return (STCrosses)getTypeLoader().newInstance(STCrosses.type, options);
        }
        
        public static STCrosses parse(final String xmlAsString) throws XmlException {
            return (STCrosses)getTypeLoader().parse(xmlAsString, STCrosses.type, null);
        }
        
        public static STCrosses parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STCrosses)getTypeLoader().parse(xmlAsString, STCrosses.type, options);
        }
        
        public static STCrosses parse(final File file) throws XmlException, IOException {
            return (STCrosses)getTypeLoader().parse(file, STCrosses.type, null);
        }
        
        public static STCrosses parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STCrosses)getTypeLoader().parse(file, STCrosses.type, options);
        }
        
        public static STCrosses parse(final URL u) throws XmlException, IOException {
            return (STCrosses)getTypeLoader().parse(u, STCrosses.type, null);
        }
        
        public static STCrosses parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STCrosses)getTypeLoader().parse(u, STCrosses.type, options);
        }
        
        public static STCrosses parse(final InputStream is) throws XmlException, IOException {
            return (STCrosses)getTypeLoader().parse(is, STCrosses.type, null);
        }
        
        public static STCrosses parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STCrosses)getTypeLoader().parse(is, STCrosses.type, options);
        }
        
        public static STCrosses parse(final Reader r) throws XmlException, IOException {
            return (STCrosses)getTypeLoader().parse(r, STCrosses.type, null);
        }
        
        public static STCrosses parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STCrosses)getTypeLoader().parse(r, STCrosses.type, options);
        }
        
        public static STCrosses parse(final XMLStreamReader sr) throws XmlException {
            return (STCrosses)getTypeLoader().parse(sr, STCrosses.type, null);
        }
        
        public static STCrosses parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STCrosses)getTypeLoader().parse(sr, STCrosses.type, options);
        }
        
        public static STCrosses parse(final Node node) throws XmlException {
            return (STCrosses)getTypeLoader().parse(node, STCrosses.type, null);
        }
        
        public static STCrosses parse(final Node node, final XmlOptions options) throws XmlException {
            return (STCrosses)getTypeLoader().parse(node, STCrosses.type, options);
        }
        
        private Factory() {
        }
    }
}
