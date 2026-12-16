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

public interface STLineEndType extends XmlToken
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stlineendtype8902type");
    public static final Enum NONE = Enum.forString("none");
    public static final Enum TRIANGLE = Enum.forString("triangle");
    public static final Enum STEALTH = Enum.forString("stealth");
    public static final Enum DIAMOND = Enum.forString("diamond");
    public static final Enum OVAL = Enum.forString("oval");
    public static final Enum ARROW = Enum.forString("arrow");
    public static final int INT_NONE = 1;
    public static final int INT_TRIANGLE = 2;
    public static final int INT_STEALTH = 3;
    public static final int INT_DIAMOND = 4;
    public static final int INT_OVAL = 5;
    public static final int INT_ARROW = 6;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_NONE = 1;
        static final int INT_TRIANGLE = 2;
        static final int INT_STEALTH = 3;
        static final int INT_DIAMOND = 4;
        static final int INT_OVAL = 5;
        static final int INT_ARROW = 6;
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
            table = new Table(new Enum[] { new Enum("none", 1), new Enum("triangle", 2), new Enum("stealth", 3), new Enum("diamond", 4), new Enum("oval", 5), new Enum("arrow", 6) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STLineEndType newValue(final Object obj) {
            return (STLineEndType)STLineEndType.type.newValue(obj);
        }
        
        public static STLineEndType newInstance() {
            return (STLineEndType)getTypeLoader().newInstance(STLineEndType.type, null);
        }
        
        public static STLineEndType newInstance(final XmlOptions options) {
            return (STLineEndType)getTypeLoader().newInstance(STLineEndType.type, options);
        }
        
        public static STLineEndType parse(final String xmlAsString) throws XmlException {
            return (STLineEndType)getTypeLoader().parse(xmlAsString, STLineEndType.type, null);
        }
        
        public static STLineEndType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STLineEndType)getTypeLoader().parse(xmlAsString, STLineEndType.type, options);
        }
        
        public static STLineEndType parse(final File file) throws XmlException, IOException {
            return (STLineEndType)getTypeLoader().parse(file, STLineEndType.type, null);
        }
        
        public static STLineEndType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STLineEndType)getTypeLoader().parse(file, STLineEndType.type, options);
        }
        
        public static STLineEndType parse(final URL u) throws XmlException, IOException {
            return (STLineEndType)getTypeLoader().parse(u, STLineEndType.type, null);
        }
        
        public static STLineEndType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STLineEndType)getTypeLoader().parse(u, STLineEndType.type, options);
        }
        
        public static STLineEndType parse(final InputStream is) throws XmlException, IOException {
            return (STLineEndType)getTypeLoader().parse(is, STLineEndType.type, null);
        }
        
        public static STLineEndType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STLineEndType)getTypeLoader().parse(is, STLineEndType.type, options);
        }
        
        public static STLineEndType parse(final Reader r) throws XmlException, IOException {
            return (STLineEndType)getTypeLoader().parse(r, STLineEndType.type, null);
        }
        
        public static STLineEndType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STLineEndType)getTypeLoader().parse(r, STLineEndType.type, options);
        }
        
        public static STLineEndType parse(final XMLStreamReader sr) throws XmlException {
            return (STLineEndType)getTypeLoader().parse(sr, STLineEndType.type, null);
        }
        
        public static STLineEndType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STLineEndType)getTypeLoader().parse(sr, STLineEndType.type, options);
        }
        
        public static STLineEndType parse(final Node node) throws XmlException {
            return (STLineEndType)getTypeLoader().parse(node, STLineEndType.type, null);
        }
        
        public static STLineEndType parse(final Node node, final XmlOptions options) throws XmlException {
            return (STLineEndType)getTypeLoader().parse(node, STLineEndType.type, options);
        }
        
        private Factory() {
        }
    }
}
