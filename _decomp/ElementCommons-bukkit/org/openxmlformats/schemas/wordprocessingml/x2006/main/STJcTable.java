// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main;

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

public interface STJcTable extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stjctable2eadtype");
    public static final Enum CENTER = Enum.forString("center");
    public static final Enum END = Enum.forString("end");
    public static final Enum LEFT = Enum.forString("left");
    public static final Enum RIGHT = Enum.forString("right");
    public static final Enum START = Enum.forString("start");
    public static final int INT_CENTER = 1;
    public static final int INT_END = 2;
    public static final int INT_LEFT = 3;
    public static final int INT_RIGHT = 4;
    public static final int INT_START = 5;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_CENTER = 1;
        static final int INT_END = 2;
        static final int INT_LEFT = 3;
        static final int INT_RIGHT = 4;
        static final int INT_START = 5;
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
            table = new Table(new Enum[] { new Enum("center", 1), new Enum("end", 2), new Enum("left", 3), new Enum("right", 4), new Enum("start", 5) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STJcTable newValue(final Object obj) {
            return (STJcTable)STJcTable.type.newValue(obj);
        }
        
        public static STJcTable newInstance() {
            return (STJcTable)getTypeLoader().newInstance(STJcTable.type, null);
        }
        
        public static STJcTable newInstance(final XmlOptions options) {
            return (STJcTable)getTypeLoader().newInstance(STJcTable.type, options);
        }
        
        public static STJcTable parse(final String xmlAsString) throws XmlException {
            return (STJcTable)getTypeLoader().parse(xmlAsString, STJcTable.type, null);
        }
        
        public static STJcTable parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STJcTable)getTypeLoader().parse(xmlAsString, STJcTable.type, options);
        }
        
        public static STJcTable parse(final File file) throws XmlException, IOException {
            return (STJcTable)getTypeLoader().parse(file, STJcTable.type, null);
        }
        
        public static STJcTable parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STJcTable)getTypeLoader().parse(file, STJcTable.type, options);
        }
        
        public static STJcTable parse(final URL u) throws XmlException, IOException {
            return (STJcTable)getTypeLoader().parse(u, STJcTable.type, null);
        }
        
        public static STJcTable parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STJcTable)getTypeLoader().parse(u, STJcTable.type, options);
        }
        
        public static STJcTable parse(final InputStream is) throws XmlException, IOException {
            return (STJcTable)getTypeLoader().parse(is, STJcTable.type, null);
        }
        
        public static STJcTable parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STJcTable)getTypeLoader().parse(is, STJcTable.type, options);
        }
        
        public static STJcTable parse(final Reader r) throws XmlException, IOException {
            return (STJcTable)getTypeLoader().parse(r, STJcTable.type, null);
        }
        
        public static STJcTable parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STJcTable)getTypeLoader().parse(r, STJcTable.type, options);
        }
        
        public static STJcTable parse(final XMLStreamReader sr) throws XmlException {
            return (STJcTable)getTypeLoader().parse(sr, STJcTable.type, null);
        }
        
        public static STJcTable parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STJcTable)getTypeLoader().parse(sr, STJcTable.type, options);
        }
        
        public static STJcTable parse(final Node node) throws XmlException {
            return (STJcTable)getTypeLoader().parse(node, STJcTable.type, null);
        }
        
        public static STJcTable parse(final Node node, final XmlOptions options) throws XmlException {
            return (STJcTable)getTypeLoader().parse(node, STJcTable.type, options);
        }
        
        private Factory() {
        }
    }
}
