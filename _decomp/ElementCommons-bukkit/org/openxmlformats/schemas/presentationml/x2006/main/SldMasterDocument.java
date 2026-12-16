// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.presentationml.x2006.main;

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

public interface SldMasterDocument extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("sldmaster5156doctype");
    
    CTSlideMaster getSldMaster();
    
    void setSldMaster(final CTSlideMaster p0);
    
    CTSlideMaster addNewSldMaster();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static SldMasterDocument newInstance() {
            return (SldMasterDocument)getTypeLoader().newInstance(SldMasterDocument.type, null);
        }
        
        public static SldMasterDocument newInstance(final XmlOptions options) {
            return (SldMasterDocument)getTypeLoader().newInstance(SldMasterDocument.type, options);
        }
        
        public static SldMasterDocument parse(final String xmlAsString) throws XmlException {
            return (SldMasterDocument)getTypeLoader().parse(xmlAsString, SldMasterDocument.type, null);
        }
        
        public static SldMasterDocument parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (SldMasterDocument)getTypeLoader().parse(xmlAsString, SldMasterDocument.type, options);
        }
        
        public static SldMasterDocument parse(final File file) throws XmlException, IOException {
            return (SldMasterDocument)getTypeLoader().parse(file, SldMasterDocument.type, null);
        }
        
        public static SldMasterDocument parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (SldMasterDocument)getTypeLoader().parse(file, SldMasterDocument.type, options);
        }
        
        public static SldMasterDocument parse(final URL u) throws XmlException, IOException {
            return (SldMasterDocument)getTypeLoader().parse(u, SldMasterDocument.type, null);
        }
        
        public static SldMasterDocument parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (SldMasterDocument)getTypeLoader().parse(u, SldMasterDocument.type, options);
        }
        
        public static SldMasterDocument parse(final InputStream is) throws XmlException, IOException {
            return (SldMasterDocument)getTypeLoader().parse(is, SldMasterDocument.type, null);
        }
        
        public static SldMasterDocument parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (SldMasterDocument)getTypeLoader().parse(is, SldMasterDocument.type, options);
        }
        
        public static SldMasterDocument parse(final Reader r) throws XmlException, IOException {
            return (SldMasterDocument)getTypeLoader().parse(r, SldMasterDocument.type, null);
        }
        
        public static SldMasterDocument parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (SldMasterDocument)getTypeLoader().parse(r, SldMasterDocument.type, options);
        }
        
        public static SldMasterDocument parse(final XMLStreamReader sr) throws XmlException {
            return (SldMasterDocument)getTypeLoader().parse(sr, SldMasterDocument.type, null);
        }
        
        public static SldMasterDocument parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (SldMasterDocument)getTypeLoader().parse(sr, SldMasterDocument.type, options);
        }
        
        public static SldMasterDocument parse(final Node node) throws XmlException {
            return (SldMasterDocument)getTypeLoader().parse(node, SldMasterDocument.type, null);
        }
        
        public static SldMasterDocument parse(final Node node, final XmlOptions options) throws XmlException {
            return (SldMasterDocument)getTypeLoader().parse(node, SldMasterDocument.type, options);
        }
        
        private Factory() {
        }
    }
}
