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
import org.apache.xmlbeans.XmlObject;

public interface CTDocumentBase extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctdocumentbasedf5ctype");
    
    CTBackground getBackground();
    
    boolean isSetBackground();
    
    void setBackground(final CTBackground p0);
    
    CTBackground addNewBackground();
    
    void unsetBackground();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTDocumentBase newInstance() {
            return (CTDocumentBase)getTypeLoader().newInstance(CTDocumentBase.type, null);
        }
        
        public static CTDocumentBase newInstance(final XmlOptions options) {
            return (CTDocumentBase)getTypeLoader().newInstance(CTDocumentBase.type, options);
        }
        
        public static CTDocumentBase parse(final String xmlAsString) throws XmlException {
            return (CTDocumentBase)getTypeLoader().parse(xmlAsString, CTDocumentBase.type, null);
        }
        
        public static CTDocumentBase parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTDocumentBase)getTypeLoader().parse(xmlAsString, CTDocumentBase.type, options);
        }
        
        public static CTDocumentBase parse(final File file) throws XmlException, IOException {
            return (CTDocumentBase)getTypeLoader().parse(file, CTDocumentBase.type, null);
        }
        
        public static CTDocumentBase parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTDocumentBase)getTypeLoader().parse(file, CTDocumentBase.type, options);
        }
        
        public static CTDocumentBase parse(final URL u) throws XmlException, IOException {
            return (CTDocumentBase)getTypeLoader().parse(u, CTDocumentBase.type, null);
        }
        
        public static CTDocumentBase parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTDocumentBase)getTypeLoader().parse(u, CTDocumentBase.type, options);
        }
        
        public static CTDocumentBase parse(final InputStream is) throws XmlException, IOException {
            return (CTDocumentBase)getTypeLoader().parse(is, CTDocumentBase.type, null);
        }
        
        public static CTDocumentBase parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTDocumentBase)getTypeLoader().parse(is, CTDocumentBase.type, options);
        }
        
        public static CTDocumentBase parse(final Reader r) throws XmlException, IOException {
            return (CTDocumentBase)getTypeLoader().parse(r, CTDocumentBase.type, null);
        }
        
        public static CTDocumentBase parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTDocumentBase)getTypeLoader().parse(r, CTDocumentBase.type, options);
        }
        
        public static CTDocumentBase parse(final XMLStreamReader sr) throws XmlException {
            return (CTDocumentBase)getTypeLoader().parse(sr, CTDocumentBase.type, null);
        }
        
        public static CTDocumentBase parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTDocumentBase)getTypeLoader().parse(sr, CTDocumentBase.type, options);
        }
        
        public static CTDocumentBase parse(final Node node) throws XmlException {
            return (CTDocumentBase)getTypeLoader().parse(node, CTDocumentBase.type, null);
        }
        
        public static CTDocumentBase parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTDocumentBase)getTypeLoader().parse(node, CTDocumentBase.type, options);
        }
        
        private Factory() {
        }
    }
}
