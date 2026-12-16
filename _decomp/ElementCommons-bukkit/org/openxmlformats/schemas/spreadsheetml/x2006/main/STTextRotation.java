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
import org.apache.xmlbeans.XmlNonNegativeInteger;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlAnySimpleType;

public interface STTextRotation extends XmlAnySimpleType
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("sttextrotationec64type");
    
    Object getObjectValue();
    
    void setObjectValue(final Object p0);
    
    SchemaType instanceType();
    
    public interface Member extends XmlNonNegativeInteger
    {
        public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("anon9d89type");
        
        int getIntValue();
        
        void setIntValue(final int p0);
        
        public static final class Factory
        {
            private static synchronized TypeSystemHolder getTypeLoader() {
                return TypeSystemHolder.typeSystem;
            }
            
            public static Member newValue(final Object obj) {
                return (Member)Member.type.newValue(obj);
            }
            
            public static Member newInstance() {
                return (Member)getTypeLoader().newInstance(Member.type, null);
            }
            
            public static Member newInstance(final XmlOptions options) {
                return (Member)getTypeLoader().newInstance(Member.type, options);
            }
            
            private Factory() {
            }
        }
    }
    
    public interface Member2 extends XmlNonNegativeInteger
    {
        public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("anon1c0atype");
        
        public static final class Factory
        {
            private static synchronized TypeSystemHolder getTypeLoader() {
                return TypeSystemHolder.typeSystem;
            }
            
            public static Member2 newValue(final Object obj) {
                return (Member2)Member2.type.newValue(obj);
            }
            
            public static Member2 newInstance() {
                return (Member2)getTypeLoader().newInstance(Member2.type, null);
            }
            
            public static Member2 newInstance(final XmlOptions options) {
                return (Member2)getTypeLoader().newInstance(Member2.type, options);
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
        
        public static STTextRotation newValue(final Object obj) {
            return (STTextRotation)STTextRotation.type.newValue(obj);
        }
        
        public static STTextRotation newInstance() {
            return (STTextRotation)getTypeLoader().newInstance(STTextRotation.type, null);
        }
        
        public static STTextRotation newInstance(final XmlOptions options) {
            return (STTextRotation)getTypeLoader().newInstance(STTextRotation.type, options);
        }
        
        public static STTextRotation parse(final String xmlAsString) throws XmlException {
            return (STTextRotation)getTypeLoader().parse(xmlAsString, STTextRotation.type, null);
        }
        
        public static STTextRotation parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STTextRotation)getTypeLoader().parse(xmlAsString, STTextRotation.type, options);
        }
        
        public static STTextRotation parse(final File file) throws XmlException, IOException {
            return (STTextRotation)getTypeLoader().parse(file, STTextRotation.type, null);
        }
        
        public static STTextRotation parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STTextRotation)getTypeLoader().parse(file, STTextRotation.type, options);
        }
        
        public static STTextRotation parse(final URL u) throws XmlException, IOException {
            return (STTextRotation)getTypeLoader().parse(u, STTextRotation.type, null);
        }
        
        public static STTextRotation parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STTextRotation)getTypeLoader().parse(u, STTextRotation.type, options);
        }
        
        public static STTextRotation parse(final InputStream is) throws XmlException, IOException {
            return (STTextRotation)getTypeLoader().parse(is, STTextRotation.type, null);
        }
        
        public static STTextRotation parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STTextRotation)getTypeLoader().parse(is, STTextRotation.type, options);
        }
        
        public static STTextRotation parse(final Reader r) throws XmlException, IOException {
            return (STTextRotation)getTypeLoader().parse(r, STTextRotation.type, null);
        }
        
        public static STTextRotation parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STTextRotation)getTypeLoader().parse(r, STTextRotation.type, options);
        }
        
        public static STTextRotation parse(final XMLStreamReader sr) throws XmlException {
            return (STTextRotation)getTypeLoader().parse(sr, STTextRotation.type, null);
        }
        
        public static STTextRotation parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STTextRotation)getTypeLoader().parse(sr, STTextRotation.type, options);
        }
        
        public static STTextRotation parse(final Node node) throws XmlException {
            return (STTextRotation)getTypeLoader().parse(node, STTextRotation.type, null);
        }
        
        public static STTextRotation parse(final Node node, final XmlOptions options) throws XmlException {
            return (STTextRotation)getTypeLoader().parse(node, STTextRotation.type, options);
        }
        
        private Factory() {
        }
    }
}
