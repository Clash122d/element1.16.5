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

public interface STStrokeJoinStyle extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ststrokejoinstyle3c13type");
    public static final Enum ROUND = Enum.forString("round");
    public static final Enum BEVEL = Enum.forString("bevel");
    public static final Enum MITER = Enum.forString("miter");
    public static final int INT_ROUND = 1;
    public static final int INT_BEVEL = 2;
    public static final int INT_MITER = 3;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_ROUND = 1;
        static final int INT_BEVEL = 2;
        static final int INT_MITER = 3;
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
            table = new Table(new Enum[] { new Enum("round", 1), new Enum("bevel", 2), new Enum("miter", 3) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STStrokeJoinStyle newValue(final Object obj) {
            return (STStrokeJoinStyle)STStrokeJoinStyle.type.newValue(obj);
        }
        
        public static STStrokeJoinStyle newInstance() {
            return (STStrokeJoinStyle)getTypeLoader().newInstance(STStrokeJoinStyle.type, null);
        }
        
        public static STStrokeJoinStyle newInstance(final XmlOptions options) {
            return (STStrokeJoinStyle)getTypeLoader().newInstance(STStrokeJoinStyle.type, options);
        }
        
        public static STStrokeJoinStyle parse(final String xmlAsString) throws XmlException {
            return (STStrokeJoinStyle)getTypeLoader().parse(xmlAsString, STStrokeJoinStyle.type, null);
        }
        
        public static STStrokeJoinStyle parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STStrokeJoinStyle)getTypeLoader().parse(xmlAsString, STStrokeJoinStyle.type, options);
        }
        
        public static STStrokeJoinStyle parse(final File file) throws XmlException, IOException {
            return (STStrokeJoinStyle)getTypeLoader().parse(file, STStrokeJoinStyle.type, null);
        }
        
        public static STStrokeJoinStyle parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STStrokeJoinStyle)getTypeLoader().parse(file, STStrokeJoinStyle.type, options);
        }
        
        public static STStrokeJoinStyle parse(final URL u) throws XmlException, IOException {
            return (STStrokeJoinStyle)getTypeLoader().parse(u, STStrokeJoinStyle.type, null);
        }
        
        public static STStrokeJoinStyle parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STStrokeJoinStyle)getTypeLoader().parse(u, STStrokeJoinStyle.type, options);
        }
        
        public static STStrokeJoinStyle parse(final InputStream is) throws XmlException, IOException {
            return (STStrokeJoinStyle)getTypeLoader().parse(is, STStrokeJoinStyle.type, null);
        }
        
        public static STStrokeJoinStyle parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STStrokeJoinStyle)getTypeLoader().parse(is, STStrokeJoinStyle.type, options);
        }
        
        public static STStrokeJoinStyle parse(final Reader r) throws XmlException, IOException {
            return (STStrokeJoinStyle)getTypeLoader().parse(r, STStrokeJoinStyle.type, null);
        }
        
        public static STStrokeJoinStyle parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STStrokeJoinStyle)getTypeLoader().parse(r, STStrokeJoinStyle.type, options);
        }
        
        public static STStrokeJoinStyle parse(final XMLStreamReader sr) throws XmlException {
            return (STStrokeJoinStyle)getTypeLoader().parse(sr, STStrokeJoinStyle.type, null);
        }
        
        public static STStrokeJoinStyle parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STStrokeJoinStyle)getTypeLoader().parse(sr, STStrokeJoinStyle.type, options);
        }
        
        public static STStrokeJoinStyle parse(final Node node) throws XmlException {
            return (STStrokeJoinStyle)getTypeLoader().parse(node, STStrokeJoinStyle.type, null);
        }
        
        public static STStrokeJoinStyle parse(final Node node, final XmlOptions options) throws XmlException {
            return (STStrokeJoinStyle)getTypeLoader().parse(node, STStrokeJoinStyle.type, options);
        }
        
        private Factory() {
        }
    }
}
