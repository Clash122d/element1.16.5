// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.openxmlformats.schemas.spreadsheetml.x2006.main.STSqref;
import java.util.List;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STXstring;
import org.apache.xmlbeans.XmlBoolean;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STDataValidationOperator;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STDataValidationImeMode;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STDataValidationErrorStyle;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STDataValidationType;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STFormula;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTDataValidation;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTDataValidationImpl extends XmlComplexContentImpl implements CTDataValidation
{
    private static final long serialVersionUID = 1L;
    private static final QName FORMULA1$0;
    private static final QName FORMULA2$2;
    private static final QName TYPE$4;
    private static final QName ERRORSTYLE$6;
    private static final QName IMEMODE$8;
    private static final QName OPERATOR$10;
    private static final QName ALLOWBLANK$12;
    private static final QName SHOWDROPDOWN$14;
    private static final QName SHOWINPUTMESSAGE$16;
    private static final QName SHOWERRORMESSAGE$18;
    private static final QName ERRORTITLE$20;
    private static final QName ERROR$22;
    private static final QName PROMPTTITLE$24;
    private static final QName PROMPT$26;
    private static final QName SQREF$28;
    
    public CTDataValidationImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public String getFormula1() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTDataValidationImpl.FORMULA1$0, 0);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STFormula xgetFormula1() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STFormula target = null;
            target = (STFormula)this.get_store().find_element_user(CTDataValidationImpl.FORMULA1$0, 0);
            return target;
        }
    }
    
    @Override
    public boolean isSetFormula1() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTDataValidationImpl.FORMULA1$0) != 0;
        }
    }
    
    @Override
    public void setFormula1(final String formula1) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTDataValidationImpl.FORMULA1$0, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTDataValidationImpl.FORMULA1$0);
            }
            target.setStringValue(formula1);
        }
    }
    
    @Override
    public void xsetFormula1(final STFormula formula1) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STFormula target = null;
            target = (STFormula)this.get_store().find_element_user(CTDataValidationImpl.FORMULA1$0, 0);
            if (target == null) {
                target = (STFormula)this.get_store().add_element_user(CTDataValidationImpl.FORMULA1$0);
            }
            target.set(formula1);
        }
    }
    
    @Override
    public void unsetFormula1() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTDataValidationImpl.FORMULA1$0, 0);
        }
    }
    
    @Override
    public String getFormula2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTDataValidationImpl.FORMULA2$2, 0);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STFormula xgetFormula2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STFormula target = null;
            target = (STFormula)this.get_store().find_element_user(CTDataValidationImpl.FORMULA2$2, 0);
            return target;
        }
    }
    
    @Override
    public boolean isSetFormula2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTDataValidationImpl.FORMULA2$2) != 0;
        }
    }
    
    @Override
    public void setFormula2(final String formula2) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTDataValidationImpl.FORMULA2$2, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTDataValidationImpl.FORMULA2$2);
            }
            target.setStringValue(formula2);
        }
    }
    
    @Override
    public void xsetFormula2(final STFormula formula2) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STFormula target = null;
            target = (STFormula)this.get_store().find_element_user(CTDataValidationImpl.FORMULA2$2, 0);
            if (target == null) {
                target = (STFormula)this.get_store().add_element_user(CTDataValidationImpl.FORMULA2$2);
            }
            target.set(formula2);
        }
    }
    
    @Override
    public void unsetFormula2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTDataValidationImpl.FORMULA2$2, 0);
        }
    }
    
    @Override
    public STDataValidationType.Enum getType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDataValidationImpl.TYPE$4);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTDataValidationImpl.TYPE$4);
            }
            if (target == null) {
                return null;
            }
            return (STDataValidationType.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STDataValidationType xgetType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDataValidationType target = null;
            target = (STDataValidationType)this.get_store().find_attribute_user(CTDataValidationImpl.TYPE$4);
            if (target == null) {
                target = (STDataValidationType)this.get_default_attribute_value(CTDataValidationImpl.TYPE$4);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTDataValidationImpl.TYPE$4) != null;
        }
    }
    
    @Override
    public void setType(final STDataValidationType.Enum type) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDataValidationImpl.TYPE$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTDataValidationImpl.TYPE$4);
            }
            target.setEnumValue(type);
        }
    }
    
    @Override
    public void xsetType(final STDataValidationType type) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDataValidationType target = null;
            target = (STDataValidationType)this.get_store().find_attribute_user(CTDataValidationImpl.TYPE$4);
            if (target == null) {
                target = (STDataValidationType)this.get_store().add_attribute_user(CTDataValidationImpl.TYPE$4);
            }
            target.set(type);
        }
    }
    
    @Override
    public void unsetType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTDataValidationImpl.TYPE$4);
        }
    }
    
    @Override
    public STDataValidationErrorStyle.Enum getErrorStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDataValidationImpl.ERRORSTYLE$6);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTDataValidationImpl.ERRORSTYLE$6);
            }
            if (target == null) {
                return null;
            }
            return (STDataValidationErrorStyle.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STDataValidationErrorStyle xgetErrorStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDataValidationErrorStyle target = null;
            target = (STDataValidationErrorStyle)this.get_store().find_attribute_user(CTDataValidationImpl.ERRORSTYLE$6);
            if (target == null) {
                target = (STDataValidationErrorStyle)this.get_default_attribute_value(CTDataValidationImpl.ERRORSTYLE$6);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetErrorStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTDataValidationImpl.ERRORSTYLE$6) != null;
        }
    }
    
    @Override
    public void setErrorStyle(final STDataValidationErrorStyle.Enum errorStyle) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDataValidationImpl.ERRORSTYLE$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTDataValidationImpl.ERRORSTYLE$6);
            }
            target.setEnumValue(errorStyle);
        }
    }
    
    @Override
    public void xsetErrorStyle(final STDataValidationErrorStyle errorStyle) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDataValidationErrorStyle target = null;
            target = (STDataValidationErrorStyle)this.get_store().find_attribute_user(CTDataValidationImpl.ERRORSTYLE$6);
            if (target == null) {
                target = (STDataValidationErrorStyle)this.get_store().add_attribute_user(CTDataValidationImpl.ERRORSTYLE$6);
            }
            target.set(errorStyle);
        }
    }
    
    @Override
    public void unsetErrorStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTDataValidationImpl.ERRORSTYLE$6);
        }
    }
    
    @Override
    public STDataValidationImeMode.Enum getImeMode() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDataValidationImpl.IMEMODE$8);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTDataValidationImpl.IMEMODE$8);
            }
            if (target == null) {
                return null;
            }
            return (STDataValidationImeMode.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STDataValidationImeMode xgetImeMode() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDataValidationImeMode target = null;
            target = (STDataValidationImeMode)this.get_store().find_attribute_user(CTDataValidationImpl.IMEMODE$8);
            if (target == null) {
                target = (STDataValidationImeMode)this.get_default_attribute_value(CTDataValidationImpl.IMEMODE$8);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetImeMode() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTDataValidationImpl.IMEMODE$8) != null;
        }
    }
    
    @Override
    public void setImeMode(final STDataValidationImeMode.Enum imeMode) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDataValidationImpl.IMEMODE$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTDataValidationImpl.IMEMODE$8);
            }
            target.setEnumValue((StringEnumAbstractBase)imeMode);
        }
    }
    
    @Override
    public void xsetImeMode(final STDataValidationImeMode imeMode) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDataValidationImeMode target = null;
            target = (STDataValidationImeMode)this.get_store().find_attribute_user(CTDataValidationImpl.IMEMODE$8);
            if (target == null) {
                target = (STDataValidationImeMode)this.get_store().add_attribute_user(CTDataValidationImpl.IMEMODE$8);
            }
            target.set((XmlObject)imeMode);
        }
    }
    
    @Override
    public void unsetImeMode() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTDataValidationImpl.IMEMODE$8);
        }
    }
    
    @Override
    public STDataValidationOperator.Enum getOperator() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDataValidationImpl.OPERATOR$10);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTDataValidationImpl.OPERATOR$10);
            }
            if (target == null) {
                return null;
            }
            return (STDataValidationOperator.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STDataValidationOperator xgetOperator() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDataValidationOperator target = null;
            target = (STDataValidationOperator)this.get_store().find_attribute_user(CTDataValidationImpl.OPERATOR$10);
            if (target == null) {
                target = (STDataValidationOperator)this.get_default_attribute_value(CTDataValidationImpl.OPERATOR$10);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetOperator() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTDataValidationImpl.OPERATOR$10) != null;
        }
    }
    
    @Override
    public void setOperator(final STDataValidationOperator.Enum operator) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDataValidationImpl.OPERATOR$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTDataValidationImpl.OPERATOR$10);
            }
            target.setEnumValue(operator);
        }
    }
    
    @Override
    public void xsetOperator(final STDataValidationOperator operator) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDataValidationOperator target = null;
            target = (STDataValidationOperator)this.get_store().find_attribute_user(CTDataValidationImpl.OPERATOR$10);
            if (target == null) {
                target = (STDataValidationOperator)this.get_store().add_attribute_user(CTDataValidationImpl.OPERATOR$10);
            }
            target.set(operator);
        }
    }
    
    @Override
    public void unsetOperator() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTDataValidationImpl.OPERATOR$10);
        }
    }
    
    @Override
    public boolean getAllowBlank() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDataValidationImpl.ALLOWBLANK$12);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTDataValidationImpl.ALLOWBLANK$12);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetAllowBlank() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTDataValidationImpl.ALLOWBLANK$12);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTDataValidationImpl.ALLOWBLANK$12);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetAllowBlank() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTDataValidationImpl.ALLOWBLANK$12) != null;
        }
    }
    
    @Override
    public void setAllowBlank(final boolean allowBlank) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDataValidationImpl.ALLOWBLANK$12);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTDataValidationImpl.ALLOWBLANK$12);
            }
            target.setBooleanValue(allowBlank);
        }
    }
    
    @Override
    public void xsetAllowBlank(final XmlBoolean allowBlank) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTDataValidationImpl.ALLOWBLANK$12);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTDataValidationImpl.ALLOWBLANK$12);
            }
            target.set(allowBlank);
        }
    }
    
    @Override
    public void unsetAllowBlank() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTDataValidationImpl.ALLOWBLANK$12);
        }
    }
    
    @Override
    public boolean getShowDropDown() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDataValidationImpl.SHOWDROPDOWN$14);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTDataValidationImpl.SHOWDROPDOWN$14);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetShowDropDown() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTDataValidationImpl.SHOWDROPDOWN$14);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTDataValidationImpl.SHOWDROPDOWN$14);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetShowDropDown() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTDataValidationImpl.SHOWDROPDOWN$14) != null;
        }
    }
    
    @Override
    public void setShowDropDown(final boolean showDropDown) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDataValidationImpl.SHOWDROPDOWN$14);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTDataValidationImpl.SHOWDROPDOWN$14);
            }
            target.setBooleanValue(showDropDown);
        }
    }
    
    @Override
    public void xsetShowDropDown(final XmlBoolean showDropDown) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTDataValidationImpl.SHOWDROPDOWN$14);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTDataValidationImpl.SHOWDROPDOWN$14);
            }
            target.set(showDropDown);
        }
    }
    
    @Override
    public void unsetShowDropDown() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTDataValidationImpl.SHOWDROPDOWN$14);
        }
    }
    
    @Override
    public boolean getShowInputMessage() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDataValidationImpl.SHOWINPUTMESSAGE$16);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTDataValidationImpl.SHOWINPUTMESSAGE$16);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetShowInputMessage() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTDataValidationImpl.SHOWINPUTMESSAGE$16);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTDataValidationImpl.SHOWINPUTMESSAGE$16);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetShowInputMessage() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTDataValidationImpl.SHOWINPUTMESSAGE$16) != null;
        }
    }
    
    @Override
    public void setShowInputMessage(final boolean showInputMessage) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDataValidationImpl.SHOWINPUTMESSAGE$16);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTDataValidationImpl.SHOWINPUTMESSAGE$16);
            }
            target.setBooleanValue(showInputMessage);
        }
    }
    
    @Override
    public void xsetShowInputMessage(final XmlBoolean showInputMessage) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTDataValidationImpl.SHOWINPUTMESSAGE$16);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTDataValidationImpl.SHOWINPUTMESSAGE$16);
            }
            target.set(showInputMessage);
        }
    }
    
    @Override
    public void unsetShowInputMessage() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTDataValidationImpl.SHOWINPUTMESSAGE$16);
        }
    }
    
    @Override
    public boolean getShowErrorMessage() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDataValidationImpl.SHOWERRORMESSAGE$18);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTDataValidationImpl.SHOWERRORMESSAGE$18);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetShowErrorMessage() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTDataValidationImpl.SHOWERRORMESSAGE$18);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTDataValidationImpl.SHOWERRORMESSAGE$18);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetShowErrorMessage() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTDataValidationImpl.SHOWERRORMESSAGE$18) != null;
        }
    }
    
    @Override
    public void setShowErrorMessage(final boolean showErrorMessage) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDataValidationImpl.SHOWERRORMESSAGE$18);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTDataValidationImpl.SHOWERRORMESSAGE$18);
            }
            target.setBooleanValue(showErrorMessage);
        }
    }
    
    @Override
    public void xsetShowErrorMessage(final XmlBoolean showErrorMessage) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTDataValidationImpl.SHOWERRORMESSAGE$18);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTDataValidationImpl.SHOWERRORMESSAGE$18);
            }
            target.set(showErrorMessage);
        }
    }
    
    @Override
    public void unsetShowErrorMessage() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTDataValidationImpl.SHOWERRORMESSAGE$18);
        }
    }
    
    @Override
    public String getErrorTitle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDataValidationImpl.ERRORTITLE$20);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STXstring xgetErrorTitle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTDataValidationImpl.ERRORTITLE$20);
            return target;
        }
    }
    
    @Override
    public boolean isSetErrorTitle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTDataValidationImpl.ERRORTITLE$20) != null;
        }
    }
    
    @Override
    public void setErrorTitle(final String errorTitle) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDataValidationImpl.ERRORTITLE$20);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTDataValidationImpl.ERRORTITLE$20);
            }
            target.setStringValue(errorTitle);
        }
    }
    
    @Override
    public void xsetErrorTitle(final STXstring errorTitle) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTDataValidationImpl.ERRORTITLE$20);
            if (target == null) {
                target = (STXstring)this.get_store().add_attribute_user(CTDataValidationImpl.ERRORTITLE$20);
            }
            target.set(errorTitle);
        }
    }
    
    @Override
    public void unsetErrorTitle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTDataValidationImpl.ERRORTITLE$20);
        }
    }
    
    @Override
    public String getError() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDataValidationImpl.ERROR$22);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STXstring xgetError() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTDataValidationImpl.ERROR$22);
            return target;
        }
    }
    
    @Override
    public boolean isSetError() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTDataValidationImpl.ERROR$22) != null;
        }
    }
    
    @Override
    public void setError(final String error) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDataValidationImpl.ERROR$22);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTDataValidationImpl.ERROR$22);
            }
            target.setStringValue(error);
        }
    }
    
    @Override
    public void xsetError(final STXstring error) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTDataValidationImpl.ERROR$22);
            if (target == null) {
                target = (STXstring)this.get_store().add_attribute_user(CTDataValidationImpl.ERROR$22);
            }
            target.set(error);
        }
    }
    
    @Override
    public void unsetError() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTDataValidationImpl.ERROR$22);
        }
    }
    
    @Override
    public String getPromptTitle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDataValidationImpl.PROMPTTITLE$24);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STXstring xgetPromptTitle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTDataValidationImpl.PROMPTTITLE$24);
            return target;
        }
    }
    
    @Override
    public boolean isSetPromptTitle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTDataValidationImpl.PROMPTTITLE$24) != null;
        }
    }
    
    @Override
    public void setPromptTitle(final String promptTitle) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDataValidationImpl.PROMPTTITLE$24);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTDataValidationImpl.PROMPTTITLE$24);
            }
            target.setStringValue(promptTitle);
        }
    }
    
    @Override
    public void xsetPromptTitle(final STXstring promptTitle) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTDataValidationImpl.PROMPTTITLE$24);
            if (target == null) {
                target = (STXstring)this.get_store().add_attribute_user(CTDataValidationImpl.PROMPTTITLE$24);
            }
            target.set(promptTitle);
        }
    }
    
    @Override
    public void unsetPromptTitle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTDataValidationImpl.PROMPTTITLE$24);
        }
    }
    
    @Override
    public String getPrompt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDataValidationImpl.PROMPT$26);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STXstring xgetPrompt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTDataValidationImpl.PROMPT$26);
            return target;
        }
    }
    
    @Override
    public boolean isSetPrompt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTDataValidationImpl.PROMPT$26) != null;
        }
    }
    
    @Override
    public void setPrompt(final String prompt) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDataValidationImpl.PROMPT$26);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTDataValidationImpl.PROMPT$26);
            }
            target.setStringValue(prompt);
        }
    }
    
    @Override
    public void xsetPrompt(final STXstring prompt) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTDataValidationImpl.PROMPT$26);
            if (target == null) {
                target = (STXstring)this.get_store().add_attribute_user(CTDataValidationImpl.PROMPT$26);
            }
            target.set(prompt);
        }
    }
    
    @Override
    public void unsetPrompt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTDataValidationImpl.PROMPT$26);
        }
    }
    
    @Override
    public List getSqref() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDataValidationImpl.SQREF$28);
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
            target = (STSqref)this.get_store().find_attribute_user(CTDataValidationImpl.SQREF$28);
            return target;
        }
    }
    
    @Override
    public void setSqref(final List sqref) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDataValidationImpl.SQREF$28);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTDataValidationImpl.SQREF$28);
            }
            target.setListValue(sqref);
        }
    }
    
    @Override
    public void xsetSqref(final STSqref sqref) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STSqref target = null;
            target = (STSqref)this.get_store().find_attribute_user(CTDataValidationImpl.SQREF$28);
            if (target == null) {
                target = (STSqref)this.get_store().add_attribute_user(CTDataValidationImpl.SQREF$28);
            }
            target.set(sqref);
        }
    }
    
    static {
        FORMULA1$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "formula1");
        FORMULA2$2 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "formula2");
        TYPE$4 = new QName("", "type");
        ERRORSTYLE$6 = new QName("", "errorStyle");
        IMEMODE$8 = new QName("", "imeMode");
        OPERATOR$10 = new QName("", "operator");
        ALLOWBLANK$12 = new QName("", "allowBlank");
        SHOWDROPDOWN$14 = new QName("", "showDropDown");
        SHOWINPUTMESSAGE$16 = new QName("", "showInputMessage");
        SHOWERRORMESSAGE$18 = new QName("", "showErrorMessage");
        ERRORTITLE$20 = new QName("", "errorTitle");
        ERROR$22 = new QName("", "error");
        PROMPTTITLE$24 = new QName("", "promptTitle");
        PROMPT$26 = new QName("", "prompt");
        SQREF$28 = new QName("", "sqref");
    }
}
