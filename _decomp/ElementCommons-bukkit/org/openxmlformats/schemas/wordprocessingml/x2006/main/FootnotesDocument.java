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

public interface FootnotesDocument extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("footnotes8773doctype");
    
    CTFootnotes getFootnotes();
    
    void setFootnotes(final CTFootnotes p0);
    
    CTFootnotes addNewFootnotes();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static FootnotesDocument newInstance() {
            return (FootnotesDocument)getTypeLoader().newInstance(FootnotesDocument.type, null);
        }
        
        public static FootnotesDocument newInstance(final XmlOptions options) {
            return (FootnotesDocument)getTypeLoader().newInstance(FootnotesDocument.type, options);
        }
        
        public static FootnotesDocument parse(final String xmlAsString) throws XmlException {
            return (FootnotesDocument)getTypeLoader().parse(xmlAsString, FootnotesDocument.type, null);
        }
        
        public static FootnotesDocument parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (FootnotesDocument)getTypeLoader().parse(xmlAsString, FootnotesDocument.type, options);
        }
        
        public static FootnotesDocument parse(final File file) throws XmlException, IOException {
            return (FootnotesDocument)getTypeLoader().parse(file, FootnotesDocument.type, null);
        }
        
        public static FootnotesDocument parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (FootnotesDocument)getTypeLoader().parse(file, FootnotesDocument.type, options);
        }
        
        public static FootnotesDocument parse(final URL u) throws XmlException, IOException {
            return (FootnotesDocument)getTypeLoader().parse(u, FootnotesDocument.type, null);
        }
        
        public static FootnotesDocument parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (FootnotesDocument)getTypeLoader().parse(u, FootnotesDocument.type, options);
        }
        
        public static FootnotesDocument parse(final InputStream is) throws XmlException, IOException {
            return (FootnotesDocument)getTypeLoader().parse(is, FootnotesDocument.type, null);
        }
        
        public static FootnotesDocument parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (FootnotesDocument)getTypeLoader().parse(is, FootnotesDocument.type, options);
        }
        
        public static FootnotesDocument parse(final Reader r) throws XmlException, IOException {
            return (FootnotesDocument)getTypeLoader().parse(r, FootnotesDocument.type, null);
        }
        
        public static FootnotesDocument parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (FootnotesDocument)getTypeLoader().parse(r, FootnotesDocument.type, options);
        }
        
        public static FootnotesDocument parse(final XMLStreamReader sr) throws XmlException {
            return (FootnotesDocument)getTypeLoader().parse(sr, FootnotesDocument.type, null);
        }
        
        public static FootnotesDocument parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (FootnotesDocument)getTypeLoader().parse(sr, FootnotesDocument.type, options);
        }
        
        public static FootnotesDocument parse(final Node node) throws XmlException {
            return (FootnotesDocument)getTypeLoader().parse(node, FootnotesDocument.type, null);
        }
        
        public static FootnotesDocument parse(final Node node, final XmlOptions options) throws XmlException {
            return (FootnotesDocument)getTypeLoader().parse(node, FootnotesDocument.type, options);
        }
        
        private Factory() {
        }
    }
}
