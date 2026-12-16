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

public interface STSheetState extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stsheetstate158btype");
    public static final Enum VISIBLE = Enum.forString("visible");
    public static final Enum HIDDEN = Enum.forString("hidden");
    public static final Enum VERY_HIDDEN = Enum.forString("veryHidden");
    public static final int INT_VISIBLE = 1;
    public static final int INT_HIDDEN = 2;
    public static final int INT_VERY_HIDDEN = 3;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_VISIBLE = 1;
        static final int INT_HIDDEN = 2;
        static final int INT_VERY_HIDDEN = 3;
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
            table = new Table(new Enum[] { new Enum("visible", 1), new Enum("hidden", 2), new Enum("veryHidden", 3) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STSheetState newValue(final Object obj) {
            return (STSheetState)STSheetState.type.newValue(obj);
        }
        
        public static STSheetState newInstance() {
            return (STSheetState)getTypeLoader().newInstance(STSheetState.type, null);
        }
        
        public static STSheetState newInstance(final XmlOptions options) {
            return (STSheetState)getTypeLoader().newInstance(STSheetState.type, options);
        }
        
        public static STSheetState parse(final String xmlAsString) throws XmlException {
            return (STSheetState)getTypeLoader().parse(xmlAsString, STSheetState.type, null);
        }
        
        public static STSheetState parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STSheetState)getTypeLoader().parse(xmlAsString, STSheetState.type, options);
        }
        
        public static STSheetState parse(final File file) throws XmlException, IOException {
            return (STSheetState)getTypeLoader().parse(file, STSheetState.type, null);
        }
        
        public static STSheetState parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STSheetState)getTypeLoader().parse(file, STSheetState.type, options);
        }
        
        public static STSheetState parse(final URL u) throws XmlException, IOException {
            return (STSheetState)getTypeLoader().parse(u, STSheetState.type, null);
        }
        
        public static STSheetState parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STSheetState)getTypeLoader().parse(u, STSheetState.type, options);
        }
        
        public static STSheetState parse(final InputStream is) throws XmlException, IOException {
            return (STSheetState)getTypeLoader().parse(is, STSheetState.type, null);
        }
        
        public static STSheetState parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STSheetState)getTypeLoader().parse(is, STSheetState.type, options);
        }
        
        public static STSheetState parse(final Reader r) throws XmlException, IOException {
            return (STSheetState)getTypeLoader().parse(r, STSheetState.type, null);
        }
        
        public static STSheetState parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STSheetState)getTypeLoader().parse(r, STSheetState.type, options);
        }
        
        public static STSheetState parse(final XMLStreamReader sr) throws XmlException {
            return (STSheetState)getTypeLoader().parse(sr, STSheetState.type, null);
        }
        
        public static STSheetState parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STSheetState)getTypeLoader().parse(sr, STSheetState.type, options);
        }
        
        public static STSheetState parse(final Node node) throws XmlException {
            return (STSheetState)getTypeLoader().parse(node, STSheetState.type, null);
        }
        
        public static STSheetState parse(final Node node, final XmlOptions options) throws XmlException {
            return (STSheetState)getTypeLoader().parse(node, STSheetState.type, options);
        }
        
        private Factory() {
        }
    }
}
