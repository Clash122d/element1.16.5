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

public interface STItemType extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stitemtype6186type");
    public static final Enum DATA = Enum.forString("data");
    public static final Enum DEFAULT = Enum.forString("default");
    public static final Enum SUM = Enum.forString("sum");
    public static final Enum COUNT_A = Enum.forString("countA");
    public static final Enum AVG = Enum.forString("avg");
    public static final Enum MAX = Enum.forString("max");
    public static final Enum MIN = Enum.forString("min");
    public static final Enum PRODUCT = Enum.forString("product");
    public static final Enum COUNT = Enum.forString("count");
    public static final Enum STD_DEV = Enum.forString("stdDev");
    public static final Enum STD_DEV_P = Enum.forString("stdDevP");
    public static final Enum VAR = Enum.forString("var");
    public static final Enum VAR_P = Enum.forString("varP");
    public static final Enum GRAND = Enum.forString("grand");
    public static final Enum BLANK = Enum.forString("blank");
    public static final int INT_DATA = 1;
    public static final int INT_DEFAULT = 2;
    public static final int INT_SUM = 3;
    public static final int INT_COUNT_A = 4;
    public static final int INT_AVG = 5;
    public static final int INT_MAX = 6;
    public static final int INT_MIN = 7;
    public static final int INT_PRODUCT = 8;
    public static final int INT_COUNT = 9;
    public static final int INT_STD_DEV = 10;
    public static final int INT_STD_DEV_P = 11;
    public static final int INT_VAR = 12;
    public static final int INT_VAR_P = 13;
    public static final int INT_GRAND = 14;
    public static final int INT_BLANK = 15;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_DATA = 1;
        static final int INT_DEFAULT = 2;
        static final int INT_SUM = 3;
        static final int INT_COUNT_A = 4;
        static final int INT_AVG = 5;
        static final int INT_MAX = 6;
        static final int INT_MIN = 7;
        static final int INT_PRODUCT = 8;
        static final int INT_COUNT = 9;
        static final int INT_STD_DEV = 10;
        static final int INT_STD_DEV_P = 11;
        static final int INT_VAR = 12;
        static final int INT_VAR_P = 13;
        static final int INT_GRAND = 14;
        static final int INT_BLANK = 15;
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
            table = new Table(new Enum[] { new Enum("data", 1), new Enum("default", 2), new Enum("sum", 3), new Enum("countA", 4), new Enum("avg", 5), new Enum("max", 6), new Enum("min", 7), new Enum("product", 8), new Enum("count", 9), new Enum("stdDev", 10), new Enum("stdDevP", 11), new Enum("var", 12), new Enum("varP", 13), new Enum("grand", 14), new Enum("blank", 15) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STItemType newValue(final Object obj) {
            return (STItemType)STItemType.type.newValue(obj);
        }
        
        public static STItemType newInstance() {
            return (STItemType)getTypeLoader().newInstance(STItemType.type, null);
        }
        
        public static STItemType newInstance(final XmlOptions options) {
            return (STItemType)getTypeLoader().newInstance(STItemType.type, options);
        }
        
        public static STItemType parse(final String xmlAsString) throws XmlException {
            return (STItemType)getTypeLoader().parse(xmlAsString, STItemType.type, null);
        }
        
        public static STItemType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STItemType)getTypeLoader().parse(xmlAsString, STItemType.type, options);
        }
        
        public static STItemType parse(final File file) throws XmlException, IOException {
            return (STItemType)getTypeLoader().parse(file, STItemType.type, null);
        }
        
        public static STItemType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STItemType)getTypeLoader().parse(file, STItemType.type, options);
        }
        
        public static STItemType parse(final URL u) throws XmlException, IOException {
            return (STItemType)getTypeLoader().parse(u, STItemType.type, null);
        }
        
        public static STItemType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STItemType)getTypeLoader().parse(u, STItemType.type, options);
        }
        
        public static STItemType parse(final InputStream is) throws XmlException, IOException {
            return (STItemType)getTypeLoader().parse(is, STItemType.type, null);
        }
        
        public static STItemType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STItemType)getTypeLoader().parse(is, STItemType.type, options);
        }
        
        public static STItemType parse(final Reader r) throws XmlException, IOException {
            return (STItemType)getTypeLoader().parse(r, STItemType.type, null);
        }
        
        public static STItemType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STItemType)getTypeLoader().parse(r, STItemType.type, options);
        }
        
        public static STItemType parse(final XMLStreamReader sr) throws XmlException {
            return (STItemType)getTypeLoader().parse(sr, STItemType.type, null);
        }
        
        public static STItemType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STItemType)getTypeLoader().parse(sr, STItemType.type, options);
        }
        
        public static STItemType parse(final Node node) throws XmlException {
            return (STItemType)getTypeLoader().parse(node, STItemType.type, null);
        }
        
        public static STItemType parse(final Node node, final XmlOptions options) throws XmlException {
            return (STItemType)getTypeLoader().parse(node, STItemType.type, options);
        }
        
        private Factory() {
        }
    }
}
