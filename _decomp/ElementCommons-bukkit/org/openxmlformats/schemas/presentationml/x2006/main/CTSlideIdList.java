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

public interface CTSlideIdList extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctslideidlist70a5type");
    
    List<CTSlideIdListEntry> getSldIdList();
    
    CTSlideIdListEntry[] getSldIdArray();
    
    CTSlideIdListEntry getSldIdArray(final int p0);
    
    int sizeOfSldIdArray();
    
    void setSldIdArray(final CTSlideIdListEntry[] p0);
    
    void setSldIdArray(final int p0, final CTSlideIdListEntry p1);
    
    CTSlideIdListEntry insertNewSldId(final int p0);
    
    CTSlideIdListEntry addNewSldId();
    
    void removeSldId(final int p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTSlideIdList newInstance() {
            return (CTSlideIdList)getTypeLoader().newInstance(CTSlideIdList.type, null);
        }
        
        public static CTSlideIdList newInstance(final XmlOptions options) {
            return (CTSlideIdList)getTypeLoader().newInstance(CTSlideIdList.type, options);
        }
        
        public static CTSlideIdList parse(final String xmlAsString) throws XmlException {
            return (CTSlideIdList)getTypeLoader().parse(xmlAsString, CTSlideIdList.type, null);
        }
        
        public static CTSlideIdList parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTSlideIdList)getTypeLoader().parse(xmlAsString, CTSlideIdList.type, options);
        }
        
        public static CTSlideIdList parse(final File file) throws XmlException, IOException {
            return (CTSlideIdList)getTypeLoader().parse(file, CTSlideIdList.type, null);
        }
        
        public static CTSlideIdList parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTSlideIdList)getTypeLoader().parse(file, CTSlideIdList.type, options);
        }
        
        public static CTSlideIdList parse(final URL u) throws XmlException, IOException {
            return (CTSlideIdList)getTypeLoader().parse(u, CTSlideIdList.type, null);
        }
        
        public static CTSlideIdList parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTSlideIdList)getTypeLoader().parse(u, CTSlideIdList.type, options);
        }
        
        public static CTSlideIdList parse(final InputStream is) throws XmlException, IOException {
            return (CTSlideIdList)getTypeLoader().parse(is, CTSlideIdList.type, null);
        }
        
        public static CTSlideIdList parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTSlideIdList)getTypeLoader().parse(is, CTSlideIdList.type, options);
        }
        
        public static CTSlideIdList parse(final Reader r) throws XmlException, IOException {
            return (CTSlideIdList)getTypeLoader().parse(r, CTSlideIdList.type, null);
        }
        
        public static CTSlideIdList parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTSlideIdList)getTypeLoader().parse(r, CTSlideIdList.type, options);
        }
        
        public static CTSlideIdList parse(final XMLStreamReader sr) throws XmlException {
            return (CTSlideIdList)getTypeLoader().parse(sr, CTSlideIdList.type, null);
        }
        
        public static CTSlideIdList parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTSlideIdList)getTypeLoader().parse(sr, CTSlideIdList.type, options);
        }
        
        public static CTSlideIdList parse(final Node node) throws XmlException {
            return (CTSlideIdList)getTypeLoader().parse(node, CTSlideIdList.type, null);
        }
        
        public static CTSlideIdList parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTSlideIdList)getTypeLoader().parse(node, CTSlideIdList.type, options);
        }
        
        private Factory() {
        }
    }
}
