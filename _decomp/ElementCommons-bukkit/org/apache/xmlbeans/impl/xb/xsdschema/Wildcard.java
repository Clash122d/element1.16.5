// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlbeans.impl.xb.xsdschema;

import org.w3c.dom.Node;
import javax.xml.stream.XMLStreamReader;
import java.io.Reader;
import java.io.InputStream;
import java.net.URL;
import java.io.IOException;
import java.io.File;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.metadata.system.sXMLSCHEMA.TypeSystemHolder;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.apache.xmlbeans.XmlNMTOKEN;
import org.apache.xmlbeans.SchemaType;

public interface Wildcard extends Annotated
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("wildcarde0b9type");
    
    Object getNamespace();
    
    NamespaceList xgetNamespace();
    
    boolean isSetNamespace();
    
    void setNamespace(final Object p0);
    
    void xsetNamespace(final NamespaceList p0);
    
    void unsetNamespace();
    
    ProcessContents.Enum getProcessContents();
    
    ProcessContents xgetProcessContents();
    
    boolean isSetProcessContents();
    
    void setProcessContents(final ProcessContents.Enum p0);
    
    void xsetProcessContents(final ProcessContents p0);
    
    void unsetProcessContents();
    
    public interface ProcessContents extends XmlNMTOKEN
    {
        public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("processcontents864aattrtype");
        public static final Enum SKIP = Enum.forString("skip");
        public static final Enum LAX = Enum.forString("lax");
        public static final Enum STRICT = Enum.forString("strict");
        public static final int INT_SKIP = 1;
        public static final int INT_LAX = 2;
        public static final int INT_STRICT = 3;
        
        StringEnumAbstractBase getEnumValue();
        
        void setEnumValue(final StringEnumAbstractBase p0);
        
        public static final class Enum extends StringEnumAbstractBase
        {
            static final int INT_SKIP = 1;
            static final int INT_LAX = 2;
            static final int INT_STRICT = 3;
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
                table = new Table(new Enum[] { new Enum("skip", 1), new Enum("lax", 2), new Enum("strict", 3) });
            }
        }
        
        public static final class Factory
        {
            private static synchronized TypeSystemHolder getTypeLoader() {
                return TypeSystemHolder.typeSystem;
            }
            
            public static ProcessContents newValue(final Object obj) {
                return (ProcessContents)ProcessContents.type.newValue(obj);
            }
            
            public static ProcessContents newInstance() {
                return (ProcessContents)getTypeLoader().newInstance(ProcessContents.type, null);
            }
            
            public static ProcessContents newInstance(final XmlOptions options) {
                return (ProcessContents)getTypeLoader().newInstance(ProcessContents.type, options);
            }
            
            private Factory() {
            }
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static Wildcard newInstance() {
            return (Wildcard)getTypeLoader().newInstance(Wildcard.type, null);
        }
        
        public static Wildcard newInstance(final XmlOptions options) {
            return (Wildcard)getTypeLoader().newInstance(Wildcard.type, options);
        }
        
        public static Wildcard parse(final String xmlAsString) throws XmlException {
            return (Wildcard)getTypeLoader().parse(xmlAsString, Wildcard.type, null);
        }
        
        public static Wildcard parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (Wildcard)getTypeLoader().parse(xmlAsString, Wildcard.type, options);
        }
        
        public static Wildcard parse(final File file) throws XmlException, IOException {
            return (Wildcard)getTypeLoader().parse(file, Wildcard.type, null);
        }
        
        public static Wildcard parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (Wildcard)getTypeLoader().parse(file, Wildcard.type, options);
        }
        
        public static Wildcard parse(final URL u) throws XmlException, IOException {
            return (Wildcard)getTypeLoader().parse(u, Wildcard.type, null);
        }
        
        public static Wildcard parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (Wildcard)getTypeLoader().parse(u, Wildcard.type, options);
        }
        
        public static Wildcard parse(final InputStream is) throws XmlException, IOException {
            return (Wildcard)getTypeLoader().parse(is, Wildcard.type, null);
        }
        
        public static Wildcard parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (Wildcard)getTypeLoader().parse(is, Wildcard.type, options);
        }
        
        public static Wildcard parse(final Reader r) throws XmlException, IOException {
            return (Wildcard)getTypeLoader().parse(r, Wildcard.type, null);
        }
        
        public static Wildcard parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (Wildcard)getTypeLoader().parse(r, Wildcard.type, options);
        }
        
        public static Wildcard parse(final XMLStreamReader sr) throws XmlException {
            return (Wildcard)getTypeLoader().parse(sr, Wildcard.type, null);
        }
        
        public static Wildcard parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (Wildcard)getTypeLoader().parse(sr, Wildcard.type, options);
        }
        
        public static Wildcard parse(final Node node) throws XmlException {
            return (Wildcard)getTypeLoader().parse(node, Wildcard.type, null);
        }
        
        public static Wildcard parse(final Node node, final XmlOptions options) throws XmlException {
            return (Wildcard)getTypeLoader().parse(node, Wildcard.type, options);
        }
        
        private Factory() {
        }
    }
}
