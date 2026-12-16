// 
// Decompiled by Procyon v0.6.0
// 

package com.microsoft.schemas.vml;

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

public interface STExt extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stext2fe5type");
    public static final Enum VIEW = Enum.forString("view");
    public static final Enum EDIT = Enum.forString("edit");
    public static final Enum BACKWARD_COMPATIBLE = Enum.forString("backwardCompatible");
    public static final int INT_VIEW = 1;
    public static final int INT_EDIT = 2;
    public static final int INT_BACKWARD_COMPATIBLE = 3;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_VIEW = 1;
        static final int INT_EDIT = 2;
        static final int INT_BACKWARD_COMPATIBLE = 3;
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
            table = new Table(new Enum[] { new Enum("view", 1), new Enum("edit", 2), new Enum("backwardCompatible", 3) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STExt newValue(final Object obj) {
            return (STExt)STExt.type.newValue(obj);
        }
        
        public static STExt newInstance() {
            return (STExt)getTypeLoader().newInstance(STExt.type, null);
        }
        
        public static STExt newInstance(final XmlOptions options) {
            return (STExt)getTypeLoader().newInstance(STExt.type, options);
        }
        
        public static STExt parse(final String xmlAsString) throws XmlException {
            return (STExt)getTypeLoader().parse(xmlAsString, STExt.type, null);
        }
        
        public static STExt parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STExt)getTypeLoader().parse(xmlAsString, STExt.type, options);
        }
        
        public static STExt parse(final File file) throws XmlException, IOException {
            return (STExt)getTypeLoader().parse(file, STExt.type, null);
        }
        
        public static STExt parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STExt)getTypeLoader().parse(file, STExt.type, options);
        }
        
        public static STExt parse(final URL u) throws XmlException, IOException {
            return (STExt)getTypeLoader().parse(u, STExt.type, null);
        }
        
        public static STExt parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STExt)getTypeLoader().parse(u, STExt.type, options);
        }
        
        public static STExt parse(final InputStream is) throws XmlException, IOException {
            return (STExt)getTypeLoader().parse(is, STExt.type, null);
        }
        
        public static STExt parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STExt)getTypeLoader().parse(is, STExt.type, options);
        }
        
        public static STExt parse(final Reader r) throws XmlException, IOException {
            return (STExt)getTypeLoader().parse(r, STExt.type, null);
        }
        
        public static STExt parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STExt)getTypeLoader().parse(r, STExt.type, options);
        }
        
        public static STExt parse(final XMLStreamReader sr) throws XmlException {
            return (STExt)getTypeLoader().parse(sr, STExt.type, null);
        }
        
        public static STExt parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STExt)getTypeLoader().parse(sr, STExt.type, options);
        }
        
        public static STExt parse(final Node node) throws XmlException {
            return (STExt)getTypeLoader().parse(node, STExt.type, null);
        }
        
        public static STExt parse(final Node node, final XmlOptions options) throws XmlException {
            return (STExt)getTypeLoader().parse(node, STExt.type, options);
        }
        
        private Factory() {
        }
    }
}
