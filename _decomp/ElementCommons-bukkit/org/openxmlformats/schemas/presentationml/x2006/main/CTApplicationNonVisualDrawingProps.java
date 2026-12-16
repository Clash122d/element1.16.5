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
import org.openxmlformats.schemas.drawingml.x2006.main.CTQuickTimeFile;
import org.openxmlformats.schemas.drawingml.x2006.main.CTVideoFile;
import org.openxmlformats.schemas.drawingml.x2006.main.CTAudioFile;
import org.openxmlformats.schemas.drawingml.x2006.main.CTEmbeddedWAVAudioFile;
import org.openxmlformats.schemas.drawingml.x2006.main.CTAudioCD;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTApplicationNonVisualDrawingProps extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctapplicationnonvisualdrawingprops2fb6type");
    
    CTPlaceholder getPh();
    
    boolean isSetPh();
    
    void setPh(final CTPlaceholder p0);
    
    CTPlaceholder addNewPh();
    
    void unsetPh();
    
    CTAudioCD getAudioCd();
    
    boolean isSetAudioCd();
    
    void setAudioCd(final CTAudioCD p0);
    
    CTAudioCD addNewAudioCd();
    
    void unsetAudioCd();
    
    CTEmbeddedWAVAudioFile getWavAudioFile();
    
    boolean isSetWavAudioFile();
    
    void setWavAudioFile(final CTEmbeddedWAVAudioFile p0);
    
    CTEmbeddedWAVAudioFile addNewWavAudioFile();
    
    void unsetWavAudioFile();
    
    CTAudioFile getAudioFile();
    
    boolean isSetAudioFile();
    
    void setAudioFile(final CTAudioFile p0);
    
    CTAudioFile addNewAudioFile();
    
    void unsetAudioFile();
    
    CTVideoFile getVideoFile();
    
    boolean isSetVideoFile();
    
    void setVideoFile(final CTVideoFile p0);
    
    CTVideoFile addNewVideoFile();
    
    void unsetVideoFile();
    
    CTQuickTimeFile getQuickTimeFile();
    
    boolean isSetQuickTimeFile();
    
    void setQuickTimeFile(final CTQuickTimeFile p0);
    
    CTQuickTimeFile addNewQuickTimeFile();
    
    void unsetQuickTimeFile();
    
    CTCustomerDataList getCustDataLst();
    
    boolean isSetCustDataLst();
    
    void setCustDataLst(final CTCustomerDataList p0);
    
    CTCustomerDataList addNewCustDataLst();
    
    void unsetCustDataLst();
    
    CTExtensionList getExtLst();
    
    boolean isSetExtLst();
    
    void setExtLst(final CTExtensionList p0);
    
    CTExtensionList addNewExtLst();
    
    void unsetExtLst();
    
    boolean getIsPhoto();
    
    XmlBoolean xgetIsPhoto();
    
    boolean isSetIsPhoto();
    
    void setIsPhoto(final boolean p0);
    
    void xsetIsPhoto(final XmlBoolean p0);
    
    void unsetIsPhoto();
    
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
        
        public static CTApplicationNonVisualDrawingProps newInstance() {
            return (CTApplicationNonVisualDrawingProps)getTypeLoader().newInstance(CTApplicationNonVisualDrawingProps.type, null);
        }
        
        public static CTApplicationNonVisualDrawingProps newInstance(final XmlOptions options) {
            return (CTApplicationNonVisualDrawingProps)getTypeLoader().newInstance(CTApplicationNonVisualDrawingProps.type, options);
        }
        
        public static CTApplicationNonVisualDrawingProps parse(final String xmlAsString) throws XmlException {
            return (CTApplicationNonVisualDrawingProps)getTypeLoader().parse(xmlAsString, CTApplicationNonVisualDrawingProps.type, null);
        }
        
        public static CTApplicationNonVisualDrawingProps parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTApplicationNonVisualDrawingProps)getTypeLoader().parse(xmlAsString, CTApplicationNonVisualDrawingProps.type, options);
        }
        
        public static CTApplicationNonVisualDrawingProps parse(final File file) throws XmlException, IOException {
            return (CTApplicationNonVisualDrawingProps)getTypeLoader().parse(file, CTApplicationNonVisualDrawingProps.type, null);
        }
        
        public static CTApplicationNonVisualDrawingProps parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTApplicationNonVisualDrawingProps)getTypeLoader().parse(file, CTApplicationNonVisualDrawingProps.type, options);
        }
        
        public static CTApplicationNonVisualDrawingProps parse(final URL u) throws XmlException, IOException {
            return (CTApplicationNonVisualDrawingProps)getTypeLoader().parse(u, CTApplicationNonVisualDrawingProps.type, null);
        }
        
        public static CTApplicationNonVisualDrawingProps parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTApplicationNonVisualDrawingProps)getTypeLoader().parse(u, CTApplicationNonVisualDrawingProps.type, options);
        }
        
        public static CTApplicationNonVisualDrawingProps parse(final InputStream is) throws XmlException, IOException {
            return (CTApplicationNonVisualDrawingProps)getTypeLoader().parse(is, CTApplicationNonVisualDrawingProps.type, null);
        }
        
        public static CTApplicationNonVisualDrawingProps parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTApplicationNonVisualDrawingProps)getTypeLoader().parse(is, CTApplicationNonVisualDrawingProps.type, options);
        }
        
        public static CTApplicationNonVisualDrawingProps parse(final Reader r) throws XmlException, IOException {
            return (CTApplicationNonVisualDrawingProps)getTypeLoader().parse(r, CTApplicationNonVisualDrawingProps.type, null);
        }
        
        public static CTApplicationNonVisualDrawingProps parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTApplicationNonVisualDrawingProps)getTypeLoader().parse(r, CTApplicationNonVisualDrawingProps.type, options);
        }
        
        public static CTApplicationNonVisualDrawingProps parse(final XMLStreamReader sr) throws XmlException {
            return (CTApplicationNonVisualDrawingProps)getTypeLoader().parse(sr, CTApplicationNonVisualDrawingProps.type, null);
        }
        
        public static CTApplicationNonVisualDrawingProps parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTApplicationNonVisualDrawingProps)getTypeLoader().parse(sr, CTApplicationNonVisualDrawingProps.type, options);
        }
        
        public static CTApplicationNonVisualDrawingProps parse(final Node node) throws XmlException {
            return (CTApplicationNonVisualDrawingProps)getTypeLoader().parse(node, CTApplicationNonVisualDrawingProps.type, null);
        }
        
        public static CTApplicationNonVisualDrawingProps parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTApplicationNonVisualDrawingProps)getTypeLoader().parse(node, CTApplicationNonVisualDrawingProps.type, options);
        }
        
        private Factory() {
        }
    }
}
