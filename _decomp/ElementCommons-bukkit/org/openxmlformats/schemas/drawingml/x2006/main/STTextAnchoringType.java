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

public interface STTextAnchoringType extends XmlToken
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("sttextanchoringtyped99btype");
    public static final Enum T = Enum.forString("t");
    public static final Enum CTR = Enum.forString("ctr");
    public static final Enum B = Enum.forString("b");
    public static final Enum JUST = Enum.forString("just");
    public static final Enum DIST = Enum.forString("dist");
    public static final int INT_T = 1;
    public static final int INT_CTR = 2;
    public static final int INT_B = 3;
    public static final int INT_JUST = 4;
    public static final int INT_DIST = 5;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_T = 1;
        static final int INT_CTR = 2;
        static final int INT_B = 3;
        static final int INT_JUST = 4;
        static final int INT_DIST = 5;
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
            table = new Table(new Enum[] { new Enum("t", 1), new Enum("ctr", 2), new Enum("b", 3), new Enum("just", 4), new Enum("dist", 5) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STTextAnchoringType newValue(final Object obj) {
            return (STTextAnchoringType)STTextAnchoringType.type.newValue(obj);
        }
        
        public static STTextAnchoringType newInstance() {
            return (STTextAnchoringType)getTypeLoader().newInstance(STTextAnchoringType.type, null);
        }
        
        public static STTextAnchoringType newInstance(final XmlOptions options) {
            return (STTextAnchoringType)getTypeLoader().newInstance(STTextAnchoringType.type, options);
        }
        
        public static STTextAnchoringType parse(final String xmlAsString) throws XmlException {
            return (STTextAnchoringType)getTypeLoader().parse(xmlAsString, STTextAnchoringType.type, null);
        }
        
        public static STTextAnchoringType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STTextAnchoringType)getTypeLoader().parse(xmlAsString, STTextAnchoringType.type, options);
        }
        
        public static STTextAnchoringType parse(final File file) throws XmlException, IOException {
            return (STTextAnchoringType)getTypeLoader().parse(file, STTextAnchoringType.type, null);
        }
        
        public static STTextAnchoringType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STTextAnchoringType)getTypeLoader().parse(file, STTextAnchoringType.type, options);
        }
        
        public static STTextAnchoringType parse(final URL u) throws XmlException, IOException {
            return (STTextAnchoringType)getTypeLoader().parse(u, STTextAnchoringType.type, null);
        }
        
        public static STTextAnchoringType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STTextAnchoringType)getTypeLoader().parse(u, STTextAnchoringType.type, options);
        }
        
        public static STTextAnchoringType parse(final InputStream is) throws XmlException, IOException {
            return (STTextAnchoringType)getTypeLoader().parse(is, STTextAnchoringType.type, null);
        }
        
        public static STTextAnchoringType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STTextAnchoringType)getTypeLoader().parse(is, STTextAnchoringType.type, options);
        }
        
        public static STTextAnchoringType parse(final Reader r) throws XmlException, IOException {
            return (STTextAnchoringType)getTypeLoader().parse(r, STTextAnchoringType.type, null);
        }
        
        public static STTextAnchoringType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STTextAnchoringType)getTypeLoader().parse(r, STTextAnchoringType.type, options);
        }
        
        public static STTextAnchoringType parse(final XMLStreamReader sr) throws XmlException {
            return (STTextAnchoringType)getTypeLoader().parse(sr, STTextAnchoringType.type, null);
        }
        
        public static STTextAnchoringType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STTextAnchoringType)getTypeLoader().parse(sr, STTextAnchoringType.type, options);
        }
        
        public static STTextAnchoringType parse(final Node node) throws XmlException {
            return (STTextAnchoringType)getTypeLoader().parse(node, STTextAnchoringType.type, null);
        }
        
        public static STTextAnchoringType parse(final Node node, final XmlOptions options) throws XmlException {
            return (STTextAnchoringType)getTypeLoader().parse(node, STTextAnchoringType.type, options);
        }
        
        private Factory() {
        }
    }
}
