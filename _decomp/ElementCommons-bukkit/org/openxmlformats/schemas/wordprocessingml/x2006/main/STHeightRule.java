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

public interface STHeightRule extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stheightrulea535type");
    public static final Enum AUTO = Enum.forString("auto");
    public static final Enum EXACT = Enum.forString("exact");
    public static final Enum AT_LEAST = Enum.forString("atLeast");
    public static final int INT_AUTO = 1;
    public static final int INT_EXACT = 2;
    public static final int INT_AT_LEAST = 3;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_AUTO = 1;
        static final int INT_EXACT = 2;
        static final int INT_AT_LEAST = 3;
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
            table = new Table(new Enum[] { new Enum("auto", 1), new Enum("exact", 2), new Enum("atLeast", 3) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STHeightRule newValue(final Object obj) {
            return (STHeightRule)STHeightRule.type.newValue(obj);
        }
        
        public static STHeightRule newInstance() {
            return (STHeightRule)getTypeLoader().newInstance(STHeightRule.type, null);
        }
        
        public static STHeightRule newInstance(final XmlOptions options) {
            return (STHeightRule)getTypeLoader().newInstance(STHeightRule.type, options);
        }
        
        public static STHeightRule parse(final String xmlAsString) throws XmlException {
            return (STHeightRule)getTypeLoader().parse(xmlAsString, STHeightRule.type, null);
        }
        
        public static STHeightRule parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STHeightRule)getTypeLoader().parse(xmlAsString, STHeightRule.type, options);
        }
        
        public static STHeightRule parse(final File file) throws XmlException, IOException {
            return (STHeightRule)getTypeLoader().parse(file, STHeightRule.type, null);
        }
        
        public static STHeightRule parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STHeightRule)getTypeLoader().parse(file, STHeightRule.type, options);
        }
        
        public static STHeightRule parse(final URL u) throws XmlException, IOException {
            return (STHeightRule)getTypeLoader().parse(u, STHeightRule.type, null);
        }
        
        public static STHeightRule parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STHeightRule)getTypeLoader().parse(u, STHeightRule.type, options);
        }
        
        public static STHeightRule parse(final InputStream is) throws XmlException, IOException {
            return (STHeightRule)getTypeLoader().parse(is, STHeightRule.type, null);
        }
        
        public static STHeightRule parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STHeightRule)getTypeLoader().parse(is, STHeightRule.type, options);
        }
        
        public static STHeightRule parse(final Reader r) throws XmlException, IOException {
            return (STHeightRule)getTypeLoader().parse(r, STHeightRule.type, null);
        }
        
        public static STHeightRule parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STHeightRule)getTypeLoader().parse(r, STHeightRule.type, options);
        }
        
        public static STHeightRule parse(final XMLStreamReader sr) throws XmlException {
            return (STHeightRule)getTypeLoader().parse(sr, STHeightRule.type, null);
        }
        
        public static STHeightRule parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STHeightRule)getTypeLoader().parse(sr, STHeightRule.type, options);
        }
        
        public static STHeightRule parse(final Node node) throws XmlException {
            return (STHeightRule)getTypeLoader().parse(node, STHeightRule.type, null);
        }
        
        public static STHeightRule parse(final Node node, final XmlOptions options) throws XmlException {
            return (STHeightRule)getTypeLoader().parse(node, STHeightRule.type, options);
        }
        
        private Factory() {
        }
    }
}
