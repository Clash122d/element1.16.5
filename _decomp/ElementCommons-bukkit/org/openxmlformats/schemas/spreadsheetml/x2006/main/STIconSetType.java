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

public interface STIconSetType extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("sticonsettype6112type");
    public static final Enum X_3_ARROWS = Enum.forString("3Arrows");
    public static final Enum X_3_ARROWS_GRAY = Enum.forString("3ArrowsGray");
    public static final Enum X_3_FLAGS = Enum.forString("3Flags");
    public static final Enum X_3_TRAFFIC_LIGHTS_1 = Enum.forString("3TrafficLights1");
    public static final Enum X_3_TRAFFIC_LIGHTS_2 = Enum.forString("3TrafficLights2");
    public static final Enum X_3_SIGNS = Enum.forString("3Signs");
    public static final Enum X_3_SYMBOLS = Enum.forString("3Symbols");
    public static final Enum X_3_SYMBOLS_2 = Enum.forString("3Symbols2");
    public static final Enum X_4_ARROWS = Enum.forString("4Arrows");
    public static final Enum X_4_ARROWS_GRAY = Enum.forString("4ArrowsGray");
    public static final Enum X_4_RED_TO_BLACK = Enum.forString("4RedToBlack");
    public static final Enum X_4_RATING = Enum.forString("4Rating");
    public static final Enum X_4_TRAFFIC_LIGHTS = Enum.forString("4TrafficLights");
    public static final Enum X_5_ARROWS = Enum.forString("5Arrows");
    public static final Enum X_5_ARROWS_GRAY = Enum.forString("5ArrowsGray");
    public static final Enum X_5_RATING = Enum.forString("5Rating");
    public static final Enum X_5_QUARTERS = Enum.forString("5Quarters");
    public static final int INT_X_3_ARROWS = 1;
    public static final int INT_X_3_ARROWS_GRAY = 2;
    public static final int INT_X_3_FLAGS = 3;
    public static final int INT_X_3_TRAFFIC_LIGHTS_1 = 4;
    public static final int INT_X_3_TRAFFIC_LIGHTS_2 = 5;
    public static final int INT_X_3_SIGNS = 6;
    public static final int INT_X_3_SYMBOLS = 7;
    public static final int INT_X_3_SYMBOLS_2 = 8;
    public static final int INT_X_4_ARROWS = 9;
    public static final int INT_X_4_ARROWS_GRAY = 10;
    public static final int INT_X_4_RED_TO_BLACK = 11;
    public static final int INT_X_4_RATING = 12;
    public static final int INT_X_4_TRAFFIC_LIGHTS = 13;
    public static final int INT_X_5_ARROWS = 14;
    public static final int INT_X_5_ARROWS_GRAY = 15;
    public static final int INT_X_5_RATING = 16;
    public static final int INT_X_5_QUARTERS = 17;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_X_3_ARROWS = 1;
        static final int INT_X_3_ARROWS_GRAY = 2;
        static final int INT_X_3_FLAGS = 3;
        static final int INT_X_3_TRAFFIC_LIGHTS_1 = 4;
        static final int INT_X_3_TRAFFIC_LIGHTS_2 = 5;
        static final int INT_X_3_SIGNS = 6;
        static final int INT_X_3_SYMBOLS = 7;
        static final int INT_X_3_SYMBOLS_2 = 8;
        static final int INT_X_4_ARROWS = 9;
        static final int INT_X_4_ARROWS_GRAY = 10;
        static final int INT_X_4_RED_TO_BLACK = 11;
        static final int INT_X_4_RATING = 12;
        static final int INT_X_4_TRAFFIC_LIGHTS = 13;
        static final int INT_X_5_ARROWS = 14;
        static final int INT_X_5_ARROWS_GRAY = 15;
        static final int INT_X_5_RATING = 16;
        static final int INT_X_5_QUARTERS = 17;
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
            table = new Table(new Enum[] { new Enum("3Arrows", 1), new Enum("3ArrowsGray", 2), new Enum("3Flags", 3), new Enum("3TrafficLights1", 4), new Enum("3TrafficLights2", 5), new Enum("3Signs", 6), new Enum("3Symbols", 7), new Enum("3Symbols2", 8), new Enum("4Arrows", 9), new Enum("4ArrowsGray", 10), new Enum("4RedToBlack", 11), new Enum("4Rating", 12), new Enum("4TrafficLights", 13), new Enum("5Arrows", 14), new Enum("5ArrowsGray", 15), new Enum("5Rating", 16), new Enum("5Quarters", 17) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STIconSetType newValue(final Object obj) {
            return (STIconSetType)STIconSetType.type.newValue(obj);
        }
        
        public static STIconSetType newInstance() {
            return (STIconSetType)getTypeLoader().newInstance(STIconSetType.type, null);
        }
        
        public static STIconSetType newInstance(final XmlOptions options) {
            return (STIconSetType)getTypeLoader().newInstance(STIconSetType.type, options);
        }
        
        public static STIconSetType parse(final String xmlAsString) throws XmlException {
            return (STIconSetType)getTypeLoader().parse(xmlAsString, STIconSetType.type, null);
        }
        
        public static STIconSetType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STIconSetType)getTypeLoader().parse(xmlAsString, STIconSetType.type, options);
        }
        
        public static STIconSetType parse(final File file) throws XmlException, IOException {
            return (STIconSetType)getTypeLoader().parse(file, STIconSetType.type, null);
        }
        
        public static STIconSetType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STIconSetType)getTypeLoader().parse(file, STIconSetType.type, options);
        }
        
        public static STIconSetType parse(final URL u) throws XmlException, IOException {
            return (STIconSetType)getTypeLoader().parse(u, STIconSetType.type, null);
        }
        
        public static STIconSetType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STIconSetType)getTypeLoader().parse(u, STIconSetType.type, options);
        }
        
        public static STIconSetType parse(final InputStream is) throws XmlException, IOException {
            return (STIconSetType)getTypeLoader().parse(is, STIconSetType.type, null);
        }
        
        public static STIconSetType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STIconSetType)getTypeLoader().parse(is, STIconSetType.type, options);
        }
        
        public static STIconSetType parse(final Reader r) throws XmlException, IOException {
            return (STIconSetType)getTypeLoader().parse(r, STIconSetType.type, null);
        }
        
        public static STIconSetType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STIconSetType)getTypeLoader().parse(r, STIconSetType.type, options);
        }
        
        public static STIconSetType parse(final XMLStreamReader sr) throws XmlException {
            return (STIconSetType)getTypeLoader().parse(sr, STIconSetType.type, null);
        }
        
        public static STIconSetType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STIconSetType)getTypeLoader().parse(sr, STIconSetType.type, options);
        }
        
        public static STIconSetType parse(final Node node) throws XmlException {
            return (STIconSetType)getTypeLoader().parse(node, STIconSetType.type, null);
        }
        
        public static STIconSetType parse(final Node node, final XmlOptions options) throws XmlException {
            return (STIconSetType)getTypeLoader().parse(node, STIconSetType.type, options);
        }
        
        private Factory() {
        }
    }
}
