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

public interface STLegendPos extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stlegendposc14ftype");
    public static final Enum B = Enum.forString("b");
    public static final Enum TR = Enum.forString("tr");
    public static final Enum L = Enum.forString("l");
    public static final Enum R = Enum.forString("r");
    public static final Enum T = Enum.forString("t");
    public static final int INT_B = 1;
    public static final int INT_TR = 2;
    public static final int INT_L = 3;
    public static final int INT_R = 4;
    public static final int INT_T = 5;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_B = 1;
        static final int INT_TR = 2;
        static final int INT_L = 3;
        static final int INT_R = 4;
        static final int INT_T = 5;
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
            table = new Table(new Enum[] { new Enum("b", 1), new Enum("tr", 2), new Enum("l", 3), new Enum("r", 4), new Enum("t", 5) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STLegendPos newValue(final Object obj) {
            return (STLegendPos)STLegendPos.type.newValue(obj);
        }
        
        public static STLegendPos newInstance() {
            return (STLegendPos)getTypeLoader().newInstance(STLegendPos.type, null);
        }
        
        public static STLegendPos newInstance(final XmlOptions options) {
            return (STLegendPos)getTypeLoader().newInstance(STLegendPos.type, options);
        }
        
        public static STLegendPos parse(final String xmlAsString) throws XmlException {
            return (STLegendPos)getTypeLoader().parse(xmlAsString, STLegendPos.type, null);
        }
        
        public static STLegendPos parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STLegendPos)getTypeLoader().parse(xmlAsString, STLegendPos.type, options);
        }
        
        public static STLegendPos parse(final File file) throws XmlException, IOException {
            return (STLegendPos)getTypeLoader().parse(file, STLegendPos.type, null);
        }
        
        public static STLegendPos parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STLegendPos)getTypeLoader().parse(file, STLegendPos.type, options);
        }
        
        public static STLegendPos parse(final URL u) throws XmlException, IOException {
            return (STLegendPos)getTypeLoader().parse(u, STLegendPos.type, null);
        }
        
        public static STLegendPos parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STLegendPos)getTypeLoader().parse(u, STLegendPos.type, options);
        }
        
        public static STLegendPos parse(final InputStream is) throws XmlException, IOException {
            return (STLegendPos)getTypeLoader().parse(is, STLegendPos.type, null);
        }
        
        public static STLegendPos parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STLegendPos)getTypeLoader().parse(is, STLegendPos.type, options);
        }
        
        public static STLegendPos parse(final Reader r) throws XmlException, IOException {
            return (STLegendPos)getTypeLoader().parse(r, STLegendPos.type, null);
        }
        
        public static STLegendPos parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STLegendPos)getTypeLoader().parse(r, STLegendPos.type, options);
        }
        
        public static STLegendPos parse(final XMLStreamReader sr) throws XmlException {
            return (STLegendPos)getTypeLoader().parse(sr, STLegendPos.type, null);
        }
        
        public static STLegendPos parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STLegendPos)getTypeLoader().parse(sr, STLegendPos.type, options);
        }
        
        public static STLegendPos parse(final Node node) throws XmlException {
            return (STLegendPos)getTypeLoader().parse(node, STLegendPos.type, null);
        }
        
        public static STLegendPos parse(final Node node, final XmlOptions options) throws XmlException {
            return (STLegendPos)getTypeLoader().parse(node, STLegendPos.type, options);
        }
        
        private Factory() {
        }
    }
}
