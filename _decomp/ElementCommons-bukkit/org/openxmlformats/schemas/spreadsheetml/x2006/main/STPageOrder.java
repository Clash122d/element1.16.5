// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main;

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

public interface STPageOrder extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stpageorderd2cetype");
    public static final Enum DOWN_THEN_OVER = Enum.forString("downThenOver");
    public static final Enum OVER_THEN_DOWN = Enum.forString("overThenDown");
    public static final int INT_DOWN_THEN_OVER = 1;
    public static final int INT_OVER_THEN_DOWN = 2;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_DOWN_THEN_OVER = 1;
        static final int INT_OVER_THEN_DOWN = 2;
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
            table = new Table(new Enum[] { new Enum("downThenOver", 1), new Enum("overThenDown", 2) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STPageOrder newValue(final Object obj) {
            return (STPageOrder)STPageOrder.type.newValue(obj);
        }
        
        public static STPageOrder newInstance() {
            return (STPageOrder)getTypeLoader().newInstance(STPageOrder.type, null);
        }
        
        public static STPageOrder newInstance(final XmlOptions options) {
            return (STPageOrder)getTypeLoader().newInstance(STPageOrder.type, options);
        }
        
        public static STPageOrder parse(final String xmlAsString) throws XmlException {
            return (STPageOrder)getTypeLoader().parse(xmlAsString, STPageOrder.type, null);
        }
        
        public static STPageOrder parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STPageOrder)getTypeLoader().parse(xmlAsString, STPageOrder.type, options);
        }
        
        public static STPageOrder parse(final File file) throws XmlException, IOException {
            return (STPageOrder)getTypeLoader().parse(file, STPageOrder.type, null);
        }
        
        public static STPageOrder parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STPageOrder)getTypeLoader().parse(file, STPageOrder.type, options);
        }
        
        public static STPageOrder parse(final URL u) throws XmlException, IOException {
            return (STPageOrder)getTypeLoader().parse(u, STPageOrder.type, null);
        }
        
        public static STPageOrder parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STPageOrder)getTypeLoader().parse(u, STPageOrder.type, options);
        }
        
        public static STPageOrder parse(final InputStream is) throws XmlException, IOException {
            return (STPageOrder)getTypeLoader().parse(is, STPageOrder.type, null);
        }
        
        public static STPageOrder parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STPageOrder)getTypeLoader().parse(is, STPageOrder.type, options);
        }
        
        public static STPageOrder parse(final Reader r) throws XmlException, IOException {
            return (STPageOrder)getTypeLoader().parse(r, STPageOrder.type, null);
        }
        
        public static STPageOrder parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STPageOrder)getTypeLoader().parse(r, STPageOrder.type, options);
        }
        
        public static STPageOrder parse(final XMLStreamReader sr) throws XmlException {
            return (STPageOrder)getTypeLoader().parse(sr, STPageOrder.type, null);
        }
        
        public static STPageOrder parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STPageOrder)getTypeLoader().parse(sr, STPageOrder.type, options);
        }
        
        public static STPageOrder parse(final Node node) throws XmlException {
            return (STPageOrder)getTypeLoader().parse(node, STPageOrder.type, null);
        }
        
        public static STPageOrder parse(final Node node, final XmlOptions options) throws XmlException {
            return (STPageOrder)getTypeLoader().parse(node, STPageOrder.type, options);
        }
        
        private Factory() {
        }
    }
}
