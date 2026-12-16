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

public interface STSourceType extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stsourcetype074etype");
    public static final Enum WORKSHEET = Enum.forString("worksheet");
    public static final Enum EXTERNAL = Enum.forString("external");
    public static final Enum CONSOLIDATION = Enum.forString("consolidation");
    public static final Enum SCENARIO = Enum.forString("scenario");
    public static final int INT_WORKSHEET = 1;
    public static final int INT_EXTERNAL = 2;
    public static final int INT_CONSOLIDATION = 3;
    public static final int INT_SCENARIO = 4;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_WORKSHEET = 1;
        static final int INT_EXTERNAL = 2;
        static final int INT_CONSOLIDATION = 3;
        static final int INT_SCENARIO = 4;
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
            table = new Table(new Enum[] { new Enum("worksheet", 1), new Enum("external", 2), new Enum("consolidation", 3), new Enum("scenario", 4) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STSourceType newValue(final Object obj) {
            return (STSourceType)STSourceType.type.newValue(obj);
        }
        
        public static STSourceType newInstance() {
            return (STSourceType)getTypeLoader().newInstance(STSourceType.type, null);
        }
        
        public static STSourceType newInstance(final XmlOptions options) {
            return (STSourceType)getTypeLoader().newInstance(STSourceType.type, options);
        }
        
        public static STSourceType parse(final String xmlAsString) throws XmlException {
            return (STSourceType)getTypeLoader().parse(xmlAsString, STSourceType.type, null);
        }
        
        public static STSourceType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STSourceType)getTypeLoader().parse(xmlAsString, STSourceType.type, options);
        }
        
        public static STSourceType parse(final File file) throws XmlException, IOException {
            return (STSourceType)getTypeLoader().parse(file, STSourceType.type, null);
        }
        
        public static STSourceType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STSourceType)getTypeLoader().parse(file, STSourceType.type, options);
        }
        
        public static STSourceType parse(final URL u) throws XmlException, IOException {
            return (STSourceType)getTypeLoader().parse(u, STSourceType.type, null);
        }
        
        public static STSourceType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STSourceType)getTypeLoader().parse(u, STSourceType.type, options);
        }
        
        public static STSourceType parse(final InputStream is) throws XmlException, IOException {
            return (STSourceType)getTypeLoader().parse(is, STSourceType.type, null);
        }
        
        public static STSourceType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STSourceType)getTypeLoader().parse(is, STSourceType.type, options);
        }
        
        public static STSourceType parse(final Reader r) throws XmlException, IOException {
            return (STSourceType)getTypeLoader().parse(r, STSourceType.type, null);
        }
        
        public static STSourceType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STSourceType)getTypeLoader().parse(r, STSourceType.type, options);
        }
        
        public static STSourceType parse(final XMLStreamReader sr) throws XmlException {
            return (STSourceType)getTypeLoader().parse(sr, STSourceType.type, null);
        }
        
        public static STSourceType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STSourceType)getTypeLoader().parse(sr, STSourceType.type, options);
        }
        
        public static STSourceType parse(final Node node) throws XmlException {
            return (STSourceType)getTypeLoader().parse(node, STSourceType.type, null);
        }
        
        public static STSourceType parse(final Node node, final XmlOptions options) throws XmlException {
            return (STSourceType)getTypeLoader().parse(node, STSourceType.type, options);
        }
        
        private Factory() {
        }
    }
}
