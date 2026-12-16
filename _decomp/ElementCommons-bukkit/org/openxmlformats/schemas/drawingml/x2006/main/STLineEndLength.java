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

public interface STLineEndLength extends XmlToken
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stlineendlength3f2etype");
    public static final Enum SM = Enum.forString("sm");
    public static final Enum MED = Enum.forString("med");
    public static final Enum LG = Enum.forString("lg");
    public static final int INT_SM = 1;
    public static final int INT_MED = 2;
    public static final int INT_LG = 3;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_SM = 1;
        static final int INT_MED = 2;
        static final int INT_LG = 3;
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
            table = new Table(new Enum[] { new Enum("sm", 1), new Enum("med", 2), new Enum("lg", 3) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STLineEndLength newValue(final Object obj) {
            return (STLineEndLength)STLineEndLength.type.newValue(obj);
        }
        
        public static STLineEndLength newInstance() {
            return (STLineEndLength)getTypeLoader().newInstance(STLineEndLength.type, null);
        }
        
        public static STLineEndLength newInstance(final XmlOptions options) {
            return (STLineEndLength)getTypeLoader().newInstance(STLineEndLength.type, options);
        }
        
        public static STLineEndLength parse(final String xmlAsString) throws XmlException {
            return (STLineEndLength)getTypeLoader().parse(xmlAsString, STLineEndLength.type, null);
        }
        
        public static STLineEndLength parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STLineEndLength)getTypeLoader().parse(xmlAsString, STLineEndLength.type, options);
        }
        
        public static STLineEndLength parse(final File file) throws XmlException, IOException {
            return (STLineEndLength)getTypeLoader().parse(file, STLineEndLength.type, null);
        }
        
        public static STLineEndLength parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STLineEndLength)getTypeLoader().parse(file, STLineEndLength.type, options);
        }
        
        public static STLineEndLength parse(final URL u) throws XmlException, IOException {
            return (STLineEndLength)getTypeLoader().parse(u, STLineEndLength.type, null);
        }
        
        public static STLineEndLength parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STLineEndLength)getTypeLoader().parse(u, STLineEndLength.type, options);
        }
        
        public static STLineEndLength parse(final InputStream is) throws XmlException, IOException {
            return (STLineEndLength)getTypeLoader().parse(is, STLineEndLength.type, null);
        }
        
        public static STLineEndLength parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STLineEndLength)getTypeLoader().parse(is, STLineEndLength.type, options);
        }
        
        public static STLineEndLength parse(final Reader r) throws XmlException, IOException {
            return (STLineEndLength)getTypeLoader().parse(r, STLineEndLength.type, null);
        }
        
        public static STLineEndLength parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STLineEndLength)getTypeLoader().parse(r, STLineEndLength.type, options);
        }
        
        public static STLineEndLength parse(final XMLStreamReader sr) throws XmlException {
            return (STLineEndLength)getTypeLoader().parse(sr, STLineEndLength.type, null);
        }
        
        public static STLineEndLength parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STLineEndLength)getTypeLoader().parse(sr, STLineEndLength.type, options);
        }
        
        public static STLineEndLength parse(final Node node) throws XmlException {
            return (STLineEndLength)getTypeLoader().parse(node, STLineEndLength.type, null);
        }
        
        public static STLineEndLength parse(final Node node, final XmlOptions options) throws XmlException {
            return (STLineEndLength)getTypeLoader().parse(node, STLineEndLength.type, options);
        }
        
        private Factory() {
        }
    }
}
