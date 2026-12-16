// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main;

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

public interface STHexColorAuto extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("sthexcolorauto3ce1type");
    public static final Enum AUTO = Enum.forString("auto");
    public static final int INT_AUTO = 1;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_AUTO = 1;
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
            table = new Table(new Enum[] { new Enum("auto", 1) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STHexColorAuto newValue(final Object obj) {
            return (STHexColorAuto)STHexColorAuto.type.newValue(obj);
        }
        
        public static STHexColorAuto newInstance() {
            return (STHexColorAuto)getTypeLoader().newInstance(STHexColorAuto.type, null);
        }
        
        public static STHexColorAuto newInstance(final XmlOptions options) {
            return (STHexColorAuto)getTypeLoader().newInstance(STHexColorAuto.type, options);
        }
        
        public static STHexColorAuto parse(final String xmlAsString) throws XmlException {
            return (STHexColorAuto)getTypeLoader().parse(xmlAsString, STHexColorAuto.type, null);
        }
        
        public static STHexColorAuto parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STHexColorAuto)getTypeLoader().parse(xmlAsString, STHexColorAuto.type, options);
        }
        
        public static STHexColorAuto parse(final File file) throws XmlException, IOException {
            return (STHexColorAuto)getTypeLoader().parse(file, STHexColorAuto.type, null);
        }
        
        public static STHexColorAuto parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STHexColorAuto)getTypeLoader().parse(file, STHexColorAuto.type, options);
        }
        
        public static STHexColorAuto parse(final URL u) throws XmlException, IOException {
            return (STHexColorAuto)getTypeLoader().parse(u, STHexColorAuto.type, null);
        }
        
        public static STHexColorAuto parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STHexColorAuto)getTypeLoader().parse(u, STHexColorAuto.type, options);
        }
        
        public static STHexColorAuto parse(final InputStream is) throws XmlException, IOException {
            return (STHexColorAuto)getTypeLoader().parse(is, STHexColorAuto.type, null);
        }
        
        public static STHexColorAuto parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STHexColorAuto)getTypeLoader().parse(is, STHexColorAuto.type, options);
        }
        
        public static STHexColorAuto parse(final Reader r) throws XmlException, IOException {
            return (STHexColorAuto)getTypeLoader().parse(r, STHexColorAuto.type, null);
        }
        
        public static STHexColorAuto parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STHexColorAuto)getTypeLoader().parse(r, STHexColorAuto.type, options);
        }
        
        public static STHexColorAuto parse(final XMLStreamReader sr) throws XmlException {
            return (STHexColorAuto)getTypeLoader().parse(sr, STHexColorAuto.type, null);
        }
        
        public static STHexColorAuto parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STHexColorAuto)getTypeLoader().parse(sr, STHexColorAuto.type, options);
        }
        
        public static STHexColorAuto parse(final Node node) throws XmlException {
            return (STHexColorAuto)getTypeLoader().parse(node, STHexColorAuto.type, null);
        }
        
        public static STHexColorAuto parse(final Node node, final XmlOptions options) throws XmlException {
            return (STHexColorAuto)getTypeLoader().parse(node, STHexColorAuto.type, options);
        }
        
        private Factory() {
        }
    }
}
