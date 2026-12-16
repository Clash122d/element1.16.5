// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.chart;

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

public interface STLblAlgn extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stlblalgn934etype");
    public static final Enum CTR = Enum.forString("ctr");
    public static final Enum L = Enum.forString("l");
    public static final Enum R = Enum.forString("r");
    public static final int INT_CTR = 1;
    public static final int INT_L = 2;
    public static final int INT_R = 3;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_CTR = 1;
        static final int INT_L = 2;
        static final int INT_R = 3;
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
            table = new Table(new Enum[] { new Enum("ctr", 1), new Enum("l", 2), new Enum("r", 3) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STLblAlgn newValue(final Object obj) {
            return (STLblAlgn)STLblAlgn.type.newValue(obj);
        }
        
        public static STLblAlgn newInstance() {
            return (STLblAlgn)getTypeLoader().newInstance(STLblAlgn.type, null);
        }
        
        public static STLblAlgn newInstance(final XmlOptions options) {
            return (STLblAlgn)getTypeLoader().newInstance(STLblAlgn.type, options);
        }
        
        public static STLblAlgn parse(final String xmlAsString) throws XmlException {
            return (STLblAlgn)getTypeLoader().parse(xmlAsString, STLblAlgn.type, null);
        }
        
        public static STLblAlgn parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STLblAlgn)getTypeLoader().parse(xmlAsString, STLblAlgn.type, options);
        }
        
        public static STLblAlgn parse(final File file) throws XmlException, IOException {
            return (STLblAlgn)getTypeLoader().parse(file, STLblAlgn.type, null);
        }
        
        public static STLblAlgn parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STLblAlgn)getTypeLoader().parse(file, STLblAlgn.type, options);
        }
        
        public static STLblAlgn parse(final URL u) throws XmlException, IOException {
            return (STLblAlgn)getTypeLoader().parse(u, STLblAlgn.type, null);
        }
        
        public static STLblAlgn parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STLblAlgn)getTypeLoader().parse(u, STLblAlgn.type, options);
        }
        
        public static STLblAlgn parse(final InputStream is) throws XmlException, IOException {
            return (STLblAlgn)getTypeLoader().parse(is, STLblAlgn.type, null);
        }
        
        public static STLblAlgn parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STLblAlgn)getTypeLoader().parse(is, STLblAlgn.type, options);
        }
        
        public static STLblAlgn parse(final Reader r) throws XmlException, IOException {
            return (STLblAlgn)getTypeLoader().parse(r, STLblAlgn.type, null);
        }
        
        public static STLblAlgn parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STLblAlgn)getTypeLoader().parse(r, STLblAlgn.type, options);
        }
        
        public static STLblAlgn parse(final XMLStreamReader sr) throws XmlException {
            return (STLblAlgn)getTypeLoader().parse(sr, STLblAlgn.type, null);
        }
        
        public static STLblAlgn parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STLblAlgn)getTypeLoader().parse(sr, STLblAlgn.type, options);
        }
        
        public static STLblAlgn parse(final Node node) throws XmlException {
            return (STLblAlgn)getTypeLoader().parse(node, STLblAlgn.type, null);
        }
        
        public static STLblAlgn parse(final Node node, final XmlOptions options) throws XmlException {
            return (STLblAlgn)getTypeLoader().parse(node, STLblAlgn.type, options);
        }
        
        private Factory() {
        }
    }
}
