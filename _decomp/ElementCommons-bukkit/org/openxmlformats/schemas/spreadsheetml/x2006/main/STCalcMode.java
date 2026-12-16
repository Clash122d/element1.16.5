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

public interface STCalcMode extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stcalcmode5e71type");
    public static final Enum MANUAL = Enum.forString("manual");
    public static final Enum AUTO = Enum.forString("auto");
    public static final Enum AUTO_NO_TABLE = Enum.forString("autoNoTable");
    public static final int INT_MANUAL = 1;
    public static final int INT_AUTO = 2;
    public static final int INT_AUTO_NO_TABLE = 3;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_MANUAL = 1;
        static final int INT_AUTO = 2;
        static final int INT_AUTO_NO_TABLE = 3;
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
            table = new Table(new Enum[] { new Enum("manual", 1), new Enum("auto", 2), new Enum("autoNoTable", 3) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STCalcMode newValue(final Object obj) {
            return (STCalcMode)STCalcMode.type.newValue(obj);
        }
        
        public static STCalcMode newInstance() {
            return (STCalcMode)getTypeLoader().newInstance(STCalcMode.type, null);
        }
        
        public static STCalcMode newInstance(final XmlOptions options) {
            return (STCalcMode)getTypeLoader().newInstance(STCalcMode.type, options);
        }
        
        public static STCalcMode parse(final String xmlAsString) throws XmlException {
            return (STCalcMode)getTypeLoader().parse(xmlAsString, STCalcMode.type, null);
        }
        
        public static STCalcMode parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STCalcMode)getTypeLoader().parse(xmlAsString, STCalcMode.type, options);
        }
        
        public static STCalcMode parse(final File file) throws XmlException, IOException {
            return (STCalcMode)getTypeLoader().parse(file, STCalcMode.type, null);
        }
        
        public static STCalcMode parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STCalcMode)getTypeLoader().parse(file, STCalcMode.type, options);
        }
        
        public static STCalcMode parse(final URL u) throws XmlException, IOException {
            return (STCalcMode)getTypeLoader().parse(u, STCalcMode.type, null);
        }
        
        public static STCalcMode parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STCalcMode)getTypeLoader().parse(u, STCalcMode.type, options);
        }
        
        public static STCalcMode parse(final InputStream is) throws XmlException, IOException {
            return (STCalcMode)getTypeLoader().parse(is, STCalcMode.type, null);
        }
        
        public static STCalcMode parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STCalcMode)getTypeLoader().parse(is, STCalcMode.type, options);
        }
        
        public static STCalcMode parse(final Reader r) throws XmlException, IOException {
            return (STCalcMode)getTypeLoader().parse(r, STCalcMode.type, null);
        }
        
        public static STCalcMode parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STCalcMode)getTypeLoader().parse(r, STCalcMode.type, options);
        }
        
        public static STCalcMode parse(final XMLStreamReader sr) throws XmlException {
            return (STCalcMode)getTypeLoader().parse(sr, STCalcMode.type, null);
        }
        
        public static STCalcMode parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STCalcMode)getTypeLoader().parse(sr, STCalcMode.type, options);
        }
        
        public static STCalcMode parse(final Node node) throws XmlException {
            return (STCalcMode)getTypeLoader().parse(node, STCalcMode.type, null);
        }
        
        public static STCalcMode parse(final Node node, final XmlOptions options) throws XmlException {
            return (STCalcMode)getTypeLoader().parse(node, STCalcMode.type, options);
        }
        
        private Factory() {
        }
    }
}
