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
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTSdtPr extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctsdtpre24dtype");
    
    CTRPr getRPr();
    
    boolean isSetRPr();
    
    void setRPr(final CTRPr p0);
    
    CTRPr addNewRPr();
    
    void unsetRPr();
    
    CTString getAlias();
    
    boolean isSetAlias();
    
    void setAlias(final CTString p0);
    
    CTString addNewAlias();
    
    void unsetAlias();
    
    CTString getTag();
    
    boolean isSetTag();
    
    void setTag(final CTString p0);
    
    CTString addNewTag();
    
    void unsetTag();
    
    CTDecimalNumber getId();
    
    boolean isSetId();
    
    void setId(final CTDecimalNumber p0);
    
    CTDecimalNumber addNewId();
    
    void unsetId();
    
    CTLock getLock();
    
    boolean isSetLock();
    
    void setLock(final CTLock p0);
    
    CTLock addNewLock();
    
    void unsetLock();
    
    CTPlaceholder getPlaceholder();
    
    boolean isSetPlaceholder();
    
    void setPlaceholder(final CTPlaceholder p0);
    
    CTPlaceholder addNewPlaceholder();
    
    void unsetPlaceholder();
    
    CTOnOff getTemporary();
    
    boolean isSetTemporary();
    
    void setTemporary(final CTOnOff p0);
    
    CTOnOff addNewTemporary();
    
    void unsetTemporary();
    
    CTOnOff getShowingPlcHdr();
    
    boolean isSetShowingPlcHdr();
    
    void setShowingPlcHdr(final CTOnOff p0);
    
    CTOnOff addNewShowingPlcHdr();
    
    void unsetShowingPlcHdr();
    
    CTDataBinding getDataBinding();
    
    boolean isSetDataBinding();
    
    void setDataBinding(final CTDataBinding p0);
    
    CTDataBinding addNewDataBinding();
    
    void unsetDataBinding();
    
    CTDecimalNumber getLabel();
    
    boolean isSetLabel();
    
    void setLabel(final CTDecimalNumber p0);
    
    CTDecimalNumber addNewLabel();
    
    void unsetLabel();
    
    CTUnsignedDecimalNumber getTabIndex();
    
    boolean isSetTabIndex();
    
    void setTabIndex(final CTUnsignedDecimalNumber p0);
    
    CTUnsignedDecimalNumber addNewTabIndex();
    
    void unsetTabIndex();
    
    CTEmpty getEquation();
    
    boolean isSetEquation();
    
    void setEquation(final CTEmpty p0);
    
    CTEmpty addNewEquation();
    
    void unsetEquation();
    
    CTSdtComboBox getComboBox();
    
    boolean isSetComboBox();
    
    void setComboBox(final CTSdtComboBox p0);
    
    CTSdtComboBox addNewComboBox();
    
    void unsetComboBox();
    
    CTSdtDate getDate();
    
    boolean isSetDate();
    
    void setDate(final CTSdtDate p0);
    
    CTSdtDate addNewDate();
    
    void unsetDate();
    
    CTSdtDocPart getDocPartObj();
    
    boolean isSetDocPartObj();
    
    void setDocPartObj(final CTSdtDocPart p0);
    
    CTSdtDocPart addNewDocPartObj();
    
    void unsetDocPartObj();
    
    CTSdtDocPart getDocPartList();
    
    boolean isSetDocPartList();
    
    void setDocPartList(final CTSdtDocPart p0);
    
    CTSdtDocPart addNewDocPartList();
    
    void unsetDocPartList();
    
    CTSdtDropDownList getDropDownList();
    
    boolean isSetDropDownList();
    
    void setDropDownList(final CTSdtDropDownList p0);
    
    CTSdtDropDownList addNewDropDownList();
    
    void unsetDropDownList();
    
    CTEmpty getPicture();
    
    boolean isSetPicture();
    
    void setPicture(final CTEmpty p0);
    
    CTEmpty addNewPicture();
    
    void unsetPicture();
    
    CTEmpty getRichText();
    
    boolean isSetRichText();
    
    void setRichText(final CTEmpty p0);
    
    CTEmpty addNewRichText();
    
    void unsetRichText();
    
    CTSdtText getText();
    
    boolean isSetText();
    
    void setText(final CTSdtText p0);
    
    CTSdtText addNewText();
    
    void unsetText();
    
    CTEmpty getCitation();
    
    boolean isSetCitation();
    
    void setCitation(final CTEmpty p0);
    
    CTEmpty addNewCitation();
    
    void unsetCitation();
    
    CTEmpty getGroup();
    
    boolean isSetGroup();
    
    void setGroup(final CTEmpty p0);
    
    CTEmpty addNewGroup();
    
    void unsetGroup();
    
    CTEmpty getBibliography();
    
    boolean isSetBibliography();
    
    void setBibliography(final CTEmpty p0);
    
    CTEmpty addNewBibliography();
    
    void unsetBibliography();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTSdtPr newInstance() {
            return (CTSdtPr)getTypeLoader().newInstance(CTSdtPr.type, null);
        }
        
        public static CTSdtPr newInstance(final XmlOptions options) {
            return (CTSdtPr)getTypeLoader().newInstance(CTSdtPr.type, options);
        }
        
        public static CTSdtPr parse(final String xmlAsString) throws XmlException {
            return (CTSdtPr)getTypeLoader().parse(xmlAsString, CTSdtPr.type, null);
        }
        
        public static CTSdtPr parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTSdtPr)getTypeLoader().parse(xmlAsString, CTSdtPr.type, options);
        }
        
        public static CTSdtPr parse(final File file) throws XmlException, IOException {
            return (CTSdtPr)getTypeLoader().parse(file, CTSdtPr.type, null);
        }
        
        public static CTSdtPr parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTSdtPr)getTypeLoader().parse(file, CTSdtPr.type, options);
        }
        
        public static CTSdtPr parse(final URL u) throws XmlException, IOException {
            return (CTSdtPr)getTypeLoader().parse(u, CTSdtPr.type, null);
        }
        
        public static CTSdtPr parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTSdtPr)getTypeLoader().parse(u, CTSdtPr.type, options);
        }
        
        public static CTSdtPr parse(final InputStream is) throws XmlException, IOException {
            return (CTSdtPr)getTypeLoader().parse(is, CTSdtPr.type, null);
        }
        
        public static CTSdtPr parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTSdtPr)getTypeLoader().parse(is, CTSdtPr.type, options);
        }
        
        public static CTSdtPr parse(final Reader r) throws XmlException, IOException {
            return (CTSdtPr)getTypeLoader().parse(r, CTSdtPr.type, null);
        }
        
        public static CTSdtPr parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTSdtPr)getTypeLoader().parse(r, CTSdtPr.type, options);
        }
        
        public static CTSdtPr parse(final XMLStreamReader sr) throws XmlException {
            return (CTSdtPr)getTypeLoader().parse(sr, CTSdtPr.type, null);
        }
        
        public static CTSdtPr parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTSdtPr)getTypeLoader().parse(sr, CTSdtPr.type, options);
        }
        
        public static CTSdtPr parse(final Node node) throws XmlException {
            return (CTSdtPr)getTypeLoader().parse(node, CTSdtPr.type, null);
        }
        
        public static CTSdtPr parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTSdtPr)getTypeLoader().parse(node, CTSdtPr.type, options);
        }
        
        private Factory() {
        }
    }
}
