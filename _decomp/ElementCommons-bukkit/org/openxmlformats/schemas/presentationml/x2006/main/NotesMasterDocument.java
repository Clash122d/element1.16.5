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

public interface NotesMasterDocument extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("notesmaster8840doctype");
    
    CTNotesMaster getNotesMaster();
    
    void setNotesMaster(final CTNotesMaster p0);
    
    CTNotesMaster addNewNotesMaster();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static NotesMasterDocument newInstance() {
            return (NotesMasterDocument)getTypeLoader().newInstance(NotesMasterDocument.type, null);
        }
        
        public static NotesMasterDocument newInstance(final XmlOptions options) {
            return (NotesMasterDocument)getTypeLoader().newInstance(NotesMasterDocument.type, options);
        }
        
        public static NotesMasterDocument parse(final String xmlAsString) throws XmlException {
            return (NotesMasterDocument)getTypeLoader().parse(xmlAsString, NotesMasterDocument.type, null);
        }
        
        public static NotesMasterDocument parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (NotesMasterDocument)getTypeLoader().parse(xmlAsString, NotesMasterDocument.type, options);
        }
        
        public static NotesMasterDocument parse(final File file) throws XmlException, IOException {
            return (NotesMasterDocument)getTypeLoader().parse(file, NotesMasterDocument.type, null);
        }
        
        public static NotesMasterDocument parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (NotesMasterDocument)getTypeLoader().parse(file, NotesMasterDocument.type, options);
        }
        
        public static NotesMasterDocument parse(final URL u) throws XmlException, IOException {
            return (NotesMasterDocument)getTypeLoader().parse(u, NotesMasterDocument.type, null);
        }
        
        public static NotesMasterDocument parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (NotesMasterDocument)getTypeLoader().parse(u, NotesMasterDocument.type, options);
        }
        
        public static NotesMasterDocument parse(final InputStream is) throws XmlException, IOException {
            return (NotesMasterDocument)getTypeLoader().parse(is, NotesMasterDocument.type, null);
        }
        
        public static NotesMasterDocument parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (NotesMasterDocument)getTypeLoader().parse(is, NotesMasterDocument.type, options);
        }
        
        public static NotesMasterDocument parse(final Reader r) throws XmlException, IOException {
            return (NotesMasterDocument)getTypeLoader().parse(r, NotesMasterDocument.type, null);
        }
        
        public static NotesMasterDocument parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (NotesMasterDocument)getTypeLoader().parse(r, NotesMasterDocument.type, options);
        }
        
        public static NotesMasterDocument parse(final XMLStreamReader sr) throws XmlException {
            return (NotesMasterDocument)getTypeLoader().parse(sr, NotesMasterDocument.type, null);
        }
        
        public static NotesMasterDocument parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (NotesMasterDocument)getTypeLoader().parse(sr, NotesMasterDocument.type, options);
        }
        
        public static NotesMasterDocument parse(final Node node) throws XmlException {
            return (NotesMasterDocument)getTypeLoader().parse(node, NotesMasterDocument.type, null);
        }
        
        public static NotesMasterDocument parse(final Node node, final XmlOptions options) throws XmlException {
            return (NotesMasterDocument)getTypeLoader().parse(node, NotesMasterDocument.type, options);
        }
        
        private Factory() {
        }
    }
}
