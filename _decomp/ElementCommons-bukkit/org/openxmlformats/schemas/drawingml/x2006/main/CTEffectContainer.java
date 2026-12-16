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
import org.apache.xmlbeans.XmlToken;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTEffectContainer extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cteffectcontainer2e21type");
    
    List<CTEffectContainer> getContList();
    
    CTEffectContainer[] getContArray();
    
    CTEffectContainer getContArray(final int p0);
    
    int sizeOfContArray();
    
    void setContArray(final CTEffectContainer[] p0);
    
    void setContArray(final int p0, final CTEffectContainer p1);
    
    CTEffectContainer insertNewCont(final int p0);
    
    CTEffectContainer addNewCont();
    
    void removeCont(final int p0);
    
    List<CTEffectReference> getEffectList();
    
    CTEffectReference[] getEffectArray();
    
    CTEffectReference getEffectArray(final int p0);
    
    int sizeOfEffectArray();
    
    void setEffectArray(final CTEffectReference[] p0);
    
    void setEffectArray(final int p0, final CTEffectReference p1);
    
    CTEffectReference insertNewEffect(final int p0);
    
    CTEffectReference addNewEffect();
    
    void removeEffect(final int p0);
    
    List<CTAlphaBiLevelEffect> getAlphaBiLevelList();
    
    CTAlphaBiLevelEffect[] getAlphaBiLevelArray();
    
    CTAlphaBiLevelEffect getAlphaBiLevelArray(final int p0);
    
    int sizeOfAlphaBiLevelArray();
    
    void setAlphaBiLevelArray(final CTAlphaBiLevelEffect[] p0);
    
    void setAlphaBiLevelArray(final int p0, final CTAlphaBiLevelEffect p1);
    
    CTAlphaBiLevelEffect insertNewAlphaBiLevel(final int p0);
    
    CTAlphaBiLevelEffect addNewAlphaBiLevel();
    
    void removeAlphaBiLevel(final int p0);
    
    List<CTAlphaCeilingEffect> getAlphaCeilingList();
    
    CTAlphaCeilingEffect[] getAlphaCeilingArray();
    
    CTAlphaCeilingEffect getAlphaCeilingArray(final int p0);
    
    int sizeOfAlphaCeilingArray();
    
    void setAlphaCeilingArray(final CTAlphaCeilingEffect[] p0);
    
    void setAlphaCeilingArray(final int p0, final CTAlphaCeilingEffect p1);
    
    CTAlphaCeilingEffect insertNewAlphaCeiling(final int p0);
    
    CTAlphaCeilingEffect addNewAlphaCeiling();
    
    void removeAlphaCeiling(final int p0);
    
    List<CTAlphaFloorEffect> getAlphaFloorList();
    
    CTAlphaFloorEffect[] getAlphaFloorArray();
    
    CTAlphaFloorEffect getAlphaFloorArray(final int p0);
    
    int sizeOfAlphaFloorArray();
    
    void setAlphaFloorArray(final CTAlphaFloorEffect[] p0);
    
    void setAlphaFloorArray(final int p0, final CTAlphaFloorEffect p1);
    
    CTAlphaFloorEffect insertNewAlphaFloor(final int p0);
    
    CTAlphaFloorEffect addNewAlphaFloor();
    
    void removeAlphaFloor(final int p0);
    
    List<CTAlphaInverseEffect> getAlphaInvList();
    
    CTAlphaInverseEffect[] getAlphaInvArray();
    
    CTAlphaInverseEffect getAlphaInvArray(final int p0);
    
    int sizeOfAlphaInvArray();
    
    void setAlphaInvArray(final CTAlphaInverseEffect[] p0);
    
    void setAlphaInvArray(final int p0, final CTAlphaInverseEffect p1);
    
    CTAlphaInverseEffect insertNewAlphaInv(final int p0);
    
    CTAlphaInverseEffect addNewAlphaInv();
    
    void removeAlphaInv(final int p0);
    
    List<CTAlphaModulateEffect> getAlphaModList();
    
    CTAlphaModulateEffect[] getAlphaModArray();
    
    CTAlphaModulateEffect getAlphaModArray(final int p0);
    
    int sizeOfAlphaModArray();
    
    void setAlphaModArray(final CTAlphaModulateEffect[] p0);
    
    void setAlphaModArray(final int p0, final CTAlphaModulateEffect p1);
    
    CTAlphaModulateEffect insertNewAlphaMod(final int p0);
    
    CTAlphaModulateEffect addNewAlphaMod();
    
    void removeAlphaMod(final int p0);
    
    List<CTAlphaModulateFixedEffect> getAlphaModFixList();
    
    CTAlphaModulateFixedEffect[] getAlphaModFixArray();
    
    CTAlphaModulateFixedEffect getAlphaModFixArray(final int p0);
    
    int sizeOfAlphaModFixArray();
    
    void setAlphaModFixArray(final CTAlphaModulateFixedEffect[] p0);
    
    void setAlphaModFixArray(final int p0, final CTAlphaModulateFixedEffect p1);
    
    CTAlphaModulateFixedEffect insertNewAlphaModFix(final int p0);
    
    CTAlphaModulateFixedEffect addNewAlphaModFix();
    
    void removeAlphaModFix(final int p0);
    
    List<CTAlphaOutsetEffect> getAlphaOutsetList();
    
    CTAlphaOutsetEffect[] getAlphaOutsetArray();
    
    CTAlphaOutsetEffect getAlphaOutsetArray(final int p0);
    
    int sizeOfAlphaOutsetArray();
    
    void setAlphaOutsetArray(final CTAlphaOutsetEffect[] p0);
    
    void setAlphaOutsetArray(final int p0, final CTAlphaOutsetEffect p1);
    
    CTAlphaOutsetEffect insertNewAlphaOutset(final int p0);
    
    CTAlphaOutsetEffect addNewAlphaOutset();
    
    void removeAlphaOutset(final int p0);
    
    List<CTAlphaReplaceEffect> getAlphaReplList();
    
    CTAlphaReplaceEffect[] getAlphaReplArray();
    
    CTAlphaReplaceEffect getAlphaReplArray(final int p0);
    
    int sizeOfAlphaReplArray();
    
    void setAlphaReplArray(final CTAlphaReplaceEffect[] p0);
    
    void setAlphaReplArray(final int p0, final CTAlphaReplaceEffect p1);
    
    CTAlphaReplaceEffect insertNewAlphaRepl(final int p0);
    
    CTAlphaReplaceEffect addNewAlphaRepl();
    
    void removeAlphaRepl(final int p0);
    
    List<CTBiLevelEffect> getBiLevelList();
    
    CTBiLevelEffect[] getBiLevelArray();
    
    CTBiLevelEffect getBiLevelArray(final int p0);
    
    int sizeOfBiLevelArray();
    
    void setBiLevelArray(final CTBiLevelEffect[] p0);
    
    void setBiLevelArray(final int p0, final CTBiLevelEffect p1);
    
    CTBiLevelEffect insertNewBiLevel(final int p0);
    
    CTBiLevelEffect addNewBiLevel();
    
    void removeBiLevel(final int p0);
    
    List<CTBlendEffect> getBlendList();
    
    CTBlendEffect[] getBlendArray();
    
    CTBlendEffect getBlendArray(final int p0);
    
    int sizeOfBlendArray();
    
    void setBlendArray(final CTBlendEffect[] p0);
    
    void setBlendArray(final int p0, final CTBlendEffect p1);
    
    CTBlendEffect insertNewBlend(final int p0);
    
    CTBlendEffect addNewBlend();
    
    void removeBlend(final int p0);
    
    List<CTBlurEffect> getBlurList();
    
    CTBlurEffect[] getBlurArray();
    
    CTBlurEffect getBlurArray(final int p0);
    
    int sizeOfBlurArray();
    
    void setBlurArray(final CTBlurEffect[] p0);
    
    void setBlurArray(final int p0, final CTBlurEffect p1);
    
    CTBlurEffect insertNewBlur(final int p0);
    
    CTBlurEffect addNewBlur();
    
    void removeBlur(final int p0);
    
    List<CTColorChangeEffect> getClrChangeList();
    
    CTColorChangeEffect[] getClrChangeArray();
    
    CTColorChangeEffect getClrChangeArray(final int p0);
    
    int sizeOfClrChangeArray();
    
    void setClrChangeArray(final CTColorChangeEffect[] p0);
    
    void setClrChangeArray(final int p0, final CTColorChangeEffect p1);
    
    CTColorChangeEffect insertNewClrChange(final int p0);
    
    CTColorChangeEffect addNewClrChange();
    
    void removeClrChange(final int p0);
    
    List<CTColorReplaceEffect> getClrReplList();
    
    CTColorReplaceEffect[] getClrReplArray();
    
    CTColorReplaceEffect getClrReplArray(final int p0);
    
    int sizeOfClrReplArray();
    
    void setClrReplArray(final CTColorReplaceEffect[] p0);
    
    void setClrReplArray(final int p0, final CTColorReplaceEffect p1);
    
    CTColorReplaceEffect insertNewClrRepl(final int p0);
    
    CTColorReplaceEffect addNewClrRepl();
    
    void removeClrRepl(final int p0);
    
    List<CTDuotoneEffect> getDuotoneList();
    
    CTDuotoneEffect[] getDuotoneArray();
    
    CTDuotoneEffect getDuotoneArray(final int p0);
    
    int sizeOfDuotoneArray();
    
    void setDuotoneArray(final CTDuotoneEffect[] p0);
    
    void setDuotoneArray(final int p0, final CTDuotoneEffect p1);
    
    CTDuotoneEffect insertNewDuotone(final int p0);
    
    CTDuotoneEffect addNewDuotone();
    
    void removeDuotone(final int p0);
    
    List<CTFillEffect> getFillList();
    
    CTFillEffect[] getFillArray();
    
    CTFillEffect getFillArray(final int p0);
    
    int sizeOfFillArray();
    
    void setFillArray(final CTFillEffect[] p0);
    
    void setFillArray(final int p0, final CTFillEffect p1);
    
    CTFillEffect insertNewFill(final int p0);
    
    CTFillEffect addNewFill();
    
    void removeFill(final int p0);
    
    List<CTFillOverlayEffect> getFillOverlayList();
    
    CTFillOverlayEffect[] getFillOverlayArray();
    
    CTFillOverlayEffect getFillOverlayArray(final int p0);
    
    int sizeOfFillOverlayArray();
    
    void setFillOverlayArray(final CTFillOverlayEffect[] p0);
    
    void setFillOverlayArray(final int p0, final CTFillOverlayEffect p1);
    
    CTFillOverlayEffect insertNewFillOverlay(final int p0);
    
    CTFillOverlayEffect addNewFillOverlay();
    
    void removeFillOverlay(final int p0);
    
    List<CTGlowEffect> getGlowList();
    
    CTGlowEffect[] getGlowArray();
    
    CTGlowEffect getGlowArray(final int p0);
    
    int sizeOfGlowArray();
    
    void setGlowArray(final CTGlowEffect[] p0);
    
    void setGlowArray(final int p0, final CTGlowEffect p1);
    
    CTGlowEffect insertNewGlow(final int p0);
    
    CTGlowEffect addNewGlow();
    
    void removeGlow(final int p0);
    
    List<CTGrayscaleEffect> getGraysclList();
    
    CTGrayscaleEffect[] getGraysclArray();
    
    CTGrayscaleEffect getGraysclArray(final int p0);
    
    int sizeOfGraysclArray();
    
    void setGraysclArray(final CTGrayscaleEffect[] p0);
    
    void setGraysclArray(final int p0, final CTGrayscaleEffect p1);
    
    CTGrayscaleEffect insertNewGrayscl(final int p0);
    
    CTGrayscaleEffect addNewGrayscl();
    
    void removeGrayscl(final int p0);
    
    List<CTHSLEffect> getHslList();
    
    CTHSLEffect[] getHslArray();
    
    CTHSLEffect getHslArray(final int p0);
    
    int sizeOfHslArray();
    
    void setHslArray(final CTHSLEffect[] p0);
    
    void setHslArray(final int p0, final CTHSLEffect p1);
    
    CTHSLEffect insertNewHsl(final int p0);
    
    CTHSLEffect addNewHsl();
    
    void removeHsl(final int p0);
    
    List<CTInnerShadowEffect> getInnerShdwList();
    
    CTInnerShadowEffect[] getInnerShdwArray();
    
    CTInnerShadowEffect getInnerShdwArray(final int p0);
    
    int sizeOfInnerShdwArray();
    
    void setInnerShdwArray(final CTInnerShadowEffect[] p0);
    
    void setInnerShdwArray(final int p0, final CTInnerShadowEffect p1);
    
    CTInnerShadowEffect insertNewInnerShdw(final int p0);
    
    CTInnerShadowEffect addNewInnerShdw();
    
    void removeInnerShdw(final int p0);
    
    List<CTLuminanceEffect> getLumList();
    
    CTLuminanceEffect[] getLumArray();
    
    CTLuminanceEffect getLumArray(final int p0);
    
    int sizeOfLumArray();
    
    void setLumArray(final CTLuminanceEffect[] p0);
    
    void setLumArray(final int p0, final CTLuminanceEffect p1);
    
    CTLuminanceEffect insertNewLum(final int p0);
    
    CTLuminanceEffect addNewLum();
    
    void removeLum(final int p0);
    
    List<CTOuterShadowEffect> getOuterShdwList();
    
    CTOuterShadowEffect[] getOuterShdwArray();
    
    CTOuterShadowEffect getOuterShdwArray(final int p0);
    
    int sizeOfOuterShdwArray();
    
    void setOuterShdwArray(final CTOuterShadowEffect[] p0);
    
    void setOuterShdwArray(final int p0, final CTOuterShadowEffect p1);
    
    CTOuterShadowEffect insertNewOuterShdw(final int p0);
    
    CTOuterShadowEffect addNewOuterShdw();
    
    void removeOuterShdw(final int p0);
    
    List<CTPresetShadowEffect> getPrstShdwList();
    
    CTPresetShadowEffect[] getPrstShdwArray();
    
    CTPresetShadowEffect getPrstShdwArray(final int p0);
    
    int sizeOfPrstShdwArray();
    
    void setPrstShdwArray(final CTPresetShadowEffect[] p0);
    
    void setPrstShdwArray(final int p0, final CTPresetShadowEffect p1);
    
    CTPresetShadowEffect insertNewPrstShdw(final int p0);
    
    CTPresetShadowEffect addNewPrstShdw();
    
    void removePrstShdw(final int p0);
    
    List<CTReflectionEffect> getReflectionList();
    
    CTReflectionEffect[] getReflectionArray();
    
    CTReflectionEffect getReflectionArray(final int p0);
    
    int sizeOfReflectionArray();
    
    void setReflectionArray(final CTReflectionEffect[] p0);
    
    void setReflectionArray(final int p0, final CTReflectionEffect p1);
    
    CTReflectionEffect insertNewReflection(final int p0);
    
    CTReflectionEffect addNewReflection();
    
    void removeReflection(final int p0);
    
    List<CTRelativeOffsetEffect> getRelOffList();
    
    CTRelativeOffsetEffect[] getRelOffArray();
    
    CTRelativeOffsetEffect getRelOffArray(final int p0);
    
    int sizeOfRelOffArray();
    
    void setRelOffArray(final CTRelativeOffsetEffect[] p0);
    
    void setRelOffArray(final int p0, final CTRelativeOffsetEffect p1);
    
    CTRelativeOffsetEffect insertNewRelOff(final int p0);
    
    CTRelativeOffsetEffect addNewRelOff();
    
    void removeRelOff(final int p0);
    
    List<CTSoftEdgesEffect> getSoftEdgeList();
    
    CTSoftEdgesEffect[] getSoftEdgeArray();
    
    CTSoftEdgesEffect getSoftEdgeArray(final int p0);
    
    int sizeOfSoftEdgeArray();
    
    void setSoftEdgeArray(final CTSoftEdgesEffect[] p0);
    
    void setSoftEdgeArray(final int p0, final CTSoftEdgesEffect p1);
    
    CTSoftEdgesEffect insertNewSoftEdge(final int p0);
    
    CTSoftEdgesEffect addNewSoftEdge();
    
    void removeSoftEdge(final int p0);
    
    List<CTTintEffect> getTintList();
    
    CTTintEffect[] getTintArray();
    
    CTTintEffect getTintArray(final int p0);
    
    int sizeOfTintArray();
    
    void setTintArray(final CTTintEffect[] p0);
    
    void setTintArray(final int p0, final CTTintEffect p1);
    
    CTTintEffect insertNewTint(final int p0);
    
    CTTintEffect addNewTint();
    
    void removeTint(final int p0);
    
    List<CTTransformEffect> getXfrmList();
    
    CTTransformEffect[] getXfrmArray();
    
    CTTransformEffect getXfrmArray(final int p0);
    
    int sizeOfXfrmArray();
    
    void setXfrmArray(final CTTransformEffect[] p0);
    
    void setXfrmArray(final int p0, final CTTransformEffect p1);
    
    CTTransformEffect insertNewXfrm(final int p0);
    
    CTTransformEffect addNewXfrm();
    
    void removeXfrm(final int p0);
    
    STEffectContainerType.Enum getType();
    
    STEffectContainerType xgetType();
    
    boolean isSetType();
    
    void setType(final STEffectContainerType.Enum p0);
    
    void xsetType(final STEffectContainerType p0);
    
    void unsetType();
    
    String getName();
    
    XmlToken xgetName();
    
    boolean isSetName();
    
    void setName(final String p0);
    
    void xsetName(final XmlToken p0);
    
    void unsetName();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTEffectContainer newInstance() {
            return (CTEffectContainer)getTypeLoader().newInstance(CTEffectContainer.type, null);
        }
        
        public static CTEffectContainer newInstance(final XmlOptions options) {
            return (CTEffectContainer)getTypeLoader().newInstance(CTEffectContainer.type, options);
        }
        
        public static CTEffectContainer parse(final String xmlAsString) throws XmlException {
            return (CTEffectContainer)getTypeLoader().parse(xmlAsString, CTEffectContainer.type, null);
        }
        
        public static CTEffectContainer parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTEffectContainer)getTypeLoader().parse(xmlAsString, CTEffectContainer.type, options);
        }
        
        public static CTEffectContainer parse(final File file) throws XmlException, IOException {
            return (CTEffectContainer)getTypeLoader().parse(file, CTEffectContainer.type, null);
        }
        
        public static CTEffectContainer parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTEffectContainer)getTypeLoader().parse(file, CTEffectContainer.type, options);
        }
        
        public static CTEffectContainer parse(final URL u) throws XmlException, IOException {
            return (CTEffectContainer)getTypeLoader().parse(u, CTEffectContainer.type, null);
        }
        
        public static CTEffectContainer parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTEffectContainer)getTypeLoader().parse(u, CTEffectContainer.type, options);
        }
        
        public static CTEffectContainer parse(final InputStream is) throws XmlException, IOException {
            return (CTEffectContainer)getTypeLoader().parse(is, CTEffectContainer.type, null);
        }
        
        public static CTEffectContainer parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTEffectContainer)getTypeLoader().parse(is, CTEffectContainer.type, options);
        }
        
        public static CTEffectContainer parse(final Reader r) throws XmlException, IOException {
            return (CTEffectContainer)getTypeLoader().parse(r, CTEffectContainer.type, null);
        }
        
        public static CTEffectContainer parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTEffectContainer)getTypeLoader().parse(r, CTEffectContainer.type, options);
        }
        
        public static CTEffectContainer parse(final XMLStreamReader sr) throws XmlException {
            return (CTEffectContainer)getTypeLoader().parse(sr, CTEffectContainer.type, null);
        }
        
        public static CTEffectContainer parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTEffectContainer)getTypeLoader().parse(sr, CTEffectContainer.type, options);
        }
        
        public static CTEffectContainer parse(final Node node) throws XmlException {
            return (CTEffectContainer)getTypeLoader().parse(node, CTEffectContainer.type, null);
        }
        
        public static CTEffectContainer parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTEffectContainer)getTypeLoader().parse(node, CTEffectContainer.type, options);
        }
        
        private Factory() {
        }
    }
}
