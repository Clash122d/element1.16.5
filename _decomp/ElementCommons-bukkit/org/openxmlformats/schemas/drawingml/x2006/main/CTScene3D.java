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

public interface CTScene3D extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctscene3d736etype");
    
    CTCamera getCamera();
    
    void setCamera(final CTCamera p0);
    
    CTCamera addNewCamera();
    
    CTLightRig getLightRig();
    
    void setLightRig(final CTLightRig p0);
    
    CTLightRig addNewLightRig();
    
    CTBackdrop getBackdrop();
    
    boolean isSetBackdrop();
    
    void setBackdrop(final CTBackdrop p0);
    
    CTBackdrop addNewBackdrop();
    
    void unsetBackdrop();
    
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
        
        public static CTScene3D newInstance() {
            return (CTScene3D)getTypeLoader().newInstance(CTScene3D.type, null);
        }
        
        public static CTScene3D newInstance(final XmlOptions options) {
            return (CTScene3D)getTypeLoader().newInstance(CTScene3D.type, options);
        }
        
        public static CTScene3D parse(final String xmlAsString) throws XmlException {
            return (CTScene3D)getTypeLoader().parse(xmlAsString, CTScene3D.type, null);
        }
        
        public static CTScene3D parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTScene3D)getTypeLoader().parse(xmlAsString, CTScene3D.type, options);
        }
        
        public static CTScene3D parse(final File file) throws XmlException, IOException {
            return (CTScene3D)getTypeLoader().parse(file, CTScene3D.type, null);
        }
        
        public static CTScene3D parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTScene3D)getTypeLoader().parse(file, CTScene3D.type, options);
        }
        
        public static CTScene3D parse(final URL u) throws XmlException, IOException {
            return (CTScene3D)getTypeLoader().parse(u, CTScene3D.type, null);
        }
        
        public static CTScene3D parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTScene3D)getTypeLoader().parse(u, CTScene3D.type, options);
        }
        
        public static CTScene3D parse(final InputStream is) throws XmlException, IOException {
            return (CTScene3D)getTypeLoader().parse(is, CTScene3D.type, null);
        }
        
        public static CTScene3D parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTScene3D)getTypeLoader().parse(is, CTScene3D.type, options);
        }
        
        public static CTScene3D parse(final Reader r) throws XmlException, IOException {
            return (CTScene3D)getTypeLoader().parse(r, CTScene3D.type, null);
        }
        
        public static CTScene3D parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTScene3D)getTypeLoader().parse(r, CTScene3D.type, options);
        }
        
        public static CTScene3D parse(final XMLStreamReader sr) throws XmlException {
            return (CTScene3D)getTypeLoader().parse(sr, CTScene3D.type, null);
        }
        
        public static CTScene3D parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTScene3D)getTypeLoader().parse(sr, CTScene3D.type, options);
        }
        
        public static CTScene3D parse(final Node node) throws XmlException {
            return (CTScene3D)getTypeLoader().parse(node, CTScene3D.type, null);
        }
        
        public static CTScene3D parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTScene3D)getTypeLoader().parse(node, CTScene3D.type, options);
        }
        
        private Factory() {
        }
    }
}
