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
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STOnOff;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STString;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTStyle extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctstyle41c1type");
    
    CTString getName();
    
    boolean isSetName();
    
    void setName(final CTString p0);
    
    CTString addNewName();
    
    void unsetName();
    
    CTString getAliases();
    
    boolean isSetAliases();
    
    void setAliases(final CTString p0);
    
    CTString addNewAliases();
    
    void unsetAliases();
    
    CTString getBasedOn();
    
    boolean isSetBasedOn();
    
    void setBasedOn(final CTString p0);
    
    CTString addNewBasedOn();
    
    void unsetBasedOn();
    
    CTString getNext();
    
    boolean isSetNext();
    
    void setNext(final CTString p0);
    
    CTString addNewNext();
    
    void unsetNext();
    
    CTString getLink();
    
    boolean isSetLink();
    
    void setLink(final CTString p0);
    
    CTString addNewLink();
    
    void unsetLink();
    
    CTOnOff getAutoRedefine();
    
    boolean isSetAutoRedefine();
    
    void setAutoRedefine(final CTOnOff p0);
    
    CTOnOff addNewAutoRedefine();
    
    void unsetAutoRedefine();
    
    CTOnOff getHidden();
    
    boolean isSetHidden();
    
    void setHidden(final CTOnOff p0);
    
    CTOnOff addNewHidden();
    
    void unsetHidden();
    
    CTDecimalNumber getUiPriority();
    
    boolean isSetUiPriority();
    
    void setUiPriority(final CTDecimalNumber p0);
    
    CTDecimalNumber addNewUiPriority();
    
    void unsetUiPriority();
    
    CTOnOff getSemiHidden();
    
    boolean isSetSemiHidden();
    
    void setSemiHidden(final CTOnOff p0);
    
    CTOnOff addNewSemiHidden();
    
    void unsetSemiHidden();
    
    CTOnOff getUnhideWhenUsed();
    
    boolean isSetUnhideWhenUsed();
    
    void setUnhideWhenUsed(final CTOnOff p0);
    
    CTOnOff addNewUnhideWhenUsed();
    
    void unsetUnhideWhenUsed();
    
    CTOnOff getQFormat();
    
    boolean isSetQFormat();
    
    void setQFormat(final CTOnOff p0);
    
    CTOnOff addNewQFormat();
    
    void unsetQFormat();
    
    CTOnOff getLocked();
    
    boolean isSetLocked();
    
    void setLocked(final CTOnOff p0);
    
    CTOnOff addNewLocked();
    
    void unsetLocked();
    
    CTOnOff getPersonal();
    
    boolean isSetPersonal();
    
    void setPersonal(final CTOnOff p0);
    
    CTOnOff addNewPersonal();
    
    void unsetPersonal();
    
    CTOnOff getPersonalCompose();
    
    boolean isSetPersonalCompose();
    
    void setPersonalCompose(final CTOnOff p0);
    
    CTOnOff addNewPersonalCompose();
    
    void unsetPersonalCompose();
    
    CTOnOff getPersonalReply();
    
    boolean isSetPersonalReply();
    
    void setPersonalReply(final CTOnOff p0);
    
    CTOnOff addNewPersonalReply();
    
    void unsetPersonalReply();
    
    CTLongHexNumber getRsid();
    
    boolean isSetRsid();
    
    void setRsid(final CTLongHexNumber p0);
    
    CTLongHexNumber addNewRsid();
    
    void unsetRsid();
    
    CTPPrGeneral getPPr();
    
    boolean isSetPPr();
    
    void setPPr(final CTPPrGeneral p0);
    
    CTPPrGeneral addNewPPr();
    
    void unsetPPr();
    
    CTRPr getRPr();
    
    boolean isSetRPr();
    
    void setRPr(final CTRPr p0);
    
    CTRPr addNewRPr();
    
    void unsetRPr();
    
    CTTblPrBase getTblPr();
    
    boolean isSetTblPr();
    
    void setTblPr(final CTTblPrBase p0);
    
    CTTblPrBase addNewTblPr();
    
    void unsetTblPr();
    
    CTTrPr getTrPr();
    
    boolean isSetTrPr();
    
    void setTrPr(final CTTrPr p0);
    
    CTTrPr addNewTrPr();
    
    void unsetTrPr();
    
    CTTcPr getTcPr();
    
    boolean isSetTcPr();
    
    void setTcPr(final CTTcPr p0);
    
    CTTcPr addNewTcPr();
    
    void unsetTcPr();
    
    List<CTTblStylePr> getTblStylePrList();
    
    CTTblStylePr[] getTblStylePrArray();
    
    CTTblStylePr getTblStylePrArray(final int p0);
    
    int sizeOfTblStylePrArray();
    
    void setTblStylePrArray(final CTTblStylePr[] p0);
    
    void setTblStylePrArray(final int p0, final CTTblStylePr p1);
    
    CTTblStylePr insertNewTblStylePr(final int p0);
    
    CTTblStylePr addNewTblStylePr();
    
    void removeTblStylePr(final int p0);
    
    STStyleType.Enum getType();
    
    STStyleType xgetType();
    
    boolean isSetType();
    
    void setType(final STStyleType.Enum p0);
    
    void xsetType(final STStyleType p0);
    
    void unsetType();
    
    String getStyleId();
    
    STString xgetStyleId();
    
    boolean isSetStyleId();
    
    void setStyleId(final String p0);
    
    void xsetStyleId(final STString p0);
    
    void unsetStyleId();
    
    Object getDefault();
    
    STOnOff xgetDefault();
    
    boolean isSetDefault();
    
    void setDefault(final Object p0);
    
    void xsetDefault(final STOnOff p0);
    
    void unsetDefault();
    
    Object getCustomStyle();
    
    STOnOff xgetCustomStyle();
    
    boolean isSetCustomStyle();
    
    void setCustomStyle(final Object p0);
    
    void xsetCustomStyle(final STOnOff p0);
    
    void unsetCustomStyle();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTStyle newInstance() {
            return (CTStyle)getTypeLoader().newInstance(CTStyle.type, null);
        }
        
        public static CTStyle newInstance(final XmlOptions options) {
            return (CTStyle)getTypeLoader().newInstance(CTStyle.type, options);
        }
        
        public static CTStyle parse(final String xmlAsString) throws XmlException {
            return (CTStyle)getTypeLoader().parse(xmlAsString, CTStyle.type, null);
        }
        
        public static CTStyle parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTStyle)getTypeLoader().parse(xmlAsString, CTStyle.type, options);
        }
        
        public static CTStyle parse(final File file) throws XmlException, IOException {
            return (CTStyle)getTypeLoader().parse(file, CTStyle.type, null);
        }
        
        public static CTStyle parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTStyle)getTypeLoader().parse(file, CTStyle.type, options);
        }
        
        public static CTStyle parse(final URL u) throws XmlException, IOException {
            return (CTStyle)getTypeLoader().parse(u, CTStyle.type, null);
        }
        
        public static CTStyle parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTStyle)getTypeLoader().parse(u, CTStyle.type, options);
        }
        
        public static CTStyle parse(final InputStream is) throws XmlException, IOException {
            return (CTStyle)getTypeLoader().parse(is, CTStyle.type, null);
        }
        
        public static CTStyle parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTStyle)getTypeLoader().parse(is, CTStyle.type, options);
        }
        
        public static CTStyle parse(final Reader r) throws XmlException, IOException {
            return (CTStyle)getTypeLoader().parse(r, CTStyle.type, null);
        }
        
        public static CTStyle parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTStyle)getTypeLoader().parse(r, CTStyle.type, options);
        }
        
        public static CTStyle parse(final XMLStreamReader sr) throws XmlException {
            return (CTStyle)getTypeLoader().parse(sr, CTStyle.type, null);
        }
        
        public static CTStyle parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTStyle)getTypeLoader().parse(sr, CTStyle.type, options);
        }
        
        public static CTStyle parse(final Node node) throws XmlException {
            return (CTStyle)getTypeLoader().parse(node, CTStyle.type, null);
        }
        
        public static CTStyle parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTStyle)getTypeLoader().parse(node, CTStyle.type, options);
        }
        
        private Factory() {
        }
    }
}
