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

public interface STScatterStyle extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stscatterstyle9eb9type");
    public static final Enum NONE = Enum.forString("none");
    public static final Enum LINE = Enum.forString("line");
    public static final Enum LINE_MARKER = Enum.forString("lineMarker");
    public static final Enum MARKER = Enum.forString("marker");
    public static final Enum SMOOTH = Enum.forString("smooth");
    public static final Enum SMOOTH_MARKER = Enum.forString("smoothMarker");
    public static final int INT_NONE = 1;
    public static final int INT_LINE = 2;
    public static final int INT_LINE_MARKER = 3;
    public static final int INT_MARKER = 4;
    public static final int INT_SMOOTH = 5;
    public static final int INT_SMOOTH_MARKER = 6;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_NONE = 1;
        static final int INT_LINE = 2;
        static final int INT_LINE_MARKER = 3;
        static final int INT_MARKER = 4;
        static final int INT_SMOOTH = 5;
        static final int INT_SMOOTH_MARKER = 6;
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
            table = new Table(new Enum[] { new Enum("none", 1), new Enum("line", 2), new Enum("lineMarker", 3), new Enum("marker", 4), new Enum("smooth", 5), new Enum("smoothMarker", 6) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STScatterStyle newValue(final Object obj) {
            return (STScatterStyle)STScatterStyle.type.newValue(obj);
        }
        
        public static STScatterStyle newInstance() {
            return (STScatterStyle)getTypeLoader().newInstance(STScatterStyle.type, null);
        }
        
        public static STScatterStyle newInstance(final XmlOptions options) {
            return (STScatterStyle)getTypeLoader().newInstance(STScatterStyle.type, options);
        }
        
        public static STScatterStyle parse(final String xmlAsString) throws XmlException {
            return (STScatterStyle)getTypeLoader().parse(xmlAsString, STScatterStyle.type, null);
        }
        
        public static STScatterStyle parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STScatterStyle)getTypeLoader().parse(xmlAsString, STScatterStyle.type, options);
        }
        
        public static STScatterStyle parse(final File file) throws XmlException, IOException {
            return (STScatterStyle)getTypeLoader().parse(file, STScatterStyle.type, null);
        }
        
        public static STScatterStyle parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STScatterStyle)getTypeLoader().parse(file, STScatterStyle.type, options);
        }
        
        public static STScatterStyle parse(final URL u) throws XmlException, IOException {
            return (STScatterStyle)getTypeLoader().parse(u, STScatterStyle.type, null);
        }
        
        public static STScatterStyle parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STScatterStyle)getTypeLoader().parse(u, STScatterStyle.type, options);
        }
        
        public static STScatterStyle parse(final InputStream is) throws XmlException, IOException {
            return (STScatterStyle)getTypeLoader().parse(is, STScatterStyle.type, null);
        }
        
        public static STScatterStyle parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STScatterStyle)getTypeLoader().parse(is, STScatterStyle.type, options);
        }
        
        public static STScatterStyle parse(final Reader r) throws XmlException, IOException {
            return (STScatterStyle)getTypeLoader().parse(r, STScatterStyle.type, null);
        }
        
        public static STScatterStyle parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STScatterStyle)getTypeLoader().parse(r, STScatterStyle.type, options);
        }
        
        public static STScatterStyle parse(final XMLStreamReader sr) throws XmlException {
            return (STScatterStyle)getTypeLoader().parse(sr, STScatterStyle.type, null);
        }
        
        public static STScatterStyle parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STScatterStyle)getTypeLoader().parse(sr, STScatterStyle.type, options);
        }
        
        public static STScatterStyle parse(final Node node) throws XmlException {
            return (STScatterStyle)getTypeLoader().parse(node, STScatterStyle.type, null);
        }
        
        public static STScatterStyle parse(final Node node, final XmlOptions options) throws XmlException {
            return (STScatterStyle)getTypeLoader().parse(node, STScatterStyle.type, options);
        }
        
        private Factory() {
        }
    }
}
