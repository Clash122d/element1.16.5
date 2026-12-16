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

public interface STFtnEdn extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stftnednd4c9type");
    public static final Enum NORMAL = Enum.forString("normal");
    public static final Enum SEPARATOR = Enum.forString("separator");
    public static final Enum CONTINUATION_SEPARATOR = Enum.forString("continuationSeparator");
    public static final Enum CONTINUATION_NOTICE = Enum.forString("continuationNotice");
    public static final int INT_NORMAL = 1;
    public static final int INT_SEPARATOR = 2;
    public static final int INT_CONTINUATION_SEPARATOR = 3;
    public static final int INT_CONTINUATION_NOTICE = 4;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_NORMAL = 1;
        static final int INT_SEPARATOR = 2;
        static final int INT_CONTINUATION_SEPARATOR = 3;
        static final int INT_CONTINUATION_NOTICE = 4;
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
            table = new Table(new Enum[] { new Enum("normal", 1), new Enum("separator", 2), new Enum("continuationSeparator", 3), new Enum("continuationNotice", 4) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STFtnEdn newValue(final Object obj) {
            return (STFtnEdn)STFtnEdn.type.newValue(obj);
        }
        
        public static STFtnEdn newInstance() {
            return (STFtnEdn)getTypeLoader().newInstance(STFtnEdn.type, null);
        }
        
        public static STFtnEdn newInstance(final XmlOptions options) {
            return (STFtnEdn)getTypeLoader().newInstance(STFtnEdn.type, options);
        }
        
        public static STFtnEdn parse(final String xmlAsString) throws XmlException {
            return (STFtnEdn)getTypeLoader().parse(xmlAsString, STFtnEdn.type, null);
        }
        
        public static STFtnEdn parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STFtnEdn)getTypeLoader().parse(xmlAsString, STFtnEdn.type, options);
        }
        
        public static STFtnEdn parse(final File file) throws XmlException, IOException {
            return (STFtnEdn)getTypeLoader().parse(file, STFtnEdn.type, null);
        }
        
        public static STFtnEdn parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STFtnEdn)getTypeLoader().parse(file, STFtnEdn.type, options);
        }
        
        public static STFtnEdn parse(final URL u) throws XmlException, IOException {
            return (STFtnEdn)getTypeLoader().parse(u, STFtnEdn.type, null);
        }
        
        public static STFtnEdn parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STFtnEdn)getTypeLoader().parse(u, STFtnEdn.type, options);
        }
        
        public static STFtnEdn parse(final InputStream is) throws XmlException, IOException {
            return (STFtnEdn)getTypeLoader().parse(is, STFtnEdn.type, null);
        }
        
        public static STFtnEdn parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STFtnEdn)getTypeLoader().parse(is, STFtnEdn.type, options);
        }
        
        public static STFtnEdn parse(final Reader r) throws XmlException, IOException {
            return (STFtnEdn)getTypeLoader().parse(r, STFtnEdn.type, null);
        }
        
        public static STFtnEdn parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STFtnEdn)getTypeLoader().parse(r, STFtnEdn.type, options);
        }
        
        public static STFtnEdn parse(final XMLStreamReader sr) throws XmlException {
            return (STFtnEdn)getTypeLoader().parse(sr, STFtnEdn.type, null);
        }
        
        public static STFtnEdn parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STFtnEdn)getTypeLoader().parse(sr, STFtnEdn.type, options);
        }
        
        public static STFtnEdn parse(final Node node) throws XmlException {
            return (STFtnEdn)getTypeLoader().parse(node, STFtnEdn.type, null);
        }
        
        public static STFtnEdn parse(final Node node, final XmlOptions options) throws XmlException {
            return (STFtnEdn)getTypeLoader().parse(node, STFtnEdn.type, options);
        }
        
        private Factory() {
        }
    }
}
