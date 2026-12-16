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

public interface CTExternalReferences extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctexternalreferencesd77ctype");
    
    List<CTExternalReference> getExternalReferenceList();
    
    CTExternalReference[] getExternalReferenceArray();
    
    CTExternalReference getExternalReferenceArray(final int p0);
    
    int sizeOfExternalReferenceArray();
    
    void setExternalReferenceArray(final CTExternalReference[] p0);
    
    void setExternalReferenceArray(final int p0, final CTExternalReference p1);
    
    CTExternalReference insertNewExternalReference(final int p0);
    
    CTExternalReference addNewExternalReference();
    
    void removeExternalReference(final int p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTExternalReferences newInstance() {
            return (CTExternalReferences)getTypeLoader().newInstance(CTExternalReferences.type, null);
        }
        
        public static CTExternalReferences newInstance(final XmlOptions options) {
            return (CTExternalReferences)getTypeLoader().newInstance(CTExternalReferences.type, options);
        }
        
        public static CTExternalReferences parse(final String xmlAsString) throws XmlException {
            return (CTExternalReferences)getTypeLoader().parse(xmlAsString, CTExternalReferences.type, null);
        }
        
        public static CTExternalReferences parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTExternalReferences)getTypeLoader().parse(xmlAsString, CTExternalReferences.type, options);
        }
        
        public static CTExternalReferences parse(final File file) throws XmlException, IOException {
            return (CTExternalReferences)getTypeLoader().parse(file, CTExternalReferences.type, null);
        }
        
        public static CTExternalReferences parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTExternalReferences)getTypeLoader().parse(file, CTExternalReferences.type, options);
        }
        
        public static CTExternalReferences parse(final URL u) throws XmlException, IOException {
            return (CTExternalReferences)getTypeLoader().parse(u, CTExternalReferences.type, null);
        }
        
        public static CTExternalReferences parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTExternalReferences)getTypeLoader().parse(u, CTExternalReferences.type, options);
        }
        
        public static CTExternalReferences parse(final InputStream is) throws XmlException, IOException {
            return (CTExternalReferences)getTypeLoader().parse(is, CTExternalReferences.type, null);
        }
        
        public static CTExternalReferences parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTExternalReferences)getTypeLoader().parse(is, CTExternalReferences.type, options);
        }
        
        public static CTExternalReferences parse(final Reader r) throws XmlException, IOException {
            return (CTExternalReferences)getTypeLoader().parse(r, CTExternalReferences.type, null);
        }
        
        public static CTExternalReferences parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTExternalReferences)getTypeLoader().parse(r, CTExternalReferences.type, options);
        }
        
        public static CTExternalReferences parse(final XMLStreamReader sr) throws XmlException {
            return (CTExternalReferences)getTypeLoader().parse(sr, CTExternalReferences.type, null);
        }
        
        public static CTExternalReferences parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTExternalReferences)getTypeLoader().parse(sr, CTExternalReferences.type, options);
        }
        
        public static CTExternalReferences parse(final Node node) throws XmlException {
            return (CTExternalReferences)getTypeLoader().parse(node, CTExternalReferences.type, null);
        }
        
        public static CTExternalReferences parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTExternalReferences)getTypeLoader().parse(node, CTExternalReferences.type, options);
        }
        
        private Factory() {
        }
    }
}
