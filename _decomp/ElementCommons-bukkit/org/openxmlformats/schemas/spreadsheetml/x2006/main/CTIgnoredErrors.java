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

public interface CTIgnoredErrors extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctignorederrorsbebctype");
    
    List<CTIgnoredError> getIgnoredErrorList();
    
    CTIgnoredError[] getIgnoredErrorArray();
    
    CTIgnoredError getIgnoredErrorArray(final int p0);
    
    int sizeOfIgnoredErrorArray();
    
    void setIgnoredErrorArray(final CTIgnoredError[] p0);
    
    void setIgnoredErrorArray(final int p0, final CTIgnoredError p1);
    
    CTIgnoredError insertNewIgnoredError(final int p0);
    
    CTIgnoredError addNewIgnoredError();
    
    void removeIgnoredError(final int p0);
    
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
        
        public static CTIgnoredErrors newInstance() {
            return (CTIgnoredErrors)getTypeLoader().newInstance(CTIgnoredErrors.type, null);
        }
        
        public static CTIgnoredErrors newInstance(final XmlOptions options) {
            return (CTIgnoredErrors)getTypeLoader().newInstance(CTIgnoredErrors.type, options);
        }
        
        public static CTIgnoredErrors parse(final String xmlAsString) throws XmlException {
            return (CTIgnoredErrors)getTypeLoader().parse(xmlAsString, CTIgnoredErrors.type, null);
        }
        
        public static CTIgnoredErrors parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTIgnoredErrors)getTypeLoader().parse(xmlAsString, CTIgnoredErrors.type, options);
        }
        
        public static CTIgnoredErrors parse(final File file) throws XmlException, IOException {
            return (CTIgnoredErrors)getTypeLoader().parse(file, CTIgnoredErrors.type, null);
        }
        
        public static CTIgnoredErrors parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTIgnoredErrors)getTypeLoader().parse(file, CTIgnoredErrors.type, options);
        }
        
        public static CTIgnoredErrors parse(final URL u) throws XmlException, IOException {
            return (CTIgnoredErrors)getTypeLoader().parse(u, CTIgnoredErrors.type, null);
        }
        
        public static CTIgnoredErrors parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTIgnoredErrors)getTypeLoader().parse(u, CTIgnoredErrors.type, options);
        }
        
        public static CTIgnoredErrors parse(final InputStream is) throws XmlException, IOException {
            return (CTIgnoredErrors)getTypeLoader().parse(is, CTIgnoredErrors.type, null);
        }
        
        public static CTIgnoredErrors parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTIgnoredErrors)getTypeLoader().parse(is, CTIgnoredErrors.type, options);
        }
        
        public static CTIgnoredErrors parse(final Reader r) throws XmlException, IOException {
            return (CTIgnoredErrors)getTypeLoader().parse(r, CTIgnoredErrors.type, null);
        }
        
        public static CTIgnoredErrors parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTIgnoredErrors)getTypeLoader().parse(r, CTIgnoredErrors.type, options);
        }
        
        public static CTIgnoredErrors parse(final XMLStreamReader sr) throws XmlException {
            return (CTIgnoredErrors)getTypeLoader().parse(sr, CTIgnoredErrors.type, null);
        }
        
        public static CTIgnoredErrors parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTIgnoredErrors)getTypeLoader().parse(sr, CTIgnoredErrors.type, options);
        }
        
        public static CTIgnoredErrors parse(final Node node) throws XmlException {
            return (CTIgnoredErrors)getTypeLoader().parse(node, CTIgnoredErrors.type, null);
        }
        
        public static CTIgnoredErrors parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTIgnoredErrors)getTypeLoader().parse(node, CTIgnoredErrors.type, options);
        }
        
        private Factory() {
        }
    }
}
