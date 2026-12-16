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

public interface CTTrPrBase extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cttrprbase5d77type");
    
    List<CTCnf> getCnfStyleList();
    
    CTCnf[] getCnfStyleArray();
    
    CTCnf getCnfStyleArray(final int p0);
    
    int sizeOfCnfStyleArray();
    
    void setCnfStyleArray(final CTCnf[] p0);
    
    void setCnfStyleArray(final int p0, final CTCnf p1);
    
    CTCnf insertNewCnfStyle(final int p0);
    
    CTCnf addNewCnfStyle();
    
    void removeCnfStyle(final int p0);
    
    List<CTDecimalNumber> getDivIdList();
    
    CTDecimalNumber[] getDivIdArray();
    
    CTDecimalNumber getDivIdArray(final int p0);
    
    int sizeOfDivIdArray();
    
    void setDivIdArray(final CTDecimalNumber[] p0);
    
    void setDivIdArray(final int p0, final CTDecimalNumber p1);
    
    CTDecimalNumber insertNewDivId(final int p0);
    
    CTDecimalNumber addNewDivId();
    
    void removeDivId(final int p0);
    
    List<CTDecimalNumber> getGridBeforeList();
    
    CTDecimalNumber[] getGridBeforeArray();
    
    CTDecimalNumber getGridBeforeArray(final int p0);
    
    int sizeOfGridBeforeArray();
    
    void setGridBeforeArray(final CTDecimalNumber[] p0);
    
    void setGridBeforeArray(final int p0, final CTDecimalNumber p1);
    
    CTDecimalNumber insertNewGridBefore(final int p0);
    
    CTDecimalNumber addNewGridBefore();
    
    void removeGridBefore(final int p0);
    
    List<CTDecimalNumber> getGridAfterList();
    
    CTDecimalNumber[] getGridAfterArray();
    
    CTDecimalNumber getGridAfterArray(final int p0);
    
    int sizeOfGridAfterArray();
    
    void setGridAfterArray(final CTDecimalNumber[] p0);
    
    void setGridAfterArray(final int p0, final CTDecimalNumber p1);
    
    CTDecimalNumber insertNewGridAfter(final int p0);
    
    CTDecimalNumber addNewGridAfter();
    
    void removeGridAfter(final int p0);
    
    List<CTTblWidth> getWBeforeList();
    
    CTTblWidth[] getWBeforeArray();
    
    CTTblWidth getWBeforeArray(final int p0);
    
    int sizeOfWBeforeArray();
    
    void setWBeforeArray(final CTTblWidth[] p0);
    
    void setWBeforeArray(final int p0, final CTTblWidth p1);
    
    CTTblWidth insertNewWBefore(final int p0);
    
    CTTblWidth addNewWBefore();
    
    void removeWBefore(final int p0);
    
    List<CTTblWidth> getWAfterList();
    
    CTTblWidth[] getWAfterArray();
    
    CTTblWidth getWAfterArray(final int p0);
    
    int sizeOfWAfterArray();
    
    void setWAfterArray(final CTTblWidth[] p0);
    
    void setWAfterArray(final int p0, final CTTblWidth p1);
    
    CTTblWidth insertNewWAfter(final int p0);
    
    CTTblWidth addNewWAfter();
    
    void removeWAfter(final int p0);
    
    List<CTOnOff> getCantSplitList();
    
    CTOnOff[] getCantSplitArray();
    
    CTOnOff getCantSplitArray(final int p0);
    
    int sizeOfCantSplitArray();
    
    void setCantSplitArray(final CTOnOff[] p0);
    
    void setCantSplitArray(final int p0, final CTOnOff p1);
    
    CTOnOff insertNewCantSplit(final int p0);
    
    CTOnOff addNewCantSplit();
    
    void removeCantSplit(final int p0);
    
    List<CTHeight> getTrHeightList();
    
    CTHeight[] getTrHeightArray();
    
    CTHeight getTrHeightArray(final int p0);
    
    int sizeOfTrHeightArray();
    
    void setTrHeightArray(final CTHeight[] p0);
    
    void setTrHeightArray(final int p0, final CTHeight p1);
    
    CTHeight insertNewTrHeight(final int p0);
    
    CTHeight addNewTrHeight();
    
    void removeTrHeight(final int p0);
    
    List<CTOnOff> getTblHeaderList();
    
    CTOnOff[] getTblHeaderArray();
    
    CTOnOff getTblHeaderArray(final int p0);
    
    int sizeOfTblHeaderArray();
    
    void setTblHeaderArray(final CTOnOff[] p0);
    
    void setTblHeaderArray(final int p0, final CTOnOff p1);
    
    CTOnOff insertNewTblHeader(final int p0);
    
    CTOnOff addNewTblHeader();
    
    void removeTblHeader(final int p0);
    
    List<CTTblWidth> getTblCellSpacingList();
    
    CTTblWidth[] getTblCellSpacingArray();
    
    CTTblWidth getTblCellSpacingArray(final int p0);
    
    int sizeOfTblCellSpacingArray();
    
    void setTblCellSpacingArray(final CTTblWidth[] p0);
    
    void setTblCellSpacingArray(final int p0, final CTTblWidth p1);
    
    CTTblWidth insertNewTblCellSpacing(final int p0);
    
    CTTblWidth addNewTblCellSpacing();
    
    void removeTblCellSpacing(final int p0);
    
    List<CTJcTable> getJcList();
    
    CTJcTable[] getJcArray();
    
    CTJcTable getJcArray(final int p0);
    
    int sizeOfJcArray();
    
    void setJcArray(final CTJcTable[] p0);
    
    void setJcArray(final int p0, final CTJcTable p1);
    
    CTJcTable insertNewJc(final int p0);
    
    CTJcTable addNewJc();
    
    void removeJc(final int p0);
    
    List<CTOnOff> getHiddenList();
    
    CTOnOff[] getHiddenArray();
    
    CTOnOff getHiddenArray(final int p0);
    
    int sizeOfHiddenArray();
    
    void setHiddenArray(final CTOnOff[] p0);
    
    void setHiddenArray(final int p0, final CTOnOff p1);
    
    CTOnOff insertNewHidden(final int p0);
    
    CTOnOff addNewHidden();
    
    void removeHidden(final int p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTTrPrBase newInstance() {
            return (CTTrPrBase)getTypeLoader().newInstance(CTTrPrBase.type, null);
        }
        
        public static CTTrPrBase newInstance(final XmlOptions options) {
            return (CTTrPrBase)getTypeLoader().newInstance(CTTrPrBase.type, options);
        }
        
        public static CTTrPrBase parse(final String xmlAsString) throws XmlException {
            return (CTTrPrBase)getTypeLoader().parse(xmlAsString, CTTrPrBase.type, null);
        }
        
        public static CTTrPrBase parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTTrPrBase)getTypeLoader().parse(xmlAsString, CTTrPrBase.type, options);
        }
        
        public static CTTrPrBase parse(final File file) throws XmlException, IOException {
            return (CTTrPrBase)getTypeLoader().parse(file, CTTrPrBase.type, null);
        }
        
        public static CTTrPrBase parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTTrPrBase)getTypeLoader().parse(file, CTTrPrBase.type, options);
        }
        
        public static CTTrPrBase parse(final URL u) throws XmlException, IOException {
            return (CTTrPrBase)getTypeLoader().parse(u, CTTrPrBase.type, null);
        }
        
        public static CTTrPrBase parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTTrPrBase)getTypeLoader().parse(u, CTTrPrBase.type, options);
        }
        
        public static CTTrPrBase parse(final InputStream is) throws XmlException, IOException {
            return (CTTrPrBase)getTypeLoader().parse(is, CTTrPrBase.type, null);
        }
        
        public static CTTrPrBase parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTTrPrBase)getTypeLoader().parse(is, CTTrPrBase.type, options);
        }
        
        public static CTTrPrBase parse(final Reader r) throws XmlException, IOException {
            return (CTTrPrBase)getTypeLoader().parse(r, CTTrPrBase.type, null);
        }
        
        public static CTTrPrBase parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTTrPrBase)getTypeLoader().parse(r, CTTrPrBase.type, options);
        }
        
        public static CTTrPrBase parse(final XMLStreamReader sr) throws XmlException {
            return (CTTrPrBase)getTypeLoader().parse(sr, CTTrPrBase.type, null);
        }
        
        public static CTTrPrBase parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTTrPrBase)getTypeLoader().parse(sr, CTTrPrBase.type, options);
        }
        
        public static CTTrPrBase parse(final Node node) throws XmlException {
            return (CTTrPrBase)getTypeLoader().parse(node, CTTrPrBase.type, null);
        }
        
        public static CTTrPrBase parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTTrPrBase)getTypeLoader().parse(node, CTTrPrBase.type, options);
        }
        
        private Factory() {
        }
    }
}
