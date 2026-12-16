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
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.XmlBoolean;
import org.openxmlformats.schemas.drawingml.x2006.main.CTColorMappingOverride;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTSlideLayout extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctslidelayouteb34type");
    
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
    
    CTHeaderFooter getHf();
    
    boolean isSetHf();
    
    void setHf(final CTHeaderFooter p0);
    
    CTHeaderFooter addNewHf();
    
    void unsetHf();
    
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
    
    String getMatchingName();
    
    XmlString xgetMatchingName();
    
    boolean isSetMatchingName();
    
    void setMatchingName(final String p0);
    
    void xsetMatchingName(final XmlString p0);
    
    void unsetMatchingName();
    
    STSlideLayoutType.Enum getType();
    
    STSlideLayoutType xgetType();
    
    boolean isSetType();
    
    void setType(final STSlideLayoutType.Enum p0);
    
    void xsetType(final STSlideLayoutType p0);
    
    void unsetType();
    
    boolean getPreserve();
    
    XmlBoolean xgetPreserve();
    
    boolean isSetPreserve();
    
    void setPreserve(final boolean p0);
    
    void xsetPreserve(final XmlBoolean p0);
    
    void unsetPreserve();
    
    boolean getUserDrawn();
    
    XmlBoolean xgetUserDrawn();
    
    boolean isSetUserDrawn();
    
    void setUserDrawn(final boolean p0);
    
    void xsetUserDrawn(final XmlBoolean p0);
    
    void unsetUserDrawn();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTSlideLayout newInstance() {
            return (CTSlideLayout)getTypeLoader().newInstance(CTSlideLayout.type, null);
        }
        
        public static CTSlideLayout newInstance(final XmlOptions options) {
            return (CTSlideLayout)getTypeLoader().newInstance(CTSlideLayout.type, options);
        }
        
        public static CTSlideLayout parse(final String xmlAsString) throws XmlException {
            return (CTSlideLayout)getTypeLoader().parse(xmlAsString, CTSlideLayout.type, null);
        }
        
        public static CTSlideLayout parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTSlideLayout)getTypeLoader().parse(xmlAsString, CTSlideLayout.type, options);
        }
        
        public static CTSlideLayout parse(final File file) throws XmlException, IOException {
            return (CTSlideLayout)getTypeLoader().parse(file, CTSlideLayout.type, null);
        }
        
        public static CTSlideLayout parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTSlideLayout)getTypeLoader().parse(file, CTSlideLayout.type, options);
        }
        
        public static CTSlideLayout parse(final URL u) throws XmlException, IOException {
            return (CTSlideLayout)getTypeLoader().parse(u, CTSlideLayout.type, null);
        }
        
        public static CTSlideLayout parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTSlideLayout)getTypeLoader().parse(u, CTSlideLayout.type, options);
        }
        
        public static CTSlideLayout parse(final InputStream is) throws XmlException, IOException {
            return (CTSlideLayout)getTypeLoader().parse(is, CTSlideLayout.type, null);
        }
        
        public static CTSlideLayout parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTSlideLayout)getTypeLoader().parse(is, CTSlideLayout.type, options);
        }
        
        public static CTSlideLayout parse(final Reader r) throws XmlException, IOException {
            return (CTSlideLayout)getTypeLoader().parse(r, CTSlideLayout.type, null);
        }
        
        public static CTSlideLayout parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTSlideLayout)getTypeLoader().parse(r, CTSlideLayout.type, options);
        }
        
        public static CTSlideLayout parse(final XMLStreamReader sr) throws XmlException {
            return (CTSlideLayout)getTypeLoader().parse(sr, CTSlideLayout.type, null);
        }
        
        public static CTSlideLayout parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTSlideLayout)getTypeLoader().parse(sr, CTSlideLayout.type, options);
        }
        
        public static CTSlideLayout parse(final Node node) throws XmlException {
            return (CTSlideLayout)getTypeLoader().parse(node, CTSlideLayout.type, null);
        }
        
        public static CTSlideLayout parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTSlideLayout)getTypeLoader().parse(node, CTSlideLayout.type, options);
        }
        
        private Factory() {
        }
    }
}
