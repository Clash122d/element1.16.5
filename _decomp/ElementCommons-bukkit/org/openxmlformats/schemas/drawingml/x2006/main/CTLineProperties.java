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

public interface CTLineProperties extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctlinepropertiesd5e2type");
    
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
    
    CTPatternFillProperties getPattFill();
    
    boolean isSetPattFill();
    
    void setPattFill(final CTPatternFillProperties p0);
    
    CTPatternFillProperties addNewPattFill();
    
    void unsetPattFill();
    
    CTPresetLineDashProperties getPrstDash();
    
    boolean isSetPrstDash();
    
    void setPrstDash(final CTPresetLineDashProperties p0);
    
    CTPresetLineDashProperties addNewPrstDash();
    
    void unsetPrstDash();
    
    CTDashStopList getCustDash();
    
    boolean isSetCustDash();
    
    void setCustDash(final CTDashStopList p0);
    
    CTDashStopList addNewCustDash();
    
    void unsetCustDash();
    
    CTLineJoinRound getRound();
    
    boolean isSetRound();
    
    void setRound(final CTLineJoinRound p0);
    
    CTLineJoinRound addNewRound();
    
    void unsetRound();
    
    CTLineJoinBevel getBevel();
    
    boolean isSetBevel();
    
    void setBevel(final CTLineJoinBevel p0);
    
    CTLineJoinBevel addNewBevel();
    
    void unsetBevel();
    
    CTLineJoinMiterProperties getMiter();
    
    boolean isSetMiter();
    
    void setMiter(final CTLineJoinMiterProperties p0);
    
    CTLineJoinMiterProperties addNewMiter();
    
    void unsetMiter();
    
    CTLineEndProperties getHeadEnd();
    
    boolean isSetHeadEnd();
    
    void setHeadEnd(final CTLineEndProperties p0);
    
    CTLineEndProperties addNewHeadEnd();
    
    void unsetHeadEnd();
    
    CTLineEndProperties getTailEnd();
    
    boolean isSetTailEnd();
    
    void setTailEnd(final CTLineEndProperties p0);
    
    CTLineEndProperties addNewTailEnd();
    
    void unsetTailEnd();
    
    CTOfficeArtExtensionList getExtLst();
    
    boolean isSetExtLst();
    
    void setExtLst(final CTOfficeArtExtensionList p0);
    
    CTOfficeArtExtensionList addNewExtLst();
    
    void unsetExtLst();
    
    int getW();
    
    STLineWidth xgetW();
    
    boolean isSetW();
    
    void setW(final int p0);
    
    void xsetW(final STLineWidth p0);
    
    void unsetW();
    
    STLineCap.Enum getCap();
    
    STLineCap xgetCap();
    
    boolean isSetCap();
    
    void setCap(final STLineCap.Enum p0);
    
    void xsetCap(final STLineCap p0);
    
    void unsetCap();
    
    STCompoundLine.Enum getCmpd();
    
    STCompoundLine xgetCmpd();
    
    boolean isSetCmpd();
    
    void setCmpd(final STCompoundLine.Enum p0);
    
    void xsetCmpd(final STCompoundLine p0);
    
    void unsetCmpd();
    
    STPenAlignment.Enum getAlgn();
    
    STPenAlignment xgetAlgn();
    
    boolean isSetAlgn();
    
    void setAlgn(final STPenAlignment.Enum p0);
    
    void xsetAlgn(final STPenAlignment p0);
    
    void unsetAlgn();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTLineProperties newInstance() {
            return (CTLineProperties)getTypeLoader().newInstance(CTLineProperties.type, null);
        }
        
        public static CTLineProperties newInstance(final XmlOptions options) {
            return (CTLineProperties)getTypeLoader().newInstance(CTLineProperties.type, options);
        }
        
        public static CTLineProperties parse(final String xmlAsString) throws XmlException {
            return (CTLineProperties)getTypeLoader().parse(xmlAsString, CTLineProperties.type, null);
        }
        
        public static CTLineProperties parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTLineProperties)getTypeLoader().parse(xmlAsString, CTLineProperties.type, options);
        }
        
        public static CTLineProperties parse(final File file) throws XmlException, IOException {
            return (CTLineProperties)getTypeLoader().parse(file, CTLineProperties.type, null);
        }
        
        public static CTLineProperties parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTLineProperties)getTypeLoader().parse(file, CTLineProperties.type, options);
        }
        
        public static CTLineProperties parse(final URL u) throws XmlException, IOException {
            return (CTLineProperties)getTypeLoader().parse(u, CTLineProperties.type, null);
        }
        
        public static CTLineProperties parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTLineProperties)getTypeLoader().parse(u, CTLineProperties.type, options);
        }
        
        public static CTLineProperties parse(final InputStream is) throws XmlException, IOException {
            return (CTLineProperties)getTypeLoader().parse(is, CTLineProperties.type, null);
        }
        
        public static CTLineProperties parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTLineProperties)getTypeLoader().parse(is, CTLineProperties.type, options);
        }
        
        public static CTLineProperties parse(final Reader r) throws XmlException, IOException {
            return (CTLineProperties)getTypeLoader().parse(r, CTLineProperties.type, null);
        }
        
        public static CTLineProperties parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTLineProperties)getTypeLoader().parse(r, CTLineProperties.type, options);
        }
        
        public static CTLineProperties parse(final XMLStreamReader sr) throws XmlException {
            return (CTLineProperties)getTypeLoader().parse(sr, CTLineProperties.type, null);
        }
        
        public static CTLineProperties parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTLineProperties)getTypeLoader().parse(sr, CTLineProperties.type, options);
        }
        
        public static CTLineProperties parse(final Node node) throws XmlException {
            return (CTLineProperties)getTypeLoader().parse(node, CTLineProperties.type, null);
        }
        
        public static CTLineProperties parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTLineProperties)getTypeLoader().parse(node, CTLineProperties.type, options);
        }
        
        private Factory() {
        }
    }
}
