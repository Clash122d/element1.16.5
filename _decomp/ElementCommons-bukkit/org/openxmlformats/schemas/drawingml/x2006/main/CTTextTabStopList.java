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

public interface CTTextTabStopList extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cttexttabstoplistf539type");
    
    List<CTTextTabStop> getTabList();
    
    CTTextTabStop[] getTabArray();
    
    CTTextTabStop getTabArray(final int p0);
    
    int sizeOfTabArray();
    
    void setTabArray(final CTTextTabStop[] p0);
    
    void setTabArray(final int p0, final CTTextTabStop p1);
    
    CTTextTabStop insertNewTab(final int p0);
    
    CTTextTabStop addNewTab();
    
    void removeTab(final int p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTTextTabStopList newInstance() {
            return (CTTextTabStopList)getTypeLoader().newInstance(CTTextTabStopList.type, null);
        }
        
        public static CTTextTabStopList newInstance(final XmlOptions options) {
            return (CTTextTabStopList)getTypeLoader().newInstance(CTTextTabStopList.type, options);
        }
        
        public static CTTextTabStopList parse(final String xmlAsString) throws XmlException {
            return (CTTextTabStopList)getTypeLoader().parse(xmlAsString, CTTextTabStopList.type, null);
        }
        
        public static CTTextTabStopList parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTTextTabStopList)getTypeLoader().parse(xmlAsString, CTTextTabStopList.type, options);
        }
        
        public static CTTextTabStopList parse(final File file) throws XmlException, IOException {
            return (CTTextTabStopList)getTypeLoader().parse(file, CTTextTabStopList.type, null);
        }
        
        public static CTTextTabStopList parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTTextTabStopList)getTypeLoader().parse(file, CTTextTabStopList.type, options);
        }
        
        public static CTTextTabStopList parse(final URL u) throws XmlException, IOException {
            return (CTTextTabStopList)getTypeLoader().parse(u, CTTextTabStopList.type, null);
        }
        
        public static CTTextTabStopList parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTTextTabStopList)getTypeLoader().parse(u, CTTextTabStopList.type, options);
        }
        
        public static CTTextTabStopList parse(final InputStream is) throws XmlException, IOException {
            return (CTTextTabStopList)getTypeLoader().parse(is, CTTextTabStopList.type, null);
        }
        
        public static CTTextTabStopList parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTTextTabStopList)getTypeLoader().parse(is, CTTextTabStopList.type, options);
        }
        
        public static CTTextTabStopList parse(final Reader r) throws XmlException, IOException {
            return (CTTextTabStopList)getTypeLoader().parse(r, CTTextTabStopList.type, null);
        }
        
        public static CTTextTabStopList parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTTextTabStopList)getTypeLoader().parse(r, CTTextTabStopList.type, options);
        }
        
        public static CTTextTabStopList parse(final XMLStreamReader sr) throws XmlException {
            return (CTTextTabStopList)getTypeLoader().parse(sr, CTTextTabStopList.type, null);
        }
        
        public static CTTextTabStopList parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTTextTabStopList)getTypeLoader().parse(sr, CTTextTabStopList.type, options);
        }
        
        public static CTTextTabStopList parse(final Node node) throws XmlException {
            return (CTTextTabStopList)getTypeLoader().parse(node, CTTextTabStopList.type, null);
        }
        
        public static CTTextTabStopList parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTTextTabStopList)getTypeLoader().parse(node, CTTextTabStopList.type, options);
        }
        
        private Factory() {
        }
    }
}
