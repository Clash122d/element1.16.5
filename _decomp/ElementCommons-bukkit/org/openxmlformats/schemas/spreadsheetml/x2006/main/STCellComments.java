// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main;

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

public interface STCellComments extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stcellcomments7e4ftype");
    public static final Enum NONE = Enum.forString("none");
    public static final Enum AS_DISPLAYED = Enum.forString("asDisplayed");
    public static final Enum AT_END = Enum.forString("atEnd");
    public static final int INT_NONE = 1;
    public static final int INT_AS_DISPLAYED = 2;
    public static final int INT_AT_END = 3;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_NONE = 1;
        static final int INT_AS_DISPLAYED = 2;
        static final int INT_AT_END = 3;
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
            table = new Table(new Enum[] { new Enum("none", 1), new Enum("asDisplayed", 2), new Enum("atEnd", 3) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STCellComments newValue(final Object obj) {
            return (STCellComments)STCellComments.type.newValue(obj);
        }
        
        public static STCellComments newInstance() {
            return (STCellComments)getTypeLoader().newInstance(STCellComments.type, null);
        }
        
        public static STCellComments newInstance(final XmlOptions options) {
            return (STCellComments)getTypeLoader().newInstance(STCellComments.type, options);
        }
        
        public static STCellComments parse(final String xmlAsString) throws XmlException {
            return (STCellComments)getTypeLoader().parse(xmlAsString, STCellComments.type, null);
        }
        
        public static STCellComments parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STCellComments)getTypeLoader().parse(xmlAsString, STCellComments.type, options);
        }
        
        public static STCellComments parse(final File file) throws XmlException, IOException {
            return (STCellComments)getTypeLoader().parse(file, STCellComments.type, null);
        }
        
        public static STCellComments parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STCellComments)getTypeLoader().parse(file, STCellComments.type, options);
        }
        
        public static STCellComments parse(final URL u) throws XmlException, IOException {
            return (STCellComments)getTypeLoader().parse(u, STCellComments.type, null);
        }
        
        public static STCellComments parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STCellComments)getTypeLoader().parse(u, STCellComments.type, options);
        }
        
        public static STCellComments parse(final InputStream is) throws XmlException, IOException {
            return (STCellComments)getTypeLoader().parse(is, STCellComments.type, null);
        }
        
        public static STCellComments parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STCellComments)getTypeLoader().parse(is, STCellComments.type, options);
        }
        
        public static STCellComments parse(final Reader r) throws XmlException, IOException {
            return (STCellComments)getTypeLoader().parse(r, STCellComments.type, null);
        }
        
        public static STCellComments parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STCellComments)getTypeLoader().parse(r, STCellComments.type, options);
        }
        
        public static STCellComments parse(final XMLStreamReader sr) throws XmlException {
            return (STCellComments)getTypeLoader().parse(sr, STCellComments.type, null);
        }
        
        public static STCellComments parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STCellComments)getTypeLoader().parse(sr, STCellComments.type, options);
        }
        
        public static STCellComments parse(final Node node) throws XmlException {
            return (STCellComments)getTypeLoader().parse(node, STCellComments.type, null);
        }
        
        public static STCellComments parse(final Node node, final XmlOptions options) throws XmlException {
            return (STCellComments)getTypeLoader().parse(node, STCellComments.type, options);
        }
        
        private Factory() {
        }
    }
}
