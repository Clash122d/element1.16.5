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

public interface STCfvoType extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stcfvotypeeb0ftype");
    public static final Enum NUM = Enum.forString("num");
    public static final Enum PERCENT = Enum.forString("percent");
    public static final Enum MAX = Enum.forString("max");
    public static final Enum MIN = Enum.forString("min");
    public static final Enum FORMULA = Enum.forString("formula");
    public static final Enum PERCENTILE = Enum.forString("percentile");
    public static final int INT_NUM = 1;
    public static final int INT_PERCENT = 2;
    public static final int INT_MAX = 3;
    public static final int INT_MIN = 4;
    public static final int INT_FORMULA = 5;
    public static final int INT_PERCENTILE = 6;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_NUM = 1;
        static final int INT_PERCENT = 2;
        static final int INT_MAX = 3;
        static final int INT_MIN = 4;
        static final int INT_FORMULA = 5;
        static final int INT_PERCENTILE = 6;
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
            table = new Table(new Enum[] { new Enum("num", 1), new Enum("percent", 2), new Enum("max", 3), new Enum("min", 4), new Enum("formula", 5), new Enum("percentile", 6) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STCfvoType newValue(final Object obj) {
            return (STCfvoType)STCfvoType.type.newValue(obj);
        }
        
        public static STCfvoType newInstance() {
            return (STCfvoType)getTypeLoader().newInstance(STCfvoType.type, null);
        }
        
        public static STCfvoType newInstance(final XmlOptions options) {
            return (STCfvoType)getTypeLoader().newInstance(STCfvoType.type, options);
        }
        
        public static STCfvoType parse(final String xmlAsString) throws XmlException {
            return (STCfvoType)getTypeLoader().parse(xmlAsString, STCfvoType.type, null);
        }
        
        public static STCfvoType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STCfvoType)getTypeLoader().parse(xmlAsString, STCfvoType.type, options);
        }
        
        public static STCfvoType parse(final File file) throws XmlException, IOException {
            return (STCfvoType)getTypeLoader().parse(file, STCfvoType.type, null);
        }
        
        public static STCfvoType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STCfvoType)getTypeLoader().parse(file, STCfvoType.type, options);
        }
        
        public static STCfvoType parse(final URL u) throws XmlException, IOException {
            return (STCfvoType)getTypeLoader().parse(u, STCfvoType.type, null);
        }
        
        public static STCfvoType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STCfvoType)getTypeLoader().parse(u, STCfvoType.type, options);
        }
        
        public static STCfvoType parse(final InputStream is) throws XmlException, IOException {
            return (STCfvoType)getTypeLoader().parse(is, STCfvoType.type, null);
        }
        
        public static STCfvoType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STCfvoType)getTypeLoader().parse(is, STCfvoType.type, options);
        }
        
        public static STCfvoType parse(final Reader r) throws XmlException, IOException {
            return (STCfvoType)getTypeLoader().parse(r, STCfvoType.type, null);
        }
        
        public static STCfvoType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STCfvoType)getTypeLoader().parse(r, STCfvoType.type, options);
        }
        
        public static STCfvoType parse(final XMLStreamReader sr) throws XmlException {
            return (STCfvoType)getTypeLoader().parse(sr, STCfvoType.type, null);
        }
        
        public static STCfvoType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STCfvoType)getTypeLoader().parse(sr, STCfvoType.type, options);
        }
        
        public static STCfvoType parse(final Node node) throws XmlException {
            return (STCfvoType)getTypeLoader().parse(node, STCfvoType.type, null);
        }
        
        public static STCfvoType parse(final Node node, final XmlOptions options) throws XmlException {
            return (STCfvoType)getTypeLoader().parse(node, STCfvoType.type, options);
        }
        
        private Factory() {
        }
    }
}
