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
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STGuid;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTTableProperties extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cttableproperties3512type");
    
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
    
    CTTableStyle getTableStyle();
    
    boolean isSetTableStyle();
    
    void setTableStyle(final CTTableStyle p0);
    
    CTTableStyle addNewTableStyle();
    
    void unsetTableStyle();
    
    String getTableStyleId();
    
    STGuid xgetTableStyleId();
    
    boolean isSetTableStyleId();
    
    void setTableStyleId(final String p0);
    
    void xsetTableStyleId(final STGuid p0);
    
    void unsetTableStyleId();
    
    CTOfficeArtExtensionList getExtLst();
    
    boolean isSetExtLst();
    
    void setExtLst(final CTOfficeArtExtensionList p0);
    
    CTOfficeArtExtensionList addNewExtLst();
    
    void unsetExtLst();
    
    boolean getRtl();
    
    XmlBoolean xgetRtl();
    
    boolean isSetRtl();
    
    void setRtl(final boolean p0);
    
    void xsetRtl(final XmlBoolean p0);
    
    void unsetRtl();
    
    boolean getFirstRow();
    
    XmlBoolean xgetFirstRow();
    
    boolean isSetFirstRow();
    
    void setFirstRow(final boolean p0);
    
    void xsetFirstRow(final XmlBoolean p0);
    
    void unsetFirstRow();
    
    boolean getFirstCol();
    
    XmlBoolean xgetFirstCol();
    
    boolean isSetFirstCol();
    
    void setFirstCol(final boolean p0);
    
    void xsetFirstCol(final XmlBoolean p0);
    
    void unsetFirstCol();
    
    boolean getLastRow();
    
    XmlBoolean xgetLastRow();
    
    boolean isSetLastRow();
    
    void setLastRow(final boolean p0);
    
    void xsetLastRow(final XmlBoolean p0);
    
    void unsetLastRow();
    
    boolean getLastCol();
    
    XmlBoolean xgetLastCol();
    
    boolean isSetLastCol();
    
    void setLastCol(final boolean p0);
    
    void xsetLastCol(final XmlBoolean p0);
    
    void unsetLastCol();
    
    boolean getBandRow();
    
    XmlBoolean xgetBandRow();
    
    boolean isSetBandRow();
    
    void setBandRow(final boolean p0);
    
    void xsetBandRow(final XmlBoolean p0);
    
    void unsetBandRow();
    
    boolean getBandCol();
    
    XmlBoolean xgetBandCol();
    
    boolean isSetBandCol();
    
    void setBandCol(final boolean p0);
    
    void xsetBandCol(final XmlBoolean p0);
    
    void unsetBandCol();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTTableProperties newInstance() {
            return (CTTableProperties)getTypeLoader().newInstance(CTTableProperties.type, null);
        }
        
        public static CTTableProperties newInstance(final XmlOptions options) {
            return (CTTableProperties)getTypeLoader().newInstance(CTTableProperties.type, options);
        }
        
        public static CTTableProperties parse(final String xmlAsString) throws XmlException {
            return (CTTableProperties)getTypeLoader().parse(xmlAsString, CTTableProperties.type, null);
        }
        
        public static CTTableProperties parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTTableProperties)getTypeLoader().parse(xmlAsString, CTTableProperties.type, options);
        }
        
        public static CTTableProperties parse(final File file) throws XmlException, IOException {
            return (CTTableProperties)getTypeLoader().parse(file, CTTableProperties.type, null);
        }
        
        public static CTTableProperties parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTTableProperties)getTypeLoader().parse(file, CTTableProperties.type, options);
        }
        
        public static CTTableProperties parse(final URL u) throws XmlException, IOException {
            return (CTTableProperties)getTypeLoader().parse(u, CTTableProperties.type, null);
        }
        
        public static CTTableProperties parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTTableProperties)getTypeLoader().parse(u, CTTableProperties.type, options);
        }
        
        public static CTTableProperties parse(final InputStream is) throws XmlException, IOException {
            return (CTTableProperties)getTypeLoader().parse(is, CTTableProperties.type, null);
        }
        
        public static CTTableProperties parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTTableProperties)getTypeLoader().parse(is, CTTableProperties.type, options);
        }
        
        public static CTTableProperties parse(final Reader r) throws XmlException, IOException {
            return (CTTableProperties)getTypeLoader().parse(r, CTTableProperties.type, null);
        }
        
        public static CTTableProperties parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTTableProperties)getTypeLoader().parse(r, CTTableProperties.type, options);
        }
        
        public static CTTableProperties parse(final XMLStreamReader sr) throws XmlException {
            return (CTTableProperties)getTypeLoader().parse(sr, CTTableProperties.type, null);
        }
        
        public static CTTableProperties parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTTableProperties)getTypeLoader().parse(sr, CTTableProperties.type, options);
        }
        
        public static CTTableProperties parse(final Node node) throws XmlException {
            return (CTTableProperties)getTypeLoader().parse(node, CTTableProperties.type, null);
        }
        
        public static CTTableProperties parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTTableProperties)getTypeLoader().parse(node, CTTableProperties.type, options);
        }
        
        private Factory() {
        }
    }
}
