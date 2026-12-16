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
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STHexColorRGB;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTSystemColor extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctsystemcolor4525type");
    
    List<CTPositiveFixedPercentage> getTintList();
    
    CTPositiveFixedPercentage[] getTintArray();
    
    CTPositiveFixedPercentage getTintArray(final int p0);
    
    int sizeOfTintArray();
    
    void setTintArray(final CTPositiveFixedPercentage[] p0);
    
    void setTintArray(final int p0, final CTPositiveFixedPercentage p1);
    
    CTPositiveFixedPercentage insertNewTint(final int p0);
    
    CTPositiveFixedPercentage addNewTint();
    
    void removeTint(final int p0);
    
    List<CTPositiveFixedPercentage> getShadeList();
    
    CTPositiveFixedPercentage[] getShadeArray();
    
    CTPositiveFixedPercentage getShadeArray(final int p0);
    
    int sizeOfShadeArray();
    
    void setShadeArray(final CTPositiveFixedPercentage[] p0);
    
    void setShadeArray(final int p0, final CTPositiveFixedPercentage p1);
    
    CTPositiveFixedPercentage insertNewShade(final int p0);
    
    CTPositiveFixedPercentage addNewShade();
    
    void removeShade(final int p0);
    
    List<CTComplementTransform> getCompList();
    
    CTComplementTransform[] getCompArray();
    
    CTComplementTransform getCompArray(final int p0);
    
    int sizeOfCompArray();
    
    void setCompArray(final CTComplementTransform[] p0);
    
    void setCompArray(final int p0, final CTComplementTransform p1);
    
    CTComplementTransform insertNewComp(final int p0);
    
    CTComplementTransform addNewComp();
    
    void removeComp(final int p0);
    
    List<CTInverseTransform> getInvList();
    
    CTInverseTransform[] getInvArray();
    
    CTInverseTransform getInvArray(final int p0);
    
    int sizeOfInvArray();
    
    void setInvArray(final CTInverseTransform[] p0);
    
    void setInvArray(final int p0, final CTInverseTransform p1);
    
    CTInverseTransform insertNewInv(final int p0);
    
    CTInverseTransform addNewInv();
    
    void removeInv(final int p0);
    
    List<CTGrayscaleTransform> getGrayList();
    
    CTGrayscaleTransform[] getGrayArray();
    
    CTGrayscaleTransform getGrayArray(final int p0);
    
    int sizeOfGrayArray();
    
    void setGrayArray(final CTGrayscaleTransform[] p0);
    
    void setGrayArray(final int p0, final CTGrayscaleTransform p1);
    
    CTGrayscaleTransform insertNewGray(final int p0);
    
    CTGrayscaleTransform addNewGray();
    
    void removeGray(final int p0);
    
    List<CTPositiveFixedPercentage> getAlphaList();
    
    CTPositiveFixedPercentage[] getAlphaArray();
    
    CTPositiveFixedPercentage getAlphaArray(final int p0);
    
    int sizeOfAlphaArray();
    
    void setAlphaArray(final CTPositiveFixedPercentage[] p0);
    
    void setAlphaArray(final int p0, final CTPositiveFixedPercentage p1);
    
    CTPositiveFixedPercentage insertNewAlpha(final int p0);
    
    CTPositiveFixedPercentage addNewAlpha();
    
    void removeAlpha(final int p0);
    
    List<CTFixedPercentage> getAlphaOffList();
    
    CTFixedPercentage[] getAlphaOffArray();
    
    CTFixedPercentage getAlphaOffArray(final int p0);
    
    int sizeOfAlphaOffArray();
    
    void setAlphaOffArray(final CTFixedPercentage[] p0);
    
    void setAlphaOffArray(final int p0, final CTFixedPercentage p1);
    
    CTFixedPercentage insertNewAlphaOff(final int p0);
    
    CTFixedPercentage addNewAlphaOff();
    
    void removeAlphaOff(final int p0);
    
    List<CTPositivePercentage> getAlphaModList();
    
    CTPositivePercentage[] getAlphaModArray();
    
    CTPositivePercentage getAlphaModArray(final int p0);
    
    int sizeOfAlphaModArray();
    
    void setAlphaModArray(final CTPositivePercentage[] p0);
    
    void setAlphaModArray(final int p0, final CTPositivePercentage p1);
    
    CTPositivePercentage insertNewAlphaMod(final int p0);
    
    CTPositivePercentage addNewAlphaMod();
    
    void removeAlphaMod(final int p0);
    
    List<CTPositiveFixedAngle> getHueList();
    
    CTPositiveFixedAngle[] getHueArray();
    
    CTPositiveFixedAngle getHueArray(final int p0);
    
    int sizeOfHueArray();
    
    void setHueArray(final CTPositiveFixedAngle[] p0);
    
    void setHueArray(final int p0, final CTPositiveFixedAngle p1);
    
    CTPositiveFixedAngle insertNewHue(final int p0);
    
    CTPositiveFixedAngle addNewHue();
    
    void removeHue(final int p0);
    
    List<CTAngle> getHueOffList();
    
    CTAngle[] getHueOffArray();
    
    CTAngle getHueOffArray(final int p0);
    
    int sizeOfHueOffArray();
    
    void setHueOffArray(final CTAngle[] p0);
    
    void setHueOffArray(final int p0, final CTAngle p1);
    
    CTAngle insertNewHueOff(final int p0);
    
    CTAngle addNewHueOff();
    
    void removeHueOff(final int p0);
    
    List<CTPositivePercentage> getHueModList();
    
    CTPositivePercentage[] getHueModArray();
    
    CTPositivePercentage getHueModArray(final int p0);
    
    int sizeOfHueModArray();
    
    void setHueModArray(final CTPositivePercentage[] p0);
    
    void setHueModArray(final int p0, final CTPositivePercentage p1);
    
    CTPositivePercentage insertNewHueMod(final int p0);
    
    CTPositivePercentage addNewHueMod();
    
    void removeHueMod(final int p0);
    
    List<CTPercentage> getSatList();
    
    CTPercentage[] getSatArray();
    
    CTPercentage getSatArray(final int p0);
    
    int sizeOfSatArray();
    
    void setSatArray(final CTPercentage[] p0);
    
    void setSatArray(final int p0, final CTPercentage p1);
    
    CTPercentage insertNewSat(final int p0);
    
    CTPercentage addNewSat();
    
    void removeSat(final int p0);
    
    List<CTPercentage> getSatOffList();
    
    CTPercentage[] getSatOffArray();
    
    CTPercentage getSatOffArray(final int p0);
    
    int sizeOfSatOffArray();
    
    void setSatOffArray(final CTPercentage[] p0);
    
    void setSatOffArray(final int p0, final CTPercentage p1);
    
    CTPercentage insertNewSatOff(final int p0);
    
    CTPercentage addNewSatOff();
    
    void removeSatOff(final int p0);
    
    List<CTPercentage> getSatModList();
    
    CTPercentage[] getSatModArray();
    
    CTPercentage getSatModArray(final int p0);
    
    int sizeOfSatModArray();
    
    void setSatModArray(final CTPercentage[] p0);
    
    void setSatModArray(final int p0, final CTPercentage p1);
    
    CTPercentage insertNewSatMod(final int p0);
    
    CTPercentage addNewSatMod();
    
    void removeSatMod(final int p0);
    
    List<CTPercentage> getLumList();
    
    CTPercentage[] getLumArray();
    
    CTPercentage getLumArray(final int p0);
    
    int sizeOfLumArray();
    
    void setLumArray(final CTPercentage[] p0);
    
    void setLumArray(final int p0, final CTPercentage p1);
    
    CTPercentage insertNewLum(final int p0);
    
    CTPercentage addNewLum();
    
    void removeLum(final int p0);
    
    List<CTPercentage> getLumOffList();
    
    CTPercentage[] getLumOffArray();
    
    CTPercentage getLumOffArray(final int p0);
    
    int sizeOfLumOffArray();
    
    void setLumOffArray(final CTPercentage[] p0);
    
    void setLumOffArray(final int p0, final CTPercentage p1);
    
    CTPercentage insertNewLumOff(final int p0);
    
    CTPercentage addNewLumOff();
    
    void removeLumOff(final int p0);
    
    List<CTPercentage> getLumModList();
    
    CTPercentage[] getLumModArray();
    
    CTPercentage getLumModArray(final int p0);
    
    int sizeOfLumModArray();
    
    void setLumModArray(final CTPercentage[] p0);
    
    void setLumModArray(final int p0, final CTPercentage p1);
    
    CTPercentage insertNewLumMod(final int p0);
    
    CTPercentage addNewLumMod();
    
    void removeLumMod(final int p0);
    
    List<CTPercentage> getRedList();
    
    CTPercentage[] getRedArray();
    
    CTPercentage getRedArray(final int p0);
    
    int sizeOfRedArray();
    
    void setRedArray(final CTPercentage[] p0);
    
    void setRedArray(final int p0, final CTPercentage p1);
    
    CTPercentage insertNewRed(final int p0);
    
    CTPercentage addNewRed();
    
    void removeRed(final int p0);
    
    List<CTPercentage> getRedOffList();
    
    CTPercentage[] getRedOffArray();
    
    CTPercentage getRedOffArray(final int p0);
    
    int sizeOfRedOffArray();
    
    void setRedOffArray(final CTPercentage[] p0);
    
    void setRedOffArray(final int p0, final CTPercentage p1);
    
    CTPercentage insertNewRedOff(final int p0);
    
    CTPercentage addNewRedOff();
    
    void removeRedOff(final int p0);
    
    List<CTPercentage> getRedModList();
    
    CTPercentage[] getRedModArray();
    
    CTPercentage getRedModArray(final int p0);
    
    int sizeOfRedModArray();
    
    void setRedModArray(final CTPercentage[] p0);
    
    void setRedModArray(final int p0, final CTPercentage p1);
    
    CTPercentage insertNewRedMod(final int p0);
    
    CTPercentage addNewRedMod();
    
    void removeRedMod(final int p0);
    
    List<CTPercentage> getGreenList();
    
    CTPercentage[] getGreenArray();
    
    CTPercentage getGreenArray(final int p0);
    
    int sizeOfGreenArray();
    
    void setGreenArray(final CTPercentage[] p0);
    
    void setGreenArray(final int p0, final CTPercentage p1);
    
    CTPercentage insertNewGreen(final int p0);
    
    CTPercentage addNewGreen();
    
    void removeGreen(final int p0);
    
    List<CTPercentage> getGreenOffList();
    
    CTPercentage[] getGreenOffArray();
    
    CTPercentage getGreenOffArray(final int p0);
    
    int sizeOfGreenOffArray();
    
    void setGreenOffArray(final CTPercentage[] p0);
    
    void setGreenOffArray(final int p0, final CTPercentage p1);
    
    CTPercentage insertNewGreenOff(final int p0);
    
    CTPercentage addNewGreenOff();
    
    void removeGreenOff(final int p0);
    
    List<CTPercentage> getGreenModList();
    
    CTPercentage[] getGreenModArray();
    
    CTPercentage getGreenModArray(final int p0);
    
    int sizeOfGreenModArray();
    
    void setGreenModArray(final CTPercentage[] p0);
    
    void setGreenModArray(final int p0, final CTPercentage p1);
    
    CTPercentage insertNewGreenMod(final int p0);
    
    CTPercentage addNewGreenMod();
    
    void removeGreenMod(final int p0);
    
    List<CTPercentage> getBlueList();
    
    CTPercentage[] getBlueArray();
    
    CTPercentage getBlueArray(final int p0);
    
    int sizeOfBlueArray();
    
    void setBlueArray(final CTPercentage[] p0);
    
    void setBlueArray(final int p0, final CTPercentage p1);
    
    CTPercentage insertNewBlue(final int p0);
    
    CTPercentage addNewBlue();
    
    void removeBlue(final int p0);
    
    List<CTPercentage> getBlueOffList();
    
    CTPercentage[] getBlueOffArray();
    
    CTPercentage getBlueOffArray(final int p0);
    
    int sizeOfBlueOffArray();
    
    void setBlueOffArray(final CTPercentage[] p0);
    
    void setBlueOffArray(final int p0, final CTPercentage p1);
    
    CTPercentage insertNewBlueOff(final int p0);
    
    CTPercentage addNewBlueOff();
    
    void removeBlueOff(final int p0);
    
    List<CTPercentage> getBlueModList();
    
    CTPercentage[] getBlueModArray();
    
    CTPercentage getBlueModArray(final int p0);
    
    int sizeOfBlueModArray();
    
    void setBlueModArray(final CTPercentage[] p0);
    
    void setBlueModArray(final int p0, final CTPercentage p1);
    
    CTPercentage insertNewBlueMod(final int p0);
    
    CTPercentage addNewBlueMod();
    
    void removeBlueMod(final int p0);
    
    List<CTGammaTransform> getGammaList();
    
    CTGammaTransform[] getGammaArray();
    
    CTGammaTransform getGammaArray(final int p0);
    
    int sizeOfGammaArray();
    
    void setGammaArray(final CTGammaTransform[] p0);
    
    void setGammaArray(final int p0, final CTGammaTransform p1);
    
    CTGammaTransform insertNewGamma(final int p0);
    
    CTGammaTransform addNewGamma();
    
    void removeGamma(final int p0);
    
    List<CTInverseGammaTransform> getInvGammaList();
    
    CTInverseGammaTransform[] getInvGammaArray();
    
    CTInverseGammaTransform getInvGammaArray(final int p0);
    
    int sizeOfInvGammaArray();
    
    void setInvGammaArray(final CTInverseGammaTransform[] p0);
    
    void setInvGammaArray(final int p0, final CTInverseGammaTransform p1);
    
    CTInverseGammaTransform insertNewInvGamma(final int p0);
    
    CTInverseGammaTransform addNewInvGamma();
    
    void removeInvGamma(final int p0);
    
    STSystemColorVal.Enum getVal();
    
    STSystemColorVal xgetVal();
    
    void setVal(final STSystemColorVal.Enum p0);
    
    void xsetVal(final STSystemColorVal p0);
    
    byte[] getLastClr();
    
    STHexColorRGB xgetLastClr();
    
    boolean isSetLastClr();
    
    void setLastClr(final byte[] p0);
    
    void xsetLastClr(final STHexColorRGB p0);
    
    void unsetLastClr();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTSystemColor newInstance() {
            return (CTSystemColor)getTypeLoader().newInstance(CTSystemColor.type, null);
        }
        
        public static CTSystemColor newInstance(final XmlOptions options) {
            return (CTSystemColor)getTypeLoader().newInstance(CTSystemColor.type, options);
        }
        
        public static CTSystemColor parse(final String xmlAsString) throws XmlException {
            return (CTSystemColor)getTypeLoader().parse(xmlAsString, CTSystemColor.type, null);
        }
        
        public static CTSystemColor parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTSystemColor)getTypeLoader().parse(xmlAsString, CTSystemColor.type, options);
        }
        
        public static CTSystemColor parse(final File file) throws XmlException, IOException {
            return (CTSystemColor)getTypeLoader().parse(file, CTSystemColor.type, null);
        }
        
        public static CTSystemColor parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTSystemColor)getTypeLoader().parse(file, CTSystemColor.type, options);
        }
        
        public static CTSystemColor parse(final URL u) throws XmlException, IOException {
            return (CTSystemColor)getTypeLoader().parse(u, CTSystemColor.type, null);
        }
        
        public static CTSystemColor parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTSystemColor)getTypeLoader().parse(u, CTSystemColor.type, options);
        }
        
        public static CTSystemColor parse(final InputStream is) throws XmlException, IOException {
            return (CTSystemColor)getTypeLoader().parse(is, CTSystemColor.type, null);
        }
        
        public static CTSystemColor parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTSystemColor)getTypeLoader().parse(is, CTSystemColor.type, options);
        }
        
        public static CTSystemColor parse(final Reader r) throws XmlException, IOException {
            return (CTSystemColor)getTypeLoader().parse(r, CTSystemColor.type, null);
        }
        
        public static CTSystemColor parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTSystemColor)getTypeLoader().parse(r, CTSystemColor.type, options);
        }
        
        public static CTSystemColor parse(final XMLStreamReader sr) throws XmlException {
            return (CTSystemColor)getTypeLoader().parse(sr, CTSystemColor.type, null);
        }
        
        public static CTSystemColor parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTSystemColor)getTypeLoader().parse(sr, CTSystemColor.type, options);
        }
        
        public static CTSystemColor parse(final Node node) throws XmlException {
            return (CTSystemColor)getTypeLoader().parse(node, CTSystemColor.type, null);
        }
        
        public static CTSystemColor parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTSystemColor)getTypeLoader().parse(node, CTSystemColor.type, options);
        }
        
        private Factory() {
        }
    }
}
