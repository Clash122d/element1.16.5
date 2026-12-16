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
import org.openxmlformats.schemas.officeDocument.x2006.relationships.STRelationshipId;
import org.apache.xmlbeans.XmlUnsignedInt;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STXstring;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTSheet extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctsheet4dbetype");
    
    String getName();
    
    STXstring xgetName();
    
    void setName(final String p0);
    
    void xsetName(final STXstring p0);
    
    long getSheetId();
    
    XmlUnsignedInt xgetSheetId();
    
    void setSheetId(final long p0);
    
    void xsetSheetId(final XmlUnsignedInt p0);
    
    STSheetState.Enum getState();
    
    STSheetState xgetState();
    
    boolean isSetState();
    
    void setState(final STSheetState.Enum p0);
    
    void xsetState(final STSheetState p0);
    
    void unsetState();
    
    String getId();
    
    STRelationshipId xgetId();
    
    void setId(final String p0);
    
    void xsetId(final STRelationshipId p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTSheet newInstance() {
            return (CTSheet)getTypeLoader().newInstance(CTSheet.type, null);
        }
        
        public static CTSheet newInstance(final XmlOptions options) {
            return (CTSheet)getTypeLoader().newInstance(CTSheet.type, options);
        }
        
        public static CTSheet parse(final String xmlAsString) throws XmlException {
            return (CTSheet)getTypeLoader().parse(xmlAsString, CTSheet.type, null);
        }
        
        public static CTSheet parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTSheet)getTypeLoader().parse(xmlAsString, CTSheet.type, options);
        }
        
        public static CTSheet parse(final File file) throws XmlException, IOException {
            return (CTSheet)getTypeLoader().parse(file, CTSheet.type, null);
        }
        
        public static CTSheet parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTSheet)getTypeLoader().parse(file, CTSheet.type, options);
        }
        
        public static CTSheet parse(final URL u) throws XmlException, IOException {
            return (CTSheet)getTypeLoader().parse(u, CTSheet.type, null);
        }
        
        public static CTSheet parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTSheet)getTypeLoader().parse(u, CTSheet.type, options);
        }
        
        public static CTSheet parse(final InputStream is) throws XmlException, IOException {
            return (CTSheet)getTypeLoader().parse(is, CTSheet.type, null);
        }
        
        public static CTSheet parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTSheet)getTypeLoader().parse(is, CTSheet.type, options);
        }
        
        public static CTSheet parse(final Reader r) throws XmlException, IOException {
            return (CTSheet)getTypeLoader().parse(r, CTSheet.type, null);
        }
        
        public static CTSheet parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTSheet)getTypeLoader().parse(r, CTSheet.type, options);
        }
        
        public static CTSheet parse(final XMLStreamReader sr) throws XmlException {
            return (CTSheet)getTypeLoader().parse(sr, CTSheet.type, null);
        }
        
        public static CTSheet parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTSheet)getTypeLoader().parse(sr, CTSheet.type, options);
        }
        
        public static CTSheet parse(final Node node) throws XmlException {
            return (CTSheet)getTypeLoader().parse(node, CTSheet.type, null);
        }
        
        public static CTSheet parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTSheet)getTypeLoader().parse(node, CTSheet.type, options);
        }
        
        private Factory() {
        }
    }
}
