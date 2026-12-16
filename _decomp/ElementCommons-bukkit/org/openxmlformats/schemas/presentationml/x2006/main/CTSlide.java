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

public interface CTSlide extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctslided7betype");
    
    CTCommonSlideData getCSld();
    
    void setCSld(final CTCommonSlideData p0);
    
    CTCommonSlideData addNewCSld();
    
    CTColorMappingOverride getClrMapOvr();
    
    boolean isSetClrMapOvr();
    
    void setClrMapOvr(final CTColorMappingOverride p0);
    
    CTColorMappingOverride addNewClrMapOvr();
    
    void unsetClrMapOvr();
    
    CTSlideTransition getTransition();
    
    boolean isSetTransition();
    
    void setTransition(final CTSlideTransition p0);
    
    CTSlideTransition addNewTransition();
    
    void unsetTransition();
    
    CTSlideTiming getTiming();
    
    boolean isSetTiming();
    
    void setTiming(final CTSlideTiming p0);
    
    CTSlideTiming addNewTiming();
    
    void unsetTiming();
    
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
    
    boolean getShow();
    
    XmlBoolean xgetShow();
    
    boolean isSetShow();
    
    void setShow(final boolean p0);
    
    void xsetShow(final XmlBoolean p0);
    
    void unsetShow();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTSlide newInstance() {
            return (CTSlide)getTypeLoader().newInstance(CTSlide.type, null);
        }
        
        public static CTSlide newInstance(final XmlOptions options) {
            return (CTSlide)getTypeLoader().newInstance(CTSlide.type, options);
        }
        
        public static CTSlide parse(final String xmlAsString) throws XmlException {
            return (CTSlide)getTypeLoader().parse(xmlAsString, CTSlide.type, null);
        }
        
        public static CTSlide parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTSlide)getTypeLoader().parse(xmlAsString, CTSlide.type, options);
        }
        
        public static CTSlide parse(final File file) throws XmlException, IOException {
            return (CTSlide)getTypeLoader().parse(file, CTSlide.type, null);
        }
        
        public static CTSlide parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTSlide)getTypeLoader().parse(file, CTSlide.type, options);
        }
        
        public static CTSlide parse(final URL u) throws XmlException, IOException {
            return (CTSlide)getTypeLoader().parse(u, CTSlide.type, null);
        }
        
        public static CTSlide parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTSlide)getTypeLoader().parse(u, CTSlide.type, options);
        }
        
        public static CTSlide parse(final InputStream is) throws XmlException, IOException {
            return (CTSlide)getTypeLoader().parse(is, CTSlide.type, null);
        }
        
        public static CTSlide parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTSlide)getTypeLoader().parse(is, CTSlide.type, options);
        }
        
        public static CTSlide parse(final Reader r) throws XmlException, IOException {
            return (CTSlide)getTypeLoader().parse(r, CTSlide.type, null);
        }
        
        public static CTSlide parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTSlide)getTypeLoader().parse(r, CTSlide.type, options);
        }
        
        public static CTSlide parse(final XMLStreamReader sr) throws XmlException {
            return (CTSlide)getTypeLoader().parse(sr, CTSlide.type, null);
        }
        
        public static CTSlide parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTSlide)getTypeLoader().parse(sr, CTSlide.type, options);
        }
        
        public static CTSlide parse(final Node node) throws XmlException {
            return (CTSlide)getTypeLoader().parse(node, CTSlide.type, null);
        }
        
        public static CTSlide parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTSlide)getTypeLoader().parse(node, CTSlide.type, options);
        }
        
        private Factory() {
        }
    }
}
