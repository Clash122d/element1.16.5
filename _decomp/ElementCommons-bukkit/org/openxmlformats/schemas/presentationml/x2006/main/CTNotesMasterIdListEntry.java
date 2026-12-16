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
import org.openxmlformats.schemas.officeDocument.x2006.relationships.STRelationshipId;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTNotesMasterIdListEntry extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctnotesmasteridlistentry278ftype");
    
    CTExtensionList getExtLst();
    
    boolean isSetExtLst();
    
    void setExtLst(final CTExtensionList p0);
    
    CTExtensionList addNewExtLst();
    
    void unsetExtLst();
    
    String getId();
    
    STRelationshipId xgetId();
    
    void setId(final String p0);
    
    void xsetId(final STRelationshipId p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTNotesMasterIdListEntry newInstance() {
            return (CTNotesMasterIdListEntry)getTypeLoader().newInstance(CTNotesMasterIdListEntry.type, null);
        }
        
        public static CTNotesMasterIdListEntry newInstance(final XmlOptions options) {
            return (CTNotesMasterIdListEntry)getTypeLoader().newInstance(CTNotesMasterIdListEntry.type, options);
        }
        
        public static CTNotesMasterIdListEntry parse(final String xmlAsString) throws XmlException {
            return (CTNotesMasterIdListEntry)getTypeLoader().parse(xmlAsString, CTNotesMasterIdListEntry.type, null);
        }
        
        public static CTNotesMasterIdListEntry parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTNotesMasterIdListEntry)getTypeLoader().parse(xmlAsString, CTNotesMasterIdListEntry.type, options);
        }
        
        public static CTNotesMasterIdListEntry parse(final File file) throws XmlException, IOException {
            return (CTNotesMasterIdListEntry)getTypeLoader().parse(file, CTNotesMasterIdListEntry.type, null);
        }
        
        public static CTNotesMasterIdListEntry parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTNotesMasterIdListEntry)getTypeLoader().parse(file, CTNotesMasterIdListEntry.type, options);
        }
        
        public static CTNotesMasterIdListEntry parse(final URL u) throws XmlException, IOException {
            return (CTNotesMasterIdListEntry)getTypeLoader().parse(u, CTNotesMasterIdListEntry.type, null);
        }
        
        public static CTNotesMasterIdListEntry parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTNotesMasterIdListEntry)getTypeLoader().parse(u, CTNotesMasterIdListEntry.type, options);
        }
        
        public static CTNotesMasterIdListEntry parse(final InputStream is) throws XmlException, IOException {
            return (CTNotesMasterIdListEntry)getTypeLoader().parse(is, CTNotesMasterIdListEntry.type, null);
        }
        
        public static CTNotesMasterIdListEntry parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTNotesMasterIdListEntry)getTypeLoader().parse(is, CTNotesMasterIdListEntry.type, options);
        }
        
        public static CTNotesMasterIdListEntry parse(final Reader r) throws XmlException, IOException {
            return (CTNotesMasterIdListEntry)getTypeLoader().parse(r, CTNotesMasterIdListEntry.type, null);
        }
        
        public static CTNotesMasterIdListEntry parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTNotesMasterIdListEntry)getTypeLoader().parse(r, CTNotesMasterIdListEntry.type, options);
        }
        
        public static CTNotesMasterIdListEntry parse(final XMLStreamReader sr) throws XmlException {
            return (CTNotesMasterIdListEntry)getTypeLoader().parse(sr, CTNotesMasterIdListEntry.type, null);
        }
        
        public static CTNotesMasterIdListEntry parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTNotesMasterIdListEntry)getTypeLoader().parse(sr, CTNotesMasterIdListEntry.type, options);
        }
        
        public static CTNotesMasterIdListEntry parse(final Node node) throws XmlException {
            return (CTNotesMasterIdListEntry)getTypeLoader().parse(node, CTNotesMasterIdListEntry.type, null);
        }
        
        public static CTNotesMasterIdListEntry parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTNotesMasterIdListEntry)getTypeLoader().parse(node, CTNotesMasterIdListEntry.type, options);
        }
        
        private Factory() {
        }
    }
}
