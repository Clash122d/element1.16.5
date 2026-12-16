// 
// Decompiled by Procyon v0.6.0
// 

package com.microsoft.schemas.office.office;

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

public interface STConnectType extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stconnecttype97adtype");
    public static final Enum NONE = Enum.forString("none");
    public static final Enum RECT = Enum.forString("rect");
    public static final Enum SEGMENTS = Enum.forString("segments");
    public static final Enum CUSTOM = Enum.forString("custom");
    public static final int INT_NONE = 1;
    public static final int INT_RECT = 2;
    public static final int INT_SEGMENTS = 3;
    public static final int INT_CUSTOM = 4;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_NONE = 1;
        static final int INT_RECT = 2;
        static final int INT_SEGMENTS = 3;
        static final int INT_CUSTOM = 4;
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
            table = new Table(new Enum[] { new Enum("none", 1), new Enum("rect", 2), new Enum("segments", 3), new Enum("custom", 4) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STConnectType newValue(final Object obj) {
            return (STConnectType)STConnectType.type.newValue(obj);
        }
        
        public static STConnectType newInstance() {
            return (STConnectType)getTypeLoader().newInstance(STConnectType.type, null);
        }
        
        public static STConnectType newInstance(final XmlOptions options) {
            return (STConnectType)getTypeLoader().newInstance(STConnectType.type, options);
        }
        
        public static STConnectType parse(final String xmlAsString) throws XmlException {
            return (STConnectType)getTypeLoader().parse(xmlAsString, STConnectType.type, null);
        }
        
        public static STConnectType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STConnectType)getTypeLoader().parse(xmlAsString, STConnectType.type, options);
        }
        
        public static STConnectType parse(final File file) throws XmlException, IOException {
            return (STConnectType)getTypeLoader().parse(file, STConnectType.type, null);
        }
        
        public static STConnectType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STConnectType)getTypeLoader().parse(file, STConnectType.type, options);
        }
        
        public static STConnectType parse(final URL u) throws XmlException, IOException {
            return (STConnectType)getTypeLoader().parse(u, STConnectType.type, null);
        }
        
        public static STConnectType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STConnectType)getTypeLoader().parse(u, STConnectType.type, options);
        }
        
        public static STConnectType parse(final InputStream is) throws XmlException, IOException {
            return (STConnectType)getTypeLoader().parse(is, STConnectType.type, null);
        }
        
        public static STConnectType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STConnectType)getTypeLoader().parse(is, STConnectType.type, options);
        }
        
        public static STConnectType parse(final Reader r) throws XmlException, IOException {
            return (STConnectType)getTypeLoader().parse(r, STConnectType.type, null);
        }
        
        public static STConnectType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STConnectType)getTypeLoader().parse(r, STConnectType.type, options);
        }
        
        public static STConnectType parse(final XMLStreamReader sr) throws XmlException {
            return (STConnectType)getTypeLoader().parse(sr, STConnectType.type, null);
        }
        
        public static STConnectType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STConnectType)getTypeLoader().parse(sr, STConnectType.type, options);
        }
        
        public static STConnectType parse(final Node node) throws XmlException {
            return (STConnectType)getTypeLoader().parse(node, STConnectType.type, null);
        }
        
        public static STConnectType parse(final Node node, final XmlOptions options) throws XmlException {
            return (STConnectType)getTypeLoader().parse(node, STConnectType.type, options);
        }
        
        private Factory() {
        }
    }
}
