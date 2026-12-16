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

public interface STTLTimeNodeType extends XmlToken
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("sttltimenodetypebbf4type");
    public static final Enum CLICK_EFFECT = Enum.forString("clickEffect");
    public static final Enum WITH_EFFECT = Enum.forString("withEffect");
    public static final Enum AFTER_EFFECT = Enum.forString("afterEffect");
    public static final Enum MAIN_SEQ = Enum.forString("mainSeq");
    public static final Enum INTERACTIVE_SEQ = Enum.forString("interactiveSeq");
    public static final Enum CLICK_PAR = Enum.forString("clickPar");
    public static final Enum WITH_GROUP = Enum.forString("withGroup");
    public static final Enum AFTER_GROUP = Enum.forString("afterGroup");
    public static final Enum TM_ROOT = Enum.forString("tmRoot");
    public static final int INT_CLICK_EFFECT = 1;
    public static final int INT_WITH_EFFECT = 2;
    public static final int INT_AFTER_EFFECT = 3;
    public static final int INT_MAIN_SEQ = 4;
    public static final int INT_INTERACTIVE_SEQ = 5;
    public static final int INT_CLICK_PAR = 6;
    public static final int INT_WITH_GROUP = 7;
    public static final int INT_AFTER_GROUP = 8;
    public static final int INT_TM_ROOT = 9;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_CLICK_EFFECT = 1;
        static final int INT_WITH_EFFECT = 2;
        static final int INT_AFTER_EFFECT = 3;
        static final int INT_MAIN_SEQ = 4;
        static final int INT_INTERACTIVE_SEQ = 5;
        static final int INT_CLICK_PAR = 6;
        static final int INT_WITH_GROUP = 7;
        static final int INT_AFTER_GROUP = 8;
        static final int INT_TM_ROOT = 9;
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
            table = new Table(new Enum[] { new Enum("clickEffect", 1), new Enum("withEffect", 2), new Enum("afterEffect", 3), new Enum("mainSeq", 4), new Enum("interactiveSeq", 5), new Enum("clickPar", 6), new Enum("withGroup", 7), new Enum("afterGroup", 8), new Enum("tmRoot", 9) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STTLTimeNodeType newValue(final Object obj) {
            return (STTLTimeNodeType)STTLTimeNodeType.type.newValue(obj);
        }
        
        public static STTLTimeNodeType newInstance() {
            return (STTLTimeNodeType)getTypeLoader().newInstance(STTLTimeNodeType.type, null);
        }
        
        public static STTLTimeNodeType newInstance(final XmlOptions options) {
            return (STTLTimeNodeType)getTypeLoader().newInstance(STTLTimeNodeType.type, options);
        }
        
        public static STTLTimeNodeType parse(final String xmlAsString) throws XmlException {
            return (STTLTimeNodeType)getTypeLoader().parse(xmlAsString, STTLTimeNodeType.type, null);
        }
        
        public static STTLTimeNodeType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STTLTimeNodeType)getTypeLoader().parse(xmlAsString, STTLTimeNodeType.type, options);
        }
        
        public static STTLTimeNodeType parse(final File file) throws XmlException, IOException {
            return (STTLTimeNodeType)getTypeLoader().parse(file, STTLTimeNodeType.type, null);
        }
        
        public static STTLTimeNodeType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STTLTimeNodeType)getTypeLoader().parse(file, STTLTimeNodeType.type, options);
        }
        
        public static STTLTimeNodeType parse(final URL u) throws XmlException, IOException {
            return (STTLTimeNodeType)getTypeLoader().parse(u, STTLTimeNodeType.type, null);
        }
        
        public static STTLTimeNodeType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STTLTimeNodeType)getTypeLoader().parse(u, STTLTimeNodeType.type, options);
        }
        
        public static STTLTimeNodeType parse(final InputStream is) throws XmlException, IOException {
            return (STTLTimeNodeType)getTypeLoader().parse(is, STTLTimeNodeType.type, null);
        }
        
        public static STTLTimeNodeType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STTLTimeNodeType)getTypeLoader().parse(is, STTLTimeNodeType.type, options);
        }
        
        public static STTLTimeNodeType parse(final Reader r) throws XmlException, IOException {
            return (STTLTimeNodeType)getTypeLoader().parse(r, STTLTimeNodeType.type, null);
        }
        
        public static STTLTimeNodeType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STTLTimeNodeType)getTypeLoader().parse(r, STTLTimeNodeType.type, options);
        }
        
        public static STTLTimeNodeType parse(final XMLStreamReader sr) throws XmlException {
            return (STTLTimeNodeType)getTypeLoader().parse(sr, STTLTimeNodeType.type, null);
        }
        
        public static STTLTimeNodeType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STTLTimeNodeType)getTypeLoader().parse(sr, STTLTimeNodeType.type, options);
        }
        
        public static STTLTimeNodeType parse(final Node node) throws XmlException {
            return (STTLTimeNodeType)getTypeLoader().parse(node, STTLTimeNodeType.type, null);
        }
        
        public static STTLTimeNodeType parse(final Node node, final XmlOptions options) throws XmlException {
            return (STTLTimeNodeType)getTypeLoader().parse(node, STTLTimeNodeType.type, options);
        }
        
        private Factory() {
        }
    }
}
