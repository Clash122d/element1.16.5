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

public interface CTSlideIdListEntry extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctslideidlistentry427dtype");
    
    CTExtensionList getExtLst();
    
    boolean isSetExtLst();
    
    void setExtLst(final CTExtensionList p0);
    
    CTExtensionList addNewExtLst();
    
    void unsetExtLst();
    
    long getId();
    
    STSlideId xgetId();
    
    void setId(final long p0);
    
    void xsetId(final STSlideId p0);
    
    String getId2();
    
    STRelationshipId xgetId2();
    
    void setId2(final String p0);
    
    void xsetId2(final STRelationshipId p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTSlideIdListEntry newInstance() {
            return (CTSlideIdListEntry)getTypeLoader().newInstance(CTSlideIdListEntry.type, null);
        }
        
        public static CTSlideIdListEntry newInstance(final XmlOptions options) {
            return (CTSlideIdListEntry)getTypeLoader().newInstance(CTSlideIdListEntry.type, options);
        }
        
        public static CTSlideIdListEntry parse(final String xmlAsString) throws XmlException {
            return (CTSlideIdListEntry)getTypeLoader().parse(xmlAsString, CTSlideIdListEntry.type, null);
        }
        
        public static CTSlideIdListEntry parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTSlideIdListEntry)getTypeLoader().parse(xmlAsString, CTSlideIdListEntry.type, options);
        }
        
        public static CTSlideIdListEntry parse(final File file) throws XmlException, IOException {
            return (CTSlideIdListEntry)getTypeLoader().parse(file, CTSlideIdListEntry.type, null);
        }
        
        public static CTSlideIdListEntry parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTSlideIdListEntry)getTypeLoader().parse(file, CTSlideIdListEntry.type, options);
        }
        
        public static CTSlideIdListEntry parse(final URL u) throws XmlException, IOException {
            return (CTSlideIdListEntry)getTypeLoader().parse(u, CTSlideIdListEntry.type, null);
        }
        
        public static CTSlideIdListEntry parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTSlideIdListEntry)getTypeLoader().parse(u, CTSlideIdListEntry.type, options);
        }
        
        public static CTSlideIdListEntry parse(final InputStream is) throws XmlException, IOException {
            return (CTSlideIdListEntry)getTypeLoader().parse(is, CTSlideIdListEntry.type, null);
        }
        
        public static CTSlideIdListEntry parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTSlideIdListEntry)getTypeLoader().parse(is, CTSlideIdListEntry.type, options);
        }
        
        public static CTSlideIdListEntry parse(final Reader r) throws XmlException, IOException {
            return (CTSlideIdListEntry)getTypeLoader().parse(r, CTSlideIdListEntry.type, null);
        }
        
        public static CTSlideIdListEntry parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTSlideIdListEntry)getTypeLoader().parse(r, CTSlideIdListEntry.type, options);
        }
        
        public static CTSlideIdListEntry parse(final XMLStreamReader sr) throws XmlException {
            return (CTSlideIdListEntry)getTypeLoader().parse(sr, CTSlideIdListEntry.type, null);
        }
        
        public static CTSlideIdListEntry parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTSlideIdListEntry)getTypeLoader().parse(sr, CTSlideIdListEntry.type, options);
        }
        
        public static CTSlideIdListEntry parse(final Node node) throws XmlException {
            return (CTSlideIdListEntry)getTypeLoader().parse(node, CTSlideIdListEntry.type, null);
        }
        
        public static CTSlideIdListEntry parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTSlideIdListEntry)getTypeLoader().parse(node, CTSlideIdListEntry.type, options);
        }
        
        private Factory() {
        }
    }
}
