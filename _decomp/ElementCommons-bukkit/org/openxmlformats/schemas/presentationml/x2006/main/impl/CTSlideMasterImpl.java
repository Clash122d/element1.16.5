// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.presentationml.x2006.main.impl;

import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.presentationml.x2006.main.CTExtensionListModify;
import org.openxmlformats.schemas.presentationml.x2006.main.CTSlideMasterTextStyles;
import org.openxmlformats.schemas.presentationml.x2006.main.CTHeaderFooter;
import org.openxmlformats.schemas.presentationml.x2006.main.CTSlideTiming;
import org.openxmlformats.schemas.presentationml.x2006.main.CTSlideTransition;
import org.openxmlformats.schemas.presentationml.x2006.main.CTSlideLayoutIdList;
import org.openxmlformats.schemas.drawingml.x2006.main.CTColorMapping;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.presentationml.x2006.main.CTCommonSlideData;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.presentationml.x2006.main.CTSlideMaster;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTSlideMasterImpl extends XmlComplexContentImpl implements CTSlideMaster
{
    private static final long serialVersionUID = 1L;
    private static final QName CSLD$0;
    private static final QName CLRMAP$2;
    private static final QName SLDLAYOUTIDLST$4;
    private static final QName TRANSITION$6;
    private static final QName TIMING$8;
    private static final QName HF$10;
    private static final QName TXSTYLES$12;
    private static final QName EXTLST$14;
    private static final QName PRESERVE$16;
    
    public CTSlideMasterImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTCommonSlideData getCSld() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCommonSlideData target = null;
            target = (CTCommonSlideData)this.get_store().find_element_user(CTSlideMasterImpl.CSLD$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setCSld(final CTCommonSlideData cSld) {
        this.generatedSetterHelperImpl(cSld, CTSlideMasterImpl.CSLD$0, 0, (short)1);
    }
    
    @Override
    public CTCommonSlideData addNewCSld() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCommonSlideData target = null;
            target = (CTCommonSlideData)this.get_store().add_element_user(CTSlideMasterImpl.CSLD$0);
            return target;
        }
    }
    
    @Override
    public CTColorMapping getClrMap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColorMapping target = null;
            target = (CTColorMapping)this.get_store().find_element_user(CTSlideMasterImpl.CLRMAP$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setClrMap(final CTColorMapping clrMap) {
        this.generatedSetterHelperImpl(clrMap, CTSlideMasterImpl.CLRMAP$2, 0, (short)1);
    }
    
    @Override
    public CTColorMapping addNewClrMap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColorMapping target = null;
            target = (CTColorMapping)this.get_store().add_element_user(CTSlideMasterImpl.CLRMAP$2);
            return target;
        }
    }
    
    @Override
    public CTSlideLayoutIdList getSldLayoutIdLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSlideLayoutIdList target = null;
            target = (CTSlideLayoutIdList)this.get_store().find_element_user(CTSlideMasterImpl.SLDLAYOUTIDLST$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSldLayoutIdLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSlideMasterImpl.SLDLAYOUTIDLST$4) != 0;
        }
    }
    
    @Override
    public void setSldLayoutIdLst(final CTSlideLayoutIdList sldLayoutIdLst) {
        this.generatedSetterHelperImpl((XmlObject)sldLayoutIdLst, CTSlideMasterImpl.SLDLAYOUTIDLST$4, 0, (short)1);
    }
    
    @Override
    public CTSlideLayoutIdList addNewSldLayoutIdLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSlideLayoutIdList target = null;
            target = (CTSlideLayoutIdList)this.get_store().add_element_user(CTSlideMasterImpl.SLDLAYOUTIDLST$4);
            return target;
        }
    }
    
    @Override
    public void unsetSldLayoutIdLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSlideMasterImpl.SLDLAYOUTIDLST$4, 0);
        }
    }
    
    @Override
    public CTSlideTransition getTransition() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSlideTransition target = null;
            target = (CTSlideTransition)this.get_store().find_element_user(CTSlideMasterImpl.TRANSITION$6, 0);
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
            return this.get_store().count_elements(CTSlideMasterImpl.TRANSITION$6) != 0;
        }
    }
    
    @Override
    public void setTransition(final CTSlideTransition transition) {
        this.generatedSetterHelperImpl((XmlObject)transition, CTSlideMasterImpl.TRANSITION$6, 0, (short)1);
    }
    
    @Override
    public CTSlideTransition addNewTransition() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSlideTransition target = null;
            target = (CTSlideTransition)this.get_store().add_element_user(CTSlideMasterImpl.TRANSITION$6);
            return target;
        }
    }
    
    @Override
    public void unsetTransition() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSlideMasterImpl.TRANSITION$6, 0);
        }
    }
    
    @Override
    public CTSlideTiming getTiming() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSlideTiming target = null;
            target = (CTSlideTiming)this.get_store().find_element_user(CTSlideMasterImpl.TIMING$8, 0);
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
            return this.get_store().count_elements(CTSlideMasterImpl.TIMING$8) != 0;
        }
    }
    
    @Override
    public void setTiming(final CTSlideTiming timing) {
        this.generatedSetterHelperImpl(timing, CTSlideMasterImpl.TIMING$8, 0, (short)1);
    }
    
    @Override
    public CTSlideTiming addNewTiming() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSlideTiming target = null;
            target = (CTSlideTiming)this.get_store().add_element_user(CTSlideMasterImpl.TIMING$8);
            return target;
        }
    }
    
    @Override
    public void unsetTiming() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSlideMasterImpl.TIMING$8, 0);
        }
    }
    
    @Override
    public CTHeaderFooter getHf() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHeaderFooter target = null;
            target = (CTHeaderFooter)this.get_store().find_element_user(CTSlideMasterImpl.HF$10, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetHf() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSlideMasterImpl.HF$10) != 0;
        }
    }
    
    @Override
    public void setHf(final CTHeaderFooter hf) {
        this.generatedSetterHelperImpl(hf, CTSlideMasterImpl.HF$10, 0, (short)1);
    }
    
    @Override
    public CTHeaderFooter addNewHf() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHeaderFooter target = null;
            target = (CTHeaderFooter)this.get_store().add_element_user(CTSlideMasterImpl.HF$10);
            return target;
        }
    }
    
    @Override
    public void unsetHf() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSlideMasterImpl.HF$10, 0);
        }
    }
    
    @Override
    public CTSlideMasterTextStyles getTxStyles() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSlideMasterTextStyles target = null;
            target = (CTSlideMasterTextStyles)this.get_store().find_element_user(CTSlideMasterImpl.TXSTYLES$12, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTxStyles() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSlideMasterImpl.TXSTYLES$12) != 0;
        }
    }
    
    @Override
    public void setTxStyles(final CTSlideMasterTextStyles txStyles) {
        this.generatedSetterHelperImpl(txStyles, CTSlideMasterImpl.TXSTYLES$12, 0, (short)1);
    }
    
    @Override
    public CTSlideMasterTextStyles addNewTxStyles() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSlideMasterTextStyles target = null;
            target = (CTSlideMasterTextStyles)this.get_store().add_element_user(CTSlideMasterImpl.TXSTYLES$12);
            return target;
        }
    }
    
    @Override
    public void unsetTxStyles() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSlideMasterImpl.TXSTYLES$12, 0);
        }
    }
    
    @Override
    public CTExtensionListModify getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionListModify target = null;
            target = (CTExtensionListModify)this.get_store().find_element_user(CTSlideMasterImpl.EXTLST$14, 0);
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
            return this.get_store().count_elements(CTSlideMasterImpl.EXTLST$14) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionListModify extLst) {
        this.generatedSetterHelperImpl((XmlObject)extLst, CTSlideMasterImpl.EXTLST$14, 0, (short)1);
    }
    
    @Override
    public CTExtensionListModify addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionListModify target = null;
            target = (CTExtensionListModify)this.get_store().add_element_user(CTSlideMasterImpl.EXTLST$14);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSlideMasterImpl.EXTLST$14, 0);
        }
    }
    
    @Override
    public boolean getPreserve() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSlideMasterImpl.PRESERVE$16);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTSlideMasterImpl.PRESERVE$16);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetPreserve() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSlideMasterImpl.PRESERVE$16);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTSlideMasterImpl.PRESERVE$16);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPreserve() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSlideMasterImpl.PRESERVE$16) != null;
        }
    }
    
    @Override
    public void setPreserve(final boolean preserve) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSlideMasterImpl.PRESERVE$16);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSlideMasterImpl.PRESERVE$16);
            }
            target.setBooleanValue(preserve);
        }
    }
    
    @Override
    public void xsetPreserve(final XmlBoolean preserve) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSlideMasterImpl.PRESERVE$16);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTSlideMasterImpl.PRESERVE$16);
            }
            target.set(preserve);
        }
    }
    
    @Override
    public void unsetPreserve() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSlideMasterImpl.PRESERVE$16);
        }
    }
    
    static {
        CSLD$0 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "cSld");
        CLRMAP$2 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "clrMap");
        SLDLAYOUTIDLST$4 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "sldLayoutIdLst");
        TRANSITION$6 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "transition");
        TIMING$8 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "timing");
        HF$10 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "hf");
        TXSTYLES$12 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "txStyles");
        EXTLST$14 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "extLst");
        PRESERVE$16 = new QName("", "preserve");
    }
}
