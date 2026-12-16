// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.presentationml.x2006.main.impl;

import org.apache.xmlbeans.StringEnumAbstractBase;
import org.openxmlformats.schemas.presentationml.x2006.main.STSlideLayoutType;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.presentationml.x2006.main.CTExtensionListModify;
import org.openxmlformats.schemas.presentationml.x2006.main.CTHeaderFooter;
import org.openxmlformats.schemas.presentationml.x2006.main.CTSlideTiming;
import org.openxmlformats.schemas.presentationml.x2006.main.CTSlideTransition;
import org.openxmlformats.schemas.drawingml.x2006.main.CTColorMappingOverride;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.presentationml.x2006.main.CTCommonSlideData;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.presentationml.x2006.main.CTSlideLayout;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTSlideLayoutImpl extends XmlComplexContentImpl implements CTSlideLayout
{
    private static final long serialVersionUID = 1L;
    private static final QName CSLD$0;
    private static final QName CLRMAPOVR$2;
    private static final QName TRANSITION$4;
    private static final QName TIMING$6;
    private static final QName HF$8;
    private static final QName EXTLST$10;
    private static final QName SHOWMASTERSP$12;
    private static final QName SHOWMASTERPHANIM$14;
    private static final QName MATCHINGNAME$16;
    private static final QName TYPE$18;
    private static final QName PRESERVE$20;
    private static final QName USERDRAWN$22;
    
    public CTSlideLayoutImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTCommonSlideData getCSld() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCommonSlideData target = null;
            target = (CTCommonSlideData)this.get_store().find_element_user(CTSlideLayoutImpl.CSLD$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setCSld(final CTCommonSlideData cSld) {
        this.generatedSetterHelperImpl(cSld, CTSlideLayoutImpl.CSLD$0, 0, (short)1);
    }
    
    @Override
    public CTCommonSlideData addNewCSld() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCommonSlideData target = null;
            target = (CTCommonSlideData)this.get_store().add_element_user(CTSlideLayoutImpl.CSLD$0);
            return target;
        }
    }
    
    @Override
    public CTColorMappingOverride getClrMapOvr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColorMappingOverride target = null;
            target = (CTColorMappingOverride)this.get_store().find_element_user(CTSlideLayoutImpl.CLRMAPOVR$2, 0);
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
            return this.get_store().count_elements(CTSlideLayoutImpl.CLRMAPOVR$2) != 0;
        }
    }
    
    @Override
    public void setClrMapOvr(final CTColorMappingOverride clrMapOvr) {
        this.generatedSetterHelperImpl(clrMapOvr, CTSlideLayoutImpl.CLRMAPOVR$2, 0, (short)1);
    }
    
    @Override
    public CTColorMappingOverride addNewClrMapOvr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColorMappingOverride target = null;
            target = (CTColorMappingOverride)this.get_store().add_element_user(CTSlideLayoutImpl.CLRMAPOVR$2);
            return target;
        }
    }
    
    @Override
    public void unsetClrMapOvr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSlideLayoutImpl.CLRMAPOVR$2, 0);
        }
    }
    
    @Override
    public CTSlideTransition getTransition() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSlideTransition target = null;
            target = (CTSlideTransition)this.get_store().find_element_user(CTSlideLayoutImpl.TRANSITION$4, 0);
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
            return this.get_store().count_elements(CTSlideLayoutImpl.TRANSITION$4) != 0;
        }
    }
    
    @Override
    public void setTransition(final CTSlideTransition transition) {
        this.generatedSetterHelperImpl((XmlObject)transition, CTSlideLayoutImpl.TRANSITION$4, 0, (short)1);
    }
    
    @Override
    public CTSlideTransition addNewTransition() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSlideTransition target = null;
            target = (CTSlideTransition)this.get_store().add_element_user(CTSlideLayoutImpl.TRANSITION$4);
            return target;
        }
    }
    
    @Override
    public void unsetTransition() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSlideLayoutImpl.TRANSITION$4, 0);
        }
    }
    
    @Override
    public CTSlideTiming getTiming() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSlideTiming target = null;
            target = (CTSlideTiming)this.get_store().find_element_user(CTSlideLayoutImpl.TIMING$6, 0);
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
            return this.get_store().count_elements(CTSlideLayoutImpl.TIMING$6) != 0;
        }
    }
    
    @Override
    public void setTiming(final CTSlideTiming timing) {
        this.generatedSetterHelperImpl(timing, CTSlideLayoutImpl.TIMING$6, 0, (short)1);
    }
    
    @Override
    public CTSlideTiming addNewTiming() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSlideTiming target = null;
            target = (CTSlideTiming)this.get_store().add_element_user(CTSlideLayoutImpl.TIMING$6);
            return target;
        }
    }
    
    @Override
    public void unsetTiming() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSlideLayoutImpl.TIMING$6, 0);
        }
    }
    
    @Override
    public CTHeaderFooter getHf() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHeaderFooter target = null;
            target = (CTHeaderFooter)this.get_store().find_element_user(CTSlideLayoutImpl.HF$8, 0);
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
            return this.get_store().count_elements(CTSlideLayoutImpl.HF$8) != 0;
        }
    }
    
    @Override
    public void setHf(final CTHeaderFooter hf) {
        this.generatedSetterHelperImpl(hf, CTSlideLayoutImpl.HF$8, 0, (short)1);
    }
    
    @Override
    public CTHeaderFooter addNewHf() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHeaderFooter target = null;
            target = (CTHeaderFooter)this.get_store().add_element_user(CTSlideLayoutImpl.HF$8);
            return target;
        }
    }
    
    @Override
    public void unsetHf() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSlideLayoutImpl.HF$8, 0);
        }
    }
    
    @Override
    public CTExtensionListModify getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionListModify target = null;
            target = (CTExtensionListModify)this.get_store().find_element_user(CTSlideLayoutImpl.EXTLST$10, 0);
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
            return this.get_store().count_elements(CTSlideLayoutImpl.EXTLST$10) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionListModify extLst) {
        this.generatedSetterHelperImpl((XmlObject)extLst, CTSlideLayoutImpl.EXTLST$10, 0, (short)1);
    }
    
    @Override
    public CTExtensionListModify addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionListModify target = null;
            target = (CTExtensionListModify)this.get_store().add_element_user(CTSlideLayoutImpl.EXTLST$10);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSlideLayoutImpl.EXTLST$10, 0);
        }
    }
    
    @Override
    public boolean getShowMasterSp() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSlideLayoutImpl.SHOWMASTERSP$12);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTSlideLayoutImpl.SHOWMASTERSP$12);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetShowMasterSp() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSlideLayoutImpl.SHOWMASTERSP$12);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTSlideLayoutImpl.SHOWMASTERSP$12);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetShowMasterSp() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSlideLayoutImpl.SHOWMASTERSP$12) != null;
        }
    }
    
    @Override
    public void setShowMasterSp(final boolean showMasterSp) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSlideLayoutImpl.SHOWMASTERSP$12);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSlideLayoutImpl.SHOWMASTERSP$12);
            }
            target.setBooleanValue(showMasterSp);
        }
    }
    
    @Override
    public void xsetShowMasterSp(final XmlBoolean showMasterSp) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSlideLayoutImpl.SHOWMASTERSP$12);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTSlideLayoutImpl.SHOWMASTERSP$12);
            }
            target.set(showMasterSp);
        }
    }
    
    @Override
    public void unsetShowMasterSp() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSlideLayoutImpl.SHOWMASTERSP$12);
        }
    }
    
    @Override
    public boolean getShowMasterPhAnim() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSlideLayoutImpl.SHOWMASTERPHANIM$14);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTSlideLayoutImpl.SHOWMASTERPHANIM$14);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetShowMasterPhAnim() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSlideLayoutImpl.SHOWMASTERPHANIM$14);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTSlideLayoutImpl.SHOWMASTERPHANIM$14);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetShowMasterPhAnim() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSlideLayoutImpl.SHOWMASTERPHANIM$14) != null;
        }
    }
    
    @Override
    public void setShowMasterPhAnim(final boolean showMasterPhAnim) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSlideLayoutImpl.SHOWMASTERPHANIM$14);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSlideLayoutImpl.SHOWMASTERPHANIM$14);
            }
            target.setBooleanValue(showMasterPhAnim);
        }
    }
    
    @Override
    public void xsetShowMasterPhAnim(final XmlBoolean showMasterPhAnim) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSlideLayoutImpl.SHOWMASTERPHANIM$14);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTSlideLayoutImpl.SHOWMASTERPHANIM$14);
            }
            target.set(showMasterPhAnim);
        }
    }
    
    @Override
    public void unsetShowMasterPhAnim() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSlideLayoutImpl.SHOWMASTERPHANIM$14);
        }
    }
    
    @Override
    public String getMatchingName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSlideLayoutImpl.MATCHINGNAME$16);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTSlideLayoutImpl.MATCHINGNAME$16);
            }
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetMatchingName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTSlideLayoutImpl.MATCHINGNAME$16);
            if (target == null) {
                target = (XmlString)this.get_default_attribute_value(CTSlideLayoutImpl.MATCHINGNAME$16);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetMatchingName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSlideLayoutImpl.MATCHINGNAME$16) != null;
        }
    }
    
    @Override
    public void setMatchingName(final String matchingName) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSlideLayoutImpl.MATCHINGNAME$16);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSlideLayoutImpl.MATCHINGNAME$16);
            }
            target.setStringValue(matchingName);
        }
    }
    
    @Override
    public void xsetMatchingName(final XmlString matchingName) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTSlideLayoutImpl.MATCHINGNAME$16);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTSlideLayoutImpl.MATCHINGNAME$16);
            }
            target.set(matchingName);
        }
    }
    
    @Override
    public void unsetMatchingName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSlideLayoutImpl.MATCHINGNAME$16);
        }
    }
    
    @Override
    public STSlideLayoutType.Enum getType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSlideLayoutImpl.TYPE$18);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTSlideLayoutImpl.TYPE$18);
            }
            if (target == null) {
                return null;
            }
            return (STSlideLayoutType.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STSlideLayoutType xgetType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STSlideLayoutType target = null;
            target = (STSlideLayoutType)this.get_store().find_attribute_user(CTSlideLayoutImpl.TYPE$18);
            if (target == null) {
                target = (STSlideLayoutType)this.get_default_attribute_value(CTSlideLayoutImpl.TYPE$18);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSlideLayoutImpl.TYPE$18) != null;
        }
    }
    
    @Override
    public void setType(final STSlideLayoutType.Enum type) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSlideLayoutImpl.TYPE$18);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSlideLayoutImpl.TYPE$18);
            }
            target.setEnumValue(type);
        }
    }
    
    @Override
    public void xsetType(final STSlideLayoutType type) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STSlideLayoutType target = null;
            target = (STSlideLayoutType)this.get_store().find_attribute_user(CTSlideLayoutImpl.TYPE$18);
            if (target == null) {
                target = (STSlideLayoutType)this.get_store().add_attribute_user(CTSlideLayoutImpl.TYPE$18);
            }
            target.set(type);
        }
    }
    
    @Override
    public void unsetType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSlideLayoutImpl.TYPE$18);
        }
    }
    
    @Override
    public boolean getPreserve() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSlideLayoutImpl.PRESERVE$20);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTSlideLayoutImpl.PRESERVE$20);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetPreserve() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSlideLayoutImpl.PRESERVE$20);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTSlideLayoutImpl.PRESERVE$20);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPreserve() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSlideLayoutImpl.PRESERVE$20) != null;
        }
    }
    
    @Override
    public void setPreserve(final boolean preserve) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSlideLayoutImpl.PRESERVE$20);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSlideLayoutImpl.PRESERVE$20);
            }
            target.setBooleanValue(preserve);
        }
    }
    
    @Override
    public void xsetPreserve(final XmlBoolean preserve) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSlideLayoutImpl.PRESERVE$20);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTSlideLayoutImpl.PRESERVE$20);
            }
            target.set(preserve);
        }
    }
    
    @Override
    public void unsetPreserve() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSlideLayoutImpl.PRESERVE$20);
        }
    }
    
    @Override
    public boolean getUserDrawn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSlideLayoutImpl.USERDRAWN$22);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTSlideLayoutImpl.USERDRAWN$22);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetUserDrawn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSlideLayoutImpl.USERDRAWN$22);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTSlideLayoutImpl.USERDRAWN$22);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetUserDrawn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSlideLayoutImpl.USERDRAWN$22) != null;
        }
    }
    
    @Override
    public void setUserDrawn(final boolean userDrawn) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSlideLayoutImpl.USERDRAWN$22);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSlideLayoutImpl.USERDRAWN$22);
            }
            target.setBooleanValue(userDrawn);
        }
    }
    
    @Override
    public void xsetUserDrawn(final XmlBoolean userDrawn) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSlideLayoutImpl.USERDRAWN$22);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTSlideLayoutImpl.USERDRAWN$22);
            }
            target.set(userDrawn);
        }
    }
    
    @Override
    public void unsetUserDrawn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSlideLayoutImpl.USERDRAWN$22);
        }
    }
    
    static {
        CSLD$0 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "cSld");
        CLRMAPOVR$2 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "clrMapOvr");
        TRANSITION$4 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "transition");
        TIMING$6 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "timing");
        HF$8 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "hf");
        EXTLST$10 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "extLst");
        SHOWMASTERSP$12 = new QName("", "showMasterSp");
        SHOWMASTERPHANIM$14 = new QName("", "showMasterPhAnim");
        MATCHINGNAME$16 = new QName("", "matchingName");
        TYPE$18 = new QName("", "type");
        PRESERVE$20 = new QName("", "preserve");
        USERDRAWN$22 = new QName("", "userDrawn");
    }
}
