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
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlAnySimpleType;

public interface STTextScale extends XmlAnySimpleType
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("sttextscalea465type");
    
    Object getObjectValue();
    
    void setObjectValue(final Object p0);
    
    SchemaType instanceType();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STTextScale newValue(final Object obj) {
            return (STTextScale)STTextScale.type.newValue(obj);
        }
        
        public static STTextScale newInstance() {
            return (STTextScale)getTypeLoader().newInstance(STTextScale.type, null);
        }
        
        public static STTextScale newInstance(final XmlOptions options) {
            return (STTextScale)getTypeLoader().newInstance(STTextScale.type, options);
        }
        
        public static STTextScale parse(final String xmlAsString) throws XmlException {
            return (STTextScale)getTypeLoader().parse(xmlAsString, STTextScale.type, null);
        }
        
        public static STTextScale parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STTextScale)getTypeLoader().parse(xmlAsString, STTextScale.type, options);
        }
        
        public static STTextScale parse(final File file) throws XmlException, IOException {
            return (STTextScale)getTypeLoader().parse(file, STTextScale.type, null);
        }
        
        public static STTextScale parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STTextScale)getTypeLoader().parse(file, STTextScale.type, options);
        }
        
        public static STTextScale parse(final URL u) throws XmlException, IOException {
            return (STTextScale)getTypeLoader().parse(u, STTextScale.type, null);
        }
        
        public static STTextScale parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STTextScale)getTypeLoader().parse(u, STTextScale.type, options);
        }
        
        public static STTextScale parse(final InputStream is) throws XmlException, IOException {
            return (STTextScale)getTypeLoader().parse(is, STTextScale.type, null);
        }
        
        public static STTextScale parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STTextScale)getTypeLoader().parse(is, STTextScale.type, options);
        }
        
        public static STTextScale parse(final Reader r) throws XmlException, IOException {
            return (STTextScale)getTypeLoader().parse(r, STTextScale.type, null);
        }
        
        public static STTextScale parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STTextScale)getTypeLoader().parse(r, STTextScale.type, options);
        }
        
        public static STTextScale parse(final XMLStreamReader sr) throws XmlException {
            return (STTextScale)getTypeLoader().parse(sr, STTextScale.type, null);
        }
        
        public static STTextScale parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STTextScale)getTypeLoader().parse(sr, STTextScale.type, options);
        }
        
        public static STTextScale parse(final Node node) throws XmlException {
            return (STTextScale)getTypeLoader().parse(node, STTextScale.type, null);
        }
        
        public static STTextScale parse(final Node node, final XmlOptions options) throws XmlException {
            return (STTextScale)getTypeLoader().parse(node, STTextScale.type, options);
        }
        
        private Factory() {
        }
    }
}
