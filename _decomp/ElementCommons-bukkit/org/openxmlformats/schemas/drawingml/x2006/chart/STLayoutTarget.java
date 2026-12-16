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

public interface STLayoutTarget extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stlayouttarget19f1type");
    public static final Enum INNER = Enum.forString("inner");
    public static final Enum OUTER = Enum.forString("outer");
    public static final int INT_INNER = 1;
    public static final int INT_OUTER = 2;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_INNER = 1;
        static final int INT_OUTER = 2;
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
            table = new Table(new Enum[] { new Enum("inner", 1), new Enum("outer", 2) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STLayoutTarget newValue(final Object obj) {
            return (STLayoutTarget)STLayoutTarget.type.newValue(obj);
        }
        
        public static STLayoutTarget newInstance() {
            return (STLayoutTarget)getTypeLoader().newInstance(STLayoutTarget.type, null);
        }
        
        public static STLayoutTarget newInstance(final XmlOptions options) {
            return (STLayoutTarget)getTypeLoader().newInstance(STLayoutTarget.type, options);
        }
        
        public static STLayoutTarget parse(final String xmlAsString) throws XmlException {
            return (STLayoutTarget)getTypeLoader().parse(xmlAsString, STLayoutTarget.type, null);
        }
        
        public static STLayoutTarget parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STLayoutTarget)getTypeLoader().parse(xmlAsString, STLayoutTarget.type, options);
        }
        
        public static STLayoutTarget parse(final File file) throws XmlException, IOException {
            return (STLayoutTarget)getTypeLoader().parse(file, STLayoutTarget.type, null);
        }
        
        public static STLayoutTarget parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STLayoutTarget)getTypeLoader().parse(file, STLayoutTarget.type, options);
        }
        
        public static STLayoutTarget parse(final URL u) throws XmlException, IOException {
            return (STLayoutTarget)getTypeLoader().parse(u, STLayoutTarget.type, null);
        }
        
        public static STLayoutTarget parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STLayoutTarget)getTypeLoader().parse(u, STLayoutTarget.type, options);
        }
        
        public static STLayoutTarget parse(final InputStream is) throws XmlException, IOException {
            return (STLayoutTarget)getTypeLoader().parse(is, STLayoutTarget.type, null);
        }
        
        public static STLayoutTarget parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STLayoutTarget)getTypeLoader().parse(is, STLayoutTarget.type, options);
        }
        
        public static STLayoutTarget parse(final Reader r) throws XmlException, IOException {
            return (STLayoutTarget)getTypeLoader().parse(r, STLayoutTarget.type, null);
        }
        
        public static STLayoutTarget parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STLayoutTarget)getTypeLoader().parse(r, STLayoutTarget.type, options);
        }
        
        public static STLayoutTarget parse(final XMLStreamReader sr) throws XmlException {
            return (STLayoutTarget)getTypeLoader().parse(sr, STLayoutTarget.type, null);
        }
        
        public static STLayoutTarget parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STLayoutTarget)getTypeLoader().parse(sr, STLayoutTarget.type, options);
        }
        
        public static STLayoutTarget parse(final Node node) throws XmlException {
            return (STLayoutTarget)getTypeLoader().parse(node, STLayoutTarget.type, null);
        }
        
        public static STLayoutTarget parse(final Node node, final XmlOptions options) throws XmlException {
            return (STLayoutTarget)getTypeLoader().parse(node, STLayoutTarget.type, options);
        }
        
        private Factory() {
        }
    }
}
