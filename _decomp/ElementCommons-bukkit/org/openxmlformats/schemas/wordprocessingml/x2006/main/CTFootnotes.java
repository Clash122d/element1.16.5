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

public interface CTFootnotes extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctfootnotes691ftype");
    
    List<CTFtnEdn> getFootnoteList();
    
    CTFtnEdn[] getFootnoteArray();
    
    CTFtnEdn getFootnoteArray(final int p0);
    
    int sizeOfFootnoteArray();
    
    void setFootnoteArray(final CTFtnEdn[] p0);
    
    void setFootnoteArray(final int p0, final CTFtnEdn p1);
    
    CTFtnEdn insertNewFootnote(final int p0);
    
    CTFtnEdn addNewFootnote();
    
    void removeFootnote(final int p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTFootnotes newInstance() {
            return (CTFootnotes)getTypeLoader().newInstance(CTFootnotes.type, null);
        }
        
        public static CTFootnotes newInstance(final XmlOptions options) {
            return (CTFootnotes)getTypeLoader().newInstance(CTFootnotes.type, options);
        }
        
        public static CTFootnotes parse(final String xmlAsString) throws XmlException {
            return (CTFootnotes)getTypeLoader().parse(xmlAsString, CTFootnotes.type, null);
        }
        
        public static CTFootnotes parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTFootnotes)getTypeLoader().parse(xmlAsString, CTFootnotes.type, options);
        }
        
        public static CTFootnotes parse(final File file) throws XmlException, IOException {
            return (CTFootnotes)getTypeLoader().parse(file, CTFootnotes.type, null);
        }
        
        public static CTFootnotes parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTFootnotes)getTypeLoader().parse(file, CTFootnotes.type, options);
        }
        
        public static CTFootnotes parse(final URL u) throws XmlException, IOException {
            return (CTFootnotes)getTypeLoader().parse(u, CTFootnotes.type, null);
        }
        
        public static CTFootnotes parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTFootnotes)getTypeLoader().parse(u, CTFootnotes.type, options);
        }
        
        public static CTFootnotes parse(final InputStream is) throws XmlException, IOException {
            return (CTFootnotes)getTypeLoader().parse(is, CTFootnotes.type, null);
        }
        
        public static CTFootnotes parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTFootnotes)getTypeLoader().parse(is, CTFootnotes.type, options);
        }
        
        public static CTFootnotes parse(final Reader r) throws XmlException, IOException {
            return (CTFootnotes)getTypeLoader().parse(r, CTFootnotes.type, null);
        }
        
        public static CTFootnotes parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTFootnotes)getTypeLoader().parse(r, CTFootnotes.type, options);
        }
        
        public static CTFootnotes parse(final XMLStreamReader sr) throws XmlException {
            return (CTFootnotes)getTypeLoader().parse(sr, CTFootnotes.type, null);
        }
        
        public static CTFootnotes parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTFootnotes)getTypeLoader().parse(sr, CTFootnotes.type, options);
        }
        
        public static CTFootnotes parse(final Node node) throws XmlException {
            return (CTFootnotes)getTypeLoader().parse(node, CTFootnotes.type, null);
        }
        
        public static CTFootnotes parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTFootnotes)getTypeLoader().parse(node, CTFootnotes.type, options);
        }
        
        private Factory() {
        }
    }
}
