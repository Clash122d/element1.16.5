// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main;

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
import org.apache.xmlbeans.XmlToken;

public interface STTextStrikeType extends XmlToken
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("sttextstriketype4744type");
    public static final Enum NO_STRIKE = Enum.forString("noStrike");
    public static final Enum SNG_STRIKE = Enum.forString("sngStrike");
    public static final Enum DBL_STRIKE = Enum.forString("dblStrike");
    public static final int INT_NO_STRIKE = 1;
    public static final int INT_SNG_STRIKE = 2;
    public static final int INT_DBL_STRIKE = 3;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_NO_STRIKE = 1;
        static final int INT_SNG_STRIKE = 2;
        static final int INT_DBL_STRIKE = 3;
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
            table = new Table(new Enum[] { new Enum("noStrike", 1), new Enum("sngStrike", 2), new Enum("dblStrike", 3) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STTextStrikeType newValue(final Object obj) {
            return (STTextStrikeType)STTextStrikeType.type.newValue(obj);
        }
        
        public static STTextStrikeType newInstance() {
            return (STTextStrikeType)getTypeLoader().newInstance(STTextStrikeType.type, null);
        }
        
        public static STTextStrikeType newInstance(final XmlOptions options) {
            return (STTextStrikeType)getTypeLoader().newInstance(STTextStrikeType.type, options);
        }
        
        public static STTextStrikeType parse(final String xmlAsString) throws XmlException {
            return (STTextStrikeType)getTypeLoader().parse(xmlAsString, STTextStrikeType.type, null);
        }
        
        public static STTextStrikeType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STTextStrikeType)getTypeLoader().parse(xmlAsString, STTextStrikeType.type, options);
        }
        
        public static STTextStrikeType parse(final File file) throws XmlException, IOException {
            return (STTextStrikeType)getTypeLoader().parse(file, STTextStrikeType.type, null);
        }
        
        public static STTextStrikeType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STTextStrikeType)getTypeLoader().parse(file, STTextStrikeType.type, options);
        }
        
        public static STTextStrikeType parse(final URL u) throws XmlException, IOException {
            return (STTextStrikeType)getTypeLoader().parse(u, STTextStrikeType.type, null);
        }
        
        public static STTextStrikeType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STTextStrikeType)getTypeLoader().parse(u, STTextStrikeType.type, options);
        }
        
        public static STTextStrikeType parse(final InputStream is) throws XmlException, IOException {
            return (STTextStrikeType)getTypeLoader().parse(is, STTextStrikeType.type, null);
        }
        
        public static STTextStrikeType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STTextStrikeType)getTypeLoader().parse(is, STTextStrikeType.type, options);
        }
        
        public static STTextStrikeType parse(final Reader r) throws XmlException, IOException {
            return (STTextStrikeType)getTypeLoader().parse(r, STTextStrikeType.type, null);
        }
        
        public static STTextStrikeType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STTextStrikeType)getTypeLoader().parse(r, STTextStrikeType.type, options);
        }
        
        public static STTextStrikeType parse(final XMLStreamReader sr) throws XmlException {
            return (STTextStrikeType)getTypeLoader().parse(sr, STTextStrikeType.type, null);
        }
        
        public static STTextStrikeType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STTextStrikeType)getTypeLoader().parse(sr, STTextStrikeType.type, options);
        }
        
        public static STTextStrikeType parse(final Node node) throws XmlException {
            return (STTextStrikeType)getTypeLoader().parse(node, STTextStrikeType.type, null);
        }
        
        public static STTextStrikeType parse(final Node node, final XmlOptions options) throws XmlException {
            return (STTextStrikeType)getTypeLoader().parse(node, STTextStrikeType.type, options);
        }
        
        private Factory() {
        }
    }
}
