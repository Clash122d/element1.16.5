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

public interface STCellFormulaType extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stcellformulatypee2cdtype");
    public static final Enum NORMAL = Enum.forString("normal");
    public static final Enum ARRAY = Enum.forString("array");
    public static final Enum DATA_TABLE = Enum.forString("dataTable");
    public static final Enum SHARED = Enum.forString("shared");
    public static final int INT_NORMAL = 1;
    public static final int INT_ARRAY = 2;
    public static final int INT_DATA_TABLE = 3;
    public static final int INT_SHARED = 4;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_NORMAL = 1;
        static final int INT_ARRAY = 2;
        static final int INT_DATA_TABLE = 3;
        static final int INT_SHARED = 4;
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
            table = new Table(new Enum[] { new Enum("normal", 1), new Enum("array", 2), new Enum("dataTable", 3), new Enum("shared", 4) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STCellFormulaType newValue(final Object obj) {
            return (STCellFormulaType)STCellFormulaType.type.newValue(obj);
        }
        
        public static STCellFormulaType newInstance() {
            return (STCellFormulaType)getTypeLoader().newInstance(STCellFormulaType.type, null);
        }
        
        public static STCellFormulaType newInstance(final XmlOptions options) {
            return (STCellFormulaType)getTypeLoader().newInstance(STCellFormulaType.type, options);
        }
        
        public static STCellFormulaType parse(final String xmlAsString) throws XmlException {
            return (STCellFormulaType)getTypeLoader().parse(xmlAsString, STCellFormulaType.type, null);
        }
        
        public static STCellFormulaType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STCellFormulaType)getTypeLoader().parse(xmlAsString, STCellFormulaType.type, options);
        }
        
        public static STCellFormulaType parse(final File file) throws XmlException, IOException {
            return (STCellFormulaType)getTypeLoader().parse(file, STCellFormulaType.type, null);
        }
        
        public static STCellFormulaType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STCellFormulaType)getTypeLoader().parse(file, STCellFormulaType.type, options);
        }
        
        public static STCellFormulaType parse(final URL u) throws XmlException, IOException {
            return (STCellFormulaType)getTypeLoader().parse(u, STCellFormulaType.type, null);
        }
        
        public static STCellFormulaType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STCellFormulaType)getTypeLoader().parse(u, STCellFormulaType.type, options);
        }
        
        public static STCellFormulaType parse(final InputStream is) throws XmlException, IOException {
            return (STCellFormulaType)getTypeLoader().parse(is, STCellFormulaType.type, null);
        }
        
        public static STCellFormulaType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STCellFormulaType)getTypeLoader().parse(is, STCellFormulaType.type, options);
        }
        
        public static STCellFormulaType parse(final Reader r) throws XmlException, IOException {
            return (STCellFormulaType)getTypeLoader().parse(r, STCellFormulaType.type, null);
        }
        
        public static STCellFormulaType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STCellFormulaType)getTypeLoader().parse(r, STCellFormulaType.type, options);
        }
        
        public static STCellFormulaType parse(final XMLStreamReader sr) throws XmlException {
            return (STCellFormulaType)getTypeLoader().parse(sr, STCellFormulaType.type, null);
        }
        
        public static STCellFormulaType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STCellFormulaType)getTypeLoader().parse(sr, STCellFormulaType.type, options);
        }
        
        public static STCellFormulaType parse(final Node node) throws XmlException {
            return (STCellFormulaType)getTypeLoader().parse(node, STCellFormulaType.type, null);
        }
        
        public static STCellFormulaType parse(final Node node, final XmlOptions options) throws XmlException {
            return (STCellFormulaType)getTypeLoader().parse(node, STCellFormulaType.type, options);
        }
        
        private Factory() {
        }
    }
}
