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

public interface All extends ExplicitGroup
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("all3c04type");
    
    public interface MinOccurs extends XmlNonNegativeInteger
    {
        public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("minoccurs9283attrtype");
        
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
        public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("maxoccurse8b1attrtype");
        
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
        
        public static All newInstance() {
            return (All)getTypeLoader().newInstance(All.type, null);
        }
        
        public static All newInstance(final XmlOptions options) {
            return (All)getTypeLoader().newInstance(All.type, options);
        }
        
        public static All parse(final String xmlAsString) throws XmlException {
            return (All)getTypeLoader().parse(xmlAsString, All.type, null);
        }
        
        public static All parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (All)getTypeLoader().parse(xmlAsString, All.type, options);
        }
        
        public static All parse(final File file) throws XmlException, IOException {
            return (All)getTypeLoader().parse(file, All.type, null);
        }
        
        public static All parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (All)getTypeLoader().parse(file, All.type, options);
        }
        
        public static All parse(final URL u) throws XmlException, IOException {
            return (All)getTypeLoader().parse(u, All.type, null);
        }
        
        public static All parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (All)getTypeLoader().parse(u, All.type, options);
        }
        
        public static All parse(final InputStream is) throws XmlException, IOException {
            return (All)getTypeLoader().parse(is, All.type, null);
        }
        
        public static All parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (All)getTypeLoader().parse(is, All.type, options);
        }
        
        public static All parse(final Reader r) throws XmlException, IOException {
            return (All)getTypeLoader().parse(r, All.type, null);
        }
        
        public static All parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (All)getTypeLoader().parse(r, All.type, options);
        }
        
        public static All parse(final XMLStreamReader sr) throws XmlException {
            return (All)getTypeLoader().parse(sr, All.type, null);
        }
        
        public static All parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (All)getTypeLoader().parse(sr, All.type, options);
        }
        
        public static All parse(final Node node) throws XmlException {
            return (All)getTypeLoader().parse(node, All.type, null);
        }
        
        public static All parse(final Node node, final XmlOptions options) throws XmlException {
            return (All)getTypeLoader().parse(node, All.type, options);
        }
        
        private Factory() {
        }
    }
}
