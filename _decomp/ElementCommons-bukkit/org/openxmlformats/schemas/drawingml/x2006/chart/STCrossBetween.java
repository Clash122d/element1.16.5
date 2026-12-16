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

public interface STCrossBetween extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stcrossbetweenf504type");
    public static final Enum BETWEEN = Enum.forString("between");
    public static final Enum MID_CAT = Enum.forString("midCat");
    public static final int INT_BETWEEN = 1;
    public static final int INT_MID_CAT = 2;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_BETWEEN = 1;
        static final int INT_MID_CAT = 2;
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
            table = new Table(new Enum[] { new Enum("between", 1), new Enum("midCat", 2) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STCrossBetween newValue(final Object obj) {
            return (STCrossBetween)STCrossBetween.type.newValue(obj);
        }
        
        public static STCrossBetween newInstance() {
            return (STCrossBetween)getTypeLoader().newInstance(STCrossBetween.type, null);
        }
        
        public static STCrossBetween newInstance(final XmlOptions options) {
            return (STCrossBetween)getTypeLoader().newInstance(STCrossBetween.type, options);
        }
        
        public static STCrossBetween parse(final String xmlAsString) throws XmlException {
            return (STCrossBetween)getTypeLoader().parse(xmlAsString, STCrossBetween.type, null);
        }
        
        public static STCrossBetween parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STCrossBetween)getTypeLoader().parse(xmlAsString, STCrossBetween.type, options);
        }
        
        public static STCrossBetween parse(final File file) throws XmlException, IOException {
            return (STCrossBetween)getTypeLoader().parse(file, STCrossBetween.type, null);
        }
        
        public static STCrossBetween parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STCrossBetween)getTypeLoader().parse(file, STCrossBetween.type, options);
        }
        
        public static STCrossBetween parse(final URL u) throws XmlException, IOException {
            return (STCrossBetween)getTypeLoader().parse(u, STCrossBetween.type, null);
        }
        
        public static STCrossBetween parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STCrossBetween)getTypeLoader().parse(u, STCrossBetween.type, options);
        }
        
        public static STCrossBetween parse(final InputStream is) throws XmlException, IOException {
            return (STCrossBetween)getTypeLoader().parse(is, STCrossBetween.type, null);
        }
        
        public static STCrossBetween parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STCrossBetween)getTypeLoader().parse(is, STCrossBetween.type, options);
        }
        
        public static STCrossBetween parse(final Reader r) throws XmlException, IOException {
            return (STCrossBetween)getTypeLoader().parse(r, STCrossBetween.type, null);
        }
        
        public static STCrossBetween parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STCrossBetween)getTypeLoader().parse(r, STCrossBetween.type, options);
        }
        
        public static STCrossBetween parse(final XMLStreamReader sr) throws XmlException {
            return (STCrossBetween)getTypeLoader().parse(sr, STCrossBetween.type, null);
        }
        
        public static STCrossBetween parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STCrossBetween)getTypeLoader().parse(sr, STCrossBetween.type, options);
        }
        
        public static STCrossBetween parse(final Node node) throws XmlException {
            return (STCrossBetween)getTypeLoader().parse(node, STCrossBetween.type, null);
        }
        
        public static STCrossBetween parse(final Node node, final XmlOptions options) throws XmlException {
            return (STCrossBetween)getTypeLoader().parse(node, STCrossBetween.type, options);
        }
        
        private Factory() {
        }
    }
}
