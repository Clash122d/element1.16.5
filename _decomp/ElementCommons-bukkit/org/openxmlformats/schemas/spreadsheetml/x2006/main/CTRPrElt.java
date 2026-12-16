// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main;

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

public interface CTRPrElt extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctrpreltecc2type");
    
    List<CTFontName> getRFontList();
    
    CTFontName[] getRFontArray();
    
    CTFontName getRFontArray(final int p0);
    
    int sizeOfRFontArray();
    
    void setRFontArray(final CTFontName[] p0);
    
    void setRFontArray(final int p0, final CTFontName p1);
    
    CTFontName insertNewRFont(final int p0);
    
    CTFontName addNewRFont();
    
    void removeRFont(final int p0);
    
    List<CTIntProperty> getCharsetList();
    
    CTIntProperty[] getCharsetArray();
    
    CTIntProperty getCharsetArray(final int p0);
    
    int sizeOfCharsetArray();
    
    void setCharsetArray(final CTIntProperty[] p0);
    
    void setCharsetArray(final int p0, final CTIntProperty p1);
    
    CTIntProperty insertNewCharset(final int p0);
    
    CTIntProperty addNewCharset();
    
    void removeCharset(final int p0);
    
    List<CTIntProperty> getFamilyList();
    
    CTIntProperty[] getFamilyArray();
    
    CTIntProperty getFamilyArray(final int p0);
    
    int sizeOfFamilyArray();
    
    void setFamilyArray(final CTIntProperty[] p0);
    
    void setFamilyArray(final int p0, final CTIntProperty p1);
    
    CTIntProperty insertNewFamily(final int p0);
    
    CTIntProperty addNewFamily();
    
    void removeFamily(final int p0);
    
    List<CTBooleanProperty> getBList();
    
    CTBooleanProperty[] getBArray();
    
    CTBooleanProperty getBArray(final int p0);
    
    int sizeOfBArray();
    
    void setBArray(final CTBooleanProperty[] p0);
    
    void setBArray(final int p0, final CTBooleanProperty p1);
    
    CTBooleanProperty insertNewB(final int p0);
    
    CTBooleanProperty addNewB();
    
    void removeB(final int p0);
    
    List<CTBooleanProperty> getIList();
    
    CTBooleanProperty[] getIArray();
    
    CTBooleanProperty getIArray(final int p0);
    
    int sizeOfIArray();
    
    void setIArray(final CTBooleanProperty[] p0);
    
    void setIArray(final int p0, final CTBooleanProperty p1);
    
    CTBooleanProperty insertNewI(final int p0);
    
    CTBooleanProperty addNewI();
    
    void removeI(final int p0);
    
    List<CTBooleanProperty> getStrikeList();
    
    CTBooleanProperty[] getStrikeArray();
    
    CTBooleanProperty getStrikeArray(final int p0);
    
    int sizeOfStrikeArray();
    
    void setStrikeArray(final CTBooleanProperty[] p0);
    
    void setStrikeArray(final int p0, final CTBooleanProperty p1);
    
    CTBooleanProperty insertNewStrike(final int p0);
    
    CTBooleanProperty addNewStrike();
    
    void removeStrike(final int p0);
    
    List<CTBooleanProperty> getOutlineList();
    
    CTBooleanProperty[] getOutlineArray();
    
    CTBooleanProperty getOutlineArray(final int p0);
    
    int sizeOfOutlineArray();
    
    void setOutlineArray(final CTBooleanProperty[] p0);
    
    void setOutlineArray(final int p0, final CTBooleanProperty p1);
    
    CTBooleanProperty insertNewOutline(final int p0);
    
    CTBooleanProperty addNewOutline();
    
    void removeOutline(final int p0);
    
    List<CTBooleanProperty> getShadowList();
    
    CTBooleanProperty[] getShadowArray();
    
    CTBooleanProperty getShadowArray(final int p0);
    
    int sizeOfShadowArray();
    
    void setShadowArray(final CTBooleanProperty[] p0);
    
    void setShadowArray(final int p0, final CTBooleanProperty p1);
    
    CTBooleanProperty insertNewShadow(final int p0);
    
    CTBooleanProperty addNewShadow();
    
    void removeShadow(final int p0);
    
    List<CTBooleanProperty> getCondenseList();
    
    CTBooleanProperty[] getCondenseArray();
    
    CTBooleanProperty getCondenseArray(final int p0);
    
    int sizeOfCondenseArray();
    
    void setCondenseArray(final CTBooleanProperty[] p0);
    
    void setCondenseArray(final int p0, final CTBooleanProperty p1);
    
    CTBooleanProperty insertNewCondense(final int p0);
    
    CTBooleanProperty addNewCondense();
    
    void removeCondense(final int p0);
    
    List<CTBooleanProperty> getExtendList();
    
    CTBooleanProperty[] getExtendArray();
    
    CTBooleanProperty getExtendArray(final int p0);
    
    int sizeOfExtendArray();
    
    void setExtendArray(final CTBooleanProperty[] p0);
    
    void setExtendArray(final int p0, final CTBooleanProperty p1);
    
    CTBooleanProperty insertNewExtend(final int p0);
    
    CTBooleanProperty addNewExtend();
    
    void removeExtend(final int p0);
    
    List<CTColor> getColorList();
    
    CTColor[] getColorArray();
    
    CTColor getColorArray(final int p0);
    
    int sizeOfColorArray();
    
    void setColorArray(final CTColor[] p0);
    
    void setColorArray(final int p0, final CTColor p1);
    
    CTColor insertNewColor(final int p0);
    
    CTColor addNewColor();
    
    void removeColor(final int p0);
    
    List<CTFontSize> getSzList();
    
    CTFontSize[] getSzArray();
    
    CTFontSize getSzArray(final int p0);
    
    int sizeOfSzArray();
    
    void setSzArray(final CTFontSize[] p0);
    
    void setSzArray(final int p0, final CTFontSize p1);
    
    CTFontSize insertNewSz(final int p0);
    
    CTFontSize addNewSz();
    
    void removeSz(final int p0);
    
    List<CTUnderlineProperty> getUList();
    
    CTUnderlineProperty[] getUArray();
    
    CTUnderlineProperty getUArray(final int p0);
    
    int sizeOfUArray();
    
    void setUArray(final CTUnderlineProperty[] p0);
    
    void setUArray(final int p0, final CTUnderlineProperty p1);
    
    CTUnderlineProperty insertNewU(final int p0);
    
    CTUnderlineProperty addNewU();
    
    void removeU(final int p0);
    
    List<CTVerticalAlignFontProperty> getVertAlignList();
    
    CTVerticalAlignFontProperty[] getVertAlignArray();
    
    CTVerticalAlignFontProperty getVertAlignArray(final int p0);
    
    int sizeOfVertAlignArray();
    
    void setVertAlignArray(final CTVerticalAlignFontProperty[] p0);
    
    void setVertAlignArray(final int p0, final CTVerticalAlignFontProperty p1);
    
    CTVerticalAlignFontProperty insertNewVertAlign(final int p0);
    
    CTVerticalAlignFontProperty addNewVertAlign();
    
    void removeVertAlign(final int p0);
    
    List<CTFontScheme> getSchemeList();
    
    CTFontScheme[] getSchemeArray();
    
    CTFontScheme getSchemeArray(final int p0);
    
    int sizeOfSchemeArray();
    
    void setSchemeArray(final CTFontScheme[] p0);
    
    void setSchemeArray(final int p0, final CTFontScheme p1);
    
    CTFontScheme insertNewScheme(final int p0);
    
    CTFontScheme addNewScheme();
    
    void removeScheme(final int p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTRPrElt newInstance() {
            return (CTRPrElt)getTypeLoader().newInstance(CTRPrElt.type, null);
        }
        
        public static CTRPrElt newInstance(final XmlOptions options) {
            return (CTRPrElt)getTypeLoader().newInstance(CTRPrElt.type, options);
        }
        
        public static CTRPrElt parse(final String xmlAsString) throws XmlException {
            return (CTRPrElt)getTypeLoader().parse(xmlAsString, CTRPrElt.type, null);
        }
        
        public static CTRPrElt parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTRPrElt)getTypeLoader().parse(xmlAsString, CTRPrElt.type, options);
        }
        
        public static CTRPrElt parse(final File file) throws XmlException, IOException {
            return (CTRPrElt)getTypeLoader().parse(file, CTRPrElt.type, null);
        }
        
        public static CTRPrElt parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTRPrElt)getTypeLoader().parse(file, CTRPrElt.type, options);
        }
        
        public static CTRPrElt parse(final URL u) throws XmlException, IOException {
            return (CTRPrElt)getTypeLoader().parse(u, CTRPrElt.type, null);
        }
        
        public static CTRPrElt parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTRPrElt)getTypeLoader().parse(u, CTRPrElt.type, options);
        }
        
        public static CTRPrElt parse(final InputStream is) throws XmlException, IOException {
            return (CTRPrElt)getTypeLoader().parse(is, CTRPrElt.type, null);
        }
        
        public static CTRPrElt parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTRPrElt)getTypeLoader().parse(is, CTRPrElt.type, options);
        }
        
        public static CTRPrElt parse(final Reader r) throws XmlException, IOException {
            return (CTRPrElt)getTypeLoader().parse(r, CTRPrElt.type, null);
        }
        
        public static CTRPrElt parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTRPrElt)getTypeLoader().parse(r, CTRPrElt.type, options);
        }
        
        public static CTRPrElt parse(final XMLStreamReader sr) throws XmlException {
            return (CTRPrElt)getTypeLoader().parse(sr, CTRPrElt.type, null);
        }
        
        public static CTRPrElt parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTRPrElt)getTypeLoader().parse(sr, CTRPrElt.type, options);
        }
        
        public static CTRPrElt parse(final Node node) throws XmlException {
            return (CTRPrElt)getTypeLoader().parse(node, CTRPrElt.type, null);
        }
        
        public static CTRPrElt parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTRPrElt)getTypeLoader().parse(node, CTRPrElt.type, options);
        }
        
        private Factory() {
        }
    }
}
