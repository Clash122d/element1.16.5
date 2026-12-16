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
import org.openxmlformats.schemas.drawingml.x2006.main.CTColorMapping;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTSlideMaster extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctslidemasterd8fctype");
    
    CTCommonSlideData getCSld();
    
    void setCSld(final CTCommonSlideData p0);
    
    CTCommonSlideData addNewCSld();
    
    CTColorMapping getClrMap();
    
    void setClrMap(final CTColorMapping p0);
    
    CTColorMapping addNewClrMap();
    
    CTSlideLayoutIdList getSldLayoutIdLst();
    
    boolean isSetSldLayoutIdLst();
    
    void setSldLayoutIdLst(final CTSlideLayoutIdList p0);
    
    CTSlideLayoutIdList addNewSldLayoutIdLst();
    
    void unsetSldLayoutIdLst();
    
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
    
    CTSlideMasterTextStyles getTxStyles();
    
    boolean isSetTxStyles();
    
    void setTxStyles(final CTSlideMasterTextStyles p0);
    
    CTSlideMasterTextStyles addNewTxStyles();
    
    void unsetTxStyles();
    
    CTExtensionListModify getExtLst();
    
    boolean isSetExtLst();
    
    void setExtLst(final CTExtensionListModify p0);
    
    CTExtensionListModify addNewExtLst();
    
    void unsetExtLst();
    
    boolean getPreserve();
    
    XmlBoolean xgetPreserve();
    
    boolean isSetPreserve();
    
    void setPreserve(final boolean p0);
    
    void xsetPreserve(final XmlBoolean p0);
    
    void unsetPreserve();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTSlideMaster newInstance() {
            return (CTSlideMaster)getTypeLoader().newInstance(CTSlideMaster.type, null);
        }
        
        public static CTSlideMaster newInstance(final XmlOptions options) {
            return (CTSlideMaster)getTypeLoader().newInstance(CTSlideMaster.type, options);
        }
        
        public static CTSlideMaster parse(final String xmlAsString) throws XmlException {
            return (CTSlideMaster)getTypeLoader().parse(xmlAsString, CTSlideMaster.type, null);
        }
        
        public static CTSlideMaster parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTSlideMaster)getTypeLoader().parse(xmlAsString, CTSlideMaster.type, options);
        }
        
        public static CTSlideMaster parse(final File file) throws XmlException, IOException {
            return (CTSlideMaster)getTypeLoader().parse(file, CTSlideMaster.type, null);
        }
        
        public static CTSlideMaster parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTSlideMaster)getTypeLoader().parse(file, CTSlideMaster.type, options);
        }
        
        public static CTSlideMaster parse(final URL u) throws XmlException, IOException {
            return (CTSlideMaster)getTypeLoader().parse(u, CTSlideMaster.type, null);
        }
        
        public static CTSlideMaster parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTSlideMaster)getTypeLoader().parse(u, CTSlideMaster.type, options);
        }
        
        public static CTSlideMaster parse(final InputStream is) throws XmlException, IOException {
            return (CTSlideMaster)getTypeLoader().parse(is, CTSlideMaster.type, null);
        }
        
        public static CTSlideMaster parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTSlideMaster)getTypeLoader().parse(is, CTSlideMaster.type, options);
        }
        
        public static CTSlideMaster parse(final Reader r) throws XmlException, IOException {
            return (CTSlideMaster)getTypeLoader().parse(r, CTSlideMaster.type, null);
        }
        
        public static CTSlideMaster parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTSlideMaster)getTypeLoader().parse(r, CTSlideMaster.type, options);
        }
        
        public static CTSlideMaster parse(final XMLStreamReader sr) throws XmlException {
            return (CTSlideMaster)getTypeLoader().parse(sr, CTSlideMaster.type, null);
        }
        
        public static CTSlideMaster parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTSlideMaster)getTypeLoader().parse(sr, CTSlideMaster.type, options);
        }
        
        public static CTSlideMaster parse(final Node node) throws XmlException {
            return (CTSlideMaster)getTypeLoader().parse(node, CTSlideMaster.type, null);
        }
        
        public static CTSlideMaster parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTSlideMaster)getTypeLoader().parse(node, CTSlideMaster.type, options);
        }
        
        private Factory() {
        }
    }
}
