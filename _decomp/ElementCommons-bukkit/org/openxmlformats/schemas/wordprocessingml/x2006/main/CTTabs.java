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

public interface CTTabs extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cttabsa2aatype");
    
    List<CTTabStop> getTabList();
    
    CTTabStop[] getTabArray();
    
    CTTabStop getTabArray(final int p0);
    
    int sizeOfTabArray();
    
    void setTabArray(final CTTabStop[] p0);
    
    void setTabArray(final int p0, final CTTabStop p1);
    
    CTTabStop insertNewTab(final int p0);
    
    CTTabStop addNewTab();
    
    void removeTab(final int p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTTabs newInstance() {
            return (CTTabs)getTypeLoader().newInstance(CTTabs.type, null);
        }
        
        public static CTTabs newInstance(final XmlOptions options) {
            return (CTTabs)getTypeLoader().newInstance(CTTabs.type, options);
        }
        
        public static CTTabs parse(final String xmlAsString) throws XmlException {
            return (CTTabs)getTypeLoader().parse(xmlAsString, CTTabs.type, null);
        }
        
        public static CTTabs parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTTabs)getTypeLoader().parse(xmlAsString, CTTabs.type, options);
        }
        
        public static CTTabs parse(final File file) throws XmlException, IOException {
            return (CTTabs)getTypeLoader().parse(file, CTTabs.type, null);
        }
        
        public static CTTabs parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTTabs)getTypeLoader().parse(file, CTTabs.type, options);
        }
        
        public static CTTabs parse(final URL u) throws XmlException, IOException {
            return (CTTabs)getTypeLoader().parse(u, CTTabs.type, null);
        }
        
        public static CTTabs parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTTabs)getTypeLoader().parse(u, CTTabs.type, options);
        }
        
        public static CTTabs parse(final InputStream is) throws XmlException, IOException {
            return (CTTabs)getTypeLoader().parse(is, CTTabs.type, null);
        }
        
        public static CTTabs parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTTabs)getTypeLoader().parse(is, CTTabs.type, options);
        }
        
        public static CTTabs parse(final Reader r) throws XmlException, IOException {
            return (CTTabs)getTypeLoader().parse(r, CTTabs.type, null);
        }
        
        public static CTTabs parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTTabs)getTypeLoader().parse(r, CTTabs.type, options);
        }
        
        public static CTTabs parse(final XMLStreamReader sr) throws XmlException {
            return (CTTabs)getTypeLoader().parse(sr, CTTabs.type, null);
        }
        
        public static CTTabs parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTTabs)getTypeLoader().parse(sr, CTTabs.type, options);
        }
        
        public static CTTabs parse(final Node node) throws XmlException {
            return (CTTabs)getTypeLoader().parse(node, CTTabs.type, null);
        }
        
        public static CTTabs parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTTabs)getTypeLoader().parse(node, CTTabs.type, options);
        }
        
        private Factory() {
        }
    }
}
