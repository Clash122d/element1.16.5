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
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTNonVisualPictureProperties extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctnonvisualpicturepropertiesee3ftype");
    
    CTPictureLocking getPicLocks();
    
    boolean isSetPicLocks();
    
    void setPicLocks(final CTPictureLocking p0);
    
    CTPictureLocking addNewPicLocks();
    
    void unsetPicLocks();
    
    CTOfficeArtExtensionList getExtLst();
    
    boolean isSetExtLst();
    
    void setExtLst(final CTOfficeArtExtensionList p0);
    
    CTOfficeArtExtensionList addNewExtLst();
    
    void unsetExtLst();
    
    boolean getPreferRelativeResize();
    
    XmlBoolean xgetPreferRelativeResize();
    
    boolean isSetPreferRelativeResize();
    
    void setPreferRelativeResize(final boolean p0);
    
    void xsetPreferRelativeResize(final XmlBoolean p0);
    
    void unsetPreferRelativeResize();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTNonVisualPictureProperties newInstance() {
            return (CTNonVisualPictureProperties)getTypeLoader().newInstance(CTNonVisualPictureProperties.type, null);
        }
        
        public static CTNonVisualPictureProperties newInstance(final XmlOptions options) {
            return (CTNonVisualPictureProperties)getTypeLoader().newInstance(CTNonVisualPictureProperties.type, options);
        }
        
        public static CTNonVisualPictureProperties parse(final String xmlAsString) throws XmlException {
            return (CTNonVisualPictureProperties)getTypeLoader().parse(xmlAsString, CTNonVisualPictureProperties.type, null);
        }
        
        public static CTNonVisualPictureProperties parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTNonVisualPictureProperties)getTypeLoader().parse(xmlAsString, CTNonVisualPictureProperties.type, options);
        }
        
        public static CTNonVisualPictureProperties parse(final File file) throws XmlException, IOException {
            return (CTNonVisualPictureProperties)getTypeLoader().parse(file, CTNonVisualPictureProperties.type, null);
        }
        
        public static CTNonVisualPictureProperties parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTNonVisualPictureProperties)getTypeLoader().parse(file, CTNonVisualPictureProperties.type, options);
        }
        
        public static CTNonVisualPictureProperties parse(final URL u) throws XmlException, IOException {
            return (CTNonVisualPictureProperties)getTypeLoader().parse(u, CTNonVisualPictureProperties.type, null);
        }
        
        public static CTNonVisualPictureProperties parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTNonVisualPictureProperties)getTypeLoader().parse(u, CTNonVisualPictureProperties.type, options);
        }
        
        public static CTNonVisualPictureProperties parse(final InputStream is) throws XmlException, IOException {
            return (CTNonVisualPictureProperties)getTypeLoader().parse(is, CTNonVisualPictureProperties.type, null);
        }
        
        public static CTNonVisualPictureProperties parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTNonVisualPictureProperties)getTypeLoader().parse(is, CTNonVisualPictureProperties.type, options);
        }
        
        public static CTNonVisualPictureProperties parse(final Reader r) throws XmlException, IOException {
            return (CTNonVisualPictureProperties)getTypeLoader().parse(r, CTNonVisualPictureProperties.type, null);
        }
        
        public static CTNonVisualPictureProperties parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTNonVisualPictureProperties)getTypeLoader().parse(r, CTNonVisualPictureProperties.type, options);
        }
        
        public static CTNonVisualPictureProperties parse(final XMLStreamReader sr) throws XmlException {
            return (CTNonVisualPictureProperties)getTypeLoader().parse(sr, CTNonVisualPictureProperties.type, null);
        }
        
        public static CTNonVisualPictureProperties parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTNonVisualPictureProperties)getTypeLoader().parse(sr, CTNonVisualPictureProperties.type, options);
        }
        
        public static CTNonVisualPictureProperties parse(final Node node) throws XmlException {
            return (CTNonVisualPictureProperties)getTypeLoader().parse(node, CTNonVisualPictureProperties.type, null);
        }
        
        public static CTNonVisualPictureProperties parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTNonVisualPictureProperties)getTypeLoader().parse(node, CTNonVisualPictureProperties.type, options);
        }
        
        private Factory() {
        }
    }
}
