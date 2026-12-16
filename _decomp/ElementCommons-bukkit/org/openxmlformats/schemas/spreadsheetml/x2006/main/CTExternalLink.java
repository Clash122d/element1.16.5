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
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTExternalLink extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctexternallink966etype");
    
    CTExternalBook getExternalBook();
    
    boolean isSetExternalBook();
    
    void setExternalBook(final CTExternalBook p0);
    
    CTExternalBook addNewExternalBook();
    
    void unsetExternalBook();
    
    CTDdeLink getDdeLink();
    
    boolean isSetDdeLink();
    
    void setDdeLink(final CTDdeLink p0);
    
    CTDdeLink addNewDdeLink();
    
    void unsetDdeLink();
    
    CTOleLink getOleLink();
    
    boolean isSetOleLink();
    
    void setOleLink(final CTOleLink p0);
    
    CTOleLink addNewOleLink();
    
    void unsetOleLink();
    
    CTExtensionList getExtLst();
    
    boolean isSetExtLst();
    
    void setExtLst(final CTExtensionList p0);
    
    CTExtensionList addNewExtLst();
    
    void unsetExtLst();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTExternalLink newInstance() {
            return (CTExternalLink)getTypeLoader().newInstance(CTExternalLink.type, null);
        }
        
        public static CTExternalLink newInstance(final XmlOptions options) {
            return (CTExternalLink)getTypeLoader().newInstance(CTExternalLink.type, options);
        }
        
        public static CTExternalLink parse(final String xmlAsString) throws XmlException {
            return (CTExternalLink)getTypeLoader().parse(xmlAsString, CTExternalLink.type, null);
        }
        
        public static CTExternalLink parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTExternalLink)getTypeLoader().parse(xmlAsString, CTExternalLink.type, options);
        }
        
        public static CTExternalLink parse(final File file) throws XmlException, IOException {
            return (CTExternalLink)getTypeLoader().parse(file, CTExternalLink.type, null);
        }
        
        public static CTExternalLink parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTExternalLink)getTypeLoader().parse(file, CTExternalLink.type, options);
        }
        
        public static CTExternalLink parse(final URL u) throws XmlException, IOException {
            return (CTExternalLink)getTypeLoader().parse(u, CTExternalLink.type, null);
        }
        
        public static CTExternalLink parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTExternalLink)getTypeLoader().parse(u, CTExternalLink.type, options);
        }
        
        public static CTExternalLink parse(final InputStream is) throws XmlException, IOException {
            return (CTExternalLink)getTypeLoader().parse(is, CTExternalLink.type, null);
        }
        
        public static CTExternalLink parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTExternalLink)getTypeLoader().parse(is, CTExternalLink.type, options);
        }
        
        public static CTExternalLink parse(final Reader r) throws XmlException, IOException {
            return (CTExternalLink)getTypeLoader().parse(r, CTExternalLink.type, null);
        }
        
        public static CTExternalLink parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTExternalLink)getTypeLoader().parse(r, CTExternalLink.type, options);
        }
        
        public static CTExternalLink parse(final XMLStreamReader sr) throws XmlException {
            return (CTExternalLink)getTypeLoader().parse(sr, CTExternalLink.type, null);
        }
        
        public static CTExternalLink parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTExternalLink)getTypeLoader().parse(sr, CTExternalLink.type, options);
        }
        
        public static CTExternalLink parse(final Node node) throws XmlException {
            return (CTExternalLink)getTypeLoader().parse(node, CTExternalLink.type, null);
        }
        
        public static CTExternalLink parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTExternalLink)getTypeLoader().parse(node, CTExternalLink.type, options);
        }
        
        private Factory() {
        }
    }
}
