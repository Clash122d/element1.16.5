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

public interface CTManualLayout extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctmanuallayout872ctype");
    
    CTLayoutTarget getLayoutTarget();
    
    boolean isSetLayoutTarget();
    
    void setLayoutTarget(final CTLayoutTarget p0);
    
    CTLayoutTarget addNewLayoutTarget();
    
    void unsetLayoutTarget();
    
    CTLayoutMode getXMode();
    
    boolean isSetXMode();
    
    void setXMode(final CTLayoutMode p0);
    
    CTLayoutMode addNewXMode();
    
    void unsetXMode();
    
    CTLayoutMode getYMode();
    
    boolean isSetYMode();
    
    void setYMode(final CTLayoutMode p0);
    
    CTLayoutMode addNewYMode();
    
    void unsetYMode();
    
    CTLayoutMode getWMode();
    
    boolean isSetWMode();
    
    void setWMode(final CTLayoutMode p0);
    
    CTLayoutMode addNewWMode();
    
    void unsetWMode();
    
    CTLayoutMode getHMode();
    
    boolean isSetHMode();
    
    void setHMode(final CTLayoutMode p0);
    
    CTLayoutMode addNewHMode();
    
    void unsetHMode();
    
    CTDouble getX();
    
    boolean isSetX();
    
    void setX(final CTDouble p0);
    
    CTDouble addNewX();
    
    void unsetX();
    
    CTDouble getY();
    
    boolean isSetY();
    
    void setY(final CTDouble p0);
    
    CTDouble addNewY();
    
    void unsetY();
    
    CTDouble getW();
    
    boolean isSetW();
    
    void setW(final CTDouble p0);
    
    CTDouble addNewW();
    
    void unsetW();
    
    CTDouble getH();
    
    boolean isSetH();
    
    void setH(final CTDouble p0);
    
    CTDouble addNewH();
    
    void unsetH();
    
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
        
        public static CTManualLayout newInstance() {
            return (CTManualLayout)getTypeLoader().newInstance(CTManualLayout.type, null);
        }
        
        public static CTManualLayout newInstance(final XmlOptions options) {
            return (CTManualLayout)getTypeLoader().newInstance(CTManualLayout.type, options);
        }
        
        public static CTManualLayout parse(final String xmlAsString) throws XmlException {
            return (CTManualLayout)getTypeLoader().parse(xmlAsString, CTManualLayout.type, null);
        }
        
        public static CTManualLayout parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTManualLayout)getTypeLoader().parse(xmlAsString, CTManualLayout.type, options);
        }
        
        public static CTManualLayout parse(final File file) throws XmlException, IOException {
            return (CTManualLayout)getTypeLoader().parse(file, CTManualLayout.type, null);
        }
        
        public static CTManualLayout parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTManualLayout)getTypeLoader().parse(file, CTManualLayout.type, options);
        }
        
        public static CTManualLayout parse(final URL u) throws XmlException, IOException {
            return (CTManualLayout)getTypeLoader().parse(u, CTManualLayout.type, null);
        }
        
        public static CTManualLayout parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTManualLayout)getTypeLoader().parse(u, CTManualLayout.type, options);
        }
        
        public static CTManualLayout parse(final InputStream is) throws XmlException, IOException {
            return (CTManualLayout)getTypeLoader().parse(is, CTManualLayout.type, null);
        }
        
        public static CTManualLayout parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTManualLayout)getTypeLoader().parse(is, CTManualLayout.type, options);
        }
        
        public static CTManualLayout parse(final Reader r) throws XmlException, IOException {
            return (CTManualLayout)getTypeLoader().parse(r, CTManualLayout.type, null);
        }
        
        public static CTManualLayout parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTManualLayout)getTypeLoader().parse(r, CTManualLayout.type, options);
        }
        
        public static CTManualLayout parse(final XMLStreamReader sr) throws XmlException {
            return (CTManualLayout)getTypeLoader().parse(sr, CTManualLayout.type, null);
        }
        
        public static CTManualLayout parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTManualLayout)getTypeLoader().parse(sr, CTManualLayout.type, options);
        }
        
        public static CTManualLayout parse(final Node node) throws XmlException {
            return (CTManualLayout)getTypeLoader().parse(node, CTManualLayout.type, null);
        }
        
        public static CTManualLayout parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTManualLayout)getTypeLoader().parse(node, CTManualLayout.type, options);
        }
        
        private Factory() {
        }
    }
}
