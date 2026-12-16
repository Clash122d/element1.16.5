// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main;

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

public interface STHorizontalAlignment extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("sthorizontalalignmentf92etype");
    public static final Enum GENERAL = Enum.forString("general");
    public static final Enum LEFT = Enum.forString("left");
    public static final Enum CENTER = Enum.forString("center");
    public static final Enum RIGHT = Enum.forString("right");
    public static final Enum FILL = Enum.forString("fill");
    public static final Enum JUSTIFY = Enum.forString("justify");
    public static final Enum CENTER_CONTINUOUS = Enum.forString("centerContinuous");
    public static final Enum DISTRIBUTED = Enum.forString("distributed");
    public static final int INT_GENERAL = 1;
    public static final int INT_LEFT = 2;
    public static final int INT_CENTER = 3;
    public static final int INT_RIGHT = 4;
    public static final int INT_FILL = 5;
    public static final int INT_JUSTIFY = 6;
    public static final int INT_CENTER_CONTINUOUS = 7;
    public static final int INT_DISTRIBUTED = 8;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_GENERAL = 1;
        static final int INT_LEFT = 2;
        static final int INT_CENTER = 3;
        static final int INT_RIGHT = 4;
        static final int INT_FILL = 5;
        static final int INT_JUSTIFY = 6;
        static final int INT_CENTER_CONTINUOUS = 7;
        static final int INT_DISTRIBUTED = 8;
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
            table = new Table(new Enum[] { new Enum("general", 1), new Enum("left", 2), new Enum("center", 3), new Enum("right", 4), new Enum("fill", 5), new Enum("justify", 6), new Enum("centerContinuous", 7), new Enum("distributed", 8) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STHorizontalAlignment newValue(final Object obj) {
            return (STHorizontalAlignment)STHorizontalAlignment.type.newValue(obj);
        }
        
        public static STHorizontalAlignment newInstance() {
            return (STHorizontalAlignment)getTypeLoader().newInstance(STHorizontalAlignment.type, null);
        }
        
        public static STHorizontalAlignment newInstance(final XmlOptions options) {
            return (STHorizontalAlignment)getTypeLoader().newInstance(STHorizontalAlignment.type, options);
        }
        
        public static STHorizontalAlignment parse(final String xmlAsString) throws XmlException {
            return (STHorizontalAlignment)getTypeLoader().parse(xmlAsString, STHorizontalAlignment.type, null);
        }
        
        public static STHorizontalAlignment parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STHorizontalAlignment)getTypeLoader().parse(xmlAsString, STHorizontalAlignment.type, options);
        }
        
        public static STHorizontalAlignment parse(final File file) throws XmlException, IOException {
            return (STHorizontalAlignment)getTypeLoader().parse(file, STHorizontalAlignment.type, null);
        }
        
        public static STHorizontalAlignment parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STHorizontalAlignment)getTypeLoader().parse(file, STHorizontalAlignment.type, options);
        }
        
        public static STHorizontalAlignment parse(final URL u) throws XmlException, IOException {
            return (STHorizontalAlignment)getTypeLoader().parse(u, STHorizontalAlignment.type, null);
        }
        
        public static STHorizontalAlignment parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STHorizontalAlignment)getTypeLoader().parse(u, STHorizontalAlignment.type, options);
        }
        
        public static STHorizontalAlignment parse(final InputStream is) throws XmlException, IOException {
            return (STHorizontalAlignment)getTypeLoader().parse(is, STHorizontalAlignment.type, null);
        }
        
        public static STHorizontalAlignment parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STHorizontalAlignment)getTypeLoader().parse(is, STHorizontalAlignment.type, options);
        }
        
        public static STHorizontalAlignment parse(final Reader r) throws XmlException, IOException {
            return (STHorizontalAlignment)getTypeLoader().parse(r, STHorizontalAlignment.type, null);
        }
        
        public static STHorizontalAlignment parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STHorizontalAlignment)getTypeLoader().parse(r, STHorizontalAlignment.type, options);
        }
        
        public static STHorizontalAlignment parse(final XMLStreamReader sr) throws XmlException {
            return (STHorizontalAlignment)getTypeLoader().parse(sr, STHorizontalAlignment.type, null);
        }
        
        public static STHorizontalAlignment parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STHorizontalAlignment)getTypeLoader().parse(sr, STHorizontalAlignment.type, options);
        }
        
        public static STHorizontalAlignment parse(final Node node) throws XmlException {
            return (STHorizontalAlignment)getTypeLoader().parse(node, STHorizontalAlignment.type, null);
        }
        
        public static STHorizontalAlignment parse(final Node node, final XmlOptions options) throws XmlException {
            return (STHorizontalAlignment)getTypeLoader().parse(node, STHorizontalAlignment.type, options);
        }
        
        private Factory() {
        }
    }
}
