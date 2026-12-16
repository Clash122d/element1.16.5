// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlString;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STRef;
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTPageSetUpPr;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTOutlinePr;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTColor;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTSheetPr;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTSheetPrImpl extends XmlComplexContentImpl implements CTSheetPr
{
    private static final long serialVersionUID = 1L;
    private static final QName TABCOLOR$0;
    private static final QName OUTLINEPR$2;
    private static final QName PAGESETUPPR$4;
    private static final QName SYNCHORIZONTAL$6;
    private static final QName SYNCVERTICAL$8;
    private static final QName SYNCREF$10;
    private static final QName TRANSITIONEVALUATION$12;
    private static final QName TRANSITIONENTRY$14;
    private static final QName PUBLISHED$16;
    private static final QName CODENAME$18;
    private static final QName FILTERMODE$20;
    private static final QName ENABLEFORMATCONDITIONSCALCULATION$22;
    
    public CTSheetPrImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTColor getTabColor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColor target = null;
            target = (CTColor)this.get_store().find_element_user(CTSheetPrImpl.TABCOLOR$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTabColor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSheetPrImpl.TABCOLOR$0) != 0;
        }
    }
    
    @Override
    public void setTabColor(final CTColor tabColor) {
        this.generatedSetterHelperImpl(tabColor, CTSheetPrImpl.TABCOLOR$0, 0, (short)1);
    }
    
    @Override
    public CTColor addNewTabColor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColor target = null;
            target = (CTColor)this.get_store().add_element_user(CTSheetPrImpl.TABCOLOR$0);
            return target;
        }
    }
    
    @Override
    public void unsetTabColor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSheetPrImpl.TABCOLOR$0, 0);
        }
    }
    
    @Override
    public CTOutlinePr getOutlinePr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOutlinePr target = null;
            target = (CTOutlinePr)this.get_store().find_element_user(CTSheetPrImpl.OUTLINEPR$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetOutlinePr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSheetPrImpl.OUTLINEPR$2) != 0;
        }
    }
    
    @Override
    public void setOutlinePr(final CTOutlinePr outlinePr) {
        this.generatedSetterHelperImpl(outlinePr, CTSheetPrImpl.OUTLINEPR$2, 0, (short)1);
    }
    
    @Override
    public CTOutlinePr addNewOutlinePr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOutlinePr target = null;
            target = (CTOutlinePr)this.get_store().add_element_user(CTSheetPrImpl.OUTLINEPR$2);
            return target;
        }
    }
    
    @Override
    public void unsetOutlinePr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSheetPrImpl.OUTLINEPR$2, 0);
        }
    }
    
    @Override
    public CTPageSetUpPr getPageSetUpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPageSetUpPr target = null;
            target = (CTPageSetUpPr)this.get_store().find_element_user(CTSheetPrImpl.PAGESETUPPR$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPageSetUpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSheetPrImpl.PAGESETUPPR$4) != 0;
        }
    }
    
    @Override
    public void setPageSetUpPr(final CTPageSetUpPr pageSetUpPr) {
        this.generatedSetterHelperImpl(pageSetUpPr, CTSheetPrImpl.PAGESETUPPR$4, 0, (short)1);
    }
    
    @Override
    public CTPageSetUpPr addNewPageSetUpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPageSetUpPr target = null;
            target = (CTPageSetUpPr)this.get_store().add_element_user(CTSheetPrImpl.PAGESETUPPR$4);
            return target;
        }
    }
    
    @Override
    public void unsetPageSetUpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSheetPrImpl.PAGESETUPPR$4, 0);
        }
    }
    
    @Override
    public boolean getSyncHorizontal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetPrImpl.SYNCHORIZONTAL$6);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTSheetPrImpl.SYNCHORIZONTAL$6);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetSyncHorizontal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSheetPrImpl.SYNCHORIZONTAL$6);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTSheetPrImpl.SYNCHORIZONTAL$6);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSyncHorizontal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSheetPrImpl.SYNCHORIZONTAL$6) != null;
        }
    }
    
    @Override
    public void setSyncHorizontal(final boolean syncHorizontal) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetPrImpl.SYNCHORIZONTAL$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSheetPrImpl.SYNCHORIZONTAL$6);
            }
            target.setBooleanValue(syncHorizontal);
        }
    }
    
    @Override
    public void xsetSyncHorizontal(final XmlBoolean syncHorizontal) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSheetPrImpl.SYNCHORIZONTAL$6);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTSheetPrImpl.SYNCHORIZONTAL$6);
            }
            target.set(syncHorizontal);
        }
    }
    
    @Override
    public void unsetSyncHorizontal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSheetPrImpl.SYNCHORIZONTAL$6);
        }
    }
    
    @Override
    public boolean getSyncVertical() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetPrImpl.SYNCVERTICAL$8);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTSheetPrImpl.SYNCVERTICAL$8);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetSyncVertical() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSheetPrImpl.SYNCVERTICAL$8);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTSheetPrImpl.SYNCVERTICAL$8);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSyncVertical() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSheetPrImpl.SYNCVERTICAL$8) != null;
        }
    }
    
    @Override
    public void setSyncVertical(final boolean syncVertical) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetPrImpl.SYNCVERTICAL$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSheetPrImpl.SYNCVERTICAL$8);
            }
            target.setBooleanValue(syncVertical);
        }
    }
    
    @Override
    public void xsetSyncVertical(final XmlBoolean syncVertical) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSheetPrImpl.SYNCVERTICAL$8);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTSheetPrImpl.SYNCVERTICAL$8);
            }
            target.set(syncVertical);
        }
    }
    
    @Override
    public void unsetSyncVertical() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSheetPrImpl.SYNCVERTICAL$8);
        }
    }
    
    @Override
    public String getSyncRef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetPrImpl.SYNCREF$10);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STRef xgetSyncRef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STRef target = null;
            target = (STRef)this.get_store().find_attribute_user(CTSheetPrImpl.SYNCREF$10);
            return target;
        }
    }
    
    @Override
    public boolean isSetSyncRef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSheetPrImpl.SYNCREF$10) != null;
        }
    }
    
    @Override
    public void setSyncRef(final String syncRef) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetPrImpl.SYNCREF$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSheetPrImpl.SYNCREF$10);
            }
            target.setStringValue(syncRef);
        }
    }
    
    @Override
    public void xsetSyncRef(final STRef syncRef) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STRef target = null;
            target = (STRef)this.get_store().find_attribute_user(CTSheetPrImpl.SYNCREF$10);
            if (target == null) {
                target = (STRef)this.get_store().add_attribute_user(CTSheetPrImpl.SYNCREF$10);
            }
            target.set(syncRef);
        }
    }
    
    @Override
    public void unsetSyncRef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSheetPrImpl.SYNCREF$10);
        }
    }
    
    @Override
    public boolean getTransitionEvaluation() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetPrImpl.TRANSITIONEVALUATION$12);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTSheetPrImpl.TRANSITIONEVALUATION$12);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetTransitionEvaluation() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSheetPrImpl.TRANSITIONEVALUATION$12);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTSheetPrImpl.TRANSITIONEVALUATION$12);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTransitionEvaluation() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSheetPrImpl.TRANSITIONEVALUATION$12) != null;
        }
    }
    
    @Override
    public void setTransitionEvaluation(final boolean transitionEvaluation) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetPrImpl.TRANSITIONEVALUATION$12);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSheetPrImpl.TRANSITIONEVALUATION$12);
            }
            target.setBooleanValue(transitionEvaluation);
        }
    }
    
    @Override
    public void xsetTransitionEvaluation(final XmlBoolean transitionEvaluation) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSheetPrImpl.TRANSITIONEVALUATION$12);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTSheetPrImpl.TRANSITIONEVALUATION$12);
            }
            target.set(transitionEvaluation);
        }
    }
    
    @Override
    public void unsetTransitionEvaluation() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSheetPrImpl.TRANSITIONEVALUATION$12);
        }
    }
    
    @Override
    public boolean getTransitionEntry() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetPrImpl.TRANSITIONENTRY$14);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTSheetPrImpl.TRANSITIONENTRY$14);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetTransitionEntry() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSheetPrImpl.TRANSITIONENTRY$14);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTSheetPrImpl.TRANSITIONENTRY$14);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTransitionEntry() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSheetPrImpl.TRANSITIONENTRY$14) != null;
        }
    }
    
    @Override
    public void setTransitionEntry(final boolean transitionEntry) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetPrImpl.TRANSITIONENTRY$14);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSheetPrImpl.TRANSITIONENTRY$14);
            }
            target.setBooleanValue(transitionEntry);
        }
    }
    
    @Override
    public void xsetTransitionEntry(final XmlBoolean transitionEntry) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSheetPrImpl.TRANSITIONENTRY$14);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTSheetPrImpl.TRANSITIONENTRY$14);
            }
            target.set(transitionEntry);
        }
    }
    
    @Override
    public void unsetTransitionEntry() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSheetPrImpl.TRANSITIONENTRY$14);
        }
    }
    
    @Override
    public boolean getPublished() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetPrImpl.PUBLISHED$16);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTSheetPrImpl.PUBLISHED$16);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetPublished() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSheetPrImpl.PUBLISHED$16);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTSheetPrImpl.PUBLISHED$16);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPublished() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSheetPrImpl.PUBLISHED$16) != null;
        }
    }
    
    @Override
    public void setPublished(final boolean published) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetPrImpl.PUBLISHED$16);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSheetPrImpl.PUBLISHED$16);
            }
            target.setBooleanValue(published);
        }
    }
    
    @Override
    public void xsetPublished(final XmlBoolean published) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSheetPrImpl.PUBLISHED$16);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTSheetPrImpl.PUBLISHED$16);
            }
            target.set(published);
        }
    }
    
    @Override
    public void unsetPublished() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSheetPrImpl.PUBLISHED$16);
        }
    }
    
    @Override
    public String getCodeName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetPrImpl.CODENAME$18);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetCodeName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTSheetPrImpl.CODENAME$18);
            return target;
        }
    }
    
    @Override
    public boolean isSetCodeName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSheetPrImpl.CODENAME$18) != null;
        }
    }
    
    @Override
    public void setCodeName(final String codeName) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetPrImpl.CODENAME$18);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSheetPrImpl.CODENAME$18);
            }
            target.setStringValue(codeName);
        }
    }
    
    @Override
    public void xsetCodeName(final XmlString codeName) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTSheetPrImpl.CODENAME$18);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTSheetPrImpl.CODENAME$18);
            }
            target.set(codeName);
        }
    }
    
    @Override
    public void unsetCodeName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSheetPrImpl.CODENAME$18);
        }
    }
    
    @Override
    public boolean getFilterMode() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetPrImpl.FILTERMODE$20);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTSheetPrImpl.FILTERMODE$20);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetFilterMode() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSheetPrImpl.FILTERMODE$20);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTSheetPrImpl.FILTERMODE$20);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetFilterMode() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSheetPrImpl.FILTERMODE$20) != null;
        }
    }
    
    @Override
    public void setFilterMode(final boolean filterMode) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetPrImpl.FILTERMODE$20);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSheetPrImpl.FILTERMODE$20);
            }
            target.setBooleanValue(filterMode);
        }
    }
    
    @Override
    public void xsetFilterMode(final XmlBoolean filterMode) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSheetPrImpl.FILTERMODE$20);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTSheetPrImpl.FILTERMODE$20);
            }
            target.set(filterMode);
        }
    }
    
    @Override
    public void unsetFilterMode() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSheetPrImpl.FILTERMODE$20);
        }
    }
    
    @Override
    public boolean getEnableFormatConditionsCalculation() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetPrImpl.ENABLEFORMATCONDITIONSCALCULATION$22);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTSheetPrImpl.ENABLEFORMATCONDITIONSCALCULATION$22);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetEnableFormatConditionsCalculation() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSheetPrImpl.ENABLEFORMATCONDITIONSCALCULATION$22);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTSheetPrImpl.ENABLEFORMATCONDITIONSCALCULATION$22);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetEnableFormatConditionsCalculation() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSheetPrImpl.ENABLEFORMATCONDITIONSCALCULATION$22) != null;
        }
    }
    
    @Override
    public void setEnableFormatConditionsCalculation(final boolean enableFormatConditionsCalculation) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetPrImpl.ENABLEFORMATCONDITIONSCALCULATION$22);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSheetPrImpl.ENABLEFORMATCONDITIONSCALCULATION$22);
            }
            target.setBooleanValue(enableFormatConditionsCalculation);
        }
    }
    
    @Override
    public void xsetEnableFormatConditionsCalculation(final XmlBoolean enableFormatConditionsCalculation) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSheetPrImpl.ENABLEFORMATCONDITIONSCALCULATION$22);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTSheetPrImpl.ENABLEFORMATCONDITIONSCALCULATION$22);
            }
            target.set(enableFormatConditionsCalculation);
        }
    }
    
    @Override
    public void unsetEnableFormatConditionsCalculation() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSheetPrImpl.ENABLEFORMATCONDITIONSCALCULATION$22);
        }
    }
    
    static {
        TABCOLOR$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "tabColor");
        OUTLINEPR$2 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "outlinePr");
        PAGESETUPPR$4 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "pageSetUpPr");
        SYNCHORIZONTAL$6 = new QName("", "syncHorizontal");
        SYNCVERTICAL$8 = new QName("", "syncVertical");
        SYNCREF$10 = new QName("", "syncRef");
        TRANSITIONEVALUATION$12 = new QName("", "transitionEvaluation");
        TRANSITIONENTRY$14 = new QName("", "transitionEntry");
        PUBLISHED$16 = new QName("", "published");
        CODENAME$18 = new QName("", "codeName");
        FILTERMODE$20 = new QName("", "filterMode");
        ENABLEFORMATCONDITIONSCALCULATION$22 = new QName("", "enableFormatConditionsCalculation");
    }
}
