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

public interface NotesDocument extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("notes4a02doctype");
    
    CTNotesSlide getNotes();
    
    void setNotes(final CTNotesSlide p0);
    
    CTNotesSlide addNewNotes();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static NotesDocument newInstance() {
            return (NotesDocument)getTypeLoader().newInstance(NotesDocument.type, null);
        }
        
        public static NotesDocument newInstance(final XmlOptions options) {
            return (NotesDocument)getTypeLoader().newInstance(NotesDocument.type, options);
        }
        
        public static NotesDocument parse(final String xmlAsString) throws XmlException {
            return (NotesDocument)getTypeLoader().parse(xmlAsString, NotesDocument.type, null);
        }
        
        public static NotesDocument parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (NotesDocument)getTypeLoader().parse(xmlAsString, NotesDocument.type, options);
        }
        
        public static NotesDocument parse(final File file) throws XmlException, IOException {
            return (NotesDocument)getTypeLoader().parse(file, NotesDocument.type, null);
        }
        
        public static NotesDocument parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (NotesDocument)getTypeLoader().parse(file, NotesDocument.type, options);
        }
        
        public static NotesDocument parse(final URL u) throws XmlException, IOException {
            return (NotesDocument)getTypeLoader().parse(u, NotesDocument.type, null);
        }
        
        public static NotesDocument parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (NotesDocument)getTypeLoader().parse(u, NotesDocument.type, options);
        }
        
        public static NotesDocument parse(final InputStream is) throws XmlException, IOException {
            return (NotesDocument)getTypeLoader().parse(is, NotesDocument.type, null);
        }
        
        public static NotesDocument parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (NotesDocument)getTypeLoader().parse(is, NotesDocument.type, options);
        }
        
        public static NotesDocument parse(final Reader r) throws XmlException, IOException {
            return (NotesDocument)getTypeLoader().parse(r, NotesDocument.type, null);
        }
        
        public static NotesDocument parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (NotesDocument)getTypeLoader().parse(r, NotesDocument.type, options);
        }
        
        public static NotesDocument parse(final XMLStreamReader sr) throws XmlException {
            return (NotesDocument)getTypeLoader().parse(sr, NotesDocument.type, null);
        }
        
        public static NotesDocument parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (NotesDocument)getTypeLoader().parse(sr, NotesDocument.type, options);
        }
        
        public static NotesDocument parse(final Node node) throws XmlException {
            return (NotesDocument)getTypeLoader().parse(node, NotesDocument.type, null);
        }
        
        public static NotesDocument parse(final Node node, final XmlOptions options) throws XmlException {
            return (NotesDocument)getTypeLoader().parse(node, NotesDocument.type, options);
        }
        
        private Factory() {
        }
    }
}
