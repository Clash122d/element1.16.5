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

public interface CTSlideMasterIdListEntry extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctslidemasteridlistentryae7ftype");
    
    CTExtensionList getExtLst();
    
    boolean isSetExtLst();
    
    void setExtLst(final CTExtensionList p0);
    
    CTExtensionList addNewExtLst();
    
    void unsetExtLst();
    
    long getId();
    
    STSlideMasterId xgetId();
    
    boolean isSetId();
    
    void setId(final long p0);
    
    void xsetId(final STSlideMasterId p0);
    
    void unsetId();
    
    String getId2();
    
    STRelationshipId xgetId2();
    
    void setId2(final String p0);
    
    void xsetId2(final STRelationshipId p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTSlideMasterIdListEntry newInstance() {
            return (CTSlideMasterIdListEntry)getTypeLoader().newInstance(CTSlideMasterIdListEntry.type, null);
        }
        
        public static CTSlideMasterIdListEntry newInstance(final XmlOptions options) {
            return (CTSlideMasterIdListEntry)getTypeLoader().newInstance(CTSlideMasterIdListEntry.type, options);
        }
        
        public static CTSlideMasterIdListEntry parse(final String xmlAsString) throws XmlException {
            return (CTSlideMasterIdListEntry)getTypeLoader().parse(xmlAsString, CTSlideMasterIdListEntry.type, null);
        }
        
        public static CTSlideMasterIdListEntry parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTSlideMasterIdListEntry)getTypeLoader().parse(xmlAsString, CTSlideMasterIdListEntry.type, options);
        }
        
        public static CTSlideMasterIdListEntry parse(final File file) throws XmlException, IOException {
            return (CTSlideMasterIdListEntry)getTypeLoader().parse(file, CTSlideMasterIdListEntry.type, null);
        }
        
        public static CTSlideMasterIdListEntry parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTSlideMasterIdListEntry)getTypeLoader().parse(file, CTSlideMasterIdListEntry.type, options);
        }
        
        public static CTSlideMasterIdListEntry parse(final URL u) throws XmlException, IOException {
            return (CTSlideMasterIdListEntry)getTypeLoader().parse(u, CTSlideMasterIdListEntry.type, null);
        }
        
        public static CTSlideMasterIdListEntry parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTSlideMasterIdListEntry)getTypeLoader().parse(u, CTSlideMasterIdListEntry.type, options);
        }
        
        public static CTSlideMasterIdListEntry parse(final InputStream is) throws XmlException, IOException {
            return (CTSlideMasterIdListEntry)getTypeLoader().parse(is, CTSlideMasterIdListEntry.type, null);
        }
        
        public static CTSlideMasterIdListEntry parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTSlideMasterIdListEntry)getTypeLoader().parse(is, CTSlideMasterIdListEntry.type, options);
        }
        
        public static CTSlideMasterIdListEntry parse(final Reader r) throws XmlException, IOException {
            return (CTSlideMasterIdListEntry)getTypeLoader().parse(r, CTSlideMasterIdListEntry.type, null);
        }
        
        public static CTSlideMasterIdListEntry parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTSlideMasterIdListEntry)getTypeLoader().parse(r, CTSlideMasterIdListEntry.type, options);
        }
        
        public static CTSlideMasterIdListEntry parse(final XMLStreamReader sr) throws XmlException {
            return (CTSlideMasterIdListEntry)getTypeLoader().parse(sr, CTSlideMasterIdListEntry.type, null);
        }
        
        public static CTSlideMasterIdListEntry parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTSlideMasterIdListEntry)getTypeLoader().parse(sr, CTSlideMasterIdListEntry.type, options);
        }
        
        public static CTSlideMasterIdListEntry parse(final Node node) throws XmlException {
            return (CTSlideMasterIdListEntry)getTypeLoader().parse(node, CTSlideMasterIdListEntry.type, null);
        }
        
        public static CTSlideMasterIdListEntry parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTSlideMasterIdListEntry)getTypeLoader().parse(node, CTSlideMasterIdListEntry.type, options);
        }
        
        private Factory() {
        }
    }
}
