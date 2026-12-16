// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main;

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
import org.apache.xmlbeans.XmlToken;

public interface STTextTabAlignType extends XmlToken
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("sttexttabaligntypec202type");
    public static final Enum L = Enum.forString("l");
    public static final Enum CTR = Enum.forString("ctr");
    public static final Enum R = Enum.forString("r");
    public static final Enum DEC = Enum.forString("dec");
    public static final int INT_L = 1;
    public static final int INT_CTR = 2;
    public static final int INT_R = 3;
    public static final int INT_DEC = 4;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_L = 1;
        static final int INT_CTR = 2;
        static final int INT_R = 3;
        static final int INT_DEC = 4;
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
            table = new Table(new Enum[] { new Enum("l", 1), new Enum("ctr", 2), new Enum("r", 3), new Enum("dec", 4) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STTextTabAlignType newValue(final Object obj) {
            return (STTextTabAlignType)STTextTabAlignType.type.newValue(obj);
        }
        
        public static STTextTabAlignType newInstance() {
            return (STTextTabAlignType)getTypeLoader().newInstance(STTextTabAlignType.type, null);
        }
        
        public static STTextTabAlignType newInstance(final XmlOptions options) {
            return (STTextTabAlignType)getTypeLoader().newInstance(STTextTabAlignType.type, options);
        }
        
        public static STTextTabAlignType parse(final String xmlAsString) throws XmlException {
            return (STTextTabAlignType)getTypeLoader().parse(xmlAsString, STTextTabAlignType.type, null);
        }
        
        public static STTextTabAlignType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STTextTabAlignType)getTypeLoader().parse(xmlAsString, STTextTabAlignType.type, options);
        }
        
        public static STTextTabAlignType parse(final File file) throws XmlException, IOException {
            return (STTextTabAlignType)getTypeLoader().parse(file, STTextTabAlignType.type, null);
        }
        
        public static STTextTabAlignType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STTextTabAlignType)getTypeLoader().parse(file, STTextTabAlignType.type, options);
        }
        
        public static STTextTabAlignType parse(final URL u) throws XmlException, IOException {
            return (STTextTabAlignType)getTypeLoader().parse(u, STTextTabAlignType.type, null);
        }
        
        public static STTextTabAlignType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STTextTabAlignType)getTypeLoader().parse(u, STTextTabAlignType.type, options);
        }
        
        public static STTextTabAlignType parse(final InputStream is) throws XmlException, IOException {
            return (STTextTabAlignType)getTypeLoader().parse(is, STTextTabAlignType.type, null);
        }
        
        public static STTextTabAlignType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STTextTabAlignType)getTypeLoader().parse(is, STTextTabAlignType.type, options);
        }
        
        public static STTextTabAlignType parse(final Reader r) throws XmlException, IOException {
            return (STTextTabAlignType)getTypeLoader().parse(r, STTextTabAlignType.type, null);
        }
        
        public static STTextTabAlignType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STTextTabAlignType)getTypeLoader().parse(r, STTextTabAlignType.type, options);
        }
        
        public static STTextTabAlignType parse(final XMLStreamReader sr) throws XmlException {
            return (STTextTabAlignType)getTypeLoader().parse(sr, STTextTabAlignType.type, null);
        }
        
        public static STTextTabAlignType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STTextTabAlignType)getTypeLoader().parse(sr, STTextTabAlignType.type, options);
        }
        
        public static STTextTabAlignType parse(final Node node) throws XmlException {
            return (STTextTabAlignType)getTypeLoader().parse(node, STTextTabAlignType.type, null);
        }
        
        public static STTextTabAlignType parse(final Node node, final XmlOptions options) throws XmlException {
            return (STTextTabAlignType)getTypeLoader().parse(node, STTextTabAlignType.type, options);
        }
        
        private Factory() {
        }
    }
}
