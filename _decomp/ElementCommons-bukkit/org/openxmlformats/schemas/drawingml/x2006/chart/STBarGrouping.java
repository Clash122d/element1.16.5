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

public interface STBarGrouping extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stbargrouping8400type");
    public static final Enum PERCENT_STACKED = Enum.forString("percentStacked");
    public static final Enum CLUSTERED = Enum.forString("clustered");
    public static final Enum STANDARD = Enum.forString("standard");
    public static final Enum STACKED = Enum.forString("stacked");
    public static final int INT_PERCENT_STACKED = 1;
    public static final int INT_CLUSTERED = 2;
    public static final int INT_STANDARD = 3;
    public static final int INT_STACKED = 4;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_PERCENT_STACKED = 1;
        static final int INT_CLUSTERED = 2;
        static final int INT_STANDARD = 3;
        static final int INT_STACKED = 4;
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
            table = new Table(new Enum[] { new Enum("percentStacked", 1), new Enum("clustered", 2), new Enum("standard", 3), new Enum("stacked", 4) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STBarGrouping newValue(final Object obj) {
            return (STBarGrouping)STBarGrouping.type.newValue(obj);
        }
        
        public static STBarGrouping newInstance() {
            return (STBarGrouping)getTypeLoader().newInstance(STBarGrouping.type, null);
        }
        
        public static STBarGrouping newInstance(final XmlOptions options) {
            return (STBarGrouping)getTypeLoader().newInstance(STBarGrouping.type, options);
        }
        
        public static STBarGrouping parse(final String xmlAsString) throws XmlException {
            return (STBarGrouping)getTypeLoader().parse(xmlAsString, STBarGrouping.type, null);
        }
        
        public static STBarGrouping parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STBarGrouping)getTypeLoader().parse(xmlAsString, STBarGrouping.type, options);
        }
        
        public static STBarGrouping parse(final File file) throws XmlException, IOException {
            return (STBarGrouping)getTypeLoader().parse(file, STBarGrouping.type, null);
        }
        
        public static STBarGrouping parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STBarGrouping)getTypeLoader().parse(file, STBarGrouping.type, options);
        }
        
        public static STBarGrouping parse(final URL u) throws XmlException, IOException {
            return (STBarGrouping)getTypeLoader().parse(u, STBarGrouping.type, null);
        }
        
        public static STBarGrouping parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STBarGrouping)getTypeLoader().parse(u, STBarGrouping.type, options);
        }
        
        public static STBarGrouping parse(final InputStream is) throws XmlException, IOException {
            return (STBarGrouping)getTypeLoader().parse(is, STBarGrouping.type, null);
        }
        
        public static STBarGrouping parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STBarGrouping)getTypeLoader().parse(is, STBarGrouping.type, options);
        }
        
        public static STBarGrouping parse(final Reader r) throws XmlException, IOException {
            return (STBarGrouping)getTypeLoader().parse(r, STBarGrouping.type, null);
        }
        
        public static STBarGrouping parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STBarGrouping)getTypeLoader().parse(r, STBarGrouping.type, options);
        }
        
        public static STBarGrouping parse(final XMLStreamReader sr) throws XmlException {
            return (STBarGrouping)getTypeLoader().parse(sr, STBarGrouping.type, null);
        }
        
        public static STBarGrouping parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STBarGrouping)getTypeLoader().parse(sr, STBarGrouping.type, options);
        }
        
        public static STBarGrouping parse(final Node node) throws XmlException {
            return (STBarGrouping)getTypeLoader().parse(node, STBarGrouping.type, null);
        }
        
        public static STBarGrouping parse(final Node node, final XmlOptions options) throws XmlException {
            return (STBarGrouping)getTypeLoader().parse(node, STBarGrouping.type, options);
        }
        
        private Factory() {
        }
    }
}
