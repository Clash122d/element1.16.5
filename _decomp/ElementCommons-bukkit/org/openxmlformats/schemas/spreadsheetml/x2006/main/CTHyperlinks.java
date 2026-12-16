// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main;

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

public interface CTHyperlinks extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cthyperlinks6416type");
    
    List<CTHyperlink> getHyperlinkList();
    
    CTHyperlink[] getHyperlinkArray();
    
    CTHyperlink getHyperlinkArray(final int p0);
    
    int sizeOfHyperlinkArray();
    
    void setHyperlinkArray(final CTHyperlink[] p0);
    
    void setHyperlinkArray(final int p0, final CTHyperlink p1);
    
    CTHyperlink insertNewHyperlink(final int p0);
    
    CTHyperlink addNewHyperlink();
    
    void removeHyperlink(final int p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTHyperlinks newInstance() {
            return (CTHyperlinks)getTypeLoader().newInstance(CTHyperlinks.type, null);
        }
        
        public static CTHyperlinks newInstance(final XmlOptions options) {
            return (CTHyperlinks)getTypeLoader().newInstance(CTHyperlinks.type, options);
        }
        
        public static CTHyperlinks parse(final String xmlAsString) throws XmlException {
            return (CTHyperlinks)getTypeLoader().parse(xmlAsString, CTHyperlinks.type, null);
        }
        
        public static CTHyperlinks parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTHyperlinks)getTypeLoader().parse(xmlAsString, CTHyperlinks.type, options);
        }
        
        public static CTHyperlinks parse(final File file) throws XmlException, IOException {
            return (CTHyperlinks)getTypeLoader().parse(file, CTHyperlinks.type, null);
        }
        
        public static CTHyperlinks parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTHyperlinks)getTypeLoader().parse(file, CTHyperlinks.type, options);
        }
        
        public static CTHyperlinks parse(final URL u) throws XmlException, IOException {
            return (CTHyperlinks)getTypeLoader().parse(u, CTHyperlinks.type, null);
        }
        
        public static CTHyperlinks parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTHyperlinks)getTypeLoader().parse(u, CTHyperlinks.type, options);
        }
        
        public static CTHyperlinks parse(final InputStream is) throws XmlException, IOException {
            return (CTHyperlinks)getTypeLoader().parse(is, CTHyperlinks.type, null);
        }
        
        public static CTHyperlinks parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTHyperlinks)getTypeLoader().parse(is, CTHyperlinks.type, options);
        }
        
        public static CTHyperlinks parse(final Reader r) throws XmlException, IOException {
            return (CTHyperlinks)getTypeLoader().parse(r, CTHyperlinks.type, null);
        }
        
        public static CTHyperlinks parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTHyperlinks)getTypeLoader().parse(r, CTHyperlinks.type, options);
        }
        
        public static CTHyperlinks parse(final XMLStreamReader sr) throws XmlException {
            return (CTHyperlinks)getTypeLoader().parse(sr, CTHyperlinks.type, null);
        }
        
        public static CTHyperlinks parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTHyperlinks)getTypeLoader().parse(sr, CTHyperlinks.type, options);
        }
        
        public static CTHyperlinks parse(final Node node) throws XmlException {
            return (CTHyperlinks)getTypeLoader().parse(node, CTHyperlinks.type, null);
        }
        
        public static CTHyperlinks parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTHyperlinks)getTypeLoader().parse(node, CTHyperlinks.type, options);
        }
        
        private Factory() {
        }
    }
}
