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

public interface STDocProtect extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stdocprotect5801type");
    public static final Enum NONE = Enum.forString("none");
    public static final Enum READ_ONLY = Enum.forString("readOnly");
    public static final Enum COMMENTS = Enum.forString("comments");
    public static final Enum TRACKED_CHANGES = Enum.forString("trackedChanges");
    public static final Enum FORMS = Enum.forString("forms");
    public static final int INT_NONE = 1;
    public static final int INT_READ_ONLY = 2;
    public static final int INT_COMMENTS = 3;
    public static final int INT_TRACKED_CHANGES = 4;
    public static final int INT_FORMS = 5;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_NONE = 1;
        static final int INT_READ_ONLY = 2;
        static final int INT_COMMENTS = 3;
        static final int INT_TRACKED_CHANGES = 4;
        static final int INT_FORMS = 5;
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
            table = new Table(new Enum[] { new Enum("none", 1), new Enum("readOnly", 2), new Enum("comments", 3), new Enum("trackedChanges", 4), new Enum("forms", 5) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STDocProtect newValue(final Object obj) {
            return (STDocProtect)STDocProtect.type.newValue(obj);
        }
        
        public static STDocProtect newInstance() {
            return (STDocProtect)getTypeLoader().newInstance(STDocProtect.type, null);
        }
        
        public static STDocProtect newInstance(final XmlOptions options) {
            return (STDocProtect)getTypeLoader().newInstance(STDocProtect.type, options);
        }
        
        public static STDocProtect parse(final String xmlAsString) throws XmlException {
            return (STDocProtect)getTypeLoader().parse(xmlAsString, STDocProtect.type, null);
        }
        
        public static STDocProtect parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STDocProtect)getTypeLoader().parse(xmlAsString, STDocProtect.type, options);
        }
        
        public static STDocProtect parse(final File file) throws XmlException, IOException {
            return (STDocProtect)getTypeLoader().parse(file, STDocProtect.type, null);
        }
        
        public static STDocProtect parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STDocProtect)getTypeLoader().parse(file, STDocProtect.type, options);
        }
        
        public static STDocProtect parse(final URL u) throws XmlException, IOException {
            return (STDocProtect)getTypeLoader().parse(u, STDocProtect.type, null);
        }
        
        public static STDocProtect parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STDocProtect)getTypeLoader().parse(u, STDocProtect.type, options);
        }
        
        public static STDocProtect parse(final InputStream is) throws XmlException, IOException {
            return (STDocProtect)getTypeLoader().parse(is, STDocProtect.type, null);
        }
        
        public static STDocProtect parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STDocProtect)getTypeLoader().parse(is, STDocProtect.type, options);
        }
        
        public static STDocProtect parse(final Reader r) throws XmlException, IOException {
            return (STDocProtect)getTypeLoader().parse(r, STDocProtect.type, null);
        }
        
        public static STDocProtect parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STDocProtect)getTypeLoader().parse(r, STDocProtect.type, options);
        }
        
        public static STDocProtect parse(final XMLStreamReader sr) throws XmlException {
            return (STDocProtect)getTypeLoader().parse(sr, STDocProtect.type, null);
        }
        
        public static STDocProtect parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STDocProtect)getTypeLoader().parse(sr, STDocProtect.type, options);
        }
        
        public static STDocProtect parse(final Node node) throws XmlException {
            return (STDocProtect)getTypeLoader().parse(node, STDocProtect.type, null);
        }
        
        public static STDocProtect parse(final Node node, final XmlOptions options) throws XmlException {
            return (STDocProtect)getTypeLoader().parse(node, STDocProtect.type, options);
        }
        
        private Factory() {
        }
    }
}
