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

public interface STMarkerStyle extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stmarkerstyle177ftype");
    public static final Enum CIRCLE = Enum.forString("circle");
    public static final Enum DASH = Enum.forString("dash");
    public static final Enum DIAMOND = Enum.forString("diamond");
    public static final Enum DOT = Enum.forString("dot");
    public static final Enum NONE = Enum.forString("none");
    public static final Enum PICTURE = Enum.forString("picture");
    public static final Enum PLUS = Enum.forString("plus");
    public static final Enum SQUARE = Enum.forString("square");
    public static final Enum STAR = Enum.forString("star");
    public static final Enum TRIANGLE = Enum.forString("triangle");
    public static final Enum X = Enum.forString("x");
    public static final Enum AUTO = Enum.forString("auto");
    public static final int INT_CIRCLE = 1;
    public static final int INT_DASH = 2;
    public static final int INT_DIAMOND = 3;
    public static final int INT_DOT = 4;
    public static final int INT_NONE = 5;
    public static final int INT_PICTURE = 6;
    public static final int INT_PLUS = 7;
    public static final int INT_SQUARE = 8;
    public static final int INT_STAR = 9;
    public static final int INT_TRIANGLE = 10;
    public static final int INT_X = 11;
    public static final int INT_AUTO = 12;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_CIRCLE = 1;
        static final int INT_DASH = 2;
        static final int INT_DIAMOND = 3;
        static final int INT_DOT = 4;
        static final int INT_NONE = 5;
        static final int INT_PICTURE = 6;
        static final int INT_PLUS = 7;
        static final int INT_SQUARE = 8;
        static final int INT_STAR = 9;
        static final int INT_TRIANGLE = 10;
        static final int INT_X = 11;
        static final int INT_AUTO = 12;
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
            table = new Table(new Enum[] { new Enum("circle", 1), new Enum("dash", 2), new Enum("diamond", 3), new Enum("dot", 4), new Enum("none", 5), new Enum("picture", 6), new Enum("plus", 7), new Enum("square", 8), new Enum("star", 9), new Enum("triangle", 10), new Enum("x", 11), new Enum("auto", 12) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STMarkerStyle newValue(final Object obj) {
            return (STMarkerStyle)STMarkerStyle.type.newValue(obj);
        }
        
        public static STMarkerStyle newInstance() {
            return (STMarkerStyle)getTypeLoader().newInstance(STMarkerStyle.type, null);
        }
        
        public static STMarkerStyle newInstance(final XmlOptions options) {
            return (STMarkerStyle)getTypeLoader().newInstance(STMarkerStyle.type, options);
        }
        
        public static STMarkerStyle parse(final String xmlAsString) throws XmlException {
            return (STMarkerStyle)getTypeLoader().parse(xmlAsString, STMarkerStyle.type, null);
        }
        
        public static STMarkerStyle parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STMarkerStyle)getTypeLoader().parse(xmlAsString, STMarkerStyle.type, options);
        }
        
        public static STMarkerStyle parse(final File file) throws XmlException, IOException {
            return (STMarkerStyle)getTypeLoader().parse(file, STMarkerStyle.type, null);
        }
        
        public static STMarkerStyle parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STMarkerStyle)getTypeLoader().parse(file, STMarkerStyle.type, options);
        }
        
        public static STMarkerStyle parse(final URL u) throws XmlException, IOException {
            return (STMarkerStyle)getTypeLoader().parse(u, STMarkerStyle.type, null);
        }
        
        public static STMarkerStyle parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STMarkerStyle)getTypeLoader().parse(u, STMarkerStyle.type, options);
        }
        
        public static STMarkerStyle parse(final InputStream is) throws XmlException, IOException {
            return (STMarkerStyle)getTypeLoader().parse(is, STMarkerStyle.type, null);
        }
        
        public static STMarkerStyle parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STMarkerStyle)getTypeLoader().parse(is, STMarkerStyle.type, options);
        }
        
        public static STMarkerStyle parse(final Reader r) throws XmlException, IOException {
            return (STMarkerStyle)getTypeLoader().parse(r, STMarkerStyle.type, null);
        }
        
        public static STMarkerStyle parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STMarkerStyle)getTypeLoader().parse(r, STMarkerStyle.type, options);
        }
        
        public static STMarkerStyle parse(final XMLStreamReader sr) throws XmlException {
            return (STMarkerStyle)getTypeLoader().parse(sr, STMarkerStyle.type, null);
        }
        
        public static STMarkerStyle parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STMarkerStyle)getTypeLoader().parse(sr, STMarkerStyle.type, options);
        }
        
        public static STMarkerStyle parse(final Node node) throws XmlException {
            return (STMarkerStyle)getTypeLoader().parse(node, STMarkerStyle.type, null);
        }
        
        public static STMarkerStyle parse(final Node node, final XmlOptions options) throws XmlException {
            return (STMarkerStyle)getTypeLoader().parse(node, STMarkerStyle.type, options);
        }
        
        private Factory() {
        }
    }
}
