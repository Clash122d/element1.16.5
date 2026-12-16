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
import org.apache.xmlbeans.XmlToken;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTSchema extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctschema0e6atype");
    
    String getID();
    
    XmlString xgetID();
    
    void setID(final String p0);
    
    void xsetID(final XmlString p0);
    
    String getSchemaRef();
    
    XmlString xgetSchemaRef();
    
    boolean isSetSchemaRef();
    
    void setSchemaRef(final String p0);
    
    void xsetSchemaRef(final XmlString p0);
    
    void unsetSchemaRef();
    
    String getNamespace();
    
    XmlString xgetNamespace();
    
    boolean isSetNamespace();
    
    void setNamespace(final String p0);
    
    void xsetNamespace(final XmlString p0);
    
    void unsetNamespace();
    
    String getSchemaLanguage();
    
    XmlToken xgetSchemaLanguage();
    
    boolean isSetSchemaLanguage();
    
    void setSchemaLanguage(final String p0);
    
    void xsetSchemaLanguage(final XmlToken p0);
    
    void unsetSchemaLanguage();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTSchema newInstance() {
            return (CTSchema)getTypeLoader().newInstance(CTSchema.type, null);
        }
        
        public static CTSchema newInstance(final XmlOptions options) {
            return (CTSchema)getTypeLoader().newInstance(CTSchema.type, options);
        }
        
        public static CTSchema parse(final String xmlAsString) throws XmlException {
            return (CTSchema)getTypeLoader().parse(xmlAsString, CTSchema.type, null);
        }
        
        public static CTSchema parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTSchema)getTypeLoader().parse(xmlAsString, CTSchema.type, options);
        }
        
        public static CTSchema parse(final File file) throws XmlException, IOException {
            return (CTSchema)getTypeLoader().parse(file, CTSchema.type, null);
        }
        
        public static CTSchema parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTSchema)getTypeLoader().parse(file, CTSchema.type, options);
        }
        
        public static CTSchema parse(final URL u) throws XmlException, IOException {
            return (CTSchema)getTypeLoader().parse(u, CTSchema.type, null);
        }
        
        public static CTSchema parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTSchema)getTypeLoader().parse(u, CTSchema.type, options);
        }
        
        public static CTSchema parse(final InputStream is) throws XmlException, IOException {
            return (CTSchema)getTypeLoader().parse(is, CTSchema.type, null);
        }
        
        public static CTSchema parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTSchema)getTypeLoader().parse(is, CTSchema.type, options);
        }
        
        public static CTSchema parse(final Reader r) throws XmlException, IOException {
            return (CTSchema)getTypeLoader().parse(r, CTSchema.type, null);
        }
        
        public static CTSchema parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTSchema)getTypeLoader().parse(r, CTSchema.type, options);
        }
        
        public static CTSchema parse(final XMLStreamReader sr) throws XmlException {
            return (CTSchema)getTypeLoader().parse(sr, CTSchema.type, null);
        }
        
        public static CTSchema parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTSchema)getTypeLoader().parse(sr, CTSchema.type, options);
        }
        
        public static CTSchema parse(final Node node) throws XmlException {
            return (CTSchema)getTypeLoader().parse(node, CTSchema.type, null);
        }
        
        public static CTSchema parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTSchema)getTypeLoader().parse(node, CTSchema.type, options);
        }
        
        private Factory() {
        }
    }
}
