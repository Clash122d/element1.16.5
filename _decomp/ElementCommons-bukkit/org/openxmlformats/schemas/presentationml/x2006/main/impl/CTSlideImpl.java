// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.presentationml.x2006.main.impl;

import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.presentationml.x2006.main.CTExtensionListModify;
import org.openxmlformats.schemas.presentationml.x2006.main.CTSlideTiming;
import org.openxmlformats.schemas.presentationml.x2006.main.CTSlideTransition;
import org.openxmlformats.schemas.drawingml.x2006.main.CTColorMappingOverride;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.presentationml.x2006.main.CTCommonSlideData;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.presentationml.x2006.main.CTSlide;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTSlideImpl extends XmlComplexContentImpl implements CTSlide
{
    private static final long serialVersionUID = 1L;
    private static final QName CSLD$0;
    private static final QName CLRMAPOVR$2;
    private static final QName TRANSITION$4;
    private static final QName TIMING$6;
    private static final QName EXTLST$8;
    private static final QName SHOWMASTERSP$10;
    private static final QName SHOWMASTERPHANIM$12;
    private static final QName SHOW$14;
    
    public CTSlideImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTCommonSlideData getCSld() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCommonSlideData target = null;
            target = (CTCommonSlideData)this.get_store().find_element_user(CTSlideImpl.CSLD$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setCSld(final CTCommonSlideData cSld) {
        this.generatedSetterHelperImpl(cSld, CTSlideImpl.CSLD$0, 0, (short)1);
    }
    
    @Override
    public CTCommonSlideData addNewCSld() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCommonSlideData target = null;
            target = (CTCommonSlideData)this.get_store().add_element_user(CTSlideImpl.CSLD$0);
            return target;
        }
    }
    
    @Override
    public CTColorMappingOverride getClrMapOvr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColorMappingOverride target = null;
            target = (CTColorMappingOverride)this.get_store().find_element_user(CTSlideImpl.CLRMAPOVR$2, 0);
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
            return this.get_store().count_elements(CTSlideImpl.CLRMAPOVR$2) != 0;
        }
    }
    
    @Override
    public void setClrMapOvr(final CTColorMappingOverride clrMapOvr) {
        this.generatedSetterHelperImpl(clrMapOvr, CTSlideImpl.CLRMAPOVR$2, 0, (short)1);
    }
    
    @Override
    public CTColorMappingOverride addNewClrMapOvr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColorMappingOverride target = null;
            target = (CTColorMappingOverride)this.get_store().add_element_user(CTSlideImpl.CLRMAPOVR$2);
            return target;
        }
    }
    
    @Override
    public void unsetClrMapOvr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSlideImpl.CLRMAPOVR$2, 0);
        }
    }
    
    @Override
    public CTSlideTransition getTransition() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSlideTransition target = null;
            target = (CTSlideTransition)this.get_store().find_element_user(CTSlideImpl.TRANSITION$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTransition() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSlideImpl.TRANSITION$4) != 0;
        }
    }
    
    @Override
    public void setTransition(final CTSlideTransition transition) {
        this.generatedSetterHelperImpl((XmlObject)transition, CTSlideImpl.TRANSITION$4, 0, (short)1);
    }
    
    @Override
    public CTSlideTransition addNewTransition() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSlideTransition target = null;
            target = (CTSlideTransition)this.get_store().add_element_user(CTSlideImpl.TRANSITION$4);
            return target;
        }
    }
    
    @Override
    public void unsetTransition() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSlideImpl.TRANSITION$4, 0);
        }
    }
    
    @Override
    public CTSlideTiming getTiming() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSlideTiming target = null;
            target = (CTSlideTiming)this.get_store().find_element_user(CTSlideImpl.TIMING$6, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTiming() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSlideImpl.TIMING$6) != 0;
        }
    }
    
    @Override
    public void setTiming(final CTSlideTiming timing) {
        this.generatedSetterHelperImpl(timing, CTSlideImpl.TIMING$6, 0, (short)1);
    }
    
    @Override
    public CTSlideTiming addNewTiming() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSlideTiming target = null;
            target = (CTSlideTiming)this.get_store().add_element_user(CTSlideImpl.TIMING$6);
            return target;
        }
    }
    
    @Override
    public void unsetTiming() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSlideImpl.TIMING$6, 0);
        }
    }
    
    @Override
    public CTExtensionListModify getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionListModify target = null;
            target = (CTExtensionListModify)this.get_store().find_element_user(CTSlideImpl.EXTLST$8, 0);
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
            return this.get_store().count_elements(CTSlideImpl.EXTLST$8) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionListModify extLst) {
        this.generatedSetterHelperImpl((XmlObject)extLst, CTSlideImpl.EXTLST$8, 0, (short)1);
    }
    
    @Override
    public CTExtensionListModify addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionListModify target = null;
            target = (CTExtensionListModify)this.get_store().add_element_user(CTSlideImpl.EXTLST$8);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSlideImpl.EXTLST$8, 0);
        }
    }
    
    @Override
    public boolean getShowMasterSp() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSlideImpl.SHOWMASTERSP$10);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTSlideImpl.SHOWMASTERSP$10);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetShowMasterSp() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSlideImpl.SHOWMASTERSP$10);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTSlideImpl.SHOWMASTERSP$10);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetShowMasterSp() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSlideImpl.SHOWMASTERSP$10) != null;
        }
    }
    
    @Override
    public void setShowMasterSp(final boolean showMasterSp) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSlideImpl.SHOWMASTERSP$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSlideImpl.SHOWMASTERSP$10);
            }
            target.setBooleanValue(showMasterSp);
        }
    }
    
    @Override
    public void xsetShowMasterSp(final XmlBoolean showMasterSp) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSlideImpl.SHOWMASTERSP$10);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTSlideImpl.SHOWMASTERSP$10);
            }
            target.set(showMasterSp);
        }
    }
    
    @Override
    public void unsetShowMasterSp() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSlideImpl.SHOWMASTERSP$10);
        }
    }
    
    @Override
    public boolean getShowMasterPhAnim() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSlideImpl.SHOWMASTERPHANIM$12);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTSlideImpl.SHOWMASTERPHANIM$12);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetShowMasterPhAnim() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSlideImpl.SHOWMASTERPHANIM$12);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTSlideImpl.SHOWMASTERPHANIM$12);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetShowMasterPhAnim() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSlideImpl.SHOWMASTERPHANIM$12) != null;
        }
    }
    
    @Override
    public void setShowMasterPhAnim(final boolean showMasterPhAnim) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSlideImpl.SHOWMASTERPHANIM$12);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSlideImpl.SHOWMASTERPHANIM$12);
            }
            target.setBooleanValue(showMasterPhAnim);
        }
    }
    
    @Override
    public void xsetShowMasterPhAnim(final XmlBoolean showMasterPhAnim) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSlideImpl.SHOWMASTERPHANIM$12);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTSlideImpl.SHOWMASTERPHANIM$12);
            }
            target.set(showMasterPhAnim);
        }
    }
    
    @Override
    public void unsetShowMasterPhAnim() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSlideImpl.SHOWMASTERPHANIM$12);
        }
    }
    
    @Override
    public boolean getShow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSlideImpl.SHOW$14);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTSlideImpl.SHOW$14);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetShow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSlideImpl.SHOW$14);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTSlideImpl.SHOW$14);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetShow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSlideImpl.SHOW$14) != null;
        }
    }
    
    @Override
    public void setShow(final boolean show) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSlideImpl.SHOW$14);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSlideImpl.SHOW$14);
            }
            target.setBooleanValue(show);
        }
    }
    
    @Override
    public void xsetShow(final XmlBoolean show) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSlideImpl.SHOW$14);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTSlideImpl.SHOW$14);
            }
            target.set(show);
        }
    }
    
    @Override
    public void unsetShow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSlideImpl.SHOW$14);
        }
    }
    
    static {
        CSLD$0 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "cSld");
        CLRMAPOVR$2 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "clrMapOvr");
        TRANSITION$4 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "transition");
        TIMING$6 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "timing");
        EXTLST$8 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "extLst");
        SHOWMASTERSP$10 = new QName("", "showMasterSp");
        SHOWMASTERPHANIM$12 = new QName("", "showMasterPhAnim");
        SHOW$14 = new QName("", "show");
    }
}
