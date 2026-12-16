// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTDataValidation;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTDataValidations;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTDataValidationsImpl extends XmlComplexContentImpl implements CTDataValidations
{
    private static final long serialVersionUID = 1L;
    private static final QName DATAVALIDATION$0;
    private static final QName DISABLEPROMPTS$2;
    private static final QName XWINDOW$4;
    private static final QName YWINDOW$6;
    private static final QName COUNT$8;
    
    public CTDataValidationsImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTDataValidation> getDataValidationList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class DataValidationList extends AbstractList<CTDataValidation>
            {
                @Override
                public CTDataValidation get(final int i) {
                    return CTDataValidationsImpl.this.getDataValidationArray(i);
                }
                
                @Override
                public CTDataValidation set(final int i, final CTDataValidation o) {
                    final CTDataValidation old = CTDataValidationsImpl.this.getDataValidationArray(i);
                    CTDataValidationsImpl.this.setDataValidationArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTDataValidation o) {
                    CTDataValidationsImpl.this.insertNewDataValidation(i).set(o);
                }
                
                @Override
                public CTDataValidation remove(final int i) {
                    final CTDataValidation old = CTDataValidationsImpl.this.getDataValidationArray(i);
                    CTDataValidationsImpl.this.removeDataValidation(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTDataValidationsImpl.this.sizeOfDataValidationArray();
                }
            }
            return new DataValidationList();
        }
    }
    
    @Override
    public CTDataValidation[] getDataValidationArray() {
        return this.getXmlObjectArray(CTDataValidationsImpl.DATAVALIDATION$0, new CTDataValidation[0]);
    }
    
    @Override
    public CTDataValidation getDataValidationArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDataValidation target = null;
            target = (CTDataValidation)this.get_store().find_element_user(CTDataValidationsImpl.DATAVALIDATION$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfDataValidationArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTDataValidationsImpl.DATAVALIDATION$0);
        }
    }
    
    @Override
    public void setDataValidationArray(final CTDataValidation[] dataValidationArray) {
        this.check_orphaned();
        this.arraySetterHelper(dataValidationArray, CTDataValidationsImpl.DATAVALIDATION$0);
    }
    
    @Override
    public void setDataValidationArray(final int i, final CTDataValidation dataValidation) {
        this.generatedSetterHelperImpl(dataValidation, CTDataValidationsImpl.DATAVALIDATION$0, i, (short)2);
    }
    
    @Override
    public CTDataValidation insertNewDataValidation(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDataValidation target = null;
            target = (CTDataValidation)this.get_store().insert_element_user(CTDataValidationsImpl.DATAVALIDATION$0, i);
            return target;
        }
    }
    
    @Override
    public CTDataValidation addNewDataValidation() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDataValidation target = null;
            target = (CTDataValidation)this.get_store().add_element_user(CTDataValidationsImpl.DATAVALIDATION$0);
            return target;
        }
    }
    
    @Override
    public void removeDataValidation(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTDataValidationsImpl.DATAVALIDATION$0, i);
        }
    }
    
    @Override
    public boolean getDisablePrompts() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDataValidationsImpl.DISABLEPROMPTS$2);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTDataValidationsImpl.DISABLEPROMPTS$2);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetDisablePrompts() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTDataValidationsImpl.DISABLEPROMPTS$2);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTDataValidationsImpl.DISABLEPROMPTS$2);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDisablePrompts() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTDataValidationsImpl.DISABLEPROMPTS$2) != null;
        }
    }
    
    @Override
    public void setDisablePrompts(final boolean disablePrompts) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDataValidationsImpl.DISABLEPROMPTS$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTDataValidationsImpl.DISABLEPROMPTS$2);
            }
            target.setBooleanValue(disablePrompts);
        }
    }
    
    @Override
    public void xsetDisablePrompts(final XmlBoolean disablePrompts) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTDataValidationsImpl.DISABLEPROMPTS$2);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTDataValidationsImpl.DISABLEPROMPTS$2);
            }
            target.set(disablePrompts);
        }
    }
    
    @Override
    public void unsetDisablePrompts() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTDataValidationsImpl.DISABLEPROMPTS$2);
        }
    }
    
    @Override
    public long getXWindow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDataValidationsImpl.XWINDOW$4);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetXWindow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTDataValidationsImpl.XWINDOW$4);
            return target;
        }
    }
    
    @Override
    public boolean isSetXWindow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTDataValidationsImpl.XWINDOW$4) != null;
        }
    }
    
    @Override
    public void setXWindow(final long xWindow) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDataValidationsImpl.XWINDOW$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTDataValidationsImpl.XWINDOW$4);
            }
            target.setLongValue(xWindow);
        }
    }
    
    @Override
    public void xsetXWindow(final XmlUnsignedInt xWindow) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTDataValidationsImpl.XWINDOW$4);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTDataValidationsImpl.XWINDOW$4);
            }
            target.set(xWindow);
        }
    }
    
    @Override
    public void unsetXWindow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTDataValidationsImpl.XWINDOW$4);
        }
    }
    
    @Override
    public long getYWindow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDataValidationsImpl.YWINDOW$6);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetYWindow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTDataValidationsImpl.YWINDOW$6);
            return target;
        }
    }
    
    @Override
    public boolean isSetYWindow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTDataValidationsImpl.YWINDOW$6) != null;
        }
    }
    
    @Override
    public void setYWindow(final long yWindow) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDataValidationsImpl.YWINDOW$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTDataValidationsImpl.YWINDOW$6);
            }
            target.setLongValue(yWindow);
        }
    }
    
    @Override
    public void xsetYWindow(final XmlUnsignedInt yWindow) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTDataValidationsImpl.YWINDOW$6);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTDataValidationsImpl.YWINDOW$6);
            }
            target.set(yWindow);
        }
    }
    
    @Override
    public void unsetYWindow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTDataValidationsImpl.YWINDOW$6);
        }
    }
    
    @Override
    public long getCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDataValidationsImpl.COUNT$8);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTDataValidationsImpl.COUNT$8);
            return target;
        }
    }
    
    @Override
    public boolean isSetCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTDataValidationsImpl.COUNT$8) != null;
        }
    }
    
    @Override
    public void setCount(final long count) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDataValidationsImpl.COUNT$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTDataValidationsImpl.COUNT$8);
            }
            target.setLongValue(count);
        }
    }
    
    @Override
    public void xsetCount(final XmlUnsignedInt count) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTDataValidationsImpl.COUNT$8);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTDataValidationsImpl.COUNT$8);
            }
            target.set(count);
        }
    }
    
    @Override
    public void unsetCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTDataValidationsImpl.COUNT$8);
        }
    }
    
    static {
        DATAVALIDATION$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "dataValidation");
        DISABLEPROMPTS$2 = new QName("", "disablePrompts");
        XWINDOW$4 = new QName("", "xWindow");
        YWINDOW$6 = new QName("", "yWindow");
        COUNT$8 = new QName("", "count");
    }
}
