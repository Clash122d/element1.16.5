// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main;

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

public interface STEm extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stem5e70type");
    public static final Enum NONE = Enum.forString("none");
    public static final Enum DOT = Enum.forString("dot");
    public static final Enum COMMA = Enum.forString("comma");
    public static final Enum CIRCLE = Enum.forString("circle");
    public static final Enum UNDER_DOT = Enum.forString("underDot");
    public static final int INT_NONE = 1;
    public static final int INT_DOT = 2;
    public static final int INT_COMMA = 3;
    public static final int INT_CIRCLE = 4;
    public static final int INT_UNDER_DOT = 5;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_NONE = 1;
        static final int INT_DOT = 2;
        static final int INT_COMMA = 3;
        static final int INT_CIRCLE = 4;
        static final int INT_UNDER_DOT = 5;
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
            table = new Table(new Enum[] { new Enum("none", 1), new Enum("dot", 2), new Enum("comma", 3), new Enum("circle", 4), new Enum("underDot", 5) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STEm newValue(final Object obj) {
            return (STEm)STEm.type.newValue(obj);
        }
        
        public static STEm newInstance() {
            return (STEm)getTypeLoader().newInstance(STEm.type, null);
        }
        
        public static STEm newInstance(final XmlOptions options) {
            return (STEm)getTypeLoader().newInstance(STEm.type, options);
        }
        
        public static STEm parse(final String xmlAsString) throws XmlException {
            return (STEm)getTypeLoader().parse(xmlAsString, STEm.type, null);
        }
        
        public static STEm parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STEm)getTypeLoader().parse(xmlAsString, STEm.type, options);
        }
        
        public static STEm parse(final File file) throws XmlException, IOException {
            return (STEm)getTypeLoader().parse(file, STEm.type, null);
        }
        
        public static STEm parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STEm)getTypeLoader().parse(file, STEm.type, options);
        }
        
        public static STEm parse(final URL u) throws XmlException, IOException {
            return (STEm)getTypeLoader().parse(u, STEm.type, null);
        }
        
        public static STEm parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STEm)getTypeLoader().parse(u, STEm.type, options);
        }
        
        public static STEm parse(final InputStream is) throws XmlException, IOException {
            return (STEm)getTypeLoader().parse(is, STEm.type, null);
        }
        
        public static STEm parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STEm)getTypeLoader().parse(is, STEm.type, options);
        }
        
        public static STEm parse(final Reader r) throws XmlException, IOException {
            return (STEm)getTypeLoader().parse(r, STEm.type, null);
        }
        
        public static STEm parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STEm)getTypeLoader().parse(r, STEm.type, options);
        }
        
        public static STEm parse(final XMLStreamReader sr) throws XmlException {
            return (STEm)getTypeLoader().parse(sr, STEm.type, null);
        }
        
        public static STEm parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STEm)getTypeLoader().parse(sr, STEm.type, options);
        }
        
        public static STEm parse(final Node node) throws XmlException {
            return (STEm)getTypeLoader().parse(node, STEm.type, null);
        }
        
        public static STEm parse(final Node node, final XmlOptions options) throws XmlException {
            return (STEm)getTypeLoader().parse(node, STEm.type, options);
        }
        
        private Factory() {
        }
    }
}
