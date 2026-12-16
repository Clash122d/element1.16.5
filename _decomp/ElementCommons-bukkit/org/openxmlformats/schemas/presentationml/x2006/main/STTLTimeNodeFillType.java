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

public interface STTLTimeNodeFillType extends XmlToken
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("sttltimenodefilltypeb7f1type");
    public static final Enum REMOVE = Enum.forString("remove");
    public static final Enum FREEZE = Enum.forString("freeze");
    public static final Enum HOLD = Enum.forString("hold");
    public static final Enum TRANSITION = Enum.forString("transition");
    public static final int INT_REMOVE = 1;
    public static final int INT_FREEZE = 2;
    public static final int INT_HOLD = 3;
    public static final int INT_TRANSITION = 4;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_REMOVE = 1;
        static final int INT_FREEZE = 2;
        static final int INT_HOLD = 3;
        static final int INT_TRANSITION = 4;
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
            table = new Table(new Enum[] { new Enum("remove", 1), new Enum("freeze", 2), new Enum("hold", 3), new Enum("transition", 4) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STTLTimeNodeFillType newValue(final Object obj) {
            return (STTLTimeNodeFillType)STTLTimeNodeFillType.type.newValue(obj);
        }
        
        public static STTLTimeNodeFillType newInstance() {
            return (STTLTimeNodeFillType)getTypeLoader().newInstance(STTLTimeNodeFillType.type, null);
        }
        
        public static STTLTimeNodeFillType newInstance(final XmlOptions options) {
            return (STTLTimeNodeFillType)getTypeLoader().newInstance(STTLTimeNodeFillType.type, options);
        }
        
        public static STTLTimeNodeFillType parse(final String xmlAsString) throws XmlException {
            return (STTLTimeNodeFillType)getTypeLoader().parse(xmlAsString, STTLTimeNodeFillType.type, null);
        }
        
        public static STTLTimeNodeFillType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STTLTimeNodeFillType)getTypeLoader().parse(xmlAsString, STTLTimeNodeFillType.type, options);
        }
        
        public static STTLTimeNodeFillType parse(final File file) throws XmlException, IOException {
            return (STTLTimeNodeFillType)getTypeLoader().parse(file, STTLTimeNodeFillType.type, null);
        }
        
        public static STTLTimeNodeFillType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STTLTimeNodeFillType)getTypeLoader().parse(file, STTLTimeNodeFillType.type, options);
        }
        
        public static STTLTimeNodeFillType parse(final URL u) throws XmlException, IOException {
            return (STTLTimeNodeFillType)getTypeLoader().parse(u, STTLTimeNodeFillType.type, null);
        }
        
        public static STTLTimeNodeFillType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STTLTimeNodeFillType)getTypeLoader().parse(u, STTLTimeNodeFillType.type, options);
        }
        
        public static STTLTimeNodeFillType parse(final InputStream is) throws XmlException, IOException {
            return (STTLTimeNodeFillType)getTypeLoader().parse(is, STTLTimeNodeFillType.type, null);
        }
        
        public static STTLTimeNodeFillType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STTLTimeNodeFillType)getTypeLoader().parse(is, STTLTimeNodeFillType.type, options);
        }
        
        public static STTLTimeNodeFillType parse(final Reader r) throws XmlException, IOException {
            return (STTLTimeNodeFillType)getTypeLoader().parse(r, STTLTimeNodeFillType.type, null);
        }
        
        public static STTLTimeNodeFillType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STTLTimeNodeFillType)getTypeLoader().parse(r, STTLTimeNodeFillType.type, options);
        }
        
        public static STTLTimeNodeFillType parse(final XMLStreamReader sr) throws XmlException {
            return (STTLTimeNodeFillType)getTypeLoader().parse(sr, STTLTimeNodeFillType.type, null);
        }
        
        public static STTLTimeNodeFillType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STTLTimeNodeFillType)getTypeLoader().parse(sr, STTLTimeNodeFillType.type, options);
        }
        
        public static STTLTimeNodeFillType parse(final Node node) throws XmlException {
            return (STTLTimeNodeFillType)getTypeLoader().parse(node, STTLTimeNodeFillType.type, null);
        }
        
        public static STTLTimeNodeFillType parse(final Node node, final XmlOptions options) throws XmlException {
            return (STTLTimeNodeFillType)getTypeLoader().parse(node, STTLTimeNodeFillType.type, options);
        }
        
        private Factory() {
        }
    }
}
