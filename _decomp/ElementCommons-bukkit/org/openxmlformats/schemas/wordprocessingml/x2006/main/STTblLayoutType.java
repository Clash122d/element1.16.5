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

public interface STTblLayoutType extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("sttbllayouttype5040type");
    public static final Enum FIXED = Enum.forString("fixed");
    public static final Enum AUTOFIT = Enum.forString("autofit");
    public static final int INT_FIXED = 1;
    public static final int INT_AUTOFIT = 2;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_FIXED = 1;
        static final int INT_AUTOFIT = 2;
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
            table = new Table(new Enum[] { new Enum("fixed", 1), new Enum("autofit", 2) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STTblLayoutType newValue(final Object obj) {
            return (STTblLayoutType)STTblLayoutType.type.newValue(obj);
        }
        
        public static STTblLayoutType newInstance() {
            return (STTblLayoutType)getTypeLoader().newInstance(STTblLayoutType.type, null);
        }
        
        public static STTblLayoutType newInstance(final XmlOptions options) {
            return (STTblLayoutType)getTypeLoader().newInstance(STTblLayoutType.type, options);
        }
        
        public static STTblLayoutType parse(final String xmlAsString) throws XmlException {
            return (STTblLayoutType)getTypeLoader().parse(xmlAsString, STTblLayoutType.type, null);
        }
        
        public static STTblLayoutType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STTblLayoutType)getTypeLoader().parse(xmlAsString, STTblLayoutType.type, options);
        }
        
        public static STTblLayoutType parse(final File file) throws XmlException, IOException {
            return (STTblLayoutType)getTypeLoader().parse(file, STTblLayoutType.type, null);
        }
        
        public static STTblLayoutType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STTblLayoutType)getTypeLoader().parse(file, STTblLayoutType.type, options);
        }
        
        public static STTblLayoutType parse(final URL u) throws XmlException, IOException {
            return (STTblLayoutType)getTypeLoader().parse(u, STTblLayoutType.type, null);
        }
        
        public static STTblLayoutType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STTblLayoutType)getTypeLoader().parse(u, STTblLayoutType.type, options);
        }
        
        public static STTblLayoutType parse(final InputStream is) throws XmlException, IOException {
            return (STTblLayoutType)getTypeLoader().parse(is, STTblLayoutType.type, null);
        }
        
        public static STTblLayoutType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STTblLayoutType)getTypeLoader().parse(is, STTblLayoutType.type, options);
        }
        
        public static STTblLayoutType parse(final Reader r) throws XmlException, IOException {
            return (STTblLayoutType)getTypeLoader().parse(r, STTblLayoutType.type, null);
        }
        
        public static STTblLayoutType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STTblLayoutType)getTypeLoader().parse(r, STTblLayoutType.type, options);
        }
        
        public static STTblLayoutType parse(final XMLStreamReader sr) throws XmlException {
            return (STTblLayoutType)getTypeLoader().parse(sr, STTblLayoutType.type, null);
        }
        
        public static STTblLayoutType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STTblLayoutType)getTypeLoader().parse(sr, STTblLayoutType.type, options);
        }
        
        public static STTblLayoutType parse(final Node node) throws XmlException {
            return (STTblLayoutType)getTypeLoader().parse(node, STTblLayoutType.type, null);
        }
        
        public static STTblLayoutType parse(final Node node, final XmlOptions options) throws XmlException {
            return (STTblLayoutType)getTypeLoader().parse(node, STTblLayoutType.type, options);
        }
        
        private Factory() {
        }
    }
}
