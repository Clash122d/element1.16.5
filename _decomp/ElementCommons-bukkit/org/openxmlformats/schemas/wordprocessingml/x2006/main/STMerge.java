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

public interface STMerge extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stmerge50aatype");
    public static final Enum CONTINUE = Enum.forString("continue");
    public static final Enum RESTART = Enum.forString("restart");
    public static final int INT_CONTINUE = 1;
    public static final int INT_RESTART = 2;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_CONTINUE = 1;
        static final int INT_RESTART = 2;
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
            table = new Table(new Enum[] { new Enum("continue", 1), new Enum("restart", 2) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STMerge newValue(final Object obj) {
            return (STMerge)STMerge.type.newValue(obj);
        }
        
        public static STMerge newInstance() {
            return (STMerge)getTypeLoader().newInstance(STMerge.type, null);
        }
        
        public static STMerge newInstance(final XmlOptions options) {
            return (STMerge)getTypeLoader().newInstance(STMerge.type, options);
        }
        
        public static STMerge parse(final String xmlAsString) throws XmlException {
            return (STMerge)getTypeLoader().parse(xmlAsString, STMerge.type, null);
        }
        
        public static STMerge parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STMerge)getTypeLoader().parse(xmlAsString, STMerge.type, options);
        }
        
        public static STMerge parse(final File file) throws XmlException, IOException {
            return (STMerge)getTypeLoader().parse(file, STMerge.type, null);
        }
        
        public static STMerge parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STMerge)getTypeLoader().parse(file, STMerge.type, options);
        }
        
        public static STMerge parse(final URL u) throws XmlException, IOException {
            return (STMerge)getTypeLoader().parse(u, STMerge.type, null);
        }
        
        public static STMerge parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STMerge)getTypeLoader().parse(u, STMerge.type, options);
        }
        
        public static STMerge parse(final InputStream is) throws XmlException, IOException {
            return (STMerge)getTypeLoader().parse(is, STMerge.type, null);
        }
        
        public static STMerge parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STMerge)getTypeLoader().parse(is, STMerge.type, options);
        }
        
        public static STMerge parse(final Reader r) throws XmlException, IOException {
            return (STMerge)getTypeLoader().parse(r, STMerge.type, null);
        }
        
        public static STMerge parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STMerge)getTypeLoader().parse(r, STMerge.type, options);
        }
        
        public static STMerge parse(final XMLStreamReader sr) throws XmlException {
            return (STMerge)getTypeLoader().parse(sr, STMerge.type, null);
        }
        
        public static STMerge parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STMerge)getTypeLoader().parse(sr, STMerge.type, options);
        }
        
        public static STMerge parse(final Node node) throws XmlException {
            return (STMerge)getTypeLoader().parse(node, STMerge.type, null);
        }
        
        public static STMerge parse(final Node node, final XmlOptions options) throws XmlException {
            return (STMerge)getTypeLoader().parse(node, STMerge.type, options);
        }
        
        private Factory() {
        }
    }
}
