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

public interface STLineCap extends XmlToken
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stlinecapcddftype");
    public static final Enum RND = Enum.forString("rnd");
    public static final Enum SQ = Enum.forString("sq");
    public static final Enum FLAT = Enum.forString("flat");
    public static final int INT_RND = 1;
    public static final int INT_SQ = 2;
    public static final int INT_FLAT = 3;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_RND = 1;
        static final int INT_SQ = 2;
        static final int INT_FLAT = 3;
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
            table = new Table(new Enum[] { new Enum("rnd", 1), new Enum("sq", 2), new Enum("flat", 3) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STLineCap newValue(final Object obj) {
            return (STLineCap)STLineCap.type.newValue(obj);
        }
        
        public static STLineCap newInstance() {
            return (STLineCap)getTypeLoader().newInstance(STLineCap.type, null);
        }
        
        public static STLineCap newInstance(final XmlOptions options) {
            return (STLineCap)getTypeLoader().newInstance(STLineCap.type, options);
        }
        
        public static STLineCap parse(final String xmlAsString) throws XmlException {
            return (STLineCap)getTypeLoader().parse(xmlAsString, STLineCap.type, null);
        }
        
        public static STLineCap parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STLineCap)getTypeLoader().parse(xmlAsString, STLineCap.type, options);
        }
        
        public static STLineCap parse(final File file) throws XmlException, IOException {
            return (STLineCap)getTypeLoader().parse(file, STLineCap.type, null);
        }
        
        public static STLineCap parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STLineCap)getTypeLoader().parse(file, STLineCap.type, options);
        }
        
        public static STLineCap parse(final URL u) throws XmlException, IOException {
            return (STLineCap)getTypeLoader().parse(u, STLineCap.type, null);
        }
        
        public static STLineCap parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STLineCap)getTypeLoader().parse(u, STLineCap.type, options);
        }
        
        public static STLineCap parse(final InputStream is) throws XmlException, IOException {
            return (STLineCap)getTypeLoader().parse(is, STLineCap.type, null);
        }
        
        public static STLineCap parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STLineCap)getTypeLoader().parse(is, STLineCap.type, options);
        }
        
        public static STLineCap parse(final Reader r) throws XmlException, IOException {
            return (STLineCap)getTypeLoader().parse(r, STLineCap.type, null);
        }
        
        public static STLineCap parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STLineCap)getTypeLoader().parse(r, STLineCap.type, options);
        }
        
        public static STLineCap parse(final XMLStreamReader sr) throws XmlException {
            return (STLineCap)getTypeLoader().parse(sr, STLineCap.type, null);
        }
        
        public static STLineCap parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STLineCap)getTypeLoader().parse(sr, STLineCap.type, options);
        }
        
        public static STLineCap parse(final Node node) throws XmlException {
            return (STLineCap)getTypeLoader().parse(node, STLineCap.type, null);
        }
        
        public static STLineCap parse(final Node node, final XmlOptions options) throws XmlException {
            return (STLineCap)getTypeLoader().parse(node, STLineCap.type, options);
        }
        
        private Factory() {
        }
    }
}
