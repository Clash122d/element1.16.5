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

public interface STShape extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stshapecdf5type");
    public static final Enum CONE = Enum.forString("cone");
    public static final Enum CONE_TO_MAX = Enum.forString("coneToMax");
    public static final Enum BOX = Enum.forString("box");
    public static final Enum CYLINDER = Enum.forString("cylinder");
    public static final Enum PYRAMID = Enum.forString("pyramid");
    public static final Enum PYRAMID_TO_MAX = Enum.forString("pyramidToMax");
    public static final int INT_CONE = 1;
    public static final int INT_CONE_TO_MAX = 2;
    public static final int INT_BOX = 3;
    public static final int INT_CYLINDER = 4;
    public static final int INT_PYRAMID = 5;
    public static final int INT_PYRAMID_TO_MAX = 6;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_CONE = 1;
        static final int INT_CONE_TO_MAX = 2;
        static final int INT_BOX = 3;
        static final int INT_CYLINDER = 4;
        static final int INT_PYRAMID = 5;
        static final int INT_PYRAMID_TO_MAX = 6;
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
            table = new Table(new Enum[] { new Enum("cone", 1), new Enum("coneToMax", 2), new Enum("box", 3), new Enum("cylinder", 4), new Enum("pyramid", 5), new Enum("pyramidToMax", 6) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STShape newValue(final Object obj) {
            return (STShape)STShape.type.newValue(obj);
        }
        
        public static STShape newInstance() {
            return (STShape)getTypeLoader().newInstance(STShape.type, null);
        }
        
        public static STShape newInstance(final XmlOptions options) {
            return (STShape)getTypeLoader().newInstance(STShape.type, options);
        }
        
        public static STShape parse(final String xmlAsString) throws XmlException {
            return (STShape)getTypeLoader().parse(xmlAsString, STShape.type, null);
        }
        
        public static STShape parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STShape)getTypeLoader().parse(xmlAsString, STShape.type, options);
        }
        
        public static STShape parse(final File file) throws XmlException, IOException {
            return (STShape)getTypeLoader().parse(file, STShape.type, null);
        }
        
        public static STShape parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STShape)getTypeLoader().parse(file, STShape.type, options);
        }
        
        public static STShape parse(final URL u) throws XmlException, IOException {
            return (STShape)getTypeLoader().parse(u, STShape.type, null);
        }
        
        public static STShape parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STShape)getTypeLoader().parse(u, STShape.type, options);
        }
        
        public static STShape parse(final InputStream is) throws XmlException, IOException {
            return (STShape)getTypeLoader().parse(is, STShape.type, null);
        }
        
        public static STShape parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STShape)getTypeLoader().parse(is, STShape.type, options);
        }
        
        public static STShape parse(final Reader r) throws XmlException, IOException {
            return (STShape)getTypeLoader().parse(r, STShape.type, null);
        }
        
        public static STShape parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STShape)getTypeLoader().parse(r, STShape.type, options);
        }
        
        public static STShape parse(final XMLStreamReader sr) throws XmlException {
            return (STShape)getTypeLoader().parse(sr, STShape.type, null);
        }
        
        public static STShape parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STShape)getTypeLoader().parse(sr, STShape.type, options);
        }
        
        public static STShape parse(final Node node) throws XmlException {
            return (STShape)getTypeLoader().parse(node, STShape.type, null);
        }
        
        public static STShape parse(final Node node, final XmlOptions options) throws XmlException {
            return (STShape)getTypeLoader().parse(node, STShape.type, options);
        }
        
        private Factory() {
        }
    }
}
