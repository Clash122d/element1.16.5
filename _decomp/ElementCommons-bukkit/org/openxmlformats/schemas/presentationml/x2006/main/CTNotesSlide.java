// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.presentationml.x2006.main;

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
import org.openxmlformats.schemas.drawingml.x2006.main.CTColorMappingOverride;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTNotesSlide extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctnotesslideab75type");
    
    CTCommonSlideData getCSld();
    
    void setCSld(final CTCommonSlideData p0);
    
    CTCommonSlideData addNewCSld();
    
    CTColorMappingOverride getClrMapOvr();
    
    boolean isSetClrMapOvr();
    
    void setClrMapOvr(final CTColorMappingOverride p0);
    
    CTColorMappingOverride addNewClrMapOvr();
    
    void unsetClrMapOvr();
    
    CTExtensionListModify getExtLst();
    
    boolean isSetExtLst();
    
    void setExtLst(final CTExtensionListModify p0);
    
    CTExtensionListModify addNewExtLst();
    
    void unsetExtLst();
    
    boolean getShowMasterSp();
    
    XmlBoolean xgetShowMasterSp();
    
    boolean isSetShowMasterSp();
    
    void setShowMasterSp(final boolean p0);
    
    void xsetShowMasterSp(final XmlBoolean p0);
    
    void unsetShowMasterSp();
    
    boolean getShowMasterPhAnim();
    
    XmlBoolean xgetShowMasterPhAnim();
    
    boolean isSetShowMasterPhAnim();
    
    void setShowMasterPhAnim(final boolean p0);
    
    void xsetShowMasterPhAnim(final XmlBoolean p0);
    
    void unsetShowMasterPhAnim();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTNotesSlide newInstance() {
            return (CTNotesSlide)getTypeLoader().newInstance(CTNotesSlide.type, null);
        }
        
        public static CTNotesSlide newInstance(final XmlOptions options) {
            return (CTNotesSlide)getTypeLoader().newInstance(CTNotesSlide.type, options);
        }
        
        public static CTNotesSlide parse(final String xmlAsString) throws XmlException {
            return (CTNotesSlide)getTypeLoader().parse(xmlAsString, CTNotesSlide.type, null);
        }
        
        public static CTNotesSlide parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTNotesSlide)getTypeLoader().parse(xmlAsString, CTNotesSlide.type, options);
        }
        
        public static CTNotesSlide parse(final File file) throws XmlException, IOException {
            return (CTNotesSlide)getTypeLoader().parse(file, CTNotesSlide.type, null);
        }
        
        public static CTNotesSlide parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTNotesSlide)getTypeLoader().parse(file, CTNotesSlide.type, options);
        }
        
        public static CTNotesSlide parse(final URL u) throws XmlException, IOException {
            return (CTNotesSlide)getTypeLoader().parse(u, CTNotesSlide.type, null);
        }
        
        public static CTNotesSlide parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTNotesSlide)getTypeLoader().parse(u, CTNotesSlide.type, options);
        }
        
        public static CTNotesSlide parse(final InputStream is) throws XmlException, IOException {
            return (CTNotesSlide)getTypeLoader().parse(is, CTNotesSlide.type, null);
        }
        
        public static CTNotesSlide parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTNotesSlide)getTypeLoader().parse(is, CTNotesSlide.type, options);
        }
        
        public static CTNotesSlide parse(final Reader r) throws XmlException, IOException {
            return (CTNotesSlide)getTypeLoader().parse(r, CTNotesSlide.type, null);
        }
        
        public static CTNotesSlide parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTNotesSlide)getTypeLoader().parse(r, CTNotesSlide.type, options);
        }
        
        public static CTNotesSlide parse(final XMLStreamReader sr) throws XmlException {
            return (CTNotesSlide)getTypeLoader().parse(sr, CTNotesSlide.type, null);
        }
        
        public static CTNotesSlide parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTNotesSlide)getTypeLoader().parse(sr, CTNotesSlide.type, options);
        }
        
        public static CTNotesSlide parse(final Node node) throws XmlException {
            return (CTNotesSlide)getTypeLoader().parse(node, CTNotesSlide.type, null);
        }
        
        public static CTNotesSlide parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTNotesSlide)getTypeLoader().parse(node, CTNotesSlide.type, options);
        }
        
        private Factory() {
        }
    }
}
