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

public interface STDispBlanksAs extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stdispblanksas3a59type");
    public static final Enum SPAN = Enum.forString("span");
    public static final Enum GAP = Enum.forString("gap");
    public static final Enum ZERO = Enum.forString("zero");
    public static final int INT_SPAN = 1;
    public static final int INT_GAP = 2;
    public static final int INT_ZERO = 3;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_SPAN = 1;
        static final int INT_GAP = 2;
        static final int INT_ZERO = 3;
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
            table = new Table(new Enum[] { new Enum("span", 1), new Enum("gap", 2), new Enum("zero", 3) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STDispBlanksAs newValue(final Object obj) {
            return (STDispBlanksAs)STDispBlanksAs.type.newValue(obj);
        }
        
        public static STDispBlanksAs newInstance() {
            return (STDispBlanksAs)getTypeLoader().newInstance(STDispBlanksAs.type, null);
        }
        
        public static STDispBlanksAs newInstance(final XmlOptions options) {
            return (STDispBlanksAs)getTypeLoader().newInstance(STDispBlanksAs.type, options);
        }
        
        public static STDispBlanksAs parse(final String xmlAsString) throws XmlException {
            return (STDispBlanksAs)getTypeLoader().parse(xmlAsString, STDispBlanksAs.type, null);
        }
        
        public static STDispBlanksAs parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STDispBlanksAs)getTypeLoader().parse(xmlAsString, STDispBlanksAs.type, options);
        }
        
        public static STDispBlanksAs parse(final File file) throws XmlException, IOException {
            return (STDispBlanksAs)getTypeLoader().parse(file, STDispBlanksAs.type, null);
        }
        
        public static STDispBlanksAs parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STDispBlanksAs)getTypeLoader().parse(file, STDispBlanksAs.type, options);
        }
        
        public static STDispBlanksAs parse(final URL u) throws XmlException, IOException {
            return (STDispBlanksAs)getTypeLoader().parse(u, STDispBlanksAs.type, null);
        }
        
        public static STDispBlanksAs parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STDispBlanksAs)getTypeLoader().parse(u, STDispBlanksAs.type, options);
        }
        
        public static STDispBlanksAs parse(final InputStream is) throws XmlException, IOException {
            return (STDispBlanksAs)getTypeLoader().parse(is, STDispBlanksAs.type, null);
        }
        
        public static STDispBlanksAs parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STDispBlanksAs)getTypeLoader().parse(is, STDispBlanksAs.type, options);
        }
        
        public static STDispBlanksAs parse(final Reader r) throws XmlException, IOException {
            return (STDispBlanksAs)getTypeLoader().parse(r, STDispBlanksAs.type, null);
        }
        
        public static STDispBlanksAs parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STDispBlanksAs)getTypeLoader().parse(r, STDispBlanksAs.type, options);
        }
        
        public static STDispBlanksAs parse(final XMLStreamReader sr) throws XmlException {
            return (STDispBlanksAs)getTypeLoader().parse(sr, STDispBlanksAs.type, null);
        }
        
        public static STDispBlanksAs parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STDispBlanksAs)getTypeLoader().parse(sr, STDispBlanksAs.type, options);
        }
        
        public static STDispBlanksAs parse(final Node node) throws XmlException {
            return (STDispBlanksAs)getTypeLoader().parse(node, STDispBlanksAs.type, null);
        }
        
        public static STDispBlanksAs parse(final Node node, final XmlOptions options) throws XmlException {
            return (STDispBlanksAs)getTypeLoader().parse(node, STDispBlanksAs.type, options);
        }
        
        private Factory() {
        }
    }
}
