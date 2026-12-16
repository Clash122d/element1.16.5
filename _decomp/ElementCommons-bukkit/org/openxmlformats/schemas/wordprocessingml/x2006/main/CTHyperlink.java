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
import org.openxmlformats.schemas.officeDocument.x2006.relationships.STRelationshipId;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STOnOff;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STString;
import org.openxmlformats.schemas.officeDocument.x2006.math.CTOMath;
import org.openxmlformats.schemas.officeDocument.x2006.math.CTOMathPara;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTHyperlink extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cthyperlink38actype");
    
    List<CTCustomXmlRun> getCustomXmlList();
    
    CTCustomXmlRun[] getCustomXmlArray();
    
    CTCustomXmlRun getCustomXmlArray(final int p0);
    
    int sizeOfCustomXmlArray();
    
    void setCustomXmlArray(final CTCustomXmlRun[] p0);
    
    void setCustomXmlArray(final int p0, final CTCustomXmlRun p1);
    
    CTCustomXmlRun insertNewCustomXml(final int p0);
    
    CTCustomXmlRun addNewCustomXml();
    
    void removeCustomXml(final int p0);
    
    List<CTSmartTagRun> getSmartTagList();
    
    CTSmartTagRun[] getSmartTagArray();
    
    CTSmartTagRun getSmartTagArray(final int p0);
    
    int sizeOfSmartTagArray();
    
    void setSmartTagArray(final CTSmartTagRun[] p0);
    
    void setSmartTagArray(final int p0, final CTSmartTagRun p1);
    
    CTSmartTagRun insertNewSmartTag(final int p0);
    
    CTSmartTagRun addNewSmartTag();
    
    void removeSmartTag(final int p0);
    
    List<CTSdtRun> getSdtList();
    
    CTSdtRun[] getSdtArray();
    
    CTSdtRun getSdtArray(final int p0);
    
    int sizeOfSdtArray();
    
    void setSdtArray(final CTSdtRun[] p0);
    
    void setSdtArray(final int p0, final CTSdtRun p1);
    
    CTSdtRun insertNewSdt(final int p0);
    
    CTSdtRun addNewSdt();
    
    void removeSdt(final int p0);
    
    List<CTDirContentRun> getDirList();
    
    CTDirContentRun[] getDirArray();
    
    CTDirContentRun getDirArray(final int p0);
    
    int sizeOfDirArray();
    
    void setDirArray(final CTDirContentRun[] p0);
    
    void setDirArray(final int p0, final CTDirContentRun p1);
    
    CTDirContentRun insertNewDir(final int p0);
    
    CTDirContentRun addNewDir();
    
    void removeDir(final int p0);
    
    List<CTBdoContentRun> getBdoList();
    
    CTBdoContentRun[] getBdoArray();
    
    CTBdoContentRun getBdoArray(final int p0);
    
    int sizeOfBdoArray();
    
    void setBdoArray(final CTBdoContentRun[] p0);
    
    void setBdoArray(final int p0, final CTBdoContentRun p1);
    
    CTBdoContentRun insertNewBdo(final int p0);
    
    CTBdoContentRun addNewBdo();
    
    void removeBdo(final int p0);
    
    List<CTR> getRList();
    
    CTR[] getRArray();
    
    CTR getRArray(final int p0);
    
    int sizeOfRArray();
    
    void setRArray(final CTR[] p0);
    
    void setRArray(final int p0, final CTR p1);
    
    CTR insertNewR(final int p0);
    
    CTR addNewR();
    
    void removeR(final int p0);
    
    List<CTProofErr> getProofErrList();
    
    CTProofErr[] getProofErrArray();
    
    CTProofErr getProofErrArray(final int p0);
    
    int sizeOfProofErrArray();
    
    void setProofErrArray(final CTProofErr[] p0);
    
    void setProofErrArray(final int p0, final CTProofErr p1);
    
    CTProofErr insertNewProofErr(final int p0);
    
    CTProofErr addNewProofErr();
    
    void removeProofErr(final int p0);
    
    List<CTPermStart> getPermStartList();
    
    CTPermStart[] getPermStartArray();
    
    CTPermStart getPermStartArray(final int p0);
    
    int sizeOfPermStartArray();
    
    void setPermStartArray(final CTPermStart[] p0);
    
    void setPermStartArray(final int p0, final CTPermStart p1);
    
    CTPermStart insertNewPermStart(final int p0);
    
    CTPermStart addNewPermStart();
    
    void removePermStart(final int p0);
    
    List<CTPerm> getPermEndList();
    
    CTPerm[] getPermEndArray();
    
    CTPerm getPermEndArray(final int p0);
    
    int sizeOfPermEndArray();
    
    void setPermEndArray(final CTPerm[] p0);
    
    void setPermEndArray(final int p0, final CTPerm p1);
    
    CTPerm insertNewPermEnd(final int p0);
    
    CTPerm addNewPermEnd();
    
    void removePermEnd(final int p0);
    
    List<CTBookmark> getBookmarkStartList();
    
    CTBookmark[] getBookmarkStartArray();
    
    CTBookmark getBookmarkStartArray(final int p0);
    
    int sizeOfBookmarkStartArray();
    
    void setBookmarkStartArray(final CTBookmark[] p0);
    
    void setBookmarkStartArray(final int p0, final CTBookmark p1);
    
    CTBookmark insertNewBookmarkStart(final int p0);
    
    CTBookmark addNewBookmarkStart();
    
    void removeBookmarkStart(final int p0);
    
    List<CTMarkupRange> getBookmarkEndList();
    
    CTMarkupRange[] getBookmarkEndArray();
    
    CTMarkupRange getBookmarkEndArray(final int p0);
    
    int sizeOfBookmarkEndArray();
    
    void setBookmarkEndArray(final CTMarkupRange[] p0);
    
    void setBookmarkEndArray(final int p0, final CTMarkupRange p1);
    
    CTMarkupRange insertNewBookmarkEnd(final int p0);
    
    CTMarkupRange addNewBookmarkEnd();
    
    void removeBookmarkEnd(final int p0);
    
    List<CTMoveBookmark> getMoveFromRangeStartList();
    
    CTMoveBookmark[] getMoveFromRangeStartArray();
    
    CTMoveBookmark getMoveFromRangeStartArray(final int p0);
    
    int sizeOfMoveFromRangeStartArray();
    
    void setMoveFromRangeStartArray(final CTMoveBookmark[] p0);
    
    void setMoveFromRangeStartArray(final int p0, final CTMoveBookmark p1);
    
    CTMoveBookmark insertNewMoveFromRangeStart(final int p0);
    
    CTMoveBookmark addNewMoveFromRangeStart();
    
    void removeMoveFromRangeStart(final int p0);
    
    List<CTMarkupRange> getMoveFromRangeEndList();
    
    CTMarkupRange[] getMoveFromRangeEndArray();
    
    CTMarkupRange getMoveFromRangeEndArray(final int p0);
    
    int sizeOfMoveFromRangeEndArray();
    
    void setMoveFromRangeEndArray(final CTMarkupRange[] p0);
    
    void setMoveFromRangeEndArray(final int p0, final CTMarkupRange p1);
    
    CTMarkupRange insertNewMoveFromRangeEnd(final int p0);
    
    CTMarkupRange addNewMoveFromRangeEnd();
    
    void removeMoveFromRangeEnd(final int p0);
    
    List<CTMoveBookmark> getMoveToRangeStartList();
    
    CTMoveBookmark[] getMoveToRangeStartArray();
    
    CTMoveBookmark getMoveToRangeStartArray(final int p0);
    
    int sizeOfMoveToRangeStartArray();
    
    void setMoveToRangeStartArray(final CTMoveBookmark[] p0);
    
    void setMoveToRangeStartArray(final int p0, final CTMoveBookmark p1);
    
    CTMoveBookmark insertNewMoveToRangeStart(final int p0);
    
    CTMoveBookmark addNewMoveToRangeStart();
    
    void removeMoveToRangeStart(final int p0);
    
    List<CTMarkupRange> getMoveToRangeEndList();
    
    CTMarkupRange[] getMoveToRangeEndArray();
    
    CTMarkupRange getMoveToRangeEndArray(final int p0);
    
    int sizeOfMoveToRangeEndArray();
    
    void setMoveToRangeEndArray(final CTMarkupRange[] p0);
    
    void setMoveToRangeEndArray(final int p0, final CTMarkupRange p1);
    
    CTMarkupRange insertNewMoveToRangeEnd(final int p0);
    
    CTMarkupRange addNewMoveToRangeEnd();
    
    void removeMoveToRangeEnd(final int p0);
    
    List<CTMarkupRange> getCommentRangeStartList();
    
    CTMarkupRange[] getCommentRangeStartArray();
    
    CTMarkupRange getCommentRangeStartArray(final int p0);
    
    int sizeOfCommentRangeStartArray();
    
    void setCommentRangeStartArray(final CTMarkupRange[] p0);
    
    void setCommentRangeStartArray(final int p0, final CTMarkupRange p1);
    
    CTMarkupRange insertNewCommentRangeStart(final int p0);
    
    CTMarkupRange addNewCommentRangeStart();
    
    void removeCommentRangeStart(final int p0);
    
    List<CTMarkupRange> getCommentRangeEndList();
    
    CTMarkupRange[] getCommentRangeEndArray();
    
    CTMarkupRange getCommentRangeEndArray(final int p0);
    
    int sizeOfCommentRangeEndArray();
    
    void setCommentRangeEndArray(final CTMarkupRange[] p0);
    
    void setCommentRangeEndArray(final int p0, final CTMarkupRange p1);
    
    CTMarkupRange insertNewCommentRangeEnd(final int p0);
    
    CTMarkupRange addNewCommentRangeEnd();
    
    void removeCommentRangeEnd(final int p0);
    
    List<CTTrackChange> getCustomXmlInsRangeStartList();
    
    CTTrackChange[] getCustomXmlInsRangeStartArray();
    
    CTTrackChange getCustomXmlInsRangeStartArray(final int p0);
    
    int sizeOfCustomXmlInsRangeStartArray();
    
    void setCustomXmlInsRangeStartArray(final CTTrackChange[] p0);
    
    void setCustomXmlInsRangeStartArray(final int p0, final CTTrackChange p1);
    
    CTTrackChange insertNewCustomXmlInsRangeStart(final int p0);
    
    CTTrackChange addNewCustomXmlInsRangeStart();
    
    void removeCustomXmlInsRangeStart(final int p0);
    
    List<CTMarkup> getCustomXmlInsRangeEndList();
    
    CTMarkup[] getCustomXmlInsRangeEndArray();
    
    CTMarkup getCustomXmlInsRangeEndArray(final int p0);
    
    int sizeOfCustomXmlInsRangeEndArray();
    
    void setCustomXmlInsRangeEndArray(final CTMarkup[] p0);
    
    void setCustomXmlInsRangeEndArray(final int p0, final CTMarkup p1);
    
    CTMarkup insertNewCustomXmlInsRangeEnd(final int p0);
    
    CTMarkup addNewCustomXmlInsRangeEnd();
    
    void removeCustomXmlInsRangeEnd(final int p0);
    
    List<CTTrackChange> getCustomXmlDelRangeStartList();
    
    CTTrackChange[] getCustomXmlDelRangeStartArray();
    
    CTTrackChange getCustomXmlDelRangeStartArray(final int p0);
    
    int sizeOfCustomXmlDelRangeStartArray();
    
    void setCustomXmlDelRangeStartArray(final CTTrackChange[] p0);
    
    void setCustomXmlDelRangeStartArray(final int p0, final CTTrackChange p1);
    
    CTTrackChange insertNewCustomXmlDelRangeStart(final int p0);
    
    CTTrackChange addNewCustomXmlDelRangeStart();
    
    void removeCustomXmlDelRangeStart(final int p0);
    
    List<CTMarkup> getCustomXmlDelRangeEndList();
    
    CTMarkup[] getCustomXmlDelRangeEndArray();
    
    CTMarkup getCustomXmlDelRangeEndArray(final int p0);
    
    int sizeOfCustomXmlDelRangeEndArray();
    
    void setCustomXmlDelRangeEndArray(final CTMarkup[] p0);
    
    void setCustomXmlDelRangeEndArray(final int p0, final CTMarkup p1);
    
    CTMarkup insertNewCustomXmlDelRangeEnd(final int p0);
    
    CTMarkup addNewCustomXmlDelRangeEnd();
    
    void removeCustomXmlDelRangeEnd(final int p0);
    
    List<CTTrackChange> getCustomXmlMoveFromRangeStartList();
    
    CTTrackChange[] getCustomXmlMoveFromRangeStartArray();
    
    CTTrackChange getCustomXmlMoveFromRangeStartArray(final int p0);
    
    int sizeOfCustomXmlMoveFromRangeStartArray();
    
    void setCustomXmlMoveFromRangeStartArray(final CTTrackChange[] p0);
    
    void setCustomXmlMoveFromRangeStartArray(final int p0, final CTTrackChange p1);
    
    CTTrackChange insertNewCustomXmlMoveFromRangeStart(final int p0);
    
    CTTrackChange addNewCustomXmlMoveFromRangeStart();
    
    void removeCustomXmlMoveFromRangeStart(final int p0);
    
    List<CTMarkup> getCustomXmlMoveFromRangeEndList();
    
    CTMarkup[] getCustomXmlMoveFromRangeEndArray();
    
    CTMarkup getCustomXmlMoveFromRangeEndArray(final int p0);
    
    int sizeOfCustomXmlMoveFromRangeEndArray();
    
    void setCustomXmlMoveFromRangeEndArray(final CTMarkup[] p0);
    
    void setCustomXmlMoveFromRangeEndArray(final int p0, final CTMarkup p1);
    
    CTMarkup insertNewCustomXmlMoveFromRangeEnd(final int p0);
    
    CTMarkup addNewCustomXmlMoveFromRangeEnd();
    
    void removeCustomXmlMoveFromRangeEnd(final int p0);
    
    List<CTTrackChange> getCustomXmlMoveToRangeStartList();
    
    CTTrackChange[] getCustomXmlMoveToRangeStartArray();
    
    CTTrackChange getCustomXmlMoveToRangeStartArray(final int p0);
    
    int sizeOfCustomXmlMoveToRangeStartArray();
    
    void setCustomXmlMoveToRangeStartArray(final CTTrackChange[] p0);
    
    void setCustomXmlMoveToRangeStartArray(final int p0, final CTTrackChange p1);
    
    CTTrackChange insertNewCustomXmlMoveToRangeStart(final int p0);
    
    CTTrackChange addNewCustomXmlMoveToRangeStart();
    
    void removeCustomXmlMoveToRangeStart(final int p0);
    
    List<CTMarkup> getCustomXmlMoveToRangeEndList();
    
    CTMarkup[] getCustomXmlMoveToRangeEndArray();
    
    CTMarkup getCustomXmlMoveToRangeEndArray(final int p0);
    
    int sizeOfCustomXmlMoveToRangeEndArray();
    
    void setCustomXmlMoveToRangeEndArray(final CTMarkup[] p0);
    
    void setCustomXmlMoveToRangeEndArray(final int p0, final CTMarkup p1);
    
    CTMarkup insertNewCustomXmlMoveToRangeEnd(final int p0);
    
    CTMarkup addNewCustomXmlMoveToRangeEnd();
    
    void removeCustomXmlMoveToRangeEnd(final int p0);
    
    List<CTRunTrackChange> getInsList();
    
    CTRunTrackChange[] getInsArray();
    
    CTRunTrackChange getInsArray(final int p0);
    
    int sizeOfInsArray();
    
    void setInsArray(final CTRunTrackChange[] p0);
    
    void setInsArray(final int p0, final CTRunTrackChange p1);
    
    CTRunTrackChange insertNewIns(final int p0);
    
    CTRunTrackChange addNewIns();
    
    void removeIns(final int p0);
    
    List<CTRunTrackChange> getDelList();
    
    CTRunTrackChange[] getDelArray();
    
    CTRunTrackChange getDelArray(final int p0);
    
    int sizeOfDelArray();
    
    void setDelArray(final CTRunTrackChange[] p0);
    
    void setDelArray(final int p0, final CTRunTrackChange p1);
    
    CTRunTrackChange insertNewDel(final int p0);
    
    CTRunTrackChange addNewDel();
    
    void removeDel(final int p0);
    
    List<CTRunTrackChange> getMoveFromList();
    
    CTRunTrackChange[] getMoveFromArray();
    
    CTRunTrackChange getMoveFromArray(final int p0);
    
    int sizeOfMoveFromArray();
    
    void setMoveFromArray(final CTRunTrackChange[] p0);
    
    void setMoveFromArray(final int p0, final CTRunTrackChange p1);
    
    CTRunTrackChange insertNewMoveFrom(final int p0);
    
    CTRunTrackChange addNewMoveFrom();
    
    void removeMoveFrom(final int p0);
    
    List<CTRunTrackChange> getMoveToList();
    
    CTRunTrackChange[] getMoveToArray();
    
    CTRunTrackChange getMoveToArray(final int p0);
    
    int sizeOfMoveToArray();
    
    void setMoveToArray(final CTRunTrackChange[] p0);
    
    void setMoveToArray(final int p0, final CTRunTrackChange p1);
    
    CTRunTrackChange insertNewMoveTo(final int p0);
    
    CTRunTrackChange addNewMoveTo();
    
    void removeMoveTo(final int p0);
    
    List<CTOMathPara> getOMathParaList();
    
    CTOMathPara[] getOMathParaArray();
    
    CTOMathPara getOMathParaArray(final int p0);
    
    int sizeOfOMathParaArray();
    
    void setOMathParaArray(final CTOMathPara[] p0);
    
    void setOMathParaArray(final int p0, final CTOMathPara p1);
    
    CTOMathPara insertNewOMathPara(final int p0);
    
    CTOMathPara addNewOMathPara();
    
    void removeOMathPara(final int p0);
    
    List<CTOMath> getOMathList();
    
    CTOMath[] getOMathArray();
    
    CTOMath getOMathArray(final int p0);
    
    int sizeOfOMathArray();
    
    void setOMathArray(final CTOMath[] p0);
    
    void setOMathArray(final int p0, final CTOMath p1);
    
    CTOMath insertNewOMath(final int p0);
    
    CTOMath addNewOMath();
    
    void removeOMath(final int p0);
    
    List<CTSimpleField> getFldSimpleList();
    
    CTSimpleField[] getFldSimpleArray();
    
    CTSimpleField getFldSimpleArray(final int p0);
    
    int sizeOfFldSimpleArray();
    
    void setFldSimpleArray(final CTSimpleField[] p0);
    
    void setFldSimpleArray(final int p0, final CTSimpleField p1);
    
    CTSimpleField insertNewFldSimple(final int p0);
    
    CTSimpleField addNewFldSimple();
    
    void removeFldSimple(final int p0);
    
    List<CTHyperlink> getHyperlinkList();
    
    CTHyperlink[] getHyperlinkArray();
    
    CTHyperlink getHyperlinkArray(final int p0);
    
    int sizeOfHyperlinkArray();
    
    void setHyperlinkArray(final CTHyperlink[] p0);
    
    void setHyperlinkArray(final int p0, final CTHyperlink p1);
    
    CTHyperlink insertNewHyperlink(final int p0);
    
    CTHyperlink addNewHyperlink();
    
    void removeHyperlink(final int p0);
    
    List<CTRel> getSubDocList();
    
    CTRel[] getSubDocArray();
    
    CTRel getSubDocArray(final int p0);
    
    int sizeOfSubDocArray();
    
    void setSubDocArray(final CTRel[] p0);
    
    void setSubDocArray(final int p0, final CTRel p1);
    
    CTRel insertNewSubDoc(final int p0);
    
    CTRel addNewSubDoc();
    
    void removeSubDoc(final int p0);
    
    String getTgtFrame();
    
    STString xgetTgtFrame();
    
    boolean isSetTgtFrame();
    
    void setTgtFrame(final String p0);
    
    void xsetTgtFrame(final STString p0);
    
    void unsetTgtFrame();
    
    String getTooltip();
    
    STString xgetTooltip();
    
    boolean isSetTooltip();
    
    void setTooltip(final String p0);
    
    void xsetTooltip(final STString p0);
    
    void unsetTooltip();
    
    String getDocLocation();
    
    STString xgetDocLocation();
    
    boolean isSetDocLocation();
    
    void setDocLocation(final String p0);
    
    void xsetDocLocation(final STString p0);
    
    void unsetDocLocation();
    
    Object getHistory();
    
    STOnOff xgetHistory();
    
    boolean isSetHistory();
    
    void setHistory(final Object p0);
    
    void xsetHistory(final STOnOff p0);
    
    void unsetHistory();
    
    String getAnchor();
    
    STString xgetAnchor();
    
    boolean isSetAnchor();
    
    void setAnchor(final String p0);
    
    void xsetAnchor(final STString p0);
    
    void unsetAnchor();
    
    String getId();
    
    STRelationshipId xgetId();
    
    boolean isSetId();
    
    void setId(final String p0);
    
    void xsetId(final STRelationshipId p0);
    
    void unsetId();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTHyperlink newInstance() {
            return (CTHyperlink)getTypeLoader().newInstance(CTHyperlink.type, null);
        }
        
        public static CTHyperlink newInstance(final XmlOptions options) {
            return (CTHyperlink)getTypeLoader().newInstance(CTHyperlink.type, options);
        }
        
        public static CTHyperlink parse(final String xmlAsString) throws XmlException {
            return (CTHyperlink)getTypeLoader().parse(xmlAsString, CTHyperlink.type, null);
        }
        
        public static CTHyperlink parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTHyperlink)getTypeLoader().parse(xmlAsString, CTHyperlink.type, options);
        }
        
        public static CTHyperlink parse(final File file) throws XmlException, IOException {
            return (CTHyperlink)getTypeLoader().parse(file, CTHyperlink.type, null);
        }
        
        public static CTHyperlink parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTHyperlink)getTypeLoader().parse(file, CTHyperlink.type, options);
        }
        
        public static CTHyperlink parse(final URL u) throws XmlException, IOException {
            return (CTHyperlink)getTypeLoader().parse(u, CTHyperlink.type, null);
        }
        
        public static CTHyperlink parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTHyperlink)getTypeLoader().parse(u, CTHyperlink.type, options);
        }
        
        public static CTHyperlink parse(final InputStream is) throws XmlException, IOException {
            return (CTHyperlink)getTypeLoader().parse(is, CTHyperlink.type, null);
        }
        
        public static CTHyperlink parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTHyperlink)getTypeLoader().parse(is, CTHyperlink.type, options);
        }
        
        public static CTHyperlink parse(final Reader r) throws XmlException, IOException {
            return (CTHyperlink)getTypeLoader().parse(r, CTHyperlink.type, null);
        }
        
        public static CTHyperlink parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTHyperlink)getTypeLoader().parse(r, CTHyperlink.type, options);
        }
        
        public static CTHyperlink parse(final XMLStreamReader sr) throws XmlException {
            return (CTHyperlink)getTypeLoader().parse(sr, CTHyperlink.type, null);
        }
        
        public static CTHyperlink parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTHyperlink)getTypeLoader().parse(sr, CTHyperlink.type, options);
        }
        
        public static CTHyperlink parse(final Node node) throws XmlException {
            return (CTHyperlink)getTypeLoader().parse(node, CTHyperlink.type, null);
        }
        
        public static CTHyperlink parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTHyperlink)getTypeLoader().parse(node, CTHyperlink.type, options);
        }
        
        private Factory() {
        }
    }
}
