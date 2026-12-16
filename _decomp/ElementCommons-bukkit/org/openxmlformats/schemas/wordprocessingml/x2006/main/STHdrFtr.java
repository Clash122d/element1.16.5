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

public interface STHdrFtr extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("sthdrftr30catype");
    public static final Enum EVEN = Enum.forString("even");
    public static final Enum DEFAULT = Enum.forString("default");
    public static final Enum FIRST = Enum.forString("first");
    public static final int INT_EVEN = 1;
    public static final int INT_DEFAULT = 2;
    public static final int INT_FIRST = 3;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_EVEN = 1;
        static final int INT_DEFAULT = 2;
        static final int INT_FIRST = 3;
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
            table = new Table(new Enum[] { new Enum("even", 1), new Enum("default", 2), new Enum("first", 3) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STHdrFtr newValue(final Object obj) {
            return (STHdrFtr)STHdrFtr.type.newValue(obj);
        }
        
        public static STHdrFtr newInstance() {
            return (STHdrFtr)getTypeLoader().newInstance(STHdrFtr.type, null);
        }
        
        public static STHdrFtr newInstance(final XmlOptions options) {
            return (STHdrFtr)getTypeLoader().newInstance(STHdrFtr.type, options);
        }
        
        public static STHdrFtr parse(final String xmlAsString) throws XmlException {
            return (STHdrFtr)getTypeLoader().parse(xmlAsString, STHdrFtr.type, null);
        }
        
        public static STHdrFtr parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STHdrFtr)getTypeLoader().parse(xmlAsString, STHdrFtr.type, options);
        }
        
        public static STHdrFtr parse(final File file) throws XmlException, IOException {
            return (STHdrFtr)getTypeLoader().parse(file, STHdrFtr.type, null);
        }
        
        public static STHdrFtr parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STHdrFtr)getTypeLoader().parse(file, STHdrFtr.type, options);
        }
        
        public static STHdrFtr parse(final URL u) throws XmlException, IOException {
            return (STHdrFtr)getTypeLoader().parse(u, STHdrFtr.type, null);
        }
        
        public static STHdrFtr parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STHdrFtr)getTypeLoader().parse(u, STHdrFtr.type, options);
        }
        
        public static STHdrFtr parse(final InputStream is) throws XmlException, IOException {
            return (STHdrFtr)getTypeLoader().parse(is, STHdrFtr.type, null);
        }
        
        public static STHdrFtr parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STHdrFtr)getTypeLoader().parse(is, STHdrFtr.type, options);
        }
        
        public static STHdrFtr parse(final Reader r) throws XmlException, IOException {
            return (STHdrFtr)getTypeLoader().parse(r, STHdrFtr.type, null);
        }
        
        public static STHdrFtr parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STHdrFtr)getTypeLoader().parse(r, STHdrFtr.type, options);
        }
        
        public static STHdrFtr parse(final XMLStreamReader sr) throws XmlException {
            return (STHdrFtr)getTypeLoader().parse(sr, STHdrFtr.type, null);
        }
        
        public static STHdrFtr parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STHdrFtr)getTypeLoader().parse(sr, STHdrFtr.type, options);
        }
        
        public static STHdrFtr parse(final Node node) throws XmlException {
            return (STHdrFtr)getTypeLoader().parse(node, STHdrFtr.type, null);
        }
        
        public static STHdrFtr parse(final Node node, final XmlOptions options) throws XmlException {
            return (STHdrFtr)getTypeLoader().parse(node, STHdrFtr.type, options);
        }
        
        private Factory() {
        }
    }
}
