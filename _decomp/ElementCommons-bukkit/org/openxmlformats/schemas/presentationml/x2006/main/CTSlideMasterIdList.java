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
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTSlideMasterIdList extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctslidemasteridlist0b63type");
    
    List<CTSlideMasterIdListEntry> getSldMasterIdList();
    
    CTSlideMasterIdListEntry[] getSldMasterIdArray();
    
    CTSlideMasterIdListEntry getSldMasterIdArray(final int p0);
    
    int sizeOfSldMasterIdArray();
    
    void setSldMasterIdArray(final CTSlideMasterIdListEntry[] p0);
    
    void setSldMasterIdArray(final int p0, final CTSlideMasterIdListEntry p1);
    
    CTSlideMasterIdListEntry insertNewSldMasterId(final int p0);
    
    CTSlideMasterIdListEntry addNewSldMasterId();
    
    void removeSldMasterId(final int p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTSlideMasterIdList newInstance() {
            return (CTSlideMasterIdList)getTypeLoader().newInstance(CTSlideMasterIdList.type, null);
        }
        
        public static CTSlideMasterIdList newInstance(final XmlOptions options) {
            return (CTSlideMasterIdList)getTypeLoader().newInstance(CTSlideMasterIdList.type, options);
        }
        
        public static CTSlideMasterIdList parse(final String xmlAsString) throws XmlException {
            return (CTSlideMasterIdList)getTypeLoader().parse(xmlAsString, CTSlideMasterIdList.type, null);
        }
        
        public static CTSlideMasterIdList parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTSlideMasterIdList)getTypeLoader().parse(xmlAsString, CTSlideMasterIdList.type, options);
        }
        
        public static CTSlideMasterIdList parse(final File file) throws XmlException, IOException {
            return (CTSlideMasterIdList)getTypeLoader().parse(file, CTSlideMasterIdList.type, null);
        }
        
        public static CTSlideMasterIdList parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTSlideMasterIdList)getTypeLoader().parse(file, CTSlideMasterIdList.type, options);
        }
        
        public static CTSlideMasterIdList parse(final URL u) throws XmlException, IOException {
            return (CTSlideMasterIdList)getTypeLoader().parse(u, CTSlideMasterIdList.type, null);
        }
        
        public static CTSlideMasterIdList parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTSlideMasterIdList)getTypeLoader().parse(u, CTSlideMasterIdList.type, options);
        }
        
        public static CTSlideMasterIdList parse(final InputStream is) throws XmlException, IOException {
            return (CTSlideMasterIdList)getTypeLoader().parse(is, CTSlideMasterIdList.type, null);
        }
        
        public static CTSlideMasterIdList parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTSlideMasterIdList)getTypeLoader().parse(is, CTSlideMasterIdList.type, options);
        }
        
        public static CTSlideMasterIdList parse(final Reader r) throws XmlException, IOException {
            return (CTSlideMasterIdList)getTypeLoader().parse(r, CTSlideMasterIdList.type, null);
        }
        
        public static CTSlideMasterIdList parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTSlideMasterIdList)getTypeLoader().parse(r, CTSlideMasterIdList.type, options);
        }
        
        public static CTSlideMasterIdList parse(final XMLStreamReader sr) throws XmlException {
            return (CTSlideMasterIdList)getTypeLoader().parse(sr, CTSlideMasterIdList.type, null);
        }
        
        public static CTSlideMasterIdList parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTSlideMasterIdList)getTypeLoader().parse(sr, CTSlideMasterIdList.type, options);
        }
        
        public static CTSlideMasterIdList parse(final Node node) throws XmlException {
            return (CTSlideMasterIdList)getTypeLoader().parse(node, CTSlideMasterIdList.type, null);
        }
        
        public static CTSlideMasterIdList parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTSlideMasterIdList)getTypeLoader().parse(node, CTSlideMasterIdList.type, options);
        }
        
        private Factory() {
        }
    }
}
