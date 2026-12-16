// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main;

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

public interface CTConnectionSiteList extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctconnectionsitelistab9etype");
    
    List<CTConnectionSite> getCxnList();
    
    CTConnectionSite[] getCxnArray();
    
    CTConnectionSite getCxnArray(final int p0);
    
    int sizeOfCxnArray();
    
    void setCxnArray(final CTConnectionSite[] p0);
    
    void setCxnArray(final int p0, final CTConnectionSite p1);
    
    CTConnectionSite insertNewCxn(final int p0);
    
    CTConnectionSite addNewCxn();
    
    void removeCxn(final int p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTConnectionSiteList newInstance() {
            return (CTConnectionSiteList)getTypeLoader().newInstance(CTConnectionSiteList.type, null);
        }
        
        public static CTConnectionSiteList newInstance(final XmlOptions options) {
            return (CTConnectionSiteList)getTypeLoader().newInstance(CTConnectionSiteList.type, options);
        }
        
        public static CTConnectionSiteList parse(final String xmlAsString) throws XmlException {
            return (CTConnectionSiteList)getTypeLoader().parse(xmlAsString, CTConnectionSiteList.type, null);
        }
        
        public static CTConnectionSiteList parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTConnectionSiteList)getTypeLoader().parse(xmlAsString, CTConnectionSiteList.type, options);
        }
        
        public static CTConnectionSiteList parse(final File file) throws XmlException, IOException {
            return (CTConnectionSiteList)getTypeLoader().parse(file, CTConnectionSiteList.type, null);
        }
        
        public static CTConnectionSiteList parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTConnectionSiteList)getTypeLoader().parse(file, CTConnectionSiteList.type, options);
        }
        
        public static CTConnectionSiteList parse(final URL u) throws XmlException, IOException {
            return (CTConnectionSiteList)getTypeLoader().parse(u, CTConnectionSiteList.type, null);
        }
        
        public static CTConnectionSiteList parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTConnectionSiteList)getTypeLoader().parse(u, CTConnectionSiteList.type, options);
        }
        
        public static CTConnectionSiteList parse(final InputStream is) throws XmlException, IOException {
            return (CTConnectionSiteList)getTypeLoader().parse(is, CTConnectionSiteList.type, null);
        }
        
        public static CTConnectionSiteList parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTConnectionSiteList)getTypeLoader().parse(is, CTConnectionSiteList.type, options);
        }
        
        public static CTConnectionSiteList parse(final Reader r) throws XmlException, IOException {
            return (CTConnectionSiteList)getTypeLoader().parse(r, CTConnectionSiteList.type, null);
        }
        
        public static CTConnectionSiteList parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTConnectionSiteList)getTypeLoader().parse(r, CTConnectionSiteList.type, options);
        }
        
        public static CTConnectionSiteList parse(final XMLStreamReader sr) throws XmlException {
            return (CTConnectionSiteList)getTypeLoader().parse(sr, CTConnectionSiteList.type, null);
        }
        
        public static CTConnectionSiteList parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTConnectionSiteList)getTypeLoader().parse(sr, CTConnectionSiteList.type, options);
        }
        
        public static CTConnectionSiteList parse(final Node node) throws XmlException {
            return (CTConnectionSiteList)getTypeLoader().parse(node, CTConnectionSiteList.type, null);
        }
        
        public static CTConnectionSiteList parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTConnectionSiteList)getTypeLoader().parse(node, CTConnectionSiteList.type, options);
        }
        
        private Factory() {
        }
    }
}
