// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.presentationml.x2006.main.impl;

import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.presentationml.x2006.main.CTExtensionListModify;
import org.openxmlformats.schemas.drawingml.x2006.main.CTColorMappingOverride;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.presentationml.x2006.main.CTCommonSlideData;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.presentationml.x2006.main.CTNotesSlide;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTNotesSlideImpl extends XmlComplexContentImpl implements CTNotesSlide
{
    private static final long serialVersionUID = 1L;
    private static final QName CSLD$0;
    private static final QName CLRMAPOVR$2;
    private static final QName EXTLST$4;
    private static final QName SHOWMASTERSP$6;
    private static final QName SHOWMASTERPHANIM$8;
    
    public CTNotesSlideImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTCommonSlideData getCSld() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCommonSlideData target = null;
            target = (CTCommonSlideData)this.get_store().find_element_user(CTNotesSlideImpl.CSLD$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setCSld(final CTCommonSlideData cSld) {
        this.generatedSetterHelperImpl(cSld, CTNotesSlideImpl.CSLD$0, 0, (short)1);
    }
    
    @Override
    public CTCommonSlideData addNewCSld() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCommonSlideData target = null;
            target = (CTCommonSlideData)this.get_store().add_element_user(CTNotesSlideImpl.CSLD$0);
            return target;
        }
    }
    
    @Override
    public CTColorMappingOverride getClrMapOvr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColorMappingOverride target = null;
            target = (CTColorMappingOverride)this.get_store().find_element_user(CTNotesSlideImpl.CLRMAPOVR$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetClrMapOvr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTNotesSlideImpl.CLRMAPOVR$2) != 0;
        }
    }
    
    @Override
    public void setClrMapOvr(final CTColorMappingOverride clrMapOvr) {
        this.generatedSetterHelperImpl(clrMapOvr, CTNotesSlideImpl.CLRMAPOVR$2, 0, (short)1);
    }
    
    @Override
    public CTColorMappingOverride addNewClrMapOvr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColorMappingOverride target = null;
            target = (CTColorMappingOverride)this.get_store().add_element_user(CTNotesSlideImpl.CLRMAPOVR$2);
            return target;
        }
    }
    
    @Override
    public void unsetClrMapOvr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTNotesSlideImpl.CLRMAPOVR$2, 0);
        }
    }
    
    @Override
    public CTExtensionListModify getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionListModify target = null;
            target = (CTExtensionListModify)this.get_store().find_element_user(CTNotesSlideImpl.EXTLST$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTNotesSlideImpl.EXTLST$4) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionListModify extLst) {
        this.generatedSetterHelperImpl((XmlObject)extLst, CTNotesSlideImpl.EXTLST$4, 0, (short)1);
    }
    
    @Override
    public CTExtensionListModify addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionListModify target = null;
            target = (CTExtensionListModify)this.get_store().add_element_user(CTNotesSlideImpl.EXTLST$4);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTNotesSlideImpl.EXTLST$4, 0);
        }
    }
    
    @Override
    public boolean getShowMasterSp() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTNotesSlideImpl.SHOWMASTERSP$6);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTNotesSlideImpl.SHOWMASTERSP$6);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetShowMasterSp() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTNotesSlideImpl.SHOWMASTERSP$6);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTNotesSlideImpl.SHOWMASTERSP$6);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetShowMasterSp() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTNotesSlideImpl.SHOWMASTERSP$6) != null;
        }
    }
    
    @Override
    public void setShowMasterSp(final boolean showMasterSp) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTNotesSlideImpl.SHOWMASTERSP$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTNotesSlideImpl.SHOWMASTERSP$6);
            }
            target.setBooleanValue(showMasterSp);
        }
    }
    
    @Override
    public void xsetShowMasterSp(final XmlBoolean showMasterSp) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTNotesSlideImpl.SHOWMASTERSP$6);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTNotesSlideImpl.SHOWMASTERSP$6);
            }
            target.set(showMasterSp);
        }
    }
    
    @Override
    public void unsetShowMasterSp() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTNotesSlideImpl.SHOWMASTERSP$6);
        }
    }
    
    @Override
    public boolean getShowMasterPhAnim() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTNotesSlideImpl.SHOWMASTERPHANIM$8);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTNotesSlideImpl.SHOWMASTERPHANIM$8);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetShowMasterPhAnim() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTNotesSlideImpl.SHOWMASTERPHANIM$8);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTNotesSlideImpl.SHOWMASTERPHANIM$8);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetShowMasterPhAnim() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTNotesSlideImpl.SHOWMASTERPHANIM$8) != null;
        }
    }
    
    @Override
    public void setShowMasterPhAnim(final boolean showMasterPhAnim) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTNotesSlideImpl.SHOWMASTERPHANIM$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTNotesSlideImpl.SHOWMASTERPHANIM$8);
            }
            target.setBooleanValue(showMasterPhAnim);
        }
    }
    
    @Override
    public void xsetShowMasterPhAnim(final XmlBoolean showMasterPhAnim) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTNotesSlideImpl.SHOWMASTERPHANIM$8);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTNotesSlideImpl.SHOWMASTERPHANIM$8);
            }
            target.set(showMasterPhAnim);
        }
    }
    
    @Override
    public void unsetShowMasterPhAnim() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTNotesSlideImpl.SHOWMASTERPHANIM$8);
        }
    }
    
    static {
        CSLD$0 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "cSld");
        CLRMAPOVR$2 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "clrMapOvr");
        EXTLST$4 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "extLst");
        SHOWMASTERSP$6 = new QName("", "showMasterSp");
        SHOWMASTERPHANIM$8 = new QName("", "showMasterPhAnim");
    }
}
