// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlBoolean;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STCellStyleXfId;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STBorderId;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STFillId;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STFontId;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STNumFmtId;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTExtensionList;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTCellProtection;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTCellAlignment;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTXf;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTXfImpl extends XmlComplexContentImpl implements CTXf
{
    private static final long serialVersionUID = 1L;
    private static final QName ALIGNMENT$0;
    private static final QName PROTECTION$2;
    private static final QName EXTLST$4;
    private static final QName NUMFMTID$6;
    private static final QName FONTID$8;
    private static final QName FILLID$10;
    private static final QName BORDERID$12;
    private static final QName XFID$14;
    private static final QName QUOTEPREFIX$16;
    private static final QName PIVOTBUTTON$18;
    private static final QName APPLYNUMBERFORMAT$20;
    private static final QName APPLYFONT$22;
    private static final QName APPLYFILL$24;
    private static final QName APPLYBORDER$26;
    private static final QName APPLYALIGNMENT$28;
    private static final QName APPLYPROTECTION$30;
    
    public CTXfImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTCellAlignment getAlignment() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCellAlignment target = null;
            target = (CTCellAlignment)this.get_store().find_element_user(CTXfImpl.ALIGNMENT$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetAlignment() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTXfImpl.ALIGNMENT$0) != 0;
        }
    }
    
    @Override
    public void setAlignment(final CTCellAlignment alignment) {
        this.generatedSetterHelperImpl(alignment, CTXfImpl.ALIGNMENT$0, 0, (short)1);
    }
    
    @Override
    public CTCellAlignment addNewAlignment() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCellAlignment target = null;
            target = (CTCellAlignment)this.get_store().add_element_user(CTXfImpl.ALIGNMENT$0);
            return target;
        }
    }
    
    @Override
    public void unsetAlignment() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTXfImpl.ALIGNMENT$0, 0);
        }
    }
    
    @Override
    public CTCellProtection getProtection() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCellProtection target = null;
            target = (CTCellProtection)this.get_store().find_element_user(CTXfImpl.PROTECTION$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetProtection() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTXfImpl.PROTECTION$2) != 0;
        }
    }
    
    @Override
    public void setProtection(final CTCellProtection protection) {
        this.generatedSetterHelperImpl(protection, CTXfImpl.PROTECTION$2, 0, (short)1);
    }
    
    @Override
    public CTCellProtection addNewProtection() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCellProtection target = null;
            target = (CTCellProtection)this.get_store().add_element_user(CTXfImpl.PROTECTION$2);
            return target;
        }
    }
    
    @Override
    public void unsetProtection() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTXfImpl.PROTECTION$2, 0);
        }
    }
    
    @Override
    public CTExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().find_element_user(CTXfImpl.EXTLST$4, 0);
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
            return this.get_store().count_elements(CTXfImpl.EXTLST$4) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionList extLst) {
        this.generatedSetterHelperImpl((XmlObject)extLst, CTXfImpl.EXTLST$4, 0, (short)1);
    }
    
    @Override
    public CTExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().add_element_user(CTXfImpl.EXTLST$4);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTXfImpl.EXTLST$4, 0);
        }
    }
    
    @Override
    public long getNumFmtId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTXfImpl.NUMFMTID$6);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public STNumFmtId xgetNumFmtId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STNumFmtId target = null;
            target = (STNumFmtId)this.get_store().find_attribute_user(CTXfImpl.NUMFMTID$6);
            return target;
        }
    }
    
    @Override
    public boolean isSetNumFmtId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTXfImpl.NUMFMTID$6) != null;
        }
    }
    
    @Override
    public void setNumFmtId(final long numFmtId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTXfImpl.NUMFMTID$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTXfImpl.NUMFMTID$6);
            }
            target.setLongValue(numFmtId);
        }
    }
    
    @Override
    public void xsetNumFmtId(final STNumFmtId numFmtId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STNumFmtId target = null;
            target = (STNumFmtId)this.get_store().find_attribute_user(CTXfImpl.NUMFMTID$6);
            if (target == null) {
                target = (STNumFmtId)this.get_store().add_attribute_user(CTXfImpl.NUMFMTID$6);
            }
            target.set(numFmtId);
        }
    }
    
    @Override
    public void unsetNumFmtId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTXfImpl.NUMFMTID$6);
        }
    }
    
    @Override
    public long getFontId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTXfImpl.FONTID$8);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public STFontId xgetFontId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STFontId target = null;
            target = (STFontId)this.get_store().find_attribute_user(CTXfImpl.FONTID$8);
            return target;
        }
    }
    
    @Override
    public boolean isSetFontId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTXfImpl.FONTID$8) != null;
        }
    }
    
    @Override
    public void setFontId(final long fontId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTXfImpl.FONTID$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTXfImpl.FONTID$8);
            }
            target.setLongValue(fontId);
        }
    }
    
    @Override
    public void xsetFontId(final STFontId fontId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STFontId target = null;
            target = (STFontId)this.get_store().find_attribute_user(CTXfImpl.FONTID$8);
            if (target == null) {
                target = (STFontId)this.get_store().add_attribute_user(CTXfImpl.FONTID$8);
            }
            target.set(fontId);
        }
    }
    
    @Override
    public void unsetFontId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTXfImpl.FONTID$8);
        }
    }
    
    @Override
    public long getFillId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTXfImpl.FILLID$10);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public STFillId xgetFillId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STFillId target = null;
            target = (STFillId)this.get_store().find_attribute_user(CTXfImpl.FILLID$10);
            return target;
        }
    }
    
    @Override
    public boolean isSetFillId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTXfImpl.FILLID$10) != null;
        }
    }
    
    @Override
    public void setFillId(final long fillId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTXfImpl.FILLID$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTXfImpl.FILLID$10);
            }
            target.setLongValue(fillId);
        }
    }
    
    @Override
    public void xsetFillId(final STFillId fillId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STFillId target = null;
            target = (STFillId)this.get_store().find_attribute_user(CTXfImpl.FILLID$10);
            if (target == null) {
                target = (STFillId)this.get_store().add_attribute_user(CTXfImpl.FILLID$10);
            }
            target.set(fillId);
        }
    }
    
    @Override
    public void unsetFillId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTXfImpl.FILLID$10);
        }
    }
    
    @Override
    public long getBorderId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTXfImpl.BORDERID$12);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public STBorderId xgetBorderId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STBorderId target = null;
            target = (STBorderId)this.get_store().find_attribute_user(CTXfImpl.BORDERID$12);
            return target;
        }
    }
    
    @Override
    public boolean isSetBorderId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTXfImpl.BORDERID$12) != null;
        }
    }
    
    @Override
    public void setBorderId(final long borderId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTXfImpl.BORDERID$12);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTXfImpl.BORDERID$12);
            }
            target.setLongValue(borderId);
        }
    }
    
    @Override
    public void xsetBorderId(final STBorderId borderId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STBorderId target = null;
            target = (STBorderId)this.get_store().find_attribute_user(CTXfImpl.BORDERID$12);
            if (target == null) {
                target = (STBorderId)this.get_store().add_attribute_user(CTXfImpl.BORDERID$12);
            }
            target.set(borderId);
        }
    }
    
    @Override
    public void unsetBorderId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTXfImpl.BORDERID$12);
        }
    }
    
    @Override
    public long getXfId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTXfImpl.XFID$14);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public STCellStyleXfId xgetXfId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCellStyleXfId target = null;
            target = (STCellStyleXfId)this.get_store().find_attribute_user(CTXfImpl.XFID$14);
            return target;
        }
    }
    
    @Override
    public boolean isSetXfId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTXfImpl.XFID$14) != null;
        }
    }
    
    @Override
    public void setXfId(final long xfId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTXfImpl.XFID$14);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTXfImpl.XFID$14);
            }
            target.setLongValue(xfId);
        }
    }
    
    @Override
    public void xsetXfId(final STCellStyleXfId xfId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCellStyleXfId target = null;
            target = (STCellStyleXfId)this.get_store().find_attribute_user(CTXfImpl.XFID$14);
            if (target == null) {
                target = (STCellStyleXfId)this.get_store().add_attribute_user(CTXfImpl.XFID$14);
            }
            target.set(xfId);
        }
    }
    
    @Override
    public void unsetXfId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTXfImpl.XFID$14);
        }
    }
    
    @Override
    public boolean getQuotePrefix() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTXfImpl.QUOTEPREFIX$16);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTXfImpl.QUOTEPREFIX$16);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetQuotePrefix() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTXfImpl.QUOTEPREFIX$16);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTXfImpl.QUOTEPREFIX$16);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetQuotePrefix() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTXfImpl.QUOTEPREFIX$16) != null;
        }
    }
    
    @Override
    public void setQuotePrefix(final boolean quotePrefix) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTXfImpl.QUOTEPREFIX$16);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTXfImpl.QUOTEPREFIX$16);
            }
            target.setBooleanValue(quotePrefix);
        }
    }
    
    @Override
    public void xsetQuotePrefix(final XmlBoolean quotePrefix) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTXfImpl.QUOTEPREFIX$16);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTXfImpl.QUOTEPREFIX$16);
            }
            target.set(quotePrefix);
        }
    }
    
    @Override
    public void unsetQuotePrefix() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTXfImpl.QUOTEPREFIX$16);
        }
    }
    
    @Override
    public boolean getPivotButton() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTXfImpl.PIVOTBUTTON$18);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTXfImpl.PIVOTBUTTON$18);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetPivotButton() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTXfImpl.PIVOTBUTTON$18);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTXfImpl.PIVOTBUTTON$18);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPivotButton() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTXfImpl.PIVOTBUTTON$18) != null;
        }
    }
    
    @Override
    public void setPivotButton(final boolean pivotButton) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTXfImpl.PIVOTBUTTON$18);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTXfImpl.PIVOTBUTTON$18);
            }
            target.setBooleanValue(pivotButton);
        }
    }
    
    @Override
    public void xsetPivotButton(final XmlBoolean pivotButton) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTXfImpl.PIVOTBUTTON$18);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTXfImpl.PIVOTBUTTON$18);
            }
            target.set(pivotButton);
        }
    }
    
    @Override
    public void unsetPivotButton() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTXfImpl.PIVOTBUTTON$18);
        }
    }
    
    @Override
    public boolean getApplyNumberFormat() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTXfImpl.APPLYNUMBERFORMAT$20);
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetApplyNumberFormat() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTXfImpl.APPLYNUMBERFORMAT$20);
            return target;
        }
    }
    
    @Override
    public boolean isSetApplyNumberFormat() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTXfImpl.APPLYNUMBERFORMAT$20) != null;
        }
    }
    
    @Override
    public void setApplyNumberFormat(final boolean applyNumberFormat) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTXfImpl.APPLYNUMBERFORMAT$20);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTXfImpl.APPLYNUMBERFORMAT$20);
            }
            target.setBooleanValue(applyNumberFormat);
        }
    }
    
    @Override
    public void xsetApplyNumberFormat(final XmlBoolean applyNumberFormat) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTXfImpl.APPLYNUMBERFORMAT$20);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTXfImpl.APPLYNUMBERFORMAT$20);
            }
            target.set(applyNumberFormat);
        }
    }
    
    @Override
    public void unsetApplyNumberFormat() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTXfImpl.APPLYNUMBERFORMAT$20);
        }
    }
    
    @Override
    public boolean getApplyFont() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTXfImpl.APPLYFONT$22);
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetApplyFont() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTXfImpl.APPLYFONT$22);
            return target;
        }
    }
    
    @Override
    public boolean isSetApplyFont() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTXfImpl.APPLYFONT$22) != null;
        }
    }
    
    @Override
    public void setApplyFont(final boolean applyFont) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTXfImpl.APPLYFONT$22);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTXfImpl.APPLYFONT$22);
            }
            target.setBooleanValue(applyFont);
        }
    }
    
    @Override
    public void xsetApplyFont(final XmlBoolean applyFont) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTXfImpl.APPLYFONT$22);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTXfImpl.APPLYFONT$22);
            }
            target.set(applyFont);
        }
    }
    
    @Override
    public void unsetApplyFont() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTXfImpl.APPLYFONT$22);
        }
    }
    
    @Override
    public boolean getApplyFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTXfImpl.APPLYFILL$24);
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetApplyFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTXfImpl.APPLYFILL$24);
            return target;
        }
    }
    
    @Override
    public boolean isSetApplyFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTXfImpl.APPLYFILL$24) != null;
        }
    }
    
    @Override
    public void setApplyFill(final boolean applyFill) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTXfImpl.APPLYFILL$24);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTXfImpl.APPLYFILL$24);
            }
            target.setBooleanValue(applyFill);
        }
    }
    
    @Override
    public void xsetApplyFill(final XmlBoolean applyFill) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTXfImpl.APPLYFILL$24);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTXfImpl.APPLYFILL$24);
            }
            target.set(applyFill);
        }
    }
    
    @Override
    public void unsetApplyFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTXfImpl.APPLYFILL$24);
        }
    }
    
    @Override
    public boolean getApplyBorder() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTXfImpl.APPLYBORDER$26);
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetApplyBorder() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTXfImpl.APPLYBORDER$26);
            return target;
        }
    }
    
    @Override
    public boolean isSetApplyBorder() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTXfImpl.APPLYBORDER$26) != null;
        }
    }
    
    @Override
    public void setApplyBorder(final boolean applyBorder) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTXfImpl.APPLYBORDER$26);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTXfImpl.APPLYBORDER$26);
            }
            target.setBooleanValue(applyBorder);
        }
    }
    
    @Override
    public void xsetApplyBorder(final XmlBoolean applyBorder) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTXfImpl.APPLYBORDER$26);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTXfImpl.APPLYBORDER$26);
            }
            target.set(applyBorder);
        }
    }
    
    @Override
    public void unsetApplyBorder() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTXfImpl.APPLYBORDER$26);
        }
    }
    
    @Override
    public boolean getApplyAlignment() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTXfImpl.APPLYALIGNMENT$28);
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetApplyAlignment() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTXfImpl.APPLYALIGNMENT$28);
            return target;
        }
    }
    
    @Override
    public boolean isSetApplyAlignment() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTXfImpl.APPLYALIGNMENT$28) != null;
        }
    }
    
    @Override
    public void setApplyAlignment(final boolean applyAlignment) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTXfImpl.APPLYALIGNMENT$28);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTXfImpl.APPLYALIGNMENT$28);
            }
            target.setBooleanValue(applyAlignment);
        }
    }
    
    @Override
    public void xsetApplyAlignment(final XmlBoolean applyAlignment) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTXfImpl.APPLYALIGNMENT$28);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTXfImpl.APPLYALIGNMENT$28);
            }
            target.set(applyAlignment);
        }
    }
    
    @Override
    public void unsetApplyAlignment() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTXfImpl.APPLYALIGNMENT$28);
        }
    }
    
    @Override
    public boolean getApplyProtection() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTXfImpl.APPLYPROTECTION$30);
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetApplyProtection() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTXfImpl.APPLYPROTECTION$30);
            return target;
        }
    }
    
    @Override
    public boolean isSetApplyProtection() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTXfImpl.APPLYPROTECTION$30) != null;
        }
    }
    
    @Override
    public void setApplyProtection(final boolean applyProtection) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTXfImpl.APPLYPROTECTION$30);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTXfImpl.APPLYPROTECTION$30);
            }
            target.setBooleanValue(applyProtection);
        }
    }
    
    @Override
    public void xsetApplyProtection(final XmlBoolean applyProtection) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTXfImpl.APPLYPROTECTION$30);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTXfImpl.APPLYPROTECTION$30);
            }
            target.set(applyProtection);
        }
    }
    
    @Override
    public void unsetApplyProtection() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTXfImpl.APPLYPROTECTION$30);
        }
    }
    
    static {
        ALIGNMENT$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "alignment");
        PROTECTION$2 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "protection");
        EXTLST$4 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "extLst");
        NUMFMTID$6 = new QName("", "numFmtId");
        FONTID$8 = new QName("", "fontId");
        FILLID$10 = new QName("", "fillId");
        BORDERID$12 = new QName("", "borderId");
        XFID$14 = new QName("", "xfId");
        QUOTEPREFIX$16 = new QName("", "quotePrefix");
        PIVOTBUTTON$18 = new QName("", "pivotButton");
        APPLYNUMBERFORMAT$20 = new QName("", "applyNumberFormat");
        APPLYFONT$22 = new QName("", "applyFont");
        APPLYFILL$24 = new QName("", "applyFill");
        APPLYBORDER$26 = new QName("", "applyBorder");
        APPLYALIGNMENT$28 = new QName("", "applyAlignment");
        APPLYPROTECTION$30 = new QName("", "applyProtection");
    }
}
