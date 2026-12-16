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

public interface STVerticalAlignRun extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stverticalalignrunc096type");
    public static final Enum BASELINE = Enum.forString("baseline");
    public static final Enum SUPERSCRIPT = Enum.forString("superscript");
    public static final Enum SUBSCRIPT = Enum.forString("subscript");
    public static final int INT_BASELINE = 1;
    public static final int INT_SUPERSCRIPT = 2;
    public static final int INT_SUBSCRIPT = 3;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_BASELINE = 1;
        static final int INT_SUPERSCRIPT = 2;
        static final int INT_SUBSCRIPT = 3;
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
            table = new Table(new Enum[] { new Enum("baseline", 1), new Enum("superscript", 2), new Enum("subscript", 3) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STVerticalAlignRun newValue(final Object obj) {
            return (STVerticalAlignRun)STVerticalAlignRun.type.newValue(obj);
        }
        
        public static STVerticalAlignRun newInstance() {
            return (STVerticalAlignRun)getTypeLoader().newInstance(STVerticalAlignRun.type, null);
        }
        
        public static STVerticalAlignRun newInstance(final XmlOptions options) {
            return (STVerticalAlignRun)getTypeLoader().newInstance(STVerticalAlignRun.type, options);
        }
        
        public static STVerticalAlignRun parse(final String xmlAsString) throws XmlException {
            return (STVerticalAlignRun)getTypeLoader().parse(xmlAsString, STVerticalAlignRun.type, null);
        }
        
        public static STVerticalAlignRun parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STVerticalAlignRun)getTypeLoader().parse(xmlAsString, STVerticalAlignRun.type, options);
        }
        
        public static STVerticalAlignRun parse(final File file) throws XmlException, IOException {
            return (STVerticalAlignRun)getTypeLoader().parse(file, STVerticalAlignRun.type, null);
        }
        
        public static STVerticalAlignRun parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STVerticalAlignRun)getTypeLoader().parse(file, STVerticalAlignRun.type, options);
        }
        
        public static STVerticalAlignRun parse(final URL u) throws XmlException, IOException {
            return (STVerticalAlignRun)getTypeLoader().parse(u, STVerticalAlignRun.type, null);
        }
        
        public static STVerticalAlignRun parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STVerticalAlignRun)getTypeLoader().parse(u, STVerticalAlignRun.type, options);
        }
        
        public static STVerticalAlignRun parse(final InputStream is) throws XmlException, IOException {
            return (STVerticalAlignRun)getTypeLoader().parse(is, STVerticalAlignRun.type, null);
        }
        
        public static STVerticalAlignRun parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STVerticalAlignRun)getTypeLoader().parse(is, STVerticalAlignRun.type, options);
        }
        
        public static STVerticalAlignRun parse(final Reader r) throws XmlException, IOException {
            return (STVerticalAlignRun)getTypeLoader().parse(r, STVerticalAlignRun.type, null);
        }
        
        public static STVerticalAlignRun parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STVerticalAlignRun)getTypeLoader().parse(r, STVerticalAlignRun.type, options);
        }
        
        public static STVerticalAlignRun parse(final XMLStreamReader sr) throws XmlException {
            return (STVerticalAlignRun)getTypeLoader().parse(sr, STVerticalAlignRun.type, null);
        }
        
        public static STVerticalAlignRun parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STVerticalAlignRun)getTypeLoader().parse(sr, STVerticalAlignRun.type, options);
        }
        
        public static STVerticalAlignRun parse(final Node node) throws XmlException {
            return (STVerticalAlignRun)getTypeLoader().parse(node, STVerticalAlignRun.type, null);
        }
        
        public static STVerticalAlignRun parse(final Node node, final XmlOptions options) throws XmlException {
            return (STVerticalAlignRun)getTypeLoader().parse(node, STVerticalAlignRun.type, options);
        }
        
        private Factory() {
        }
    }
}
