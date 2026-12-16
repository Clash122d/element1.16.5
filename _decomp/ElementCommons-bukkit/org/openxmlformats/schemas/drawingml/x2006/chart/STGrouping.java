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

public interface STGrouping extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stgrouping5ec9type");
    public static final Enum PERCENT_STACKED = Enum.forString("percentStacked");
    public static final Enum STANDARD = Enum.forString("standard");
    public static final Enum STACKED = Enum.forString("stacked");
    public static final int INT_PERCENT_STACKED = 1;
    public static final int INT_STANDARD = 2;
    public static final int INT_STACKED = 3;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_PERCENT_STACKED = 1;
        static final int INT_STANDARD = 2;
        static final int INT_STACKED = 3;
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
            table = new Table(new Enum[] { new Enum("percentStacked", 1), new Enum("standard", 2), new Enum("stacked", 3) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STGrouping newValue(final Object obj) {
            return (STGrouping)STGrouping.type.newValue(obj);
        }
        
        public static STGrouping newInstance() {
            return (STGrouping)getTypeLoader().newInstance(STGrouping.type, null);
        }
        
        public static STGrouping newInstance(final XmlOptions options) {
            return (STGrouping)getTypeLoader().newInstance(STGrouping.type, options);
        }
        
        public static STGrouping parse(final String xmlAsString) throws XmlException {
            return (STGrouping)getTypeLoader().parse(xmlAsString, STGrouping.type, null);
        }
        
        public static STGrouping parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STGrouping)getTypeLoader().parse(xmlAsString, STGrouping.type, options);
        }
        
        public static STGrouping parse(final File file) throws XmlException, IOException {
            return (STGrouping)getTypeLoader().parse(file, STGrouping.type, null);
        }
        
        public static STGrouping parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STGrouping)getTypeLoader().parse(file, STGrouping.type, options);
        }
        
        public static STGrouping parse(final URL u) throws XmlException, IOException {
            return (STGrouping)getTypeLoader().parse(u, STGrouping.type, null);
        }
        
        public static STGrouping parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STGrouping)getTypeLoader().parse(u, STGrouping.type, options);
        }
        
        public static STGrouping parse(final InputStream is) throws XmlException, IOException {
            return (STGrouping)getTypeLoader().parse(is, STGrouping.type, null);
        }
        
        public static STGrouping parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STGrouping)getTypeLoader().parse(is, STGrouping.type, options);
        }
        
        public static STGrouping parse(final Reader r) throws XmlException, IOException {
            return (STGrouping)getTypeLoader().parse(r, STGrouping.type, null);
        }
        
        public static STGrouping parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STGrouping)getTypeLoader().parse(r, STGrouping.type, options);
        }
        
        public static STGrouping parse(final XMLStreamReader sr) throws XmlException {
            return (STGrouping)getTypeLoader().parse(sr, STGrouping.type, null);
        }
        
        public static STGrouping parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STGrouping)getTypeLoader().parse(sr, STGrouping.type, options);
        }
        
        public static STGrouping parse(final Node node) throws XmlException {
            return (STGrouping)getTypeLoader().parse(node, STGrouping.type, null);
        }
        
        public static STGrouping parse(final Node node, final XmlOptions options) throws XmlException {
            return (STGrouping)getTypeLoader().parse(node, STGrouping.type, options);
        }
        
        private Factory() {
        }
    }
}
