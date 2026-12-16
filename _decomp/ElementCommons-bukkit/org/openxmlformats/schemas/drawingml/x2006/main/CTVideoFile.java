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
import org.apache.xmlbeans.XmlString;
import org.openxmlformats.schemas.officeDocument.x2006.relationships.STRelationshipId;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTVideoFile extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctvideofile85c8type");
    
    CTOfficeArtExtensionList getExtLst();
    
    boolean isSetExtLst();
    
    void setExtLst(final CTOfficeArtExtensionList p0);
    
    CTOfficeArtExtensionList addNewExtLst();
    
    void unsetExtLst();
    
    String getLink();
    
    STRelationshipId xgetLink();
    
    void setLink(final String p0);
    
    void xsetLink(final STRelationshipId p0);
    
    String getContentType();
    
    XmlString xgetContentType();
    
    boolean isSetContentType();
    
    void setContentType(final String p0);
    
    void xsetContentType(final XmlString p0);
    
    void unsetContentType();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTVideoFile newInstance() {
            return (CTVideoFile)getTypeLoader().newInstance(CTVideoFile.type, null);
        }
        
        public static CTVideoFile newInstance(final XmlOptions options) {
            return (CTVideoFile)getTypeLoader().newInstance(CTVideoFile.type, options);
        }
        
        public static CTVideoFile parse(final String xmlAsString) throws XmlException {
            return (CTVideoFile)getTypeLoader().parse(xmlAsString, CTVideoFile.type, null);
        }
        
        public static CTVideoFile parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTVideoFile)getTypeLoader().parse(xmlAsString, CTVideoFile.type, options);
        }
        
        public static CTVideoFile parse(final File file) throws XmlException, IOException {
            return (CTVideoFile)getTypeLoader().parse(file, CTVideoFile.type, null);
        }
        
        public static CTVideoFile parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTVideoFile)getTypeLoader().parse(file, CTVideoFile.type, options);
        }
        
        public static CTVideoFile parse(final URL u) throws XmlException, IOException {
            return (CTVideoFile)getTypeLoader().parse(u, CTVideoFile.type, null);
        }
        
        public static CTVideoFile parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTVideoFile)getTypeLoader().parse(u, CTVideoFile.type, options);
        }
        
        public static CTVideoFile parse(final InputStream is) throws XmlException, IOException {
            return (CTVideoFile)getTypeLoader().parse(is, CTVideoFile.type, null);
        }
        
        public static CTVideoFile parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTVideoFile)getTypeLoader().parse(is, CTVideoFile.type, options);
        }
        
        public static CTVideoFile parse(final Reader r) throws XmlException, IOException {
            return (CTVideoFile)getTypeLoader().parse(r, CTVideoFile.type, null);
        }
        
        public static CTVideoFile parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTVideoFile)getTypeLoader().parse(r, CTVideoFile.type, options);
        }
        
        public static CTVideoFile parse(final XMLStreamReader sr) throws XmlException {
            return (CTVideoFile)getTypeLoader().parse(sr, CTVideoFile.type, null);
        }
        
        public static CTVideoFile parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTVideoFile)getTypeLoader().parse(sr, CTVideoFile.type, options);
        }
        
        public static CTVideoFile parse(final Node node) throws XmlException {
            return (CTVideoFile)getTypeLoader().parse(node, CTVideoFile.type, null);
        }
        
        public static CTVideoFile parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTVideoFile)getTypeLoader().parse(node, CTVideoFile.type, options);
        }
        
        private Factory() {
        }
    }
}
