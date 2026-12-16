// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.chart;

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

public interface CTView3D extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctview3daf66type");
    
    CTRotX getRotX();
    
    boolean isSetRotX();
    
    void setRotX(final CTRotX p0);
    
    CTRotX addNewRotX();
    
    void unsetRotX();
    
    CTHPercent getHPercent();
    
    boolean isSetHPercent();
    
    void setHPercent(final CTHPercent p0);
    
    CTHPercent addNewHPercent();
    
    void unsetHPercent();
    
    CTRotY getRotY();
    
    boolean isSetRotY();
    
    void setRotY(final CTRotY p0);
    
    CTRotY addNewRotY();
    
    void unsetRotY();
    
    CTDepthPercent getDepthPercent();
    
    boolean isSetDepthPercent();
    
    void setDepthPercent(final CTDepthPercent p0);
    
    CTDepthPercent addNewDepthPercent();
    
    void unsetDepthPercent();
    
    CTBoolean getRAngAx();
    
    boolean isSetRAngAx();
    
    void setRAngAx(final CTBoolean p0);
    
    CTBoolean addNewRAngAx();
    
    void unsetRAngAx();
    
    CTPerspective getPerspective();
    
    boolean isSetPerspective();
    
    void setPerspective(final CTPerspective p0);
    
    CTPerspective addNewPerspective();
    
    void unsetPerspective();
    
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
        
        public static CTView3D newInstance() {
            return (CTView3D)getTypeLoader().newInstance(CTView3D.type, null);
        }
        
        public static CTView3D newInstance(final XmlOptions options) {
            return (CTView3D)getTypeLoader().newInstance(CTView3D.type, options);
        }
        
        public static CTView3D parse(final String xmlAsString) throws XmlException {
            return (CTView3D)getTypeLoader().parse(xmlAsString, CTView3D.type, null);
        }
        
        public static CTView3D parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTView3D)getTypeLoader().parse(xmlAsString, CTView3D.type, options);
        }
        
        public static CTView3D parse(final File file) throws XmlException, IOException {
            return (CTView3D)getTypeLoader().parse(file, CTView3D.type, null);
        }
        
        public static CTView3D parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTView3D)getTypeLoader().parse(file, CTView3D.type, options);
        }
        
        public static CTView3D parse(final URL u) throws XmlException, IOException {
            return (CTView3D)getTypeLoader().parse(u, CTView3D.type, null);
        }
        
        public static CTView3D parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTView3D)getTypeLoader().parse(u, CTView3D.type, options);
        }
        
        public static CTView3D parse(final InputStream is) throws XmlException, IOException {
            return (CTView3D)getTypeLoader().parse(is, CTView3D.type, null);
        }
        
        public static CTView3D parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTView3D)getTypeLoader().parse(is, CTView3D.type, options);
        }
        
        public static CTView3D parse(final Reader r) throws XmlException, IOException {
            return (CTView3D)getTypeLoader().parse(r, CTView3D.type, null);
        }
        
        public static CTView3D parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTView3D)getTypeLoader().parse(r, CTView3D.type, options);
        }
        
        public static CTView3D parse(final XMLStreamReader sr) throws XmlException {
            return (CTView3D)getTypeLoader().parse(sr, CTView3D.type, null);
        }
        
        public static CTView3D parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTView3D)getTypeLoader().parse(sr, CTView3D.type, options);
        }
        
        public static CTView3D parse(final Node node) throws XmlException {
            return (CTView3D)getTypeLoader().parse(node, CTView3D.type, null);
        }
        
        public static CTView3D parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTView3D)getTypeLoader().parse(node, CTView3D.type, options);
        }
        
        private Factory() {
        }
    }
}
