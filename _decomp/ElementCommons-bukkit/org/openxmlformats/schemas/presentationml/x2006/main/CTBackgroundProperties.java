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
import org.openxmlformats.schemas.drawingml.x2006.main.CTEffectContainer;
import org.openxmlformats.schemas.drawingml.x2006.main.CTEffectList;
import org.openxmlformats.schemas.drawingml.x2006.main.CTGroupFillProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPatternFillProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTBlipFillProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTGradientFillProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTSolidColorFillProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTNoFillProperties;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTBackgroundProperties extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctbackgroundpropertiesb184type");
    
    CTNoFillProperties getNoFill();
    
    boolean isSetNoFill();
    
    void setNoFill(final CTNoFillProperties p0);
    
    CTNoFillProperties addNewNoFill();
    
    void unsetNoFill();
    
    CTSolidColorFillProperties getSolidFill();
    
    boolean isSetSolidFill();
    
    void setSolidFill(final CTSolidColorFillProperties p0);
    
    CTSolidColorFillProperties addNewSolidFill();
    
    void unsetSolidFill();
    
    CTGradientFillProperties getGradFill();
    
    boolean isSetGradFill();
    
    void setGradFill(final CTGradientFillProperties p0);
    
    CTGradientFillProperties addNewGradFill();
    
    void unsetGradFill();
    
    CTBlipFillProperties getBlipFill();
    
    boolean isSetBlipFill();
    
    void setBlipFill(final CTBlipFillProperties p0);
    
    CTBlipFillProperties addNewBlipFill();
    
    void unsetBlipFill();
    
    CTPatternFillProperties getPattFill();
    
    boolean isSetPattFill();
    
    void setPattFill(final CTPatternFillProperties p0);
    
    CTPatternFillProperties addNewPattFill();
    
    void unsetPattFill();
    
    CTGroupFillProperties getGrpFill();
    
    boolean isSetGrpFill();
    
    void setGrpFill(final CTGroupFillProperties p0);
    
    CTGroupFillProperties addNewGrpFill();
    
    void unsetGrpFill();
    
    CTEffectList getEffectLst();
    
    boolean isSetEffectLst();
    
    void setEffectLst(final CTEffectList p0);
    
    CTEffectList addNewEffectLst();
    
    void unsetEffectLst();
    
    CTEffectContainer getEffectDag();
    
    boolean isSetEffectDag();
    
    void setEffectDag(final CTEffectContainer p0);
    
    CTEffectContainer addNewEffectDag();
    
    void unsetEffectDag();
    
    CTExtensionList getExtLst();
    
    boolean isSetExtLst();
    
    void setExtLst(final CTExtensionList p0);
    
    CTExtensionList addNewExtLst();
    
    void unsetExtLst();
    
    boolean getShadeToTitle();
    
    XmlBoolean xgetShadeToTitle();
    
    boolean isSetShadeToTitle();
    
    void setShadeToTitle(final boolean p0);
    
    void xsetShadeToTitle(final XmlBoolean p0);
    
    void unsetShadeToTitle();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTBackgroundProperties newInstance() {
            return (CTBackgroundProperties)getTypeLoader().newInstance(CTBackgroundProperties.type, null);
        }
        
        public static CTBackgroundProperties newInstance(final XmlOptions options) {
            return (CTBackgroundProperties)getTypeLoader().newInstance(CTBackgroundProperties.type, options);
        }
        
        public static CTBackgroundProperties parse(final String xmlAsString) throws XmlException {
            return (CTBackgroundProperties)getTypeLoader().parse(xmlAsString, CTBackgroundProperties.type, null);
        }
        
        public static CTBackgroundProperties parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTBackgroundProperties)getTypeLoader().parse(xmlAsString, CTBackgroundProperties.type, options);
        }
        
        public static CTBackgroundProperties parse(final File file) throws XmlException, IOException {
            return (CTBackgroundProperties)getTypeLoader().parse(file, CTBackgroundProperties.type, null);
        }
        
        public static CTBackgroundProperties parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTBackgroundProperties)getTypeLoader().parse(file, CTBackgroundProperties.type, options);
        }
        
        public static CTBackgroundProperties parse(final URL u) throws XmlException, IOException {
            return (CTBackgroundProperties)getTypeLoader().parse(u, CTBackgroundProperties.type, null);
        }
        
        public static CTBackgroundProperties parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTBackgroundProperties)getTypeLoader().parse(u, CTBackgroundProperties.type, options);
        }
        
        public static CTBackgroundProperties parse(final InputStream is) throws XmlException, IOException {
            return (CTBackgroundProperties)getTypeLoader().parse(is, CTBackgroundProperties.type, null);
        }
        
        public static CTBackgroundProperties parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTBackgroundProperties)getTypeLoader().parse(is, CTBackgroundProperties.type, options);
        }
        
        public static CTBackgroundProperties parse(final Reader r) throws XmlException, IOException {
            return (CTBackgroundProperties)getTypeLoader().parse(r, CTBackgroundProperties.type, null);
        }
        
        public static CTBackgroundProperties parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTBackgroundProperties)getTypeLoader().parse(r, CTBackgroundProperties.type, options);
        }
        
        public static CTBackgroundProperties parse(final XMLStreamReader sr) throws XmlException {
            return (CTBackgroundProperties)getTypeLoader().parse(sr, CTBackgroundProperties.type, null);
        }
        
        public static CTBackgroundProperties parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTBackgroundProperties)getTypeLoader().parse(sr, CTBackgroundProperties.type, options);
        }
        
        public static CTBackgroundProperties parse(final Node node) throws XmlException {
            return (CTBackgroundProperties)getTypeLoader().parse(node, CTBackgroundProperties.type, null);
        }
        
        public static CTBackgroundProperties parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTBackgroundProperties)getTypeLoader().parse(node, CTBackgroundProperties.type, options);
        }
        
        private Factory() {
        }
    }
}
