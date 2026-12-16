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

public interface STDataValidationErrorStyle extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stdatavalidationerrorstyleca85type");
    public static final Enum STOP = Enum.forString("stop");
    public static final Enum WARNING = Enum.forString("warning");
    public static final Enum INFORMATION = Enum.forString("information");
    public static final int INT_STOP = 1;
    public static final int INT_WARNING = 2;
    public static final int INT_INFORMATION = 3;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_STOP = 1;
        static final int INT_WARNING = 2;
        static final int INT_INFORMATION = 3;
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
            table = new Table(new Enum[] { new Enum("stop", 1), new Enum("warning", 2), new Enum("information", 3) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STDataValidationErrorStyle newValue(final Object obj) {
            return (STDataValidationErrorStyle)STDataValidationErrorStyle.type.newValue(obj);
        }
        
        public static STDataValidationErrorStyle newInstance() {
            return (STDataValidationErrorStyle)getTypeLoader().newInstance(STDataValidationErrorStyle.type, null);
        }
        
        public static STDataValidationErrorStyle newInstance(final XmlOptions options) {
            return (STDataValidationErrorStyle)getTypeLoader().newInstance(STDataValidationErrorStyle.type, options);
        }
        
        public static STDataValidationErrorStyle parse(final String xmlAsString) throws XmlException {
            return (STDataValidationErrorStyle)getTypeLoader().parse(xmlAsString, STDataValidationErrorStyle.type, null);
        }
        
        public static STDataValidationErrorStyle parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STDataValidationErrorStyle)getTypeLoader().parse(xmlAsString, STDataValidationErrorStyle.type, options);
        }
        
        public static STDataValidationErrorStyle parse(final File file) throws XmlException, IOException {
            return (STDataValidationErrorStyle)getTypeLoader().parse(file, STDataValidationErrorStyle.type, null);
        }
        
        public static STDataValidationErrorStyle parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STDataValidationErrorStyle)getTypeLoader().parse(file, STDataValidationErrorStyle.type, options);
        }
        
        public static STDataValidationErrorStyle parse(final URL u) throws XmlException, IOException {
            return (STDataValidationErrorStyle)getTypeLoader().parse(u, STDataValidationErrorStyle.type, null);
        }
        
        public static STDataValidationErrorStyle parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STDataValidationErrorStyle)getTypeLoader().parse(u, STDataValidationErrorStyle.type, options);
        }
        
        public static STDataValidationErrorStyle parse(final InputStream is) throws XmlException, IOException {
            return (STDataValidationErrorStyle)getTypeLoader().parse(is, STDataValidationErrorStyle.type, null);
        }
        
        public static STDataValidationErrorStyle parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STDataValidationErrorStyle)getTypeLoader().parse(is, STDataValidationErrorStyle.type, options);
        }
        
        public static STDataValidationErrorStyle parse(final Reader r) throws XmlException, IOException {
            return (STDataValidationErrorStyle)getTypeLoader().parse(r, STDataValidationErrorStyle.type, null);
        }
        
        public static STDataValidationErrorStyle parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STDataValidationErrorStyle)getTypeLoader().parse(r, STDataValidationErrorStyle.type, options);
        }
        
        public static STDataValidationErrorStyle parse(final XMLStreamReader sr) throws XmlException {
            return (STDataValidationErrorStyle)getTypeLoader().parse(sr, STDataValidationErrorStyle.type, null);
        }
        
        public static STDataValidationErrorStyle parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STDataValidationErrorStyle)getTypeLoader().parse(sr, STDataValidationErrorStyle.type, options);
        }
        
        public static STDataValidationErrorStyle parse(final Node node) throws XmlException {
            return (STDataValidationErrorStyle)getTypeLoader().parse(node, STDataValidationErrorStyle.type, null);
        }
        
        public static STDataValidationErrorStyle parse(final Node node, final XmlOptions options) throws XmlException {
            return (STDataValidationErrorStyle)getTypeLoader().parse(node, STDataValidationErrorStyle.type, options);
        }
        
        private Factory() {
        }
    }
}
