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

public interface STFontCollectionIndex extends XmlToken
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stfontcollectionindex6766type");
    public static final Enum MAJOR = Enum.forString("major");
    public static final Enum MINOR = Enum.forString("minor");
    public static final Enum NONE = Enum.forString("none");
    public static final int INT_MAJOR = 1;
    public static final int INT_MINOR = 2;
    public static final int INT_NONE = 3;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_MAJOR = 1;
        static final int INT_MINOR = 2;
        static final int INT_NONE = 3;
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
            table = new Table(new Enum[] { new Enum("major", 1), new Enum("minor", 2), new Enum("none", 3) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STFontCollectionIndex newValue(final Object obj) {
            return (STFontCollectionIndex)STFontCollectionIndex.type.newValue(obj);
        }
        
        public static STFontCollectionIndex newInstance() {
            return (STFontCollectionIndex)getTypeLoader().newInstance(STFontCollectionIndex.type, null);
        }
        
        public static STFontCollectionIndex newInstance(final XmlOptions options) {
            return (STFontCollectionIndex)getTypeLoader().newInstance(STFontCollectionIndex.type, options);
        }
        
        public static STFontCollectionIndex parse(final String xmlAsString) throws XmlException {
            return (STFontCollectionIndex)getTypeLoader().parse(xmlAsString, STFontCollectionIndex.type, null);
        }
        
        public static STFontCollectionIndex parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STFontCollectionIndex)getTypeLoader().parse(xmlAsString, STFontCollectionIndex.type, options);
        }
        
        public static STFontCollectionIndex parse(final File file) throws XmlException, IOException {
            return (STFontCollectionIndex)getTypeLoader().parse(file, STFontCollectionIndex.type, null);
        }
        
        public static STFontCollectionIndex parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STFontCollectionIndex)getTypeLoader().parse(file, STFontCollectionIndex.type, options);
        }
        
        public static STFontCollectionIndex parse(final URL u) throws XmlException, IOException {
            return (STFontCollectionIndex)getTypeLoader().parse(u, STFontCollectionIndex.type, null);
        }
        
        public static STFontCollectionIndex parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STFontCollectionIndex)getTypeLoader().parse(u, STFontCollectionIndex.type, options);
        }
        
        public static STFontCollectionIndex parse(final InputStream is) throws XmlException, IOException {
            return (STFontCollectionIndex)getTypeLoader().parse(is, STFontCollectionIndex.type, null);
        }
        
        public static STFontCollectionIndex parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STFontCollectionIndex)getTypeLoader().parse(is, STFontCollectionIndex.type, options);
        }
        
        public static STFontCollectionIndex parse(final Reader r) throws XmlException, IOException {
            return (STFontCollectionIndex)getTypeLoader().parse(r, STFontCollectionIndex.type, null);
        }
        
        public static STFontCollectionIndex parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STFontCollectionIndex)getTypeLoader().parse(r, STFontCollectionIndex.type, options);
        }
        
        public static STFontCollectionIndex parse(final XMLStreamReader sr) throws XmlException {
            return (STFontCollectionIndex)getTypeLoader().parse(sr, STFontCollectionIndex.type, null);
        }
        
        public static STFontCollectionIndex parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STFontCollectionIndex)getTypeLoader().parse(sr, STFontCollectionIndex.type, options);
        }
        
        public static STFontCollectionIndex parse(final Node node) throws XmlException {
            return (STFontCollectionIndex)getTypeLoader().parse(node, STFontCollectionIndex.type, null);
        }
        
        public static STFontCollectionIndex parse(final Node node, final XmlOptions options) throws XmlException {
            return (STFontCollectionIndex)getTypeLoader().parse(node, STFontCollectionIndex.type, options);
        }
        
        private Factory() {
        }
    }
}
