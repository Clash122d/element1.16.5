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

public interface CTEffectList extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cteffectlist6featype");
    
    CTBlurEffect getBlur();
    
    boolean isSetBlur();
    
    void setBlur(final CTBlurEffect p0);
    
    CTBlurEffect addNewBlur();
    
    void unsetBlur();
    
    CTFillOverlayEffect getFillOverlay();
    
    boolean isSetFillOverlay();
    
    void setFillOverlay(final CTFillOverlayEffect p0);
    
    CTFillOverlayEffect addNewFillOverlay();
    
    void unsetFillOverlay();
    
    CTGlowEffect getGlow();
    
    boolean isSetGlow();
    
    void setGlow(final CTGlowEffect p0);
    
    CTGlowEffect addNewGlow();
    
    void unsetGlow();
    
    CTInnerShadowEffect getInnerShdw();
    
    boolean isSetInnerShdw();
    
    void setInnerShdw(final CTInnerShadowEffect p0);
    
    CTInnerShadowEffect addNewInnerShdw();
    
    void unsetInnerShdw();
    
    CTOuterShadowEffect getOuterShdw();
    
    boolean isSetOuterShdw();
    
    void setOuterShdw(final CTOuterShadowEffect p0);
    
    CTOuterShadowEffect addNewOuterShdw();
    
    void unsetOuterShdw();
    
    CTPresetShadowEffect getPrstShdw();
    
    boolean isSetPrstShdw();
    
    void setPrstShdw(final CTPresetShadowEffect p0);
    
    CTPresetShadowEffect addNewPrstShdw();
    
    void unsetPrstShdw();
    
    CTReflectionEffect getReflection();
    
    boolean isSetReflection();
    
    void setReflection(final CTReflectionEffect p0);
    
    CTReflectionEffect addNewReflection();
    
    void unsetReflection();
    
    CTSoftEdgesEffect getSoftEdge();
    
    boolean isSetSoftEdge();
    
    void setSoftEdge(final CTSoftEdgesEffect p0);
    
    CTSoftEdgesEffect addNewSoftEdge();
    
    void unsetSoftEdge();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTEffectList newInstance() {
            return (CTEffectList)getTypeLoader().newInstance(CTEffectList.type, null);
        }
        
        public static CTEffectList newInstance(final XmlOptions options) {
            return (CTEffectList)getTypeLoader().newInstance(CTEffectList.type, options);
        }
        
        public static CTEffectList parse(final String xmlAsString) throws XmlException {
            return (CTEffectList)getTypeLoader().parse(xmlAsString, CTEffectList.type, null);
        }
        
        public static CTEffectList parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTEffectList)getTypeLoader().parse(xmlAsString, CTEffectList.type, options);
        }
        
        public static CTEffectList parse(final File file) throws XmlException, IOException {
            return (CTEffectList)getTypeLoader().parse(file, CTEffectList.type, null);
        }
        
        public static CTEffectList parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTEffectList)getTypeLoader().parse(file, CTEffectList.type, options);
        }
        
        public static CTEffectList parse(final URL u) throws XmlException, IOException {
            return (CTEffectList)getTypeLoader().parse(u, CTEffectList.type, null);
        }
        
        public static CTEffectList parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTEffectList)getTypeLoader().parse(u, CTEffectList.type, options);
        }
        
        public static CTEffectList parse(final InputStream is) throws XmlException, IOException {
            return (CTEffectList)getTypeLoader().parse(is, CTEffectList.type, null);
        }
        
        public static CTEffectList parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTEffectList)getTypeLoader().parse(is, CTEffectList.type, options);
        }
        
        public static CTEffectList parse(final Reader r) throws XmlException, IOException {
            return (CTEffectList)getTypeLoader().parse(r, CTEffectList.type, null);
        }
        
        public static CTEffectList parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTEffectList)getTypeLoader().parse(r, CTEffectList.type, options);
        }
        
        public static CTEffectList parse(final XMLStreamReader sr) throws XmlException {
            return (CTEffectList)getTypeLoader().parse(sr, CTEffectList.type, null);
        }
        
        public static CTEffectList parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTEffectList)getTypeLoader().parse(sr, CTEffectList.type, options);
        }
        
        public static CTEffectList parse(final Node node) throws XmlException {
            return (CTEffectList)getTypeLoader().parse(node, CTEffectList.type, null);
        }
        
        public static CTEffectList parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTEffectList)getTypeLoader().parse(node, CTEffectList.type, options);
        }
        
        private Factory() {
        }
    }
}
