// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main;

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
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTParaRPr extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctpararprd6fetype");
    
    CTTrackChange getIns();
    
    boolean isSetIns();
    
    void setIns(final CTTrackChange p0);
    
    CTTrackChange addNewIns();
    
    void unsetIns();
    
    CTTrackChange getDel();
    
    boolean isSetDel();
    
    void setDel(final CTTrackChange p0);
    
    CTTrackChange addNewDel();
    
    void unsetDel();
    
    CTTrackChange getMoveFrom();
    
    boolean isSetMoveFrom();
    
    void setMoveFrom(final CTTrackChange p0);
    
    CTTrackChange addNewMoveFrom();
    
    void unsetMoveFrom();
    
    CTTrackChange getMoveTo();
    
    boolean isSetMoveTo();
    
    void setMoveTo(final CTTrackChange p0);
    
    CTTrackChange addNewMoveTo();
    
    void unsetMoveTo();
    
    List<CTString> getRStyleList();
    
    CTString[] getRStyleArray();
    
    CTString getRStyleArray(final int p0);
    
    int sizeOfRStyleArray();
    
    void setRStyleArray(final CTString[] p0);
    
    void setRStyleArray(final int p0, final CTString p1);
    
    CTString insertNewRStyle(final int p0);
    
    CTString addNewRStyle();
    
    void removeRStyle(final int p0);
    
    List<CTFonts> getRFontsList();
    
    CTFonts[] getRFontsArray();
    
    CTFonts getRFontsArray(final int p0);
    
    int sizeOfRFontsArray();
    
    void setRFontsArray(final CTFonts[] p0);
    
    void setRFontsArray(final int p0, final CTFonts p1);
    
    CTFonts insertNewRFonts(final int p0);
    
    CTFonts addNewRFonts();
    
    void removeRFonts(final int p0);
    
    List<CTOnOff> getBList();
    
    CTOnOff[] getBArray();
    
    CTOnOff getBArray(final int p0);
    
    int sizeOfBArray();
    
    void setBArray(final CTOnOff[] p0);
    
    void setBArray(final int p0, final CTOnOff p1);
    
    CTOnOff insertNewB(final int p0);
    
    CTOnOff addNewB();
    
    void removeB(final int p0);
    
    List<CTOnOff> getBCsList();
    
    CTOnOff[] getBCsArray();
    
    CTOnOff getBCsArray(final int p0);
    
    int sizeOfBCsArray();
    
    void setBCsArray(final CTOnOff[] p0);
    
    void setBCsArray(final int p0, final CTOnOff p1);
    
    CTOnOff insertNewBCs(final int p0);
    
    CTOnOff addNewBCs();
    
    void removeBCs(final int p0);
    
    List<CTOnOff> getIList();
    
    CTOnOff[] getIArray();
    
    CTOnOff getIArray(final int p0);
    
    int sizeOfIArray();
    
    void setIArray(final CTOnOff[] p0);
    
    void setIArray(final int p0, final CTOnOff p1);
    
    CTOnOff insertNewI(final int p0);
    
    CTOnOff addNewI();
    
    void removeI(final int p0);
    
    List<CTOnOff> getICsList();
    
    CTOnOff[] getICsArray();
    
    CTOnOff getICsArray(final int p0);
    
    int sizeOfICsArray();
    
    void setICsArray(final CTOnOff[] p0);
    
    void setICsArray(final int p0, final CTOnOff p1);
    
    CTOnOff insertNewICs(final int p0);
    
    CTOnOff addNewICs();
    
    void removeICs(final int p0);
    
    List<CTOnOff> getCapsList();
    
    CTOnOff[] getCapsArray();
    
    CTOnOff getCapsArray(final int p0);
    
    int sizeOfCapsArray();
    
    void setCapsArray(final CTOnOff[] p0);
    
    void setCapsArray(final int p0, final CTOnOff p1);
    
    CTOnOff insertNewCaps(final int p0);
    
    CTOnOff addNewCaps();
    
    void removeCaps(final int p0);
    
    List<CTOnOff> getSmallCapsList();
    
    CTOnOff[] getSmallCapsArray();
    
    CTOnOff getSmallCapsArray(final int p0);
    
    int sizeOfSmallCapsArray();
    
    void setSmallCapsArray(final CTOnOff[] p0);
    
    void setSmallCapsArray(final int p0, final CTOnOff p1);
    
    CTOnOff insertNewSmallCaps(final int p0);
    
    CTOnOff addNewSmallCaps();
    
    void removeSmallCaps(final int p0);
    
    List<CTOnOff> getStrikeList();
    
    CTOnOff[] getStrikeArray();
    
    CTOnOff getStrikeArray(final int p0);
    
    int sizeOfStrikeArray();
    
    void setStrikeArray(final CTOnOff[] p0);
    
    void setStrikeArray(final int p0, final CTOnOff p1);
    
    CTOnOff insertNewStrike(final int p0);
    
    CTOnOff addNewStrike();
    
    void removeStrike(final int p0);
    
    List<CTOnOff> getDstrikeList();
    
    CTOnOff[] getDstrikeArray();
    
    CTOnOff getDstrikeArray(final int p0);
    
    int sizeOfDstrikeArray();
    
    void setDstrikeArray(final CTOnOff[] p0);
    
    void setDstrikeArray(final int p0, final CTOnOff p1);
    
    CTOnOff insertNewDstrike(final int p0);
    
    CTOnOff addNewDstrike();
    
    void removeDstrike(final int p0);
    
    List<CTOnOff> getOutlineList();
    
    CTOnOff[] getOutlineArray();
    
    CTOnOff getOutlineArray(final int p0);
    
    int sizeOfOutlineArray();
    
    void setOutlineArray(final CTOnOff[] p0);
    
    void setOutlineArray(final int p0, final CTOnOff p1);
    
    CTOnOff insertNewOutline(final int p0);
    
    CTOnOff addNewOutline();
    
    void removeOutline(final int p0);
    
    List<CTOnOff> getShadowList();
    
    CTOnOff[] getShadowArray();
    
    CTOnOff getShadowArray(final int p0);
    
    int sizeOfShadowArray();
    
    void setShadowArray(final CTOnOff[] p0);
    
    void setShadowArray(final int p0, final CTOnOff p1);
    
    CTOnOff insertNewShadow(final int p0);
    
    CTOnOff addNewShadow();
    
    void removeShadow(final int p0);
    
    List<CTOnOff> getEmbossList();
    
    CTOnOff[] getEmbossArray();
    
    CTOnOff getEmbossArray(final int p0);
    
    int sizeOfEmbossArray();
    
    void setEmbossArray(final CTOnOff[] p0);
    
    void setEmbossArray(final int p0, final CTOnOff p1);
    
    CTOnOff insertNewEmboss(final int p0);
    
    CTOnOff addNewEmboss();
    
    void removeEmboss(final int p0);
    
    List<CTOnOff> getImprintList();
    
    CTOnOff[] getImprintArray();
    
    CTOnOff getImprintArray(final int p0);
    
    int sizeOfImprintArray();
    
    void setImprintArray(final CTOnOff[] p0);
    
    void setImprintArray(final int p0, final CTOnOff p1);
    
    CTOnOff insertNewImprint(final int p0);
    
    CTOnOff addNewImprint();
    
    void removeImprint(final int p0);
    
    List<CTOnOff> getNoProofList();
    
    CTOnOff[] getNoProofArray();
    
    CTOnOff getNoProofArray(final int p0);
    
    int sizeOfNoProofArray();
    
    void setNoProofArray(final CTOnOff[] p0);
    
    void setNoProofArray(final int p0, final CTOnOff p1);
    
    CTOnOff insertNewNoProof(final int p0);
    
    CTOnOff addNewNoProof();
    
    void removeNoProof(final int p0);
    
    List<CTOnOff> getSnapToGridList();
    
    CTOnOff[] getSnapToGridArray();
    
    CTOnOff getSnapToGridArray(final int p0);
    
    int sizeOfSnapToGridArray();
    
    void setSnapToGridArray(final CTOnOff[] p0);
    
    void setSnapToGridArray(final int p0, final CTOnOff p1);
    
    CTOnOff insertNewSnapToGrid(final int p0);
    
    CTOnOff addNewSnapToGrid();
    
    void removeSnapToGrid(final int p0);
    
    List<CTOnOff> getVanishList();
    
    CTOnOff[] getVanishArray();
    
    CTOnOff getVanishArray(final int p0);
    
    int sizeOfVanishArray();
    
    void setVanishArray(final CTOnOff[] p0);
    
    void setVanishArray(final int p0, final CTOnOff p1);
    
    CTOnOff insertNewVanish(final int p0);
    
    CTOnOff addNewVanish();
    
    void removeVanish(final int p0);
    
    List<CTOnOff> getWebHiddenList();
    
    CTOnOff[] getWebHiddenArray();
    
    CTOnOff getWebHiddenArray(final int p0);
    
    int sizeOfWebHiddenArray();
    
    void setWebHiddenArray(final CTOnOff[] p0);
    
    void setWebHiddenArray(final int p0, final CTOnOff p1);
    
    CTOnOff insertNewWebHidden(final int p0);
    
    CTOnOff addNewWebHidden();
    
    void removeWebHidden(final int p0);
    
    List<CTColor> getColorList();
    
    CTColor[] getColorArray();
    
    CTColor getColorArray(final int p0);
    
    int sizeOfColorArray();
    
    void setColorArray(final CTColor[] p0);
    
    void setColorArray(final int p0, final CTColor p1);
    
    CTColor insertNewColor(final int p0);
    
    CTColor addNewColor();
    
    void removeColor(final int p0);
    
    List<CTSignedTwipsMeasure> getSpacingList();
    
    CTSignedTwipsMeasure[] getSpacingArray();
    
    CTSignedTwipsMeasure getSpacingArray(final int p0);
    
    int sizeOfSpacingArray();
    
    void setSpacingArray(final CTSignedTwipsMeasure[] p0);
    
    void setSpacingArray(final int p0, final CTSignedTwipsMeasure p1);
    
    CTSignedTwipsMeasure insertNewSpacing(final int p0);
    
    CTSignedTwipsMeasure addNewSpacing();
    
    void removeSpacing(final int p0);
    
    List<CTTextScale> getWList();
    
    CTTextScale[] getWArray();
    
    CTTextScale getWArray(final int p0);
    
    int sizeOfWArray();
    
    void setWArray(final CTTextScale[] p0);
    
    void setWArray(final int p0, final CTTextScale p1);
    
    CTTextScale insertNewW(final int p0);
    
    CTTextScale addNewW();
    
    void removeW(final int p0);
    
    List<CTHpsMeasure> getKernList();
    
    CTHpsMeasure[] getKernArray();
    
    CTHpsMeasure getKernArray(final int p0);
    
    int sizeOfKernArray();
    
    void setKernArray(final CTHpsMeasure[] p0);
    
    void setKernArray(final int p0, final CTHpsMeasure p1);
    
    CTHpsMeasure insertNewKern(final int p0);
    
    CTHpsMeasure addNewKern();
    
    void removeKern(final int p0);
    
    List<CTSignedHpsMeasure> getPositionList();
    
    CTSignedHpsMeasure[] getPositionArray();
    
    CTSignedHpsMeasure getPositionArray(final int p0);
    
    int sizeOfPositionArray();
    
    void setPositionArray(final CTSignedHpsMeasure[] p0);
    
    void setPositionArray(final int p0, final CTSignedHpsMeasure p1);
    
    CTSignedHpsMeasure insertNewPosition(final int p0);
    
    CTSignedHpsMeasure addNewPosition();
    
    void removePosition(final int p0);
    
    List<CTHpsMeasure> getSzList();
    
    CTHpsMeasure[] getSzArray();
    
    CTHpsMeasure getSzArray(final int p0);
    
    int sizeOfSzArray();
    
    void setSzArray(final CTHpsMeasure[] p0);
    
    void setSzArray(final int p0, final CTHpsMeasure p1);
    
    CTHpsMeasure insertNewSz(final int p0);
    
    CTHpsMeasure addNewSz();
    
    void removeSz(final int p0);
    
    List<CTHpsMeasure> getSzCsList();
    
    CTHpsMeasure[] getSzCsArray();
    
    CTHpsMeasure getSzCsArray(final int p0);
    
    int sizeOfSzCsArray();
    
    void setSzCsArray(final CTHpsMeasure[] p0);
    
    void setSzCsArray(final int p0, final CTHpsMeasure p1);
    
    CTHpsMeasure insertNewSzCs(final int p0);
    
    CTHpsMeasure addNewSzCs();
    
    void removeSzCs(final int p0);
    
    List<CTHighlight> getHighlightList();
    
    CTHighlight[] getHighlightArray();
    
    CTHighlight getHighlightArray(final int p0);
    
    int sizeOfHighlightArray();
    
    void setHighlightArray(final CTHighlight[] p0);
    
    void setHighlightArray(final int p0, final CTHighlight p1);
    
    CTHighlight insertNewHighlight(final int p0);
    
    CTHighlight addNewHighlight();
    
    void removeHighlight(final int p0);
    
    List<CTUnderline> getUList();
    
    CTUnderline[] getUArray();
    
    CTUnderline getUArray(final int p0);
    
    int sizeOfUArray();
    
    void setUArray(final CTUnderline[] p0);
    
    void setUArray(final int p0, final CTUnderline p1);
    
    CTUnderline insertNewU(final int p0);
    
    CTUnderline addNewU();
    
    void removeU(final int p0);
    
    List<CTTextEffect> getEffectList();
    
    CTTextEffect[] getEffectArray();
    
    CTTextEffect getEffectArray(final int p0);
    
    int sizeOfEffectArray();
    
    void setEffectArray(final CTTextEffect[] p0);
    
    void setEffectArray(final int p0, final CTTextEffect p1);
    
    CTTextEffect insertNewEffect(final int p0);
    
    CTTextEffect addNewEffect();
    
    void removeEffect(final int p0);
    
    List<CTBorder> getBdrList();
    
    CTBorder[] getBdrArray();
    
    CTBorder getBdrArray(final int p0);
    
    int sizeOfBdrArray();
    
    void setBdrArray(final CTBorder[] p0);
    
    void setBdrArray(final int p0, final CTBorder p1);
    
    CTBorder insertNewBdr(final int p0);
    
    CTBorder addNewBdr();
    
    void removeBdr(final int p0);
    
    List<CTShd> getShdList();
    
    CTShd[] getShdArray();
    
    CTShd getShdArray(final int p0);
    
    int sizeOfShdArray();
    
    void setShdArray(final CTShd[] p0);
    
    void setShdArray(final int p0, final CTShd p1);
    
    CTShd insertNewShd(final int p0);
    
    CTShd addNewShd();
    
    void removeShd(final int p0);
    
    List<CTFitText> getFitTextList();
    
    CTFitText[] getFitTextArray();
    
    CTFitText getFitTextArray(final int p0);
    
    int sizeOfFitTextArray();
    
    void setFitTextArray(final CTFitText[] p0);
    
    void setFitTextArray(final int p0, final CTFitText p1);
    
    CTFitText insertNewFitText(final int p0);
    
    CTFitText addNewFitText();
    
    void removeFitText(final int p0);
    
    List<CTVerticalAlignRun> getVertAlignList();
    
    CTVerticalAlignRun[] getVertAlignArray();
    
    CTVerticalAlignRun getVertAlignArray(final int p0);
    
    int sizeOfVertAlignArray();
    
    void setVertAlignArray(final CTVerticalAlignRun[] p0);
    
    void setVertAlignArray(final int p0, final CTVerticalAlignRun p1);
    
    CTVerticalAlignRun insertNewVertAlign(final int p0);
    
    CTVerticalAlignRun addNewVertAlign();
    
    void removeVertAlign(final int p0);
    
    List<CTOnOff> getRtlList();
    
    CTOnOff[] getRtlArray();
    
    CTOnOff getRtlArray(final int p0);
    
    int sizeOfRtlArray();
    
    void setRtlArray(final CTOnOff[] p0);
    
    void setRtlArray(final int p0, final CTOnOff p1);
    
    CTOnOff insertNewRtl(final int p0);
    
    CTOnOff addNewRtl();
    
    void removeRtl(final int p0);
    
    List<CTOnOff> getCsList();
    
    CTOnOff[] getCsArray();
    
    CTOnOff getCsArray(final int p0);
    
    int sizeOfCsArray();
    
    void setCsArray(final CTOnOff[] p0);
    
    void setCsArray(final int p0, final CTOnOff p1);
    
    CTOnOff insertNewCs(final int p0);
    
    CTOnOff addNewCs();
    
    void removeCs(final int p0);
    
    List<CTEm> getEmList();
    
    CTEm[] getEmArray();
    
    CTEm getEmArray(final int p0);
    
    int sizeOfEmArray();
    
    void setEmArray(final CTEm[] p0);
    
    void setEmArray(final int p0, final CTEm p1);
    
    CTEm insertNewEm(final int p0);
    
    CTEm addNewEm();
    
    void removeEm(final int p0);
    
    List<CTLanguage> getLangList();
    
    CTLanguage[] getLangArray();
    
    CTLanguage getLangArray(final int p0);
    
    int sizeOfLangArray();
    
    void setLangArray(final CTLanguage[] p0);
    
    void setLangArray(final int p0, final CTLanguage p1);
    
    CTLanguage insertNewLang(final int p0);
    
    CTLanguage addNewLang();
    
    void removeLang(final int p0);
    
    List<CTEastAsianLayout> getEastAsianLayoutList();
    
    CTEastAsianLayout[] getEastAsianLayoutArray();
    
    CTEastAsianLayout getEastAsianLayoutArray(final int p0);
    
    int sizeOfEastAsianLayoutArray();
    
    void setEastAsianLayoutArray(final CTEastAsianLayout[] p0);
    
    void setEastAsianLayoutArray(final int p0, final CTEastAsianLayout p1);
    
    CTEastAsianLayout insertNewEastAsianLayout(final int p0);
    
    CTEastAsianLayout addNewEastAsianLayout();
    
    void removeEastAsianLayout(final int p0);
    
    List<CTOnOff> getSpecVanishList();
    
    CTOnOff[] getSpecVanishArray();
    
    CTOnOff getSpecVanishArray(final int p0);
    
    int sizeOfSpecVanishArray();
    
    void setSpecVanishArray(final CTOnOff[] p0);
    
    void setSpecVanishArray(final int p0, final CTOnOff p1);
    
    CTOnOff insertNewSpecVanish(final int p0);
    
    CTOnOff addNewSpecVanish();
    
    void removeSpecVanish(final int p0);
    
    List<CTOnOff> getOMathList();
    
    CTOnOff[] getOMathArray();
    
    CTOnOff getOMathArray(final int p0);
    
    int sizeOfOMathArray();
    
    void setOMathArray(final CTOnOff[] p0);
    
    void setOMathArray(final int p0, final CTOnOff p1);
    
    CTOnOff insertNewOMath(final int p0);
    
    CTOnOff addNewOMath();
    
    void removeOMath(final int p0);
    
    CTParaRPrChange getRPrChange();
    
    boolean isSetRPrChange();
    
    void setRPrChange(final CTParaRPrChange p0);
    
    CTParaRPrChange addNewRPrChange();
    
    void unsetRPrChange();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTParaRPr newInstance() {
            return (CTParaRPr)getTypeLoader().newInstance(CTParaRPr.type, null);
        }
        
        public static CTParaRPr newInstance(final XmlOptions options) {
            return (CTParaRPr)getTypeLoader().newInstance(CTParaRPr.type, options);
        }
        
        public static CTParaRPr parse(final String xmlAsString) throws XmlException {
            return (CTParaRPr)getTypeLoader().parse(xmlAsString, CTParaRPr.type, null);
        }
        
        public static CTParaRPr parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTParaRPr)getTypeLoader().parse(xmlAsString, CTParaRPr.type, options);
        }
        
        public static CTParaRPr parse(final File file) throws XmlException, IOException {
            return (CTParaRPr)getTypeLoader().parse(file, CTParaRPr.type, null);
        }
        
        public static CTParaRPr parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTParaRPr)getTypeLoader().parse(file, CTParaRPr.type, options);
        }
        
        public static CTParaRPr parse(final URL u) throws XmlException, IOException {
            return (CTParaRPr)getTypeLoader().parse(u, CTParaRPr.type, null);
        }
        
        public static CTParaRPr parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTParaRPr)getTypeLoader().parse(u, CTParaRPr.type, options);
        }
        
        public static CTParaRPr parse(final InputStream is) throws XmlException, IOException {
            return (CTParaRPr)getTypeLoader().parse(is, CTParaRPr.type, null);
        }
        
        public static CTParaRPr parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTParaRPr)getTypeLoader().parse(is, CTParaRPr.type, options);
        }
        
        public static CTParaRPr parse(final Reader r) throws XmlException, IOException {
            return (CTParaRPr)getTypeLoader().parse(r, CTParaRPr.type, null);
        }
        
        public static CTParaRPr parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTParaRPr)getTypeLoader().parse(r, CTParaRPr.type, options);
        }
        
        public static CTParaRPr parse(final XMLStreamReader sr) throws XmlException {
            return (CTParaRPr)getTypeLoader().parse(sr, CTParaRPr.type, null);
        }
        
        public static CTParaRPr parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTParaRPr)getTypeLoader().parse(sr, CTParaRPr.type, options);
        }
        
        public static CTParaRPr parse(final Node node) throws XmlException {
            return (CTParaRPr)getTypeLoader().parse(node, CTParaRPr.type, null);
        }
        
        public static CTParaRPr parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTParaRPr)getTypeLoader().parse(node, CTParaRPr.type, options);
        }
        
        private Factory() {
        }
    }
}
