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

public interface CTGraphicalObjectFrameLocking extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctgraphicalobjectframelocking42adtype");
    
    CTOfficeArtExtensionList getExtLst();
    
    boolean isSetExtLst();
    
    void setExtLst(final CTOfficeArtExtensionList p0);
    
    CTOfficeArtExtensionList addNewExtLst();
    
    void unsetExtLst();
    
    boolean getNoGrp();
    
    XmlBoolean xgetNoGrp();
    
    boolean isSetNoGrp();
    
    void setNoGrp(final boolean p0);
    
    void xsetNoGrp(final XmlBoolean p0);
    
    void unsetNoGrp();
    
    boolean getNoDrilldown();
    
    XmlBoolean xgetNoDrilldown();
    
    boolean isSetNoDrilldown();
    
    void setNoDrilldown(final boolean p0);
    
    void xsetNoDrilldown(final XmlBoolean p0);
    
    void unsetNoDrilldown();
    
    boolean getNoSelect();
    
    XmlBoolean xgetNoSelect();
    
    boolean isSetNoSelect();
    
    void setNoSelect(final boolean p0);
    
    void xsetNoSelect(final XmlBoolean p0);
    
    void unsetNoSelect();
    
    boolean getNoChangeAspect();
    
    XmlBoolean xgetNoChangeAspect();
    
    boolean isSetNoChangeAspect();
    
    void setNoChangeAspect(final boolean p0);
    
    void xsetNoChangeAspect(final XmlBoolean p0);
    
    void unsetNoChangeAspect();
    
    boolean getNoMove();
    
    XmlBoolean xgetNoMove();
    
    boolean isSetNoMove();
    
    void setNoMove(final boolean p0);
    
    void xsetNoMove(final XmlBoolean p0);
    
    void unsetNoMove();
    
    boolean getNoResize();
    
    XmlBoolean xgetNoResize();
    
    boolean isSetNoResize();
    
    void setNoResize(final boolean p0);
    
    void xsetNoResize(final XmlBoolean p0);
    
    void unsetNoResize();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTGraphicalObjectFrameLocking newInstance() {
            return (CTGraphicalObjectFrameLocking)getTypeLoader().newInstance(CTGraphicalObjectFrameLocking.type, null);
        }
        
        public static CTGraphicalObjectFrameLocking newInstance(final XmlOptions options) {
            return (CTGraphicalObjectFrameLocking)getTypeLoader().newInstance(CTGraphicalObjectFrameLocking.type, options);
        }
        
        public static CTGraphicalObjectFrameLocking parse(final String xmlAsString) throws XmlException {
            return (CTGraphicalObjectFrameLocking)getTypeLoader().parse(xmlAsString, CTGraphicalObjectFrameLocking.type, null);
        }
        
        public static CTGraphicalObjectFrameLocking parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTGraphicalObjectFrameLocking)getTypeLoader().parse(xmlAsString, CTGraphicalObjectFrameLocking.type, options);
        }
        
        public static CTGraphicalObjectFrameLocking parse(final File file) throws XmlException, IOException {
            return (CTGraphicalObjectFrameLocking)getTypeLoader().parse(file, CTGraphicalObjectFrameLocking.type, null);
        }
        
        public static CTGraphicalObjectFrameLocking parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTGraphicalObjectFrameLocking)getTypeLoader().parse(file, CTGraphicalObjectFrameLocking.type, options);
        }
        
        public static CTGraphicalObjectFrameLocking parse(final URL u) throws XmlException, IOException {
            return (CTGraphicalObjectFrameLocking)getTypeLoader().parse(u, CTGraphicalObjectFrameLocking.type, null);
        }
        
        public static CTGraphicalObjectFrameLocking parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTGraphicalObjectFrameLocking)getTypeLoader().parse(u, CTGraphicalObjectFrameLocking.type, options);
        }
        
        public static CTGraphicalObjectFrameLocking parse(final InputStream is) throws XmlException, IOException {
            return (CTGraphicalObjectFrameLocking)getTypeLoader().parse(is, CTGraphicalObjectFrameLocking.type, null);
        }
        
        public static CTGraphicalObjectFrameLocking parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTGraphicalObjectFrameLocking)getTypeLoader().parse(is, CTGraphicalObjectFrameLocking.type, options);
        }
        
        public static CTGraphicalObjectFrameLocking parse(final Reader r) throws XmlException, IOException {
            return (CTGraphicalObjectFrameLocking)getTypeLoader().parse(r, CTGraphicalObjectFrameLocking.type, null);
        }
        
        public static CTGraphicalObjectFrameLocking parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTGraphicalObjectFrameLocking)getTypeLoader().parse(r, CTGraphicalObjectFrameLocking.type, options);
        }
        
        public static CTGraphicalObjectFrameLocking parse(final XMLStreamReader sr) throws XmlException {
            return (CTGraphicalObjectFrameLocking)getTypeLoader().parse(sr, CTGraphicalObjectFrameLocking.type, null);
        }
        
        public static CTGraphicalObjectFrameLocking parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTGraphicalObjectFrameLocking)getTypeLoader().parse(sr, CTGraphicalObjectFrameLocking.type, options);
        }
        
        public static CTGraphicalObjectFrameLocking parse(final Node node) throws XmlException {
            return (CTGraphicalObjectFrameLocking)getTypeLoader().parse(node, CTGraphicalObjectFrameLocking.type, null);
        }
        
        public static CTGraphicalObjectFrameLocking parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTGraphicalObjectFrameLocking)getTypeLoader().parse(node, CTGraphicalObjectFrameLocking.type, options);
        }
        
        private Factory() {
        }
    }
}
