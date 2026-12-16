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
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STXstring;
import org.openxmlformats.schemas.officeDocument.x2006.relationships.STRelationshipId;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTHyperlink extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cthyperlink0c85type");
    
    String getRef();
    
    STRef xgetRef();
    
    void setRef(final String p0);
    
    void xsetRef(final STRef p0);
    
    String getId();
    
    STRelationshipId xgetId();
    
    boolean isSetId();
    
    void setId(final String p0);
    
    void xsetId(final STRelationshipId p0);
    
    void unsetId();
    
    String getLocation();
    
    STXstring xgetLocation();
    
    boolean isSetLocation();
    
    void setLocation(final String p0);
    
    void xsetLocation(final STXstring p0);
    
    void unsetLocation();
    
    String getTooltip();
    
    STXstring xgetTooltip();
    
    boolean isSetTooltip();
    
    void setTooltip(final String p0);
    
    void xsetTooltip(final STXstring p0);
    
    void unsetTooltip();
    
    String getDisplay();
    
    STXstring xgetDisplay();
    
    boolean isSetDisplay();
    
    void setDisplay(final String p0);
    
    void xsetDisplay(final STXstring p0);
    
    void unsetDisplay();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTHyperlink newInstance() {
            return (CTHyperlink)getTypeLoader().newInstance(CTHyperlink.type, null);
        }
        
        public static CTHyperlink newInstance(final XmlOptions options) {
            return (CTHyperlink)getTypeLoader().newInstance(CTHyperlink.type, options);
        }
        
        public static CTHyperlink parse(final String xmlAsString) throws XmlException {
            return (CTHyperlink)getTypeLoader().parse(xmlAsString, CTHyperlink.type, null);
        }
        
        public static CTHyperlink parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTHyperlink)getTypeLoader().parse(xmlAsString, CTHyperlink.type, options);
        }
        
        public static CTHyperlink parse(final File file) throws XmlException, IOException {
            return (CTHyperlink)getTypeLoader().parse(file, CTHyperlink.type, null);
        }
        
        public static CTHyperlink parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTHyperlink)getTypeLoader().parse(file, CTHyperlink.type, options);
        }
        
        public static CTHyperlink parse(final URL u) throws XmlException, IOException {
            return (CTHyperlink)getTypeLoader().parse(u, CTHyperlink.type, null);
        }
        
        public static CTHyperlink parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTHyperlink)getTypeLoader().parse(u, CTHyperlink.type, options);
        }
        
        public static CTHyperlink parse(final InputStream is) throws XmlException, IOException {
            return (CTHyperlink)getTypeLoader().parse(is, CTHyperlink.type, null);
        }
        
        public static CTHyperlink parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTHyperlink)getTypeLoader().parse(is, CTHyperlink.type, options);
        }
        
        public static CTHyperlink parse(final Reader r) throws XmlException, IOException {
            return (CTHyperlink)getTypeLoader().parse(r, CTHyperlink.type, null);
        }
        
        public static CTHyperlink parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTHyperlink)getTypeLoader().parse(r, CTHyperlink.type, options);
        }
        
        public static CTHyperlink parse(final XMLStreamReader sr) throws XmlException {
            return (CTHyperlink)getTypeLoader().parse(sr, CTHyperlink.type, null);
        }
        
        public static CTHyperlink parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTHyperlink)getTypeLoader().parse(sr, CTHyperlink.type, options);
        }
        
        public static CTHyperlink parse(final Node node) throws XmlException {
            return (CTHyperlink)getTypeLoader().parse(node, CTHyperlink.type, null);
        }
        
        public static CTHyperlink parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTHyperlink)getTypeLoader().parse(node, CTHyperlink.type, options);
        }
        
        private Factory() {
        }
    }
}
