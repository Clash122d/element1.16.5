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
import org.apache.xmlbeans.XmlNonNegativeInteger;
import org.apache.xmlbeans.SchemaType;

public interface NarrowMaxMin extends LocalElement
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("narrowmaxmin926atype");
    
    public interface MinOccurs extends XmlNonNegativeInteger
    {
        public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("minoccurs1acbattrtype");
        
        public static final class Factory
        {
            private static synchronized TypeSystemHolder getTypeLoader() {
                return TypeSystemHolder.typeSystem;
            }
            
            public static MinOccurs newValue(final Object obj) {
                return (MinOccurs)MinOccurs.type.newValue(obj);
            }
            
            public static MinOccurs newInstance() {
                return (MinOccurs)getTypeLoader().newInstance(MinOccurs.type, null);
            }
            
            public static MinOccurs newInstance(final XmlOptions options) {
                return (MinOccurs)getTypeLoader().newInstance(MinOccurs.type, options);
            }
            
            private Factory() {
            }
        }
    }
    
    public interface MaxOccurs extends AllNNI
    {
        public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("maxoccursd85dattrtype");
        
        Object getObjectValue();
        
        void setObjectValue(final Object p0);
        
        SchemaType instanceType();
        
        public static final class Factory
        {
            private static synchronized TypeSystemHolder getTypeLoader() {
                return TypeSystemHolder.typeSystem;
            }
            
            public static MaxOccurs newValue(final Object obj) {
                return (MaxOccurs)MaxOccurs.type.newValue(obj);
            }
            
            public static MaxOccurs newInstance() {
                return (MaxOccurs)getTypeLoader().newInstance(MaxOccurs.type, null);
            }
            
            public static MaxOccurs newInstance(final XmlOptions options) {
                return (MaxOccurs)getTypeLoader().newInstance(MaxOccurs.type, options);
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
        
        public static NarrowMaxMin newInstance() {
            return (NarrowMaxMin)getTypeLoader().newInstance(NarrowMaxMin.type, null);
        }
        
        public static NarrowMaxMin newInstance(final XmlOptions options) {
            return (NarrowMaxMin)getTypeLoader().newInstance(NarrowMaxMin.type, options);
        }
        
        public static NarrowMaxMin parse(final String xmlAsString) throws XmlException {
            return (NarrowMaxMin)getTypeLoader().parse(xmlAsString, NarrowMaxMin.type, null);
        }
        
        public static NarrowMaxMin parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (NarrowMaxMin)getTypeLoader().parse(xmlAsString, NarrowMaxMin.type, options);
        }
        
        public static NarrowMaxMin parse(final File file) throws XmlException, IOException {
            return (NarrowMaxMin)getTypeLoader().parse(file, NarrowMaxMin.type, null);
        }
        
        public static NarrowMaxMin parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (NarrowMaxMin)getTypeLoader().parse(file, NarrowMaxMin.type, options);
        }
        
        public static NarrowMaxMin parse(final URL u) throws XmlException, IOException {
            return (NarrowMaxMin)getTypeLoader().parse(u, NarrowMaxMin.type, null);
        }
        
        public static NarrowMaxMin parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (NarrowMaxMin)getTypeLoader().parse(u, NarrowMaxMin.type, options);
        }
        
        public static NarrowMaxMin parse(final InputStream is) throws XmlException, IOException {
            return (NarrowMaxMin)getTypeLoader().parse(is, NarrowMaxMin.type, null);
        }
        
        public static NarrowMaxMin parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (NarrowMaxMin)getTypeLoader().parse(is, NarrowMaxMin.type, options);
        }
        
        public static NarrowMaxMin parse(final Reader r) throws XmlException, IOException {
            return (NarrowMaxMin)getTypeLoader().parse(r, NarrowMaxMin.type, null);
        }
        
        public static NarrowMaxMin parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (NarrowMaxMin)getTypeLoader().parse(r, NarrowMaxMin.type, options);
        }
        
        public static NarrowMaxMin parse(final XMLStreamReader sr) throws XmlException {
            return (NarrowMaxMin)getTypeLoader().parse(sr, NarrowMaxMin.type, null);
        }
        
        public static NarrowMaxMin parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (NarrowMaxMin)getTypeLoader().parse(sr, NarrowMaxMin.type, options);
        }
        
        public static NarrowMaxMin parse(final Node node) throws XmlException {
            return (NarrowMaxMin)getTypeLoader().parse(node, NarrowMaxMin.type, null);
        }
        
        public static NarrowMaxMin parse(final Node node, final XmlOptions options) throws XmlException {
            return (NarrowMaxMin)getTypeLoader().parse(node, NarrowMaxMin.type, options);
        }
        
        private Factory() {
        }
    }
}
