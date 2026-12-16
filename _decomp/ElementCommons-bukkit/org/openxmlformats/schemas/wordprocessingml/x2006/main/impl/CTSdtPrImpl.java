// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTSdtText;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTSdtDropDownList;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTSdtDocPart;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTSdtDate;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTSdtComboBox;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTEmpty;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTUnsignedDecimalNumber;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTDataBinding;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTOnOff;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTPlaceholder;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTLock;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTDecimalNumber;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTString;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTRPr;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTSdtPr;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTSdtPrImpl extends XmlComplexContentImpl implements CTSdtPr
{
    private static final long serialVersionUID = 1L;
    private static final QName RPR$0;
    private static final QName ALIAS$2;
    private static final QName TAG$4;
    private static final QName ID$6;
    private static final QName LOCK$8;
    private static final QName PLACEHOLDER$10;
    private static final QName TEMPORARY$12;
    private static final QName SHOWINGPLCHDR$14;
    private static final QName DATABINDING$16;
    private static final QName LABEL$18;
    private static final QName TABINDEX$20;
    private static final QName EQUATION$22;
    private static final QName COMBOBOX$24;
    private static final QName DATE$26;
    private static final QName DOCPARTOBJ$28;
    private static final QName DOCPARTLIST$30;
    private static final QName DROPDOWNLIST$32;
    private static final QName PICTURE$34;
    private static final QName RICHTEXT$36;
    private static final QName TEXT$38;
    private static final QName CITATION$40;
    private static final QName GROUP$42;
    private static final QName BIBLIOGRAPHY$44;
    
    public CTSdtPrImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTRPr getRPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRPr target = null;
            target = (CTRPr)this.get_store().find_element_user(CTSdtPrImpl.RPR$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetRPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSdtPrImpl.RPR$0) != 0;
        }
    }
    
    @Override
    public void setRPr(final CTRPr rPr) {
        this.generatedSetterHelperImpl(rPr, CTSdtPrImpl.RPR$0, 0, (short)1);
    }
    
    @Override
    public CTRPr addNewRPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRPr target = null;
            target = (CTRPr)this.get_store().add_element_user(CTSdtPrImpl.RPR$0);
            return target;
        }
    }
    
    @Override
    public void unsetRPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSdtPrImpl.RPR$0, 0);
        }
    }
    
    @Override
    public CTString getAlias() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTString target = null;
            target = (CTString)this.get_store().find_element_user(CTSdtPrImpl.ALIAS$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetAlias() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSdtPrImpl.ALIAS$2) != 0;
        }
    }
    
    @Override
    public void setAlias(final CTString alias) {
        this.generatedSetterHelperImpl(alias, CTSdtPrImpl.ALIAS$2, 0, (short)1);
    }
    
    @Override
    public CTString addNewAlias() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTString target = null;
            target = (CTString)this.get_store().add_element_user(CTSdtPrImpl.ALIAS$2);
            return target;
        }
    }
    
    @Override
    public void unsetAlias() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSdtPrImpl.ALIAS$2, 0);
        }
    }
    
    @Override
    public CTString getTag() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTString target = null;
            target = (CTString)this.get_store().find_element_user(CTSdtPrImpl.TAG$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTag() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSdtPrImpl.TAG$4) != 0;
        }
    }
    
    @Override
    public void setTag(final CTString tag) {
        this.generatedSetterHelperImpl(tag, CTSdtPrImpl.TAG$4, 0, (short)1);
    }
    
    @Override
    public CTString addNewTag() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTString target = null;
            target = (CTString)this.get_store().add_element_user(CTSdtPrImpl.TAG$4);
            return target;
        }
    }
    
    @Override
    public void unsetTag() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSdtPrImpl.TAG$4, 0);
        }
    }
    
    @Override
    public CTDecimalNumber getId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDecimalNumber target = null;
            target = (CTDecimalNumber)this.get_store().find_element_user(CTSdtPrImpl.ID$6, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSdtPrImpl.ID$6) != 0;
        }
    }
    
    @Override
    public void setId(final CTDecimalNumber id) {
        this.generatedSetterHelperImpl(id, CTSdtPrImpl.ID$6, 0, (short)1);
    }
    
    @Override
    public CTDecimalNumber addNewId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDecimalNumber target = null;
            target = (CTDecimalNumber)this.get_store().add_element_user(CTSdtPrImpl.ID$6);
            return target;
        }
    }
    
    @Override
    public void unsetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSdtPrImpl.ID$6, 0);
        }
    }
    
    @Override
    public CTLock getLock() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLock target = null;
            target = (CTLock)this.get_store().find_element_user(CTSdtPrImpl.LOCK$8, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetLock() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSdtPrImpl.LOCK$8) != 0;
        }
    }
    
    @Override
    public void setLock(final CTLock lock) {
        this.generatedSetterHelperImpl((XmlObject)lock, CTSdtPrImpl.LOCK$8, 0, (short)1);
    }
    
    @Override
    public CTLock addNewLock() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLock target = null;
            target = (CTLock)this.get_store().add_element_user(CTSdtPrImpl.LOCK$8);
            return target;
        }
    }
    
    @Override
    public void unsetLock() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSdtPrImpl.LOCK$8, 0);
        }
    }
    
    @Override
    public CTPlaceholder getPlaceholder() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPlaceholder target = null;
            target = (CTPlaceholder)this.get_store().find_element_user(CTSdtPrImpl.PLACEHOLDER$10, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPlaceholder() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSdtPrImpl.PLACEHOLDER$10) != 0;
        }
    }
    
    @Override
    public void setPlaceholder(final CTPlaceholder placeholder) {
        this.generatedSetterHelperImpl((XmlObject)placeholder, CTSdtPrImpl.PLACEHOLDER$10, 0, (short)1);
    }
    
    @Override
    public CTPlaceholder addNewPlaceholder() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPlaceholder target = null;
            target = (CTPlaceholder)this.get_store().add_element_user(CTSdtPrImpl.PLACEHOLDER$10);
            return target;
        }
    }
    
    @Override
    public void unsetPlaceholder() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSdtPrImpl.PLACEHOLDER$10, 0);
        }
    }
    
    @Override
    public CTOnOff getTemporary() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTSdtPrImpl.TEMPORARY$12, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTemporary() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSdtPrImpl.TEMPORARY$12) != 0;
        }
    }
    
    @Override
    public void setTemporary(final CTOnOff temporary) {
        this.generatedSetterHelperImpl(temporary, CTSdtPrImpl.TEMPORARY$12, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewTemporary() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTSdtPrImpl.TEMPORARY$12);
            return target;
        }
    }
    
    @Override
    public void unsetTemporary() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSdtPrImpl.TEMPORARY$12, 0);
        }
    }
    
    @Override
    public CTOnOff getShowingPlcHdr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTSdtPrImpl.SHOWINGPLCHDR$14, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetShowingPlcHdr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSdtPrImpl.SHOWINGPLCHDR$14) != 0;
        }
    }
    
    @Override
    public void setShowingPlcHdr(final CTOnOff showingPlcHdr) {
        this.generatedSetterHelperImpl(showingPlcHdr, CTSdtPrImpl.SHOWINGPLCHDR$14, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewShowingPlcHdr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTSdtPrImpl.SHOWINGPLCHDR$14);
            return target;
        }
    }
    
    @Override
    public void unsetShowingPlcHdr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSdtPrImpl.SHOWINGPLCHDR$14, 0);
        }
    }
    
    @Override
    public CTDataBinding getDataBinding() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDataBinding target = null;
            target = (CTDataBinding)this.get_store().find_element_user(CTSdtPrImpl.DATABINDING$16, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDataBinding() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSdtPrImpl.DATABINDING$16) != 0;
        }
    }
    
    @Override
    public void setDataBinding(final CTDataBinding dataBinding) {
        this.generatedSetterHelperImpl((XmlObject)dataBinding, CTSdtPrImpl.DATABINDING$16, 0, (short)1);
    }
    
    @Override
    public CTDataBinding addNewDataBinding() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDataBinding target = null;
            target = (CTDataBinding)this.get_store().add_element_user(CTSdtPrImpl.DATABINDING$16);
            return target;
        }
    }
    
    @Override
    public void unsetDataBinding() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSdtPrImpl.DATABINDING$16, 0);
        }
    }
    
    @Override
    public CTDecimalNumber getLabel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDecimalNumber target = null;
            target = (CTDecimalNumber)this.get_store().find_element_user(CTSdtPrImpl.LABEL$18, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetLabel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSdtPrImpl.LABEL$18) != 0;
        }
    }
    
    @Override
    public void setLabel(final CTDecimalNumber label) {
        this.generatedSetterHelperImpl(label, CTSdtPrImpl.LABEL$18, 0, (short)1);
    }
    
    @Override
    public CTDecimalNumber addNewLabel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDecimalNumber target = null;
            target = (CTDecimalNumber)this.get_store().add_element_user(CTSdtPrImpl.LABEL$18);
            return target;
        }
    }
    
    @Override
    public void unsetLabel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSdtPrImpl.LABEL$18, 0);
        }
    }
    
    @Override
    public CTUnsignedDecimalNumber getTabIndex() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTUnsignedDecimalNumber target = null;
            target = (CTUnsignedDecimalNumber)this.get_store().find_element_user(CTSdtPrImpl.TABINDEX$20, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTabIndex() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSdtPrImpl.TABINDEX$20) != 0;
        }
    }
    
    @Override
    public void setTabIndex(final CTUnsignedDecimalNumber tabIndex) {
        this.generatedSetterHelperImpl((XmlObject)tabIndex, CTSdtPrImpl.TABINDEX$20, 0, (short)1);
    }
    
    @Override
    public CTUnsignedDecimalNumber addNewTabIndex() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTUnsignedDecimalNumber target = null;
            target = (CTUnsignedDecimalNumber)this.get_store().add_element_user(CTSdtPrImpl.TABINDEX$20);
            return target;
        }
    }
    
    @Override
    public void unsetTabIndex() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSdtPrImpl.TABINDEX$20, 0);
        }
    }
    
    @Override
    public CTEmpty getEquation() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmpty target = null;
            target = (CTEmpty)this.get_store().find_element_user(CTSdtPrImpl.EQUATION$22, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetEquation() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSdtPrImpl.EQUATION$22) != 0;
        }
    }
    
    @Override
    public void setEquation(final CTEmpty equation) {
        this.generatedSetterHelperImpl(equation, CTSdtPrImpl.EQUATION$22, 0, (short)1);
    }
    
    @Override
    public CTEmpty addNewEquation() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmpty target = null;
            target = (CTEmpty)this.get_store().add_element_user(CTSdtPrImpl.EQUATION$22);
            return target;
        }
    }
    
    @Override
    public void unsetEquation() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSdtPrImpl.EQUATION$22, 0);
        }
    }
    
    @Override
    public CTSdtComboBox getComboBox() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSdtComboBox target = null;
            target = (CTSdtComboBox)this.get_store().find_element_user(CTSdtPrImpl.COMBOBOX$24, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetComboBox() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSdtPrImpl.COMBOBOX$24) != 0;
        }
    }
    
    @Override
    public void setComboBox(final CTSdtComboBox comboBox) {
        this.generatedSetterHelperImpl((XmlObject)comboBox, CTSdtPrImpl.COMBOBOX$24, 0, (short)1);
    }
    
    @Override
    public CTSdtComboBox addNewComboBox() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSdtComboBox target = null;
            target = (CTSdtComboBox)this.get_store().add_element_user(CTSdtPrImpl.COMBOBOX$24);
            return target;
        }
    }
    
    @Override
    public void unsetComboBox() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSdtPrImpl.COMBOBOX$24, 0);
        }
    }
    
    @Override
    public CTSdtDate getDate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSdtDate target = null;
            target = (CTSdtDate)this.get_store().find_element_user(CTSdtPrImpl.DATE$26, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSdtPrImpl.DATE$26) != 0;
        }
    }
    
    @Override
    public void setDate(final CTSdtDate date) {
        this.generatedSetterHelperImpl((XmlObject)date, CTSdtPrImpl.DATE$26, 0, (short)1);
    }
    
    @Override
    public CTSdtDate addNewDate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSdtDate target = null;
            target = (CTSdtDate)this.get_store().add_element_user(CTSdtPrImpl.DATE$26);
            return target;
        }
    }
    
    @Override
    public void unsetDate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSdtPrImpl.DATE$26, 0);
        }
    }
    
    @Override
    public CTSdtDocPart getDocPartObj() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSdtDocPart target = null;
            target = (CTSdtDocPart)this.get_store().find_element_user(CTSdtPrImpl.DOCPARTOBJ$28, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDocPartObj() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSdtPrImpl.DOCPARTOBJ$28) != 0;
        }
    }
    
    @Override
    public void setDocPartObj(final CTSdtDocPart docPartObj) {
        this.generatedSetterHelperImpl(docPartObj, CTSdtPrImpl.DOCPARTOBJ$28, 0, (short)1);
    }
    
    @Override
    public CTSdtDocPart addNewDocPartObj() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSdtDocPart target = null;
            target = (CTSdtDocPart)this.get_store().add_element_user(CTSdtPrImpl.DOCPARTOBJ$28);
            return target;
        }
    }
    
    @Override
    public void unsetDocPartObj() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSdtPrImpl.DOCPARTOBJ$28, 0);
        }
    }
    
    @Override
    public CTSdtDocPart getDocPartList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSdtDocPart target = null;
            target = (CTSdtDocPart)this.get_store().find_element_user(CTSdtPrImpl.DOCPARTLIST$30, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDocPartList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSdtPrImpl.DOCPARTLIST$30) != 0;
        }
    }
    
    @Override
    public void setDocPartList(final CTSdtDocPart docPartList) {
        this.generatedSetterHelperImpl(docPartList, CTSdtPrImpl.DOCPARTLIST$30, 0, (short)1);
    }
    
    @Override
    public CTSdtDocPart addNewDocPartList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSdtDocPart target = null;
            target = (CTSdtDocPart)this.get_store().add_element_user(CTSdtPrImpl.DOCPARTLIST$30);
            return target;
        }
    }
    
    @Override
    public void unsetDocPartList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSdtPrImpl.DOCPARTLIST$30, 0);
        }
    }
    
    @Override
    public CTSdtDropDownList getDropDownList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSdtDropDownList target = null;
            target = (CTSdtDropDownList)this.get_store().find_element_user(CTSdtPrImpl.DROPDOWNLIST$32, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDropDownList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSdtPrImpl.DROPDOWNLIST$32) != 0;
        }
    }
    
    @Override
    public void setDropDownList(final CTSdtDropDownList dropDownList) {
        this.generatedSetterHelperImpl((XmlObject)dropDownList, CTSdtPrImpl.DROPDOWNLIST$32, 0, (short)1);
    }
    
    @Override
    public CTSdtDropDownList addNewDropDownList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSdtDropDownList target = null;
            target = (CTSdtDropDownList)this.get_store().add_element_user(CTSdtPrImpl.DROPDOWNLIST$32);
            return target;
        }
    }
    
    @Override
    public void unsetDropDownList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSdtPrImpl.DROPDOWNLIST$32, 0);
        }
    }
    
    @Override
    public CTEmpty getPicture() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmpty target = null;
            target = (CTEmpty)this.get_store().find_element_user(CTSdtPrImpl.PICTURE$34, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPicture() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSdtPrImpl.PICTURE$34) != 0;
        }
    }
    
    @Override
    public void setPicture(final CTEmpty picture) {
        this.generatedSetterHelperImpl(picture, CTSdtPrImpl.PICTURE$34, 0, (short)1);
    }
    
    @Override
    public CTEmpty addNewPicture() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmpty target = null;
            target = (CTEmpty)this.get_store().add_element_user(CTSdtPrImpl.PICTURE$34);
            return target;
        }
    }
    
    @Override
    public void unsetPicture() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSdtPrImpl.PICTURE$34, 0);
        }
    }
    
    @Override
    public CTEmpty getRichText() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmpty target = null;
            target = (CTEmpty)this.get_store().find_element_user(CTSdtPrImpl.RICHTEXT$36, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetRichText() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSdtPrImpl.RICHTEXT$36) != 0;
        }
    }
    
    @Override
    public void setRichText(final CTEmpty richText) {
        this.generatedSetterHelperImpl(richText, CTSdtPrImpl.RICHTEXT$36, 0, (short)1);
    }
    
    @Override
    public CTEmpty addNewRichText() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmpty target = null;
            target = (CTEmpty)this.get_store().add_element_user(CTSdtPrImpl.RICHTEXT$36);
            return target;
        }
    }
    
    @Override
    public void unsetRichText() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSdtPrImpl.RICHTEXT$36, 0);
        }
    }
    
    @Override
    public CTSdtText getText() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSdtText target = null;
            target = (CTSdtText)this.get_store().find_element_user(CTSdtPrImpl.TEXT$38, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetText() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSdtPrImpl.TEXT$38) != 0;
        }
    }
    
    @Override
    public void setText(final CTSdtText text) {
        this.generatedSetterHelperImpl((XmlObject)text, CTSdtPrImpl.TEXT$38, 0, (short)1);
    }
    
    @Override
    public CTSdtText addNewText() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSdtText target = null;
            target = (CTSdtText)this.get_store().add_element_user(CTSdtPrImpl.TEXT$38);
            return target;
        }
    }
    
    @Override
    public void unsetText() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSdtPrImpl.TEXT$38, 0);
        }
    }
    
    @Override
    public CTEmpty getCitation() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmpty target = null;
            target = (CTEmpty)this.get_store().find_element_user(CTSdtPrImpl.CITATION$40, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetCitation() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSdtPrImpl.CITATION$40) != 0;
        }
    }
    
    @Override
    public void setCitation(final CTEmpty citation) {
        this.generatedSetterHelperImpl(citation, CTSdtPrImpl.CITATION$40, 0, (short)1);
    }
    
    @Override
    public CTEmpty addNewCitation() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmpty target = null;
            target = (CTEmpty)this.get_store().add_element_user(CTSdtPrImpl.CITATION$40);
            return target;
        }
    }
    
    @Override
    public void unsetCitation() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSdtPrImpl.CITATION$40, 0);
        }
    }
    
    @Override
    public CTEmpty getGroup() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmpty target = null;
            target = (CTEmpty)this.get_store().find_element_user(CTSdtPrImpl.GROUP$42, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetGroup() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSdtPrImpl.GROUP$42) != 0;
        }
    }
    
    @Override
    public void setGroup(final CTEmpty group) {
        this.generatedSetterHelperImpl(group, CTSdtPrImpl.GROUP$42, 0, (short)1);
    }
    
    @Override
    public CTEmpty addNewGroup() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmpty target = null;
            target = (CTEmpty)this.get_store().add_element_user(CTSdtPrImpl.GROUP$42);
            return target;
        }
    }
    
    @Override
    public void unsetGroup() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSdtPrImpl.GROUP$42, 0);
        }
    }
    
    @Override
    public CTEmpty getBibliography() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmpty target = null;
            target = (CTEmpty)this.get_store().find_element_user(CTSdtPrImpl.BIBLIOGRAPHY$44, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetBibliography() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSdtPrImpl.BIBLIOGRAPHY$44) != 0;
        }
    }
    
    @Override
    public void setBibliography(final CTEmpty bibliography) {
        this.generatedSetterHelperImpl(bibliography, CTSdtPrImpl.BIBLIOGRAPHY$44, 0, (short)1);
    }
    
    @Override
    public CTEmpty addNewBibliography() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmpty target = null;
            target = (CTEmpty)this.get_store().add_element_user(CTSdtPrImpl.BIBLIOGRAPHY$44);
            return target;
        }
    }
    
    @Override
    public void unsetBibliography() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSdtPrImpl.BIBLIOGRAPHY$44, 0);
        }
    }
    
    static {
        RPR$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "rPr");
        ALIAS$2 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "alias");
        TAG$4 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "tag");
        ID$6 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "id");
        LOCK$8 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "lock");
        PLACEHOLDER$10 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "placeholder");
        TEMPORARY$12 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "temporary");
        SHOWINGPLCHDR$14 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "showingPlcHdr");
        DATABINDING$16 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "dataBinding");
        LABEL$18 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "label");
        TABINDEX$20 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "tabIndex");
        EQUATION$22 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "equation");
        COMBOBOX$24 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "comboBox");
        DATE$26 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "date");
        DOCPARTOBJ$28 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "docPartObj");
        DOCPARTLIST$30 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "docPartList");
        DROPDOWNLIST$32 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "dropDownList");
        PICTURE$34 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "picture");
        RICHTEXT$36 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "richText");
        TEXT$38 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "text");
        CITATION$40 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "citation");
        GROUP$42 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "group");
        BIBLIOGRAPHY$44 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "bibliography");
    }
}
