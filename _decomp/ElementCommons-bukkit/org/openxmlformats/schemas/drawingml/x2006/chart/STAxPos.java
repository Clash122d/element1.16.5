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

public interface STAxPos extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("staxpos4379type");
    public static final Enum B = Enum.forString("b");
    public static final Enum L = Enum.forString("l");
    public static final Enum R = Enum.forString("r");
    public static final Enum T = Enum.forString("t");
    public static final int INT_B = 1;
    public static final int INT_L = 2;
    public static final int INT_R = 3;
    public static final int INT_T = 4;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_B = 1;
        static final int INT_L = 2;
        static final int INT_R = 3;
        static final int INT_T = 4;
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
            table = new Table(new Enum[] { new Enum("b", 1), new Enum("l", 2), new Enum("r", 3), new Enum("t", 4) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STAxPos newValue(final Object obj) {
            return (STAxPos)STAxPos.type.newValue(obj);
        }
        
        public static STAxPos newInstance() {
            return (STAxPos)getTypeLoader().newInstance(STAxPos.type, null);
        }
        
        public static STAxPos newInstance(final XmlOptions options) {
            return (STAxPos)getTypeLoader().newInstance(STAxPos.type, options);
        }
        
        public static STAxPos parse(final String xmlAsString) throws XmlException {
            return (STAxPos)getTypeLoader().parse(xmlAsString, STAxPos.type, null);
        }
        
        public static STAxPos parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STAxPos)getTypeLoader().parse(xmlAsString, STAxPos.type, options);
        }
        
        public static STAxPos parse(final File file) throws XmlException, IOException {
            return (STAxPos)getTypeLoader().parse(file, STAxPos.type, null);
        }
        
        public static STAxPos parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STAxPos)getTypeLoader().parse(file, STAxPos.type, options);
        }
        
        public static STAxPos parse(final URL u) throws XmlException, IOException {
            return (STAxPos)getTypeLoader().parse(u, STAxPos.type, null);
        }
        
        public static STAxPos parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STAxPos)getTypeLoader().parse(u, STAxPos.type, options);
        }
        
        public static STAxPos parse(final InputStream is) throws XmlException, IOException {
            return (STAxPos)getTypeLoader().parse(is, STAxPos.type, null);
        }
        
        public static STAxPos parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STAxPos)getTypeLoader().parse(is, STAxPos.type, options);
        }
        
        public static STAxPos parse(final Reader r) throws XmlException, IOException {
            return (STAxPos)getTypeLoader().parse(r, STAxPos.type, null);
        }
        
        public static STAxPos parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STAxPos)getTypeLoader().parse(r, STAxPos.type, options);
        }
        
        public static STAxPos parse(final XMLStreamReader sr) throws XmlException {
            return (STAxPos)getTypeLoader().parse(sr, STAxPos.type, null);
        }
        
        public static STAxPos parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STAxPos)getTypeLoader().parse(sr, STAxPos.type, options);
        }
        
        public static STAxPos parse(final Node node) throws XmlException {
            return (STAxPos)getTypeLoader().parse(node, STAxPos.type, null);
        }
        
        public static STAxPos parse(final Node node, final XmlOptions options) throws XmlException {
            return (STAxPos)getTypeLoader().parse(node, STAxPos.type, options);
        }
        
        private Factory() {
        }
    }
}
