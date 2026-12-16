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

public interface STBarDir extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stbardir9d32type");
    public static final Enum BAR = Enum.forString("bar");
    public static final Enum COL = Enum.forString("col");
    public static final int INT_BAR = 1;
    public static final int INT_COL = 2;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_BAR = 1;
        static final int INT_COL = 2;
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
            table = new Table(new Enum[] { new Enum("bar", 1), new Enum("col", 2) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STBarDir newValue(final Object obj) {
            return (STBarDir)STBarDir.type.newValue(obj);
        }
        
        public static STBarDir newInstance() {
            return (STBarDir)getTypeLoader().newInstance(STBarDir.type, null);
        }
        
        public static STBarDir newInstance(final XmlOptions options) {
            return (STBarDir)getTypeLoader().newInstance(STBarDir.type, options);
        }
        
        public static STBarDir parse(final String xmlAsString) throws XmlException {
            return (STBarDir)getTypeLoader().parse(xmlAsString, STBarDir.type, null);
        }
        
        public static STBarDir parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STBarDir)getTypeLoader().parse(xmlAsString, STBarDir.type, options);
        }
        
        public static STBarDir parse(final File file) throws XmlException, IOException {
            return (STBarDir)getTypeLoader().parse(file, STBarDir.type, null);
        }
        
        public static STBarDir parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STBarDir)getTypeLoader().parse(file, STBarDir.type, options);
        }
        
        public static STBarDir parse(final URL u) throws XmlException, IOException {
            return (STBarDir)getTypeLoader().parse(u, STBarDir.type, null);
        }
        
        public static STBarDir parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STBarDir)getTypeLoader().parse(u, STBarDir.type, options);
        }
        
        public static STBarDir parse(final InputStream is) throws XmlException, IOException {
            return (STBarDir)getTypeLoader().parse(is, STBarDir.type, null);
        }
        
        public static STBarDir parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STBarDir)getTypeLoader().parse(is, STBarDir.type, options);
        }
        
        public static STBarDir parse(final Reader r) throws XmlException, IOException {
            return (STBarDir)getTypeLoader().parse(r, STBarDir.type, null);
        }
        
        public static STBarDir parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STBarDir)getTypeLoader().parse(r, STBarDir.type, options);
        }
        
        public static STBarDir parse(final XMLStreamReader sr) throws XmlException {
            return (STBarDir)getTypeLoader().parse(sr, STBarDir.type, null);
        }
        
        public static STBarDir parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STBarDir)getTypeLoader().parse(sr, STBarDir.type, options);
        }
        
        public static STBarDir parse(final Node node) throws XmlException {
            return (STBarDir)getTypeLoader().parse(node, STBarDir.type, null);
        }
        
        public static STBarDir parse(final Node node, final XmlOptions options) throws XmlException {
            return (STBarDir)getTypeLoader().parse(node, STBarDir.type, options);
        }
        
        private Factory() {
        }
    }
}
