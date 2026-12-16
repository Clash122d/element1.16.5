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
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlAnySimpleType;

public interface STSqref extends XmlAnySimpleType
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stsqrefb044type");
    
    List getListValue();
    
    List xgetListValue();
    
    void setListValue(final List<?> p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STSqref newValue(final Object obj) {
            return (STSqref)STSqref.type.newValue(obj);
        }
        
        public static STSqref newInstance() {
            return (STSqref)getTypeLoader().newInstance(STSqref.type, null);
        }
        
        public static STSqref newInstance(final XmlOptions options) {
            return (STSqref)getTypeLoader().newInstance(STSqref.type, options);
        }
        
        public static STSqref parse(final String xmlAsString) throws XmlException {
            return (STSqref)getTypeLoader().parse(xmlAsString, STSqref.type, null);
        }
        
        public static STSqref parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STSqref)getTypeLoader().parse(xmlAsString, STSqref.type, options);
        }
        
        public static STSqref parse(final File file) throws XmlException, IOException {
            return (STSqref)getTypeLoader().parse(file, STSqref.type, null);
        }
        
        public static STSqref parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STSqref)getTypeLoader().parse(file, STSqref.type, options);
        }
        
        public static STSqref parse(final URL u) throws XmlException, IOException {
            return (STSqref)getTypeLoader().parse(u, STSqref.type, null);
        }
        
        public static STSqref parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STSqref)getTypeLoader().parse(u, STSqref.type, options);
        }
        
        public static STSqref parse(final InputStream is) throws XmlException, IOException {
            return (STSqref)getTypeLoader().parse(is, STSqref.type, null);
        }
        
        public static STSqref parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STSqref)getTypeLoader().parse(is, STSqref.type, options);
        }
        
        public static STSqref parse(final Reader r) throws XmlException, IOException {
            return (STSqref)getTypeLoader().parse(r, STSqref.type, null);
        }
        
        public static STSqref parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STSqref)getTypeLoader().parse(r, STSqref.type, options);
        }
        
        public static STSqref parse(final XMLStreamReader sr) throws XmlException {
            return (STSqref)getTypeLoader().parse(sr, STSqref.type, null);
        }
        
        public static STSqref parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STSqref)getTypeLoader().parse(sr, STSqref.type, options);
        }
        
        public static STSqref parse(final Node node) throws XmlException {
            return (STSqref)getTypeLoader().parse(node, STSqref.type, null);
        }
        
        public static STSqref parse(final Node node, final XmlOptions options) throws XmlException {
            return (STSqref)getTypeLoader().parse(node, STSqref.type, options);
        }
        
        private Factory() {
        }
    }
}
