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

public interface STAxis extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("staxis45batype");
    public static final Enum AXIS_ROW = Enum.forString("axisRow");
    public static final Enum AXIS_COL = Enum.forString("axisCol");
    public static final Enum AXIS_PAGE = Enum.forString("axisPage");
    public static final Enum AXIS_VALUES = Enum.forString("axisValues");
    public static final int INT_AXIS_ROW = 1;
    public static final int INT_AXIS_COL = 2;
    public static final int INT_AXIS_PAGE = 3;
    public static final int INT_AXIS_VALUES = 4;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_AXIS_ROW = 1;
        static final int INT_AXIS_COL = 2;
        static final int INT_AXIS_PAGE = 3;
        static final int INT_AXIS_VALUES = 4;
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
            table = new Table(new Enum[] { new Enum("axisRow", 1), new Enum("axisCol", 2), new Enum("axisPage", 3), new Enum("axisValues", 4) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STAxis newValue(final Object obj) {
            return (STAxis)STAxis.type.newValue(obj);
        }
        
        public static STAxis newInstance() {
            return (STAxis)getTypeLoader().newInstance(STAxis.type, null);
        }
        
        public static STAxis newInstance(final XmlOptions options) {
            return (STAxis)getTypeLoader().newInstance(STAxis.type, options);
        }
        
        public static STAxis parse(final String xmlAsString) throws XmlException {
            return (STAxis)getTypeLoader().parse(xmlAsString, STAxis.type, null);
        }
        
        public static STAxis parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STAxis)getTypeLoader().parse(xmlAsString, STAxis.type, options);
        }
        
        public static STAxis parse(final File file) throws XmlException, IOException {
            return (STAxis)getTypeLoader().parse(file, STAxis.type, null);
        }
        
        public static STAxis parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STAxis)getTypeLoader().parse(file, STAxis.type, options);
        }
        
        public static STAxis parse(final URL u) throws XmlException, IOException {
            return (STAxis)getTypeLoader().parse(u, STAxis.type, null);
        }
        
        public static STAxis parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STAxis)getTypeLoader().parse(u, STAxis.type, options);
        }
        
        public static STAxis parse(final InputStream is) throws XmlException, IOException {
            return (STAxis)getTypeLoader().parse(is, STAxis.type, null);
        }
        
        public static STAxis parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STAxis)getTypeLoader().parse(is, STAxis.type, options);
        }
        
        public static STAxis parse(final Reader r) throws XmlException, IOException {
            return (STAxis)getTypeLoader().parse(r, STAxis.type, null);
        }
        
        public static STAxis parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STAxis)getTypeLoader().parse(r, STAxis.type, options);
        }
        
        public static STAxis parse(final XMLStreamReader sr) throws XmlException {
            return (STAxis)getTypeLoader().parse(sr, STAxis.type, null);
        }
        
        public static STAxis parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STAxis)getTypeLoader().parse(sr, STAxis.type, options);
        }
        
        public static STAxis parse(final Node node) throws XmlException {
            return (STAxis)getTypeLoader().parse(node, STAxis.type, null);
        }
        
        public static STAxis parse(final Node node, final XmlOptions options) throws XmlException {
            return (STAxis)getTypeLoader().parse(node, STAxis.type, options);
        }
        
        private Factory() {
        }
    }
}
