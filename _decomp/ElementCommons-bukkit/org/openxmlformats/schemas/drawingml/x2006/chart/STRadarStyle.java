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

public interface STRadarStyle extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stradarstyle3dc1type");
    public static final Enum STANDARD = Enum.forString("standard");
    public static final Enum MARKER = Enum.forString("marker");
    public static final Enum FILLED = Enum.forString("filled");
    public static final int INT_STANDARD = 1;
    public static final int INT_MARKER = 2;
    public static final int INT_FILLED = 3;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_STANDARD = 1;
        static final int INT_MARKER = 2;
        static final int INT_FILLED = 3;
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
            table = new Table(new Enum[] { new Enum("standard", 1), new Enum("marker", 2), new Enum("filled", 3) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STRadarStyle newValue(final Object obj) {
            return (STRadarStyle)STRadarStyle.type.newValue(obj);
        }
        
        public static STRadarStyle newInstance() {
            return (STRadarStyle)getTypeLoader().newInstance(STRadarStyle.type, null);
        }
        
        public static STRadarStyle newInstance(final XmlOptions options) {
            return (STRadarStyle)getTypeLoader().newInstance(STRadarStyle.type, options);
        }
        
        public static STRadarStyle parse(final String xmlAsString) throws XmlException {
            return (STRadarStyle)getTypeLoader().parse(xmlAsString, STRadarStyle.type, null);
        }
        
        public static STRadarStyle parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STRadarStyle)getTypeLoader().parse(xmlAsString, STRadarStyle.type, options);
        }
        
        public static STRadarStyle parse(final File file) throws XmlException, IOException {
            return (STRadarStyle)getTypeLoader().parse(file, STRadarStyle.type, null);
        }
        
        public static STRadarStyle parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STRadarStyle)getTypeLoader().parse(file, STRadarStyle.type, options);
        }
        
        public static STRadarStyle parse(final URL u) throws XmlException, IOException {
            return (STRadarStyle)getTypeLoader().parse(u, STRadarStyle.type, null);
        }
        
        public static STRadarStyle parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STRadarStyle)getTypeLoader().parse(u, STRadarStyle.type, options);
        }
        
        public static STRadarStyle parse(final InputStream is) throws XmlException, IOException {
            return (STRadarStyle)getTypeLoader().parse(is, STRadarStyle.type, null);
        }
        
        public static STRadarStyle parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STRadarStyle)getTypeLoader().parse(is, STRadarStyle.type, options);
        }
        
        public static STRadarStyle parse(final Reader r) throws XmlException, IOException {
            return (STRadarStyle)getTypeLoader().parse(r, STRadarStyle.type, null);
        }
        
        public static STRadarStyle parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STRadarStyle)getTypeLoader().parse(r, STRadarStyle.type, options);
        }
        
        public static STRadarStyle parse(final XMLStreamReader sr) throws XmlException {
            return (STRadarStyle)getTypeLoader().parse(sr, STRadarStyle.type, null);
        }
        
        public static STRadarStyle parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STRadarStyle)getTypeLoader().parse(sr, STRadarStyle.type, options);
        }
        
        public static STRadarStyle parse(final Node node) throws XmlException {
            return (STRadarStyle)getTypeLoader().parse(node, STRadarStyle.type, null);
        }
        
        public static STRadarStyle parse(final Node node, final XmlOptions options) throws XmlException {
            return (STRadarStyle)getTypeLoader().parse(node, STRadarStyle.type, options);
        }
        
        private Factory() {
        }
    }
}
