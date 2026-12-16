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
import org.apache.xmlbeans.XmlObject;

public interface WhiteSpaceDocument extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("whitespaced2c6doctype");
    
    WhiteSpace getWhiteSpace();
    
    void setWhiteSpace(final WhiteSpace p0);
    
    WhiteSpace addNewWhiteSpace();
    
    public interface WhiteSpace extends Facet
    {
        public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("whitespace97ffelemtype");
        
        public interface Value extends XmlNMTOKEN
        {
            public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("value8186attrtype");
            public static final Enum PRESERVE = Enum.forString("preserve");
            public static final Enum REPLACE = Enum.forString("replace");
            public static final Enum COLLAPSE = Enum.forString("collapse");
            public static final int INT_PRESERVE = 1;
            public static final int INT_REPLACE = 2;
            public static final int INT_COLLAPSE = 3;
            
            StringEnumAbstractBase getEnumValue();
            
            void setEnumValue(final StringEnumAbstractBase p0);
            
            public static final class Enum extends StringEnumAbstractBase
            {
                static final int INT_PRESERVE = 1;
                static final int INT_REPLACE = 2;
                static final int INT_COLLAPSE = 3;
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
                    table = new Table(new Enum[] { new Enum("preserve", 1), new Enum("replace", 2), new Enum("collapse", 3) });
                }
            }
            
            public static final class Factory
            {
                private static synchronized TypeSystemHolder getTypeLoader() {
                    return TypeSystemHolder.typeSystem;
                }
                
                public static Value newValue(final Object obj) {
                    return (Value)Value.type.newValue(obj);
                }
                
                public static Value newInstance() {
                    return (Value)getTypeLoader().newInstance(Value.type, null);
                }
                
                public static Value newInstance(final XmlOptions options) {
                    return (Value)getTypeLoader().newInstance(Value.type, options);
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
            
            public static WhiteSpace newInstance() {
                return (WhiteSpace)getTypeLoader().newInstance(WhiteSpace.type, null);
            }
            
            public static WhiteSpace newInstance(final XmlOptions options) {
                return (WhiteSpace)getTypeLoader().newInstance(WhiteSpace.type, options);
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
        
        public static WhiteSpaceDocument newInstance() {
            return (WhiteSpaceDocument)getTypeLoader().newInstance(WhiteSpaceDocument.type, null);
        }
        
        public static WhiteSpaceDocument newInstance(final XmlOptions options) {
            return (WhiteSpaceDocument)getTypeLoader().newInstance(WhiteSpaceDocument.type, options);
        }
        
        public static WhiteSpaceDocument parse(final String xmlAsString) throws XmlException {
            return (WhiteSpaceDocument)getTypeLoader().parse(xmlAsString, WhiteSpaceDocument.type, null);
        }
        
        public static WhiteSpaceDocument parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (WhiteSpaceDocument)getTypeLoader().parse(xmlAsString, WhiteSpaceDocument.type, options);
        }
        
        public static WhiteSpaceDocument parse(final File file) throws XmlException, IOException {
            return (WhiteSpaceDocument)getTypeLoader().parse(file, WhiteSpaceDocument.type, null);
        }
        
        public static WhiteSpaceDocument parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (WhiteSpaceDocument)getTypeLoader().parse(file, WhiteSpaceDocument.type, options);
        }
        
        public static WhiteSpaceDocument parse(final URL u) throws XmlException, IOException {
            return (WhiteSpaceDocument)getTypeLoader().parse(u, WhiteSpaceDocument.type, null);
        }
        
        public static WhiteSpaceDocument parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (WhiteSpaceDocument)getTypeLoader().parse(u, WhiteSpaceDocument.type, options);
        }
        
        public static WhiteSpaceDocument parse(final InputStream is) throws XmlException, IOException {
            return (WhiteSpaceDocument)getTypeLoader().parse(is, WhiteSpaceDocument.type, null);
        }
        
        public static WhiteSpaceDocument parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (WhiteSpaceDocument)getTypeLoader().parse(is, WhiteSpaceDocument.type, options);
        }
        
        public static WhiteSpaceDocument parse(final Reader r) throws XmlException, IOException {
            return (WhiteSpaceDocument)getTypeLoader().parse(r, WhiteSpaceDocument.type, null);
        }
        
        public static WhiteSpaceDocument parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (WhiteSpaceDocument)getTypeLoader().parse(r, WhiteSpaceDocument.type, options);
        }
        
        public static WhiteSpaceDocument parse(final XMLStreamReader sr) throws XmlException {
            return (WhiteSpaceDocument)getTypeLoader().parse(sr, WhiteSpaceDocument.type, null);
        }
        
        public static WhiteSpaceDocument parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (WhiteSpaceDocument)getTypeLoader().parse(sr, WhiteSpaceDocument.type, options);
        }
        
        public static WhiteSpaceDocument parse(final Node node) throws XmlException {
            return (WhiteSpaceDocument)getTypeLoader().parse(node, WhiteSpaceDocument.type, null);
        }
        
        public static WhiteSpaceDocument parse(final Node node, final XmlOptions options) throws XmlException {
            return (WhiteSpaceDocument)getTypeLoader().parse(node, WhiteSpaceDocument.type, options);
        }
        
        private Factory() {
        }
    }
}
