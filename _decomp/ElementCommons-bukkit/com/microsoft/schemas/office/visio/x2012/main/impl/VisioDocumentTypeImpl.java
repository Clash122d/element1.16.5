// 
// Decompiled by Procyon v0.6.0
// 

package com.microsoft.schemas.office.visio.x2012.main.impl;

import com.microsoft.schemas.office.visio.x2012.main.PublishSettingsType;
import com.microsoft.schemas.office.visio.x2012.main.HeaderFooterType;
import com.microsoft.schemas.office.visio.x2012.main.EventListType;
import com.microsoft.schemas.office.visio.x2012.main.DocumentSheetType;
import com.microsoft.schemas.office.visio.x2012.main.StyleSheetsType;
import com.microsoft.schemas.office.visio.x2012.main.FaceNamesType;
import com.microsoft.schemas.office.visio.x2012.main.ColorsType;
import org.apache.xmlbeans.XmlObject;
import com.microsoft.schemas.office.visio.x2012.main.DocumentSettingsType;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import com.microsoft.schemas.office.visio.x2012.main.VisioDocumentType;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class VisioDocumentTypeImpl extends XmlComplexContentImpl implements VisioDocumentType
{
    private static final long serialVersionUID = 1L;
    private static final QName DOCUMENTSETTINGS$0;
    private static final QName COLORS$2;
    private static final QName FACENAMES$4;
    private static final QName STYLESHEETS$6;
    private static final QName DOCUMENTSHEET$8;
    private static final QName EVENTLIST$10;
    private static final QName HEADERFOOTER$12;
    private static final QName PUBLISHSETTINGS$14;
    
    public VisioDocumentTypeImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public DocumentSettingsType getDocumentSettings() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            DocumentSettingsType target = null;
            target = (DocumentSettingsType)this.get_store().find_element_user(VisioDocumentTypeImpl.DOCUMENTSETTINGS$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDocumentSettings() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(VisioDocumentTypeImpl.DOCUMENTSETTINGS$0) != 0;
        }
    }
    
    @Override
    public void setDocumentSettings(final DocumentSettingsType documentSettings) {
        this.generatedSetterHelperImpl(documentSettings, VisioDocumentTypeImpl.DOCUMENTSETTINGS$0, 0, (short)1);
    }
    
    @Override
    public DocumentSettingsType addNewDocumentSettings() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            DocumentSettingsType target = null;
            target = (DocumentSettingsType)this.get_store().add_element_user(VisioDocumentTypeImpl.DOCUMENTSETTINGS$0);
            return target;
        }
    }
    
    @Override
    public void unsetDocumentSettings() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(VisioDocumentTypeImpl.DOCUMENTSETTINGS$0, 0);
        }
    }
    
    @Override
    public ColorsType getColors() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            ColorsType target = null;
            target = (ColorsType)this.get_store().find_element_user(VisioDocumentTypeImpl.COLORS$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetColors() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(VisioDocumentTypeImpl.COLORS$2) != 0;
        }
    }
    
    @Override
    public void setColors(final ColorsType colors) {
        this.generatedSetterHelperImpl((XmlObject)colors, VisioDocumentTypeImpl.COLORS$2, 0, (short)1);
    }
    
    @Override
    public ColorsType addNewColors() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            ColorsType target = null;
            target = (ColorsType)this.get_store().add_element_user(VisioDocumentTypeImpl.COLORS$2);
            return target;
        }
    }
    
    @Override
    public void unsetColors() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(VisioDocumentTypeImpl.COLORS$2, 0);
        }
    }
    
    @Override
    public FaceNamesType getFaceNames() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            FaceNamesType target = null;
            target = (FaceNamesType)this.get_store().find_element_user(VisioDocumentTypeImpl.FACENAMES$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetFaceNames() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(VisioDocumentTypeImpl.FACENAMES$4) != 0;
        }
    }
    
    @Override
    public void setFaceNames(final FaceNamesType faceNames) {
        this.generatedSetterHelperImpl((XmlObject)faceNames, VisioDocumentTypeImpl.FACENAMES$4, 0, (short)1);
    }
    
    @Override
    public FaceNamesType addNewFaceNames() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            FaceNamesType target = null;
            target = (FaceNamesType)this.get_store().add_element_user(VisioDocumentTypeImpl.FACENAMES$4);
            return target;
        }
    }
    
    @Override
    public void unsetFaceNames() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(VisioDocumentTypeImpl.FACENAMES$4, 0);
        }
    }
    
    @Override
    public StyleSheetsType getStyleSheets() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            StyleSheetsType target = null;
            target = (StyleSheetsType)this.get_store().find_element_user(VisioDocumentTypeImpl.STYLESHEETS$6, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetStyleSheets() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(VisioDocumentTypeImpl.STYLESHEETS$6) != 0;
        }
    }
    
    @Override
    public void setStyleSheets(final StyleSheetsType styleSheets) {
        this.generatedSetterHelperImpl(styleSheets, VisioDocumentTypeImpl.STYLESHEETS$6, 0, (short)1);
    }
    
    @Override
    public StyleSheetsType addNewStyleSheets() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            StyleSheetsType target = null;
            target = (StyleSheetsType)this.get_store().add_element_user(VisioDocumentTypeImpl.STYLESHEETS$6);
            return target;
        }
    }
    
    @Override
    public void unsetStyleSheets() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(VisioDocumentTypeImpl.STYLESHEETS$6, 0);
        }
    }
    
    @Override
    public DocumentSheetType getDocumentSheet() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            DocumentSheetType target = null;
            target = (DocumentSheetType)this.get_store().find_element_user(VisioDocumentTypeImpl.DOCUMENTSHEET$8, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDocumentSheet() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(VisioDocumentTypeImpl.DOCUMENTSHEET$8) != 0;
        }
    }
    
    @Override
    public void setDocumentSheet(final DocumentSheetType documentSheet) {
        this.generatedSetterHelperImpl((XmlObject)documentSheet, VisioDocumentTypeImpl.DOCUMENTSHEET$8, 0, (short)1);
    }
    
    @Override
    public DocumentSheetType addNewDocumentSheet() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            DocumentSheetType target = null;
            target = (DocumentSheetType)this.get_store().add_element_user(VisioDocumentTypeImpl.DOCUMENTSHEET$8);
            return target;
        }
    }
    
    @Override
    public void unsetDocumentSheet() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(VisioDocumentTypeImpl.DOCUMENTSHEET$8, 0);
        }
    }
    
    @Override
    public EventListType getEventList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            EventListType target = null;
            target = (EventListType)this.get_store().find_element_user(VisioDocumentTypeImpl.EVENTLIST$10, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetEventList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(VisioDocumentTypeImpl.EVENTLIST$10) != 0;
        }
    }
    
    @Override
    public void setEventList(final EventListType eventList) {
        this.generatedSetterHelperImpl((XmlObject)eventList, VisioDocumentTypeImpl.EVENTLIST$10, 0, (short)1);
    }
    
    @Override
    public EventListType addNewEventList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            EventListType target = null;
            target = (EventListType)this.get_store().add_element_user(VisioDocumentTypeImpl.EVENTLIST$10);
            return target;
        }
    }
    
    @Override
    public void unsetEventList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(VisioDocumentTypeImpl.EVENTLIST$10, 0);
        }
    }
    
    @Override
    public HeaderFooterType getHeaderFooter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            HeaderFooterType target = null;
            target = (HeaderFooterType)this.get_store().find_element_user(VisioDocumentTypeImpl.HEADERFOOTER$12, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetHeaderFooter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(VisioDocumentTypeImpl.HEADERFOOTER$12) != 0;
        }
    }
    
    @Override
    public void setHeaderFooter(final HeaderFooterType headerFooter) {
        this.generatedSetterHelperImpl((XmlObject)headerFooter, VisioDocumentTypeImpl.HEADERFOOTER$12, 0, (short)1);
    }
    
    @Override
    public HeaderFooterType addNewHeaderFooter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            HeaderFooterType target = null;
            target = (HeaderFooterType)this.get_store().add_element_user(VisioDocumentTypeImpl.HEADERFOOTER$12);
            return target;
        }
    }
    
    @Override
    public void unsetHeaderFooter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(VisioDocumentTypeImpl.HEADERFOOTER$12, 0);
        }
    }
    
    @Override
    public PublishSettingsType getPublishSettings() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            PublishSettingsType target = null;
            target = (PublishSettingsType)this.get_store().find_element_user(VisioDocumentTypeImpl.PUBLISHSETTINGS$14, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPublishSettings() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(VisioDocumentTypeImpl.PUBLISHSETTINGS$14) != 0;
        }
    }
    
    @Override
    public void setPublishSettings(final PublishSettingsType publishSettings) {
        this.generatedSetterHelperImpl((XmlObject)publishSettings, VisioDocumentTypeImpl.PUBLISHSETTINGS$14, 0, (short)1);
    }
    
    @Override
    public PublishSettingsType addNewPublishSettings() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            PublishSettingsType target = null;
            target = (PublishSettingsType)this.get_store().add_element_user(VisioDocumentTypeImpl.PUBLISHSETTINGS$14);
            return target;
        }
    }
    
    @Override
    public void unsetPublishSettings() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(VisioDocumentTypeImpl.PUBLISHSETTINGS$14, 0);
        }
    }
    
    static {
        DOCUMENTSETTINGS$0 = new QName("http://schemas.microsoft.com/office/visio/2012/main", "DocumentSettings");
        COLORS$2 = new QName("http://schemas.microsoft.com/office/visio/2012/main", "Colors");
        FACENAMES$4 = new QName("http://schemas.microsoft.com/office/visio/2012/main", "FaceNames");
        STYLESHEETS$6 = new QName("http://schemas.microsoft.com/office/visio/2012/main", "StyleSheets");
        DOCUMENTSHEET$8 = new QName("http://schemas.microsoft.com/office/visio/2012/main", "DocumentSheet");
        EVENTLIST$10 = new QName("http://schemas.microsoft.com/office/visio/2012/main", "EventList");
        HEADERFOOTER$12 = new QName("http://schemas.microsoft.com/office/visio/2012/main", "HeaderFooter");
        PUBLISHSETTINGS$14 = new QName("http://schemas.microsoft.com/office/visio/2012/main", "PublishSettings");
    }
}
