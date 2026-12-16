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
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTEndnotes extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctendnotescee2type");
    
    List<CTFtnEdn> getEndnoteList();
    
    CTFtnEdn[] getEndnoteArray();
    
    CTFtnEdn getEndnoteArray(final int p0);
    
    int sizeOfEndnoteArray();
    
    void setEndnoteArray(final CTFtnEdn[] p0);
    
    void setEndnoteArray(final int p0, final CTFtnEdn p1);
    
    CTFtnEdn insertNewEndnote(final int p0);
    
    CTFtnEdn addNewEndnote();
    
    void removeEndnote(final int p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTEndnotes newInstance() {
            return (CTEndnotes)getTypeLoader().newInstance(CTEndnotes.type, null);
        }
        
        public static CTEndnotes newInstance(final XmlOptions options) {
            return (CTEndnotes)getTypeLoader().newInstance(CTEndnotes.type, options);
        }
        
        public static CTEndnotes parse(final String xmlAsString) throws XmlException {
            return (CTEndnotes)getTypeLoader().parse(xmlAsString, CTEndnotes.type, null);
        }
        
        public static CTEndnotes parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTEndnotes)getTypeLoader().parse(xmlAsString, CTEndnotes.type, options);
        }
        
        public static CTEndnotes parse(final File file) throws XmlException, IOException {
            return (CTEndnotes)getTypeLoader().parse(file, CTEndnotes.type, null);
        }
        
        public static CTEndnotes parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTEndnotes)getTypeLoader().parse(file, CTEndnotes.type, options);
        }
        
        public static CTEndnotes parse(final URL u) throws XmlException, IOException {
            return (CTEndnotes)getTypeLoader().parse(u, CTEndnotes.type, null);
        }
        
        public static CTEndnotes parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTEndnotes)getTypeLoader().parse(u, CTEndnotes.type, options);
        }
        
        public static CTEndnotes parse(final InputStream is) throws XmlException, IOException {
            return (CTEndnotes)getTypeLoader().parse(is, CTEndnotes.type, null);
        }
        
        public static CTEndnotes parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTEndnotes)getTypeLoader().parse(is, CTEndnotes.type, options);
        }
        
        public static CTEndnotes parse(final Reader r) throws XmlException, IOException {
            return (CTEndnotes)getTypeLoader().parse(r, CTEndnotes.type, null);
        }
        
        public static CTEndnotes parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTEndnotes)getTypeLoader().parse(r, CTEndnotes.type, options);
        }
        
        public static CTEndnotes parse(final XMLStreamReader sr) throws XmlException {
            return (CTEndnotes)getTypeLoader().parse(sr, CTEndnotes.type, null);
        }
        
        public static CTEndnotes parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTEndnotes)getTypeLoader().parse(sr, CTEndnotes.type, options);
        }
        
        public static CTEndnotes parse(final Node node) throws XmlException {
            return (CTEndnotes)getTypeLoader().parse(node, CTEndnotes.type, null);
        }
        
        public static CTEndnotes parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTEndnotes)getTypeLoader().parse(node, CTEndnotes.type, options);
        }
        
        private Factory() {
        }
    }
}
