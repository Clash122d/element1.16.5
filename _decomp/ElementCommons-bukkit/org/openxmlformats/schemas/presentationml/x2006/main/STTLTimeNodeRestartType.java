// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.presentationml.x2006.main;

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

public interface STTLTimeNodeRestartType extends XmlToken
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("sttltimenoderestarttype4e5dtype");
    public static final Enum ALWAYS = Enum.forString("always");
    public static final Enum WHEN_NOT_ACTIVE = Enum.forString("whenNotActive");
    public static final Enum NEVER = Enum.forString("never");
    public static final int INT_ALWAYS = 1;
    public static final int INT_WHEN_NOT_ACTIVE = 2;
    public static final int INT_NEVER = 3;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_ALWAYS = 1;
        static final int INT_WHEN_NOT_ACTIVE = 2;
        static final int INT_NEVER = 3;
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
            table = new Table(new Enum[] { new Enum("always", 1), new Enum("whenNotActive", 2), new Enum("never", 3) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STTLTimeNodeRestartType newValue(final Object obj) {
            return (STTLTimeNodeRestartType)STTLTimeNodeRestartType.type.newValue(obj);
        }
        
        public static STTLTimeNodeRestartType newInstance() {
            return (STTLTimeNodeRestartType)getTypeLoader().newInstance(STTLTimeNodeRestartType.type, null);
        }
        
        public static STTLTimeNodeRestartType newInstance(final XmlOptions options) {
            return (STTLTimeNodeRestartType)getTypeLoader().newInstance(STTLTimeNodeRestartType.type, options);
        }
        
        public static STTLTimeNodeRestartType parse(final String xmlAsString) throws XmlException {
            return (STTLTimeNodeRestartType)getTypeLoader().parse(xmlAsString, STTLTimeNodeRestartType.type, null);
        }
        
        public static STTLTimeNodeRestartType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STTLTimeNodeRestartType)getTypeLoader().parse(xmlAsString, STTLTimeNodeRestartType.type, options);
        }
        
        public static STTLTimeNodeRestartType parse(final File file) throws XmlException, IOException {
            return (STTLTimeNodeRestartType)getTypeLoader().parse(file, STTLTimeNodeRestartType.type, null);
        }
        
        public static STTLTimeNodeRestartType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STTLTimeNodeRestartType)getTypeLoader().parse(file, STTLTimeNodeRestartType.type, options);
        }
        
        public static STTLTimeNodeRestartType parse(final URL u) throws XmlException, IOException {
            return (STTLTimeNodeRestartType)getTypeLoader().parse(u, STTLTimeNodeRestartType.type, null);
        }
        
        public static STTLTimeNodeRestartType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STTLTimeNodeRestartType)getTypeLoader().parse(u, STTLTimeNodeRestartType.type, options);
        }
        
        public static STTLTimeNodeRestartType parse(final InputStream is) throws XmlException, IOException {
            return (STTLTimeNodeRestartType)getTypeLoader().parse(is, STTLTimeNodeRestartType.type, null);
        }
        
        public static STTLTimeNodeRestartType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STTLTimeNodeRestartType)getTypeLoader().parse(is, STTLTimeNodeRestartType.type, options);
        }
        
        public static STTLTimeNodeRestartType parse(final Reader r) throws XmlException, IOException {
            return (STTLTimeNodeRestartType)getTypeLoader().parse(r, STTLTimeNodeRestartType.type, null);
        }
        
        public static STTLTimeNodeRestartType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STTLTimeNodeRestartType)getTypeLoader().parse(r, STTLTimeNodeRestartType.type, options);
        }
        
        public static STTLTimeNodeRestartType parse(final XMLStreamReader sr) throws XmlException {
            return (STTLTimeNodeRestartType)getTypeLoader().parse(sr, STTLTimeNodeRestartType.type, null);
        }
        
        public static STTLTimeNodeRestartType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STTLTimeNodeRestartType)getTypeLoader().parse(sr, STTLTimeNodeRestartType.type, options);
        }
        
        public static STTLTimeNodeRestartType parse(final Node node) throws XmlException {
            return (STTLTimeNodeRestartType)getTypeLoader().parse(node, STTLTimeNodeRestartType.type, null);
        }
        
        public static STTLTimeNodeRestartType parse(final Node node, final XmlOptions options) throws XmlException {
            return (STTLTimeNodeRestartType)getTypeLoader().parse(node, STTLTimeNodeRestartType.type, options);
        }
        
        private Factory() {
        }
    }
}
