// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.officeDocument.x2006.sharedTypes;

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

public interface STTrueFalse extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("sttruefalse3d65type");
    public static final Enum T = Enum.forString("t");
    public static final Enum F = Enum.forString("f");
    public static final Enum TRUE = Enum.forString("true");
    public static final Enum FALSE = Enum.forString("false");
    public static final int INT_T = 1;
    public static final int INT_F = 2;
    public static final int INT_TRUE = 3;
    public static final int INT_FALSE = 4;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_T = 1;
        static final int INT_F = 2;
        static final int INT_TRUE = 3;
        static final int INT_FALSE = 4;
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
            table = new Table(new Enum[] { new Enum("t", 1), new Enum("f", 2), new Enum("true", 3), new Enum("false", 4) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STTrueFalse newValue(final Object obj) {
            return (STTrueFalse)STTrueFalse.type.newValue(obj);
        }
        
        public static STTrueFalse newInstance() {
            return (STTrueFalse)getTypeLoader().newInstance(STTrueFalse.type, null);
        }
        
        public static STTrueFalse newInstance(final XmlOptions options) {
            return (STTrueFalse)getTypeLoader().newInstance(STTrueFalse.type, options);
        }
        
        public static STTrueFalse parse(final String xmlAsString) throws XmlException {
            return (STTrueFalse)getTypeLoader().parse(xmlAsString, STTrueFalse.type, null);
        }
        
        public static STTrueFalse parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STTrueFalse)getTypeLoader().parse(xmlAsString, STTrueFalse.type, options);
        }
        
        public static STTrueFalse parse(final File file) throws XmlException, IOException {
            return (STTrueFalse)getTypeLoader().parse(file, STTrueFalse.type, null);
        }
        
        public static STTrueFalse parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STTrueFalse)getTypeLoader().parse(file, STTrueFalse.type, options);
        }
        
        public static STTrueFalse parse(final URL u) throws XmlException, IOException {
            return (STTrueFalse)getTypeLoader().parse(u, STTrueFalse.type, null);
        }
        
        public static STTrueFalse parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STTrueFalse)getTypeLoader().parse(u, STTrueFalse.type, options);
        }
        
        public static STTrueFalse parse(final InputStream is) throws XmlException, IOException {
            return (STTrueFalse)getTypeLoader().parse(is, STTrueFalse.type, null);
        }
        
        public static STTrueFalse parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STTrueFalse)getTypeLoader().parse(is, STTrueFalse.type, options);
        }
        
        public static STTrueFalse parse(final Reader r) throws XmlException, IOException {
            return (STTrueFalse)getTypeLoader().parse(r, STTrueFalse.type, null);
        }
        
        public static STTrueFalse parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STTrueFalse)getTypeLoader().parse(r, STTrueFalse.type, options);
        }
        
        public static STTrueFalse parse(final XMLStreamReader sr) throws XmlException {
            return (STTrueFalse)getTypeLoader().parse(sr, STTrueFalse.type, null);
        }
        
        public static STTrueFalse parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STTrueFalse)getTypeLoader().parse(sr, STTrueFalse.type, options);
        }
        
        public static STTrueFalse parse(final Node node) throws XmlException {
            return (STTrueFalse)getTypeLoader().parse(node, STTrueFalse.type, null);
        }
        
        public static STTrueFalse parse(final Node node, final XmlOptions options) throws XmlException {
            return (STTrueFalse)getTypeLoader().parse(node, STTrueFalse.type, options);
        }
        
        private Factory() {
        }
    }
}
