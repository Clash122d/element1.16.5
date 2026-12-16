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

public interface STTabTlc extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("sttabtlc6f42type");
    public static final Enum NONE = Enum.forString("none");
    public static final Enum DOT = Enum.forString("dot");
    public static final Enum HYPHEN = Enum.forString("hyphen");
    public static final Enum UNDERSCORE = Enum.forString("underscore");
    public static final Enum HEAVY = Enum.forString("heavy");
    public static final Enum MIDDLE_DOT = Enum.forString("middleDot");
    public static final int INT_NONE = 1;
    public static final int INT_DOT = 2;
    public static final int INT_HYPHEN = 3;
    public static final int INT_UNDERSCORE = 4;
    public static final int INT_HEAVY = 5;
    public static final int INT_MIDDLE_DOT = 6;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_NONE = 1;
        static final int INT_DOT = 2;
        static final int INT_HYPHEN = 3;
        static final int INT_UNDERSCORE = 4;
        static final int INT_HEAVY = 5;
        static final int INT_MIDDLE_DOT = 6;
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
            table = new Table(new Enum[] { new Enum("none", 1), new Enum("dot", 2), new Enum("hyphen", 3), new Enum("underscore", 4), new Enum("heavy", 5), new Enum("middleDot", 6) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STTabTlc newValue(final Object obj) {
            return (STTabTlc)STTabTlc.type.newValue(obj);
        }
        
        public static STTabTlc newInstance() {
            return (STTabTlc)getTypeLoader().newInstance(STTabTlc.type, null);
        }
        
        public static STTabTlc newInstance(final XmlOptions options) {
            return (STTabTlc)getTypeLoader().newInstance(STTabTlc.type, options);
        }
        
        public static STTabTlc parse(final String xmlAsString) throws XmlException {
            return (STTabTlc)getTypeLoader().parse(xmlAsString, STTabTlc.type, null);
        }
        
        public static STTabTlc parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STTabTlc)getTypeLoader().parse(xmlAsString, STTabTlc.type, options);
        }
        
        public static STTabTlc parse(final File file) throws XmlException, IOException {
            return (STTabTlc)getTypeLoader().parse(file, STTabTlc.type, null);
        }
        
        public static STTabTlc parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STTabTlc)getTypeLoader().parse(file, STTabTlc.type, options);
        }
        
        public static STTabTlc parse(final URL u) throws XmlException, IOException {
            return (STTabTlc)getTypeLoader().parse(u, STTabTlc.type, null);
        }
        
        public static STTabTlc parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STTabTlc)getTypeLoader().parse(u, STTabTlc.type, options);
        }
        
        public static STTabTlc parse(final InputStream is) throws XmlException, IOException {
            return (STTabTlc)getTypeLoader().parse(is, STTabTlc.type, null);
        }
        
        public static STTabTlc parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STTabTlc)getTypeLoader().parse(is, STTabTlc.type, options);
        }
        
        public static STTabTlc parse(final Reader r) throws XmlException, IOException {
            return (STTabTlc)getTypeLoader().parse(r, STTabTlc.type, null);
        }
        
        public static STTabTlc parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STTabTlc)getTypeLoader().parse(r, STTabTlc.type, options);
        }
        
        public static STTabTlc parse(final XMLStreamReader sr) throws XmlException {
            return (STTabTlc)getTypeLoader().parse(sr, STTabTlc.type, null);
        }
        
        public static STTabTlc parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STTabTlc)getTypeLoader().parse(sr, STTabTlc.type, options);
        }
        
        public static STTabTlc parse(final Node node) throws XmlException {
            return (STTabTlc)getTypeLoader().parse(node, STTabTlc.type, null);
        }
        
        public static STTabTlc parse(final Node node, final XmlOptions options) throws XmlException {
            return (STTabTlc)getTypeLoader().parse(node, STTabTlc.type, options);
        }
        
        private Factory() {
        }
    }
}
