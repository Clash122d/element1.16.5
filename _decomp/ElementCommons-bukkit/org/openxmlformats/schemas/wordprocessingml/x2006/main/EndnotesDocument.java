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

public interface EndnotesDocument extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("endnotes960edoctype");
    
    CTEndnotes getEndnotes();
    
    void setEndnotes(final CTEndnotes p0);
    
    CTEndnotes addNewEndnotes();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static EndnotesDocument newInstance() {
            return (EndnotesDocument)getTypeLoader().newInstance(EndnotesDocument.type, null);
        }
        
        public static EndnotesDocument newInstance(final XmlOptions options) {
            return (EndnotesDocument)getTypeLoader().newInstance(EndnotesDocument.type, options);
        }
        
        public static EndnotesDocument parse(final String xmlAsString) throws XmlException {
            return (EndnotesDocument)getTypeLoader().parse(xmlAsString, EndnotesDocument.type, null);
        }
        
        public static EndnotesDocument parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (EndnotesDocument)getTypeLoader().parse(xmlAsString, EndnotesDocument.type, options);
        }
        
        public static EndnotesDocument parse(final File file) throws XmlException, IOException {
            return (EndnotesDocument)getTypeLoader().parse(file, EndnotesDocument.type, null);
        }
        
        public static EndnotesDocument parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (EndnotesDocument)getTypeLoader().parse(file, EndnotesDocument.type, options);
        }
        
        public static EndnotesDocument parse(final URL u) throws XmlException, IOException {
            return (EndnotesDocument)getTypeLoader().parse(u, EndnotesDocument.type, null);
        }
        
        public static EndnotesDocument parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (EndnotesDocument)getTypeLoader().parse(u, EndnotesDocument.type, options);
        }
        
        public static EndnotesDocument parse(final InputStream is) throws XmlException, IOException {
            return (EndnotesDocument)getTypeLoader().parse(is, EndnotesDocument.type, null);
        }
        
        public static EndnotesDocument parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (EndnotesDocument)getTypeLoader().parse(is, EndnotesDocument.type, options);
        }
        
        public static EndnotesDocument parse(final Reader r) throws XmlException, IOException {
            return (EndnotesDocument)getTypeLoader().parse(r, EndnotesDocument.type, null);
        }
        
        public static EndnotesDocument parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (EndnotesDocument)getTypeLoader().parse(r, EndnotesDocument.type, options);
        }
        
        public static EndnotesDocument parse(final XMLStreamReader sr) throws XmlException {
            return (EndnotesDocument)getTypeLoader().parse(sr, EndnotesDocument.type, null);
        }
        
        public static EndnotesDocument parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (EndnotesDocument)getTypeLoader().parse(sr, EndnotesDocument.type, options);
        }
        
        public static EndnotesDocument parse(final Node node) throws XmlException {
            return (EndnotesDocument)getTypeLoader().parse(node, EndnotesDocument.type, null);
        }
        
        public static EndnotesDocument parse(final Node node, final XmlOptions options) throws XmlException {
            return (EndnotesDocument)getTypeLoader().parse(node, EndnotesDocument.type, options);
        }
        
        private Factory() {
        }
    }
}
