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

public interface STOnOffStyleType extends XmlToken
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stonoffstyletype4606type");
    public static final Enum ON = Enum.forString("on");
    public static final Enum OFF = Enum.forString("off");
    public static final Enum DEF = Enum.forString("def");
    public static final int INT_ON = 1;
    public static final int INT_OFF = 2;
    public static final int INT_DEF = 3;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_ON = 1;
        static final int INT_OFF = 2;
        static final int INT_DEF = 3;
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
            table = new Table(new Enum[] { new Enum("on", 1), new Enum("off", 2), new Enum("def", 3) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STOnOffStyleType newValue(final Object obj) {
            return (STOnOffStyleType)STOnOffStyleType.type.newValue(obj);
        }
        
        public static STOnOffStyleType newInstance() {
            return (STOnOffStyleType)getTypeLoader().newInstance(STOnOffStyleType.type, null);
        }
        
        public static STOnOffStyleType newInstance(final XmlOptions options) {
            return (STOnOffStyleType)getTypeLoader().newInstance(STOnOffStyleType.type, options);
        }
        
        public static STOnOffStyleType parse(final String xmlAsString) throws XmlException {
            return (STOnOffStyleType)getTypeLoader().parse(xmlAsString, STOnOffStyleType.type, null);
        }
        
        public static STOnOffStyleType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STOnOffStyleType)getTypeLoader().parse(xmlAsString, STOnOffStyleType.type, options);
        }
        
        public static STOnOffStyleType parse(final File file) throws XmlException, IOException {
            return (STOnOffStyleType)getTypeLoader().parse(file, STOnOffStyleType.type, null);
        }
        
        public static STOnOffStyleType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STOnOffStyleType)getTypeLoader().parse(file, STOnOffStyleType.type, options);
        }
        
        public static STOnOffStyleType parse(final URL u) throws XmlException, IOException {
            return (STOnOffStyleType)getTypeLoader().parse(u, STOnOffStyleType.type, null);
        }
        
        public static STOnOffStyleType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STOnOffStyleType)getTypeLoader().parse(u, STOnOffStyleType.type, options);
        }
        
        public static STOnOffStyleType parse(final InputStream is) throws XmlException, IOException {
            return (STOnOffStyleType)getTypeLoader().parse(is, STOnOffStyleType.type, null);
        }
        
        public static STOnOffStyleType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STOnOffStyleType)getTypeLoader().parse(is, STOnOffStyleType.type, options);
        }
        
        public static STOnOffStyleType parse(final Reader r) throws XmlException, IOException {
            return (STOnOffStyleType)getTypeLoader().parse(r, STOnOffStyleType.type, null);
        }
        
        public static STOnOffStyleType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STOnOffStyleType)getTypeLoader().parse(r, STOnOffStyleType.type, options);
        }
        
        public static STOnOffStyleType parse(final XMLStreamReader sr) throws XmlException {
            return (STOnOffStyleType)getTypeLoader().parse(sr, STOnOffStyleType.type, null);
        }
        
        public static STOnOffStyleType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STOnOffStyleType)getTypeLoader().parse(sr, STOnOffStyleType.type, options);
        }
        
        public static STOnOffStyleType parse(final Node node) throws XmlException {
            return (STOnOffStyleType)getTypeLoader().parse(node, STOnOffStyleType.type, null);
        }
        
        public static STOnOffStyleType parse(final Node node, final XmlOptions options) throws XmlException {
            return (STOnOffStyleType)getTypeLoader().parse(node, STOnOffStyleType.type, options);
        }
        
        private Factory() {
        }
    }
}
