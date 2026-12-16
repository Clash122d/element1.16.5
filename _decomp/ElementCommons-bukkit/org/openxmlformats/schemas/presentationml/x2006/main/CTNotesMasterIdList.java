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

public interface CTNotesMasterIdList extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctnotesmasteridlist2853type");
    
    CTNotesMasterIdListEntry getNotesMasterId();
    
    boolean isSetNotesMasterId();
    
    void setNotesMasterId(final CTNotesMasterIdListEntry p0);
    
    CTNotesMasterIdListEntry addNewNotesMasterId();
    
    void unsetNotesMasterId();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTNotesMasterIdList newInstance() {
            return (CTNotesMasterIdList)getTypeLoader().newInstance(CTNotesMasterIdList.type, null);
        }
        
        public static CTNotesMasterIdList newInstance(final XmlOptions options) {
            return (CTNotesMasterIdList)getTypeLoader().newInstance(CTNotesMasterIdList.type, options);
        }
        
        public static CTNotesMasterIdList parse(final String xmlAsString) throws XmlException {
            return (CTNotesMasterIdList)getTypeLoader().parse(xmlAsString, CTNotesMasterIdList.type, null);
        }
        
        public static CTNotesMasterIdList parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTNotesMasterIdList)getTypeLoader().parse(xmlAsString, CTNotesMasterIdList.type, options);
        }
        
        public static CTNotesMasterIdList parse(final File file) throws XmlException, IOException {
            return (CTNotesMasterIdList)getTypeLoader().parse(file, CTNotesMasterIdList.type, null);
        }
        
        public static CTNotesMasterIdList parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTNotesMasterIdList)getTypeLoader().parse(file, CTNotesMasterIdList.type, options);
        }
        
        public static CTNotesMasterIdList parse(final URL u) throws XmlException, IOException {
            return (CTNotesMasterIdList)getTypeLoader().parse(u, CTNotesMasterIdList.type, null);
        }
        
        public static CTNotesMasterIdList parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTNotesMasterIdList)getTypeLoader().parse(u, CTNotesMasterIdList.type, options);
        }
        
        public static CTNotesMasterIdList parse(final InputStream is) throws XmlException, IOException {
            return (CTNotesMasterIdList)getTypeLoader().parse(is, CTNotesMasterIdList.type, null);
        }
        
        public static CTNotesMasterIdList parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTNotesMasterIdList)getTypeLoader().parse(is, CTNotesMasterIdList.type, options);
        }
        
        public static CTNotesMasterIdList parse(final Reader r) throws XmlException, IOException {
            return (CTNotesMasterIdList)getTypeLoader().parse(r, CTNotesMasterIdList.type, null);
        }
        
        public static CTNotesMasterIdList parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTNotesMasterIdList)getTypeLoader().parse(r, CTNotesMasterIdList.type, options);
        }
        
        public static CTNotesMasterIdList parse(final XMLStreamReader sr) throws XmlException {
            return (CTNotesMasterIdList)getTypeLoader().parse(sr, CTNotesMasterIdList.type, null);
        }
        
        public static CTNotesMasterIdList parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTNotesMasterIdList)getTypeLoader().parse(sr, CTNotesMasterIdList.type, options);
        }
        
        public static CTNotesMasterIdList parse(final Node node) throws XmlException {
            return (CTNotesMasterIdList)getTypeLoader().parse(node, CTNotesMasterIdList.type, null);
        }
        
        public static CTNotesMasterIdList parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTNotesMasterIdList)getTypeLoader().parse(node, CTNotesMasterIdList.type, options);
        }
        
        private Factory() {
        }
    }
}
