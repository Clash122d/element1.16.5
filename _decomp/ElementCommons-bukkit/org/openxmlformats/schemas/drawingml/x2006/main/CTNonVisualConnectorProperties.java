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
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTNonVisualConnectorProperties extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctnonvisualconnectorproperties6f8etype");
    
    CTConnectorLocking getCxnSpLocks();
    
    boolean isSetCxnSpLocks();
    
    void setCxnSpLocks(final CTConnectorLocking p0);
    
    CTConnectorLocking addNewCxnSpLocks();
    
    void unsetCxnSpLocks();
    
    CTConnection getStCxn();
    
    boolean isSetStCxn();
    
    void setStCxn(final CTConnection p0);
    
    CTConnection addNewStCxn();
    
    void unsetStCxn();
    
    CTConnection getEndCxn();
    
    boolean isSetEndCxn();
    
    void setEndCxn(final CTConnection p0);
    
    CTConnection addNewEndCxn();
    
    void unsetEndCxn();
    
    CTOfficeArtExtensionList getExtLst();
    
    boolean isSetExtLst();
    
    void setExtLst(final CTOfficeArtExtensionList p0);
    
    CTOfficeArtExtensionList addNewExtLst();
    
    void unsetExtLst();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTNonVisualConnectorProperties newInstance() {
            return (CTNonVisualConnectorProperties)getTypeLoader().newInstance(CTNonVisualConnectorProperties.type, null);
        }
        
        public static CTNonVisualConnectorProperties newInstance(final XmlOptions options) {
            return (CTNonVisualConnectorProperties)getTypeLoader().newInstance(CTNonVisualConnectorProperties.type, options);
        }
        
        public static CTNonVisualConnectorProperties parse(final String xmlAsString) throws XmlException {
            return (CTNonVisualConnectorProperties)getTypeLoader().parse(xmlAsString, CTNonVisualConnectorProperties.type, null);
        }
        
        public static CTNonVisualConnectorProperties parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTNonVisualConnectorProperties)getTypeLoader().parse(xmlAsString, CTNonVisualConnectorProperties.type, options);
        }
        
        public static CTNonVisualConnectorProperties parse(final File file) throws XmlException, IOException {
            return (CTNonVisualConnectorProperties)getTypeLoader().parse(file, CTNonVisualConnectorProperties.type, null);
        }
        
        public static CTNonVisualConnectorProperties parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTNonVisualConnectorProperties)getTypeLoader().parse(file, CTNonVisualConnectorProperties.type, options);
        }
        
        public static CTNonVisualConnectorProperties parse(final URL u) throws XmlException, IOException {
            return (CTNonVisualConnectorProperties)getTypeLoader().parse(u, CTNonVisualConnectorProperties.type, null);
        }
        
        public static CTNonVisualConnectorProperties parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTNonVisualConnectorProperties)getTypeLoader().parse(u, CTNonVisualConnectorProperties.type, options);
        }
        
        public static CTNonVisualConnectorProperties parse(final InputStream is) throws XmlException, IOException {
            return (CTNonVisualConnectorProperties)getTypeLoader().parse(is, CTNonVisualConnectorProperties.type, null);
        }
        
        public static CTNonVisualConnectorProperties parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTNonVisualConnectorProperties)getTypeLoader().parse(is, CTNonVisualConnectorProperties.type, options);
        }
        
        public static CTNonVisualConnectorProperties parse(final Reader r) throws XmlException, IOException {
            return (CTNonVisualConnectorProperties)getTypeLoader().parse(r, CTNonVisualConnectorProperties.type, null);
        }
        
        public static CTNonVisualConnectorProperties parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTNonVisualConnectorProperties)getTypeLoader().parse(r, CTNonVisualConnectorProperties.type, options);
        }
        
        public static CTNonVisualConnectorProperties parse(final XMLStreamReader sr) throws XmlException {
            return (CTNonVisualConnectorProperties)getTypeLoader().parse(sr, CTNonVisualConnectorProperties.type, null);
        }
        
        public static CTNonVisualConnectorProperties parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTNonVisualConnectorProperties)getTypeLoader().parse(sr, CTNonVisualConnectorProperties.type, options);
        }
        
        public static CTNonVisualConnectorProperties parse(final Node node) throws XmlException {
            return (CTNonVisualConnectorProperties)getTypeLoader().parse(node, CTNonVisualConnectorProperties.type, null);
        }
        
        public static CTNonVisualConnectorProperties parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTNonVisualConnectorProperties)getTypeLoader().parse(node, CTNonVisualConnectorProperties.type, options);
        }
        
        private Factory() {
        }
    }
}
