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

public interface STErrDir extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("sterrdir0004type");
    public static final Enum X = Enum.forString("x");
    public static final Enum Y = Enum.forString("y");
    public static final int INT_X = 1;
    public static final int INT_Y = 2;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_X = 1;
        static final int INT_Y = 2;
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
            table = new Table(new Enum[] { new Enum("x", 1), new Enum("y", 2) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STErrDir newValue(final Object obj) {
            return (STErrDir)STErrDir.type.newValue(obj);
        }
        
        public static STErrDir newInstance() {
            return (STErrDir)getTypeLoader().newInstance(STErrDir.type, null);
        }
        
        public static STErrDir newInstance(final XmlOptions options) {
            return (STErrDir)getTypeLoader().newInstance(STErrDir.type, options);
        }
        
        public static STErrDir parse(final String xmlAsString) throws XmlException {
            return (STErrDir)getTypeLoader().parse(xmlAsString, STErrDir.type, null);
        }
        
        public static STErrDir parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STErrDir)getTypeLoader().parse(xmlAsString, STErrDir.type, options);
        }
        
        public static STErrDir parse(final File file) throws XmlException, IOException {
            return (STErrDir)getTypeLoader().parse(file, STErrDir.type, null);
        }
        
        public static STErrDir parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STErrDir)getTypeLoader().parse(file, STErrDir.type, options);
        }
        
        public static STErrDir parse(final URL u) throws XmlException, IOException {
            return (STErrDir)getTypeLoader().parse(u, STErrDir.type, null);
        }
        
        public static STErrDir parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STErrDir)getTypeLoader().parse(u, STErrDir.type, options);
        }
        
        public static STErrDir parse(final InputStream is) throws XmlException, IOException {
            return (STErrDir)getTypeLoader().parse(is, STErrDir.type, null);
        }
        
        public static STErrDir parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STErrDir)getTypeLoader().parse(is, STErrDir.type, options);
        }
        
        public static STErrDir parse(final Reader r) throws XmlException, IOException {
            return (STErrDir)getTypeLoader().parse(r, STErrDir.type, null);
        }
        
        public static STErrDir parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STErrDir)getTypeLoader().parse(r, STErrDir.type, options);
        }
        
        public static STErrDir parse(final XMLStreamReader sr) throws XmlException {
            return (STErrDir)getTypeLoader().parse(sr, STErrDir.type, null);
        }
        
        public static STErrDir parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STErrDir)getTypeLoader().parse(sr, STErrDir.type, options);
        }
        
        public static STErrDir parse(final Node node) throws XmlException {
            return (STErrDir)getTypeLoader().parse(node, STErrDir.type, null);
        }
        
        public static STErrDir parse(final Node node, final XmlOptions options) throws XmlException {
            return (STErrDir)getTypeLoader().parse(node, STErrDir.type, options);
        }
        
        private Factory() {
        }
    }
}
