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
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STXstring;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTWorksheetSource extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctworksheetsourced4c8type");
    
    String getRef();
    
    STRef xgetRef();
    
    boolean isSetRef();
    
    void setRef(final String p0);
    
    void xsetRef(final STRef p0);
    
    void unsetRef();
    
    String getName();
    
    STXstring xgetName();
    
    boolean isSetName();
    
    void setName(final String p0);
    
    void xsetName(final STXstring p0);
    
    void unsetName();
    
    String getSheet();
    
    STXstring xgetSheet();
    
    boolean isSetSheet();
    
    void setSheet(final String p0);
    
    void xsetSheet(final STXstring p0);
    
    void unsetSheet();
    
    String getId();
    
    STRelationshipId xgetId();
    
    boolean isSetId();
    
    void setId(final String p0);
    
    void xsetId(final STRelationshipId p0);
    
    void unsetId();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTWorksheetSource newInstance() {
            return (CTWorksheetSource)getTypeLoader().newInstance(CTWorksheetSource.type, null);
        }
        
        public static CTWorksheetSource newInstance(final XmlOptions options) {
            return (CTWorksheetSource)getTypeLoader().newInstance(CTWorksheetSource.type, options);
        }
        
        public static CTWorksheetSource parse(final String xmlAsString) throws XmlException {
            return (CTWorksheetSource)getTypeLoader().parse(xmlAsString, CTWorksheetSource.type, null);
        }
        
        public static CTWorksheetSource parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTWorksheetSource)getTypeLoader().parse(xmlAsString, CTWorksheetSource.type, options);
        }
        
        public static CTWorksheetSource parse(final File file) throws XmlException, IOException {
            return (CTWorksheetSource)getTypeLoader().parse(file, CTWorksheetSource.type, null);
        }
        
        public static CTWorksheetSource parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTWorksheetSource)getTypeLoader().parse(file, CTWorksheetSource.type, options);
        }
        
        public static CTWorksheetSource parse(final URL u) throws XmlException, IOException {
            return (CTWorksheetSource)getTypeLoader().parse(u, CTWorksheetSource.type, null);
        }
        
        public static CTWorksheetSource parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTWorksheetSource)getTypeLoader().parse(u, CTWorksheetSource.type, options);
        }
        
        public static CTWorksheetSource parse(final InputStream is) throws XmlException, IOException {
            return (CTWorksheetSource)getTypeLoader().parse(is, CTWorksheetSource.type, null);
        }
        
        public static CTWorksheetSource parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTWorksheetSource)getTypeLoader().parse(is, CTWorksheetSource.type, options);
        }
        
        public static CTWorksheetSource parse(final Reader r) throws XmlException, IOException {
            return (CTWorksheetSource)getTypeLoader().parse(r, CTWorksheetSource.type, null);
        }
        
        public static CTWorksheetSource parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTWorksheetSource)getTypeLoader().parse(r, CTWorksheetSource.type, options);
        }
        
        public static CTWorksheetSource parse(final XMLStreamReader sr) throws XmlException {
            return (CTWorksheetSource)getTypeLoader().parse(sr, CTWorksheetSource.type, null);
        }
        
        public static CTWorksheetSource parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTWorksheetSource)getTypeLoader().parse(sr, CTWorksheetSource.type, options);
        }
        
        public static CTWorksheetSource parse(final Node node) throws XmlException {
            return (CTWorksheetSource)getTypeLoader().parse(node, CTWorksheetSource.type, null);
        }
        
        public static CTWorksheetSource parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTWorksheetSource)getTypeLoader().parse(node, CTWorksheetSource.type, options);
        }
        
        private Factory() {
        }
    }
}
