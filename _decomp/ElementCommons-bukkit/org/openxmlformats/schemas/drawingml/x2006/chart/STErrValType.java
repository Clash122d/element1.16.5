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

public interface STErrValType extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("sterrvaltype96d6type");
    public static final Enum CUST = Enum.forString("cust");
    public static final Enum FIXED_VAL = Enum.forString("fixedVal");
    public static final Enum PERCENTAGE = Enum.forString("percentage");
    public static final Enum STD_DEV = Enum.forString("stdDev");
    public static final Enum STD_ERR = Enum.forString("stdErr");
    public static final int INT_CUST = 1;
    public static final int INT_FIXED_VAL = 2;
    public static final int INT_PERCENTAGE = 3;
    public static final int INT_STD_DEV = 4;
    public static final int INT_STD_ERR = 5;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_CUST = 1;
        static final int INT_FIXED_VAL = 2;
        static final int INT_PERCENTAGE = 3;
        static final int INT_STD_DEV = 4;
        static final int INT_STD_ERR = 5;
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
            table = new Table(new Enum[] { new Enum("cust", 1), new Enum("fixedVal", 2), new Enum("percentage", 3), new Enum("stdDev", 4), new Enum("stdErr", 5) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STErrValType newValue(final Object obj) {
            return (STErrValType)STErrValType.type.newValue(obj);
        }
        
        public static STErrValType newInstance() {
            return (STErrValType)getTypeLoader().newInstance(STErrValType.type, null);
        }
        
        public static STErrValType newInstance(final XmlOptions options) {
            return (STErrValType)getTypeLoader().newInstance(STErrValType.type, options);
        }
        
        public static STErrValType parse(final String xmlAsString) throws XmlException {
            return (STErrValType)getTypeLoader().parse(xmlAsString, STErrValType.type, null);
        }
        
        public static STErrValType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STErrValType)getTypeLoader().parse(xmlAsString, STErrValType.type, options);
        }
        
        public static STErrValType parse(final File file) throws XmlException, IOException {
            return (STErrValType)getTypeLoader().parse(file, STErrValType.type, null);
        }
        
        public static STErrValType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STErrValType)getTypeLoader().parse(file, STErrValType.type, options);
        }
        
        public static STErrValType parse(final URL u) throws XmlException, IOException {
            return (STErrValType)getTypeLoader().parse(u, STErrValType.type, null);
        }
        
        public static STErrValType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STErrValType)getTypeLoader().parse(u, STErrValType.type, options);
        }
        
        public static STErrValType parse(final InputStream is) throws XmlException, IOException {
            return (STErrValType)getTypeLoader().parse(is, STErrValType.type, null);
        }
        
        public static STErrValType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STErrValType)getTypeLoader().parse(is, STErrValType.type, options);
        }
        
        public static STErrValType parse(final Reader r) throws XmlException, IOException {
            return (STErrValType)getTypeLoader().parse(r, STErrValType.type, null);
        }
        
        public static STErrValType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STErrValType)getTypeLoader().parse(r, STErrValType.type, options);
        }
        
        public static STErrValType parse(final XMLStreamReader sr) throws XmlException {
            return (STErrValType)getTypeLoader().parse(sr, STErrValType.type, null);
        }
        
        public static STErrValType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STErrValType)getTypeLoader().parse(sr, STErrValType.type, options);
        }
        
        public static STErrValType parse(final Node node) throws XmlException {
            return (STErrValType)getTypeLoader().parse(node, STErrValType.type, null);
        }
        
        public static STErrValType parse(final Node node, final XmlOptions options) throws XmlException {
            return (STErrValType)getTypeLoader().parse(node, STErrValType.type, options);
        }
        
        private Factory() {
        }
    }
}
