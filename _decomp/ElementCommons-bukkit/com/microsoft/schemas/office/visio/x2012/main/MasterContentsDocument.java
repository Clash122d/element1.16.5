// 
// Decompiled by Procyon v0.6.0
// 

package com.microsoft.schemas.office.visio.x2012.main;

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
import org.apache.xmlbeans.XmlObject;

public interface MasterContentsDocument extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("mastercontentscb9edoctype");
    
    PageContentsType getMasterContents();
    
    void setMasterContents(final PageContentsType p0);
    
    PageContentsType addNewMasterContents();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static MasterContentsDocument newInstance() {
            return (MasterContentsDocument)getTypeLoader().newInstance(MasterContentsDocument.type, null);
        }
        
        public static MasterContentsDocument newInstance(final XmlOptions options) {
            return (MasterContentsDocument)getTypeLoader().newInstance(MasterContentsDocument.type, options);
        }
        
        public static MasterContentsDocument parse(final String xmlAsString) throws XmlException {
            return (MasterContentsDocument)getTypeLoader().parse(xmlAsString, MasterContentsDocument.type, null);
        }
        
        public static MasterContentsDocument parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (MasterContentsDocument)getTypeLoader().parse(xmlAsString, MasterContentsDocument.type, options);
        }
        
        public static MasterContentsDocument parse(final File file) throws XmlException, IOException {
            return (MasterContentsDocument)getTypeLoader().parse(file, MasterContentsDocument.type, null);
        }
        
        public static MasterContentsDocument parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (MasterContentsDocument)getTypeLoader().parse(file, MasterContentsDocument.type, options);
        }
        
        public static MasterContentsDocument parse(final URL u) throws XmlException, IOException {
            return (MasterContentsDocument)getTypeLoader().parse(u, MasterContentsDocument.type, null);
        }
        
        public static MasterContentsDocument parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (MasterContentsDocument)getTypeLoader().parse(u, MasterContentsDocument.type, options);
        }
        
        public static MasterContentsDocument parse(final InputStream is) throws XmlException, IOException {
            return (MasterContentsDocument)getTypeLoader().parse(is, MasterContentsDocument.type, null);
        }
        
        public static MasterContentsDocument parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (MasterContentsDocument)getTypeLoader().parse(is, MasterContentsDocument.type, options);
        }
        
        public static MasterContentsDocument parse(final Reader r) throws XmlException, IOException {
            return (MasterContentsDocument)getTypeLoader().parse(r, MasterContentsDocument.type, null);
        }
        
        public static MasterContentsDocument parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (MasterContentsDocument)getTypeLoader().parse(r, MasterContentsDocument.type, options);
        }
        
        public static MasterContentsDocument parse(final XMLStreamReader sr) throws XmlException {
            return (MasterContentsDocument)getTypeLoader().parse(sr, MasterContentsDocument.type, null);
        }
        
        public static MasterContentsDocument parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (MasterContentsDocument)getTypeLoader().parse(sr, MasterContentsDocument.type, options);
        }
        
        public static MasterContentsDocument parse(final Node node) throws XmlException {
            return (MasterContentsDocument)getTypeLoader().parse(node, MasterContentsDocument.type, null);
        }
        
        public static MasterContentsDocument parse(final Node node, final XmlOptions options) throws XmlException {
            return (MasterContentsDocument)getTypeLoader().parse(node, MasterContentsDocument.type, options);
        }
        
        private Factory() {
        }
    }
}
