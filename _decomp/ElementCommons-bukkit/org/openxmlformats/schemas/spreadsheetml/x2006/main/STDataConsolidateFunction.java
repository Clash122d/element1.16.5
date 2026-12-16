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

public interface STDataConsolidateFunction extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stdataconsolidatefunction1206type");
    public static final Enum AVERAGE = Enum.forString("average");
    public static final Enum COUNT = Enum.forString("count");
    public static final Enum COUNT_NUMS = Enum.forString("countNums");
    public static final Enum MAX = Enum.forString("max");
    public static final Enum MIN = Enum.forString("min");
    public static final Enum PRODUCT = Enum.forString("product");
    public static final Enum STD_DEV = Enum.forString("stdDev");
    public static final Enum STD_DEVP = Enum.forString("stdDevp");
    public static final Enum SUM = Enum.forString("sum");
    public static final Enum VAR = Enum.forString("var");
    public static final Enum VARP = Enum.forString("varp");
    public static final int INT_AVERAGE = 1;
    public static final int INT_COUNT = 2;
    public static final int INT_COUNT_NUMS = 3;
    public static final int INT_MAX = 4;
    public static final int INT_MIN = 5;
    public static final int INT_PRODUCT = 6;
    public static final int INT_STD_DEV = 7;
    public static final int INT_STD_DEVP = 8;
    public static final int INT_SUM = 9;
    public static final int INT_VAR = 10;
    public static final int INT_VARP = 11;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_AVERAGE = 1;
        static final int INT_COUNT = 2;
        static final int INT_COUNT_NUMS = 3;
        static final int INT_MAX = 4;
        static final int INT_MIN = 5;
        static final int INT_PRODUCT = 6;
        static final int INT_STD_DEV = 7;
        static final int INT_STD_DEVP = 8;
        static final int INT_SUM = 9;
        static final int INT_VAR = 10;
        static final int INT_VARP = 11;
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
            table = new Table(new Enum[] { new Enum("average", 1), new Enum("count", 2), new Enum("countNums", 3), new Enum("max", 4), new Enum("min", 5), new Enum("product", 6), new Enum("stdDev", 7), new Enum("stdDevp", 8), new Enum("sum", 9), new Enum("var", 10), new Enum("varp", 11) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STDataConsolidateFunction newValue(final Object obj) {
            return (STDataConsolidateFunction)STDataConsolidateFunction.type.newValue(obj);
        }
        
        public static STDataConsolidateFunction newInstance() {
            return (STDataConsolidateFunction)getTypeLoader().newInstance(STDataConsolidateFunction.type, null);
        }
        
        public static STDataConsolidateFunction newInstance(final XmlOptions options) {
            return (STDataConsolidateFunction)getTypeLoader().newInstance(STDataConsolidateFunction.type, options);
        }
        
        public static STDataConsolidateFunction parse(final String xmlAsString) throws XmlException {
            return (STDataConsolidateFunction)getTypeLoader().parse(xmlAsString, STDataConsolidateFunction.type, null);
        }
        
        public static STDataConsolidateFunction parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STDataConsolidateFunction)getTypeLoader().parse(xmlAsString, STDataConsolidateFunction.type, options);
        }
        
        public static STDataConsolidateFunction parse(final File file) throws XmlException, IOException {
            return (STDataConsolidateFunction)getTypeLoader().parse(file, STDataConsolidateFunction.type, null);
        }
        
        public static STDataConsolidateFunction parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STDataConsolidateFunction)getTypeLoader().parse(file, STDataConsolidateFunction.type, options);
        }
        
        public static STDataConsolidateFunction parse(final URL u) throws XmlException, IOException {
            return (STDataConsolidateFunction)getTypeLoader().parse(u, STDataConsolidateFunction.type, null);
        }
        
        public static STDataConsolidateFunction parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STDataConsolidateFunction)getTypeLoader().parse(u, STDataConsolidateFunction.type, options);
        }
        
        public static STDataConsolidateFunction parse(final InputStream is) throws XmlException, IOException {
            return (STDataConsolidateFunction)getTypeLoader().parse(is, STDataConsolidateFunction.type, null);
        }
        
        public static STDataConsolidateFunction parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STDataConsolidateFunction)getTypeLoader().parse(is, STDataConsolidateFunction.type, options);
        }
        
        public static STDataConsolidateFunction parse(final Reader r) throws XmlException, IOException {
            return (STDataConsolidateFunction)getTypeLoader().parse(r, STDataConsolidateFunction.type, null);
        }
        
        public static STDataConsolidateFunction parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STDataConsolidateFunction)getTypeLoader().parse(r, STDataConsolidateFunction.type, options);
        }
        
        public static STDataConsolidateFunction parse(final XMLStreamReader sr) throws XmlException {
            return (STDataConsolidateFunction)getTypeLoader().parse(sr, STDataConsolidateFunction.type, null);
        }
        
        public static STDataConsolidateFunction parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STDataConsolidateFunction)getTypeLoader().parse(sr, STDataConsolidateFunction.type, options);
        }
        
        public static STDataConsolidateFunction parse(final Node node) throws XmlException {
            return (STDataConsolidateFunction)getTypeLoader().parse(node, STDataConsolidateFunction.type, null);
        }
        
        public static STDataConsolidateFunction parse(final Node node, final XmlOptions options) throws XmlException {
            return (STDataConsolidateFunction)getTypeLoader().parse(node, STDataConsolidateFunction.type, options);
        }
        
        private Factory() {
        }
    }
}
