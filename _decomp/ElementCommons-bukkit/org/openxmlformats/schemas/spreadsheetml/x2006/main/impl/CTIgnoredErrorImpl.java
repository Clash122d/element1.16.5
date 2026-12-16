// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STSqref;
import org.apache.xmlbeans.SimpleValue;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTIgnoredError;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTIgnoredErrorImpl extends XmlComplexContentImpl implements CTIgnoredError
{
    private static final long serialVersionUID = 1L;
    private static final QName SQREF$0;
    private static final QName EVALERROR$2;
    private static final QName TWODIGITTEXTYEAR$4;
    private static final QName NUMBERSTOREDASTEXT$6;
    private static final QName FORMULA$8;
    private static final QName FORMULARANGE$10;
    private static final QName UNLOCKEDFORMULA$12;
    private static final QName EMPTYCELLREFERENCE$14;
    private static final QName LISTDATAVALIDATION$16;
    private static final QName CALCULATEDCOLUMN$18;
    
    public CTIgnoredErrorImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List getSqref() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTIgnoredErrorImpl.SQREF$0);
            if (target == null) {
                return null;
            }
            return target.getListValue();
        }
    }
    
    @Override
    public STSqref xgetSqref() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STSqref target = null;
            target = (STSqref)this.get_store().find_attribute_user(CTIgnoredErrorImpl.SQREF$0);
            return target;
        }
    }
    
    @Override
    public void setSqref(final List sqref) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTIgnoredErrorImpl.SQREF$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTIgnoredErrorImpl.SQREF$0);
            }
            target.setListValue(sqref);
        }
    }
    
    @Override
    public void xsetSqref(final STSqref sqref) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STSqref target = null;
            target = (STSqref)this.get_store().find_attribute_user(CTIgnoredErrorImpl.SQREF$0);
            if (target == null) {
                target = (STSqref)this.get_store().add_attribute_user(CTIgnoredErrorImpl.SQREF$0);
            }
            target.set(sqref);
        }
    }
    
    @Override
    public boolean getEvalError() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTIgnoredErrorImpl.EVALERROR$2);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTIgnoredErrorImpl.EVALERROR$2);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetEvalError() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTIgnoredErrorImpl.EVALERROR$2);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTIgnoredErrorImpl.EVALERROR$2);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetEvalError() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTIgnoredErrorImpl.EVALERROR$2) != null;
        }
    }
    
    @Override
    public void setEvalError(final boolean evalError) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTIgnoredErrorImpl.EVALERROR$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTIgnoredErrorImpl.EVALERROR$2);
            }
            target.setBooleanValue(evalError);
        }
    }
    
    @Override
    public void xsetEvalError(final XmlBoolean evalError) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTIgnoredErrorImpl.EVALERROR$2);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTIgnoredErrorImpl.EVALERROR$2);
            }
            target.set(evalError);
        }
    }
    
    @Override
    public void unsetEvalError() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTIgnoredErrorImpl.EVALERROR$2);
        }
    }
    
    @Override
    public boolean getTwoDigitTextYear() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTIgnoredErrorImpl.TWODIGITTEXTYEAR$4);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTIgnoredErrorImpl.TWODIGITTEXTYEAR$4);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetTwoDigitTextYear() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTIgnoredErrorImpl.TWODIGITTEXTYEAR$4);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTIgnoredErrorImpl.TWODIGITTEXTYEAR$4);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTwoDigitTextYear() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTIgnoredErrorImpl.TWODIGITTEXTYEAR$4) != null;
        }
    }
    
    @Override
    public void setTwoDigitTextYear(final boolean twoDigitTextYear) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTIgnoredErrorImpl.TWODIGITTEXTYEAR$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTIgnoredErrorImpl.TWODIGITTEXTYEAR$4);
            }
            target.setBooleanValue(twoDigitTextYear);
        }
    }
    
    @Override
    public void xsetTwoDigitTextYear(final XmlBoolean twoDigitTextYear) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTIgnoredErrorImpl.TWODIGITTEXTYEAR$4);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTIgnoredErrorImpl.TWODIGITTEXTYEAR$4);
            }
            target.set(twoDigitTextYear);
        }
    }
    
    @Override
    public void unsetTwoDigitTextYear() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTIgnoredErrorImpl.TWODIGITTEXTYEAR$4);
        }
    }
    
    @Override
    public boolean getNumberStoredAsText() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTIgnoredErrorImpl.NUMBERSTOREDASTEXT$6);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTIgnoredErrorImpl.NUMBERSTOREDASTEXT$6);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetNumberStoredAsText() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTIgnoredErrorImpl.NUMBERSTOREDASTEXT$6);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTIgnoredErrorImpl.NUMBERSTOREDASTEXT$6);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetNumberStoredAsText() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTIgnoredErrorImpl.NUMBERSTOREDASTEXT$6) != null;
        }
    }
    
    @Override
    public void setNumberStoredAsText(final boolean numberStoredAsText) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTIgnoredErrorImpl.NUMBERSTOREDASTEXT$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTIgnoredErrorImpl.NUMBERSTOREDASTEXT$6);
            }
            target.setBooleanValue(numberStoredAsText);
        }
    }
    
    @Override
    public void xsetNumberStoredAsText(final XmlBoolean numberStoredAsText) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTIgnoredErrorImpl.NUMBERSTOREDASTEXT$6);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTIgnoredErrorImpl.NUMBERSTOREDASTEXT$6);
            }
            target.set(numberStoredAsText);
        }
    }
    
    @Override
    public void unsetNumberStoredAsText() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTIgnoredErrorImpl.NUMBERSTOREDASTEXT$6);
        }
    }
    
    @Override
    public boolean getFormula() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTIgnoredErrorImpl.FORMULA$8);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTIgnoredErrorImpl.FORMULA$8);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetFormula() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTIgnoredErrorImpl.FORMULA$8);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTIgnoredErrorImpl.FORMULA$8);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetFormula() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTIgnoredErrorImpl.FORMULA$8) != null;
        }
    }
    
    @Override
    public void setFormula(final boolean formula) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTIgnoredErrorImpl.FORMULA$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTIgnoredErrorImpl.FORMULA$8);
            }
            target.setBooleanValue(formula);
        }
    }
    
    @Override
    public void xsetFormula(final XmlBoolean formula) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTIgnoredErrorImpl.FORMULA$8);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTIgnoredErrorImpl.FORMULA$8);
            }
            target.set(formula);
        }
    }
    
    @Override
    public void unsetFormula() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTIgnoredErrorImpl.FORMULA$8);
        }
    }
    
    @Override
    public boolean getFormulaRange() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTIgnoredErrorImpl.FORMULARANGE$10);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTIgnoredErrorImpl.FORMULARANGE$10);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetFormulaRange() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTIgnoredErrorImpl.FORMULARANGE$10);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTIgnoredErrorImpl.FORMULARANGE$10);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetFormulaRange() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTIgnoredErrorImpl.FORMULARANGE$10) != null;
        }
    }
    
    @Override
    public void setFormulaRange(final boolean formulaRange) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTIgnoredErrorImpl.FORMULARANGE$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTIgnoredErrorImpl.FORMULARANGE$10);
            }
            target.setBooleanValue(formulaRange);
        }
    }
    
    @Override
    public void xsetFormulaRange(final XmlBoolean formulaRange) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTIgnoredErrorImpl.FORMULARANGE$10);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTIgnoredErrorImpl.FORMULARANGE$10);
            }
            target.set(formulaRange);
        }
    }
    
    @Override
    public void unsetFormulaRange() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTIgnoredErrorImpl.FORMULARANGE$10);
        }
    }
    
    @Override
    public boolean getUnlockedFormula() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTIgnoredErrorImpl.UNLOCKEDFORMULA$12);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTIgnoredErrorImpl.UNLOCKEDFORMULA$12);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetUnlockedFormula() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTIgnoredErrorImpl.UNLOCKEDFORMULA$12);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTIgnoredErrorImpl.UNLOCKEDFORMULA$12);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetUnlockedFormula() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTIgnoredErrorImpl.UNLOCKEDFORMULA$12) != null;
        }
    }
    
    @Override
    public void setUnlockedFormula(final boolean unlockedFormula) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTIgnoredErrorImpl.UNLOCKEDFORMULA$12);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTIgnoredErrorImpl.UNLOCKEDFORMULA$12);
            }
            target.setBooleanValue(unlockedFormula);
        }
    }
    
    @Override
    public void xsetUnlockedFormula(final XmlBoolean unlockedFormula) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTIgnoredErrorImpl.UNLOCKEDFORMULA$12);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTIgnoredErrorImpl.UNLOCKEDFORMULA$12);
            }
            target.set(unlockedFormula);
        }
    }
    
    @Override
    public void unsetUnlockedFormula() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTIgnoredErrorImpl.UNLOCKEDFORMULA$12);
        }
    }
    
    @Override
    public boolean getEmptyCellReference() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTIgnoredErrorImpl.EMPTYCELLREFERENCE$14);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTIgnoredErrorImpl.EMPTYCELLREFERENCE$14);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetEmptyCellReference() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTIgnoredErrorImpl.EMPTYCELLREFERENCE$14);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTIgnoredErrorImpl.EMPTYCELLREFERENCE$14);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetEmptyCellReference() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTIgnoredErrorImpl.EMPTYCELLREFERENCE$14) != null;
        }
    }
    
    @Override
    public void setEmptyCellReference(final boolean emptyCellReference) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTIgnoredErrorImpl.EMPTYCELLREFERENCE$14);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTIgnoredErrorImpl.EMPTYCELLREFERENCE$14);
            }
            target.setBooleanValue(emptyCellReference);
        }
    }
    
    @Override
    public void xsetEmptyCellReference(final XmlBoolean emptyCellReference) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTIgnoredErrorImpl.EMPTYCELLREFERENCE$14);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTIgnoredErrorImpl.EMPTYCELLREFERENCE$14);
            }
            target.set(emptyCellReference);
        }
    }
    
    @Override
    public void unsetEmptyCellReference() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTIgnoredErrorImpl.EMPTYCELLREFERENCE$14);
        }
    }
    
    @Override
    public boolean getListDataValidation() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTIgnoredErrorImpl.LISTDATAVALIDATION$16);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTIgnoredErrorImpl.LISTDATAVALIDATION$16);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetListDataValidation() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTIgnoredErrorImpl.LISTDATAVALIDATION$16);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTIgnoredErrorImpl.LISTDATAVALIDATION$16);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetListDataValidation() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTIgnoredErrorImpl.LISTDATAVALIDATION$16) != null;
        }
    }
    
    @Override
    public void setListDataValidation(final boolean listDataValidation) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTIgnoredErrorImpl.LISTDATAVALIDATION$16);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTIgnoredErrorImpl.LISTDATAVALIDATION$16);
            }
            target.setBooleanValue(listDataValidation);
        }
    }
    
    @Override
    public void xsetListDataValidation(final XmlBoolean listDataValidation) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTIgnoredErrorImpl.LISTDATAVALIDATION$16);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTIgnoredErrorImpl.LISTDATAVALIDATION$16);
            }
            target.set(listDataValidation);
        }
    }
    
    @Override
    public void unsetListDataValidation() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTIgnoredErrorImpl.LISTDATAVALIDATION$16);
        }
    }
    
    @Override
    public boolean getCalculatedColumn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTIgnoredErrorImpl.CALCULATEDCOLUMN$18);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTIgnoredErrorImpl.CALCULATEDCOLUMN$18);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetCalculatedColumn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTIgnoredErrorImpl.CALCULATEDCOLUMN$18);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTIgnoredErrorImpl.CALCULATEDCOLUMN$18);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetCalculatedColumn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTIgnoredErrorImpl.CALCULATEDCOLUMN$18) != null;
        }
    }
    
    @Override
    public void setCalculatedColumn(final boolean calculatedColumn) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTIgnoredErrorImpl.CALCULATEDCOLUMN$18);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTIgnoredErrorImpl.CALCULATEDCOLUMN$18);
            }
            target.setBooleanValue(calculatedColumn);
        }
    }
    
    @Override
    public void xsetCalculatedColumn(final XmlBoolean calculatedColumn) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTIgnoredErrorImpl.CALCULATEDCOLUMN$18);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTIgnoredErrorImpl.CALCULATEDCOLUMN$18);
            }
            target.set(calculatedColumn);
        }
    }
    
    @Override
    public void unsetCalculatedColumn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTIgnoredErrorImpl.CALCULATEDCOLUMN$18);
        }
    }
    
    static {
        SQREF$0 = new QName("", "sqref");
        EVALERROR$2 = new QName("", "evalError");
        TWODIGITTEXTYEAR$4 = new QName("", "twoDigitTextYear");
        NUMBERSTOREDASTEXT$6 = new QName("", "numberStoredAsText");
        FORMULA$8 = new QName("", "formula");
        FORMULARANGE$10 = new QName("", "formulaRange");
        UNLOCKEDFORMULA$12 = new QName("", "unlockedFormula");
        EMPTYCELLREFERENCE$14 = new QName("", "emptyCellReference");
        LISTDATAVALIDATION$16 = new QName("", "listDataValidation");
        CALCULATEDCOLUMN$18 = new QName("", "calculatedColumn");
    }
}
