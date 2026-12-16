// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.StringEnumAbstractBase;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STPatternType;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTColor;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTPatternFill;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTPatternFillImpl extends XmlComplexContentImpl implements CTPatternFill
{
    private static final long serialVersionUID = 1L;
    private static final QName FGCOLOR$0;
    private static final QName BGCOLOR$2;
    private static final QName PATTERNTYPE$4;
    
    public CTPatternFillImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTColor getFgColor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColor target = null;
            target = (CTColor)this.get_store().find_element_user(CTPatternFillImpl.FGCOLOR$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetFgColor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPatternFillImpl.FGCOLOR$0) != 0;
        }
    }
    
    @Override
    public void setFgColor(final CTColor fgColor) {
        this.generatedSetterHelperImpl(fgColor, CTPatternFillImpl.FGCOLOR$0, 0, (short)1);
    }
    
    @Override
    public CTColor addNewFgColor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColor target = null;
            target = (CTColor)this.get_store().add_element_user(CTPatternFillImpl.FGCOLOR$0);
            return target;
        }
    }
    
    @Override
    public void unsetFgColor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPatternFillImpl.FGCOLOR$0, 0);
        }
    }
    
    @Override
    public CTColor getBgColor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColor target = null;
            target = (CTColor)this.get_store().find_element_user(CTPatternFillImpl.BGCOLOR$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetBgColor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPatternFillImpl.BGCOLOR$2) != 0;
        }
    }
    
    @Override
    public void setBgColor(final CTColor bgColor) {
        this.generatedSetterHelperImpl(bgColor, CTPatternFillImpl.BGCOLOR$2, 0, (short)1);
    }
    
    @Override
    public CTColor addNewBgColor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColor target = null;
            target = (CTColor)this.get_store().add_element_user(CTPatternFillImpl.BGCOLOR$2);
            return target;
        }
    }
    
    @Override
    public void unsetBgColor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPatternFillImpl.BGCOLOR$2, 0);
        }
    }
    
    @Override
    public STPatternType.Enum getPatternType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPatternFillImpl.PATTERNTYPE$4);
            if (target == null) {
                return null;
            }
            return (STPatternType.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STPatternType xgetPatternType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPatternType target = null;
            target = (STPatternType)this.get_store().find_attribute_user(CTPatternFillImpl.PATTERNTYPE$4);
            return target;
        }
    }
    
    @Override
    public boolean isSetPatternType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPatternFillImpl.PATTERNTYPE$4) != null;
        }
    }
    
    @Override
    public void setPatternType(final STPatternType.Enum patternType) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPatternFillImpl.PATTERNTYPE$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPatternFillImpl.PATTERNTYPE$4);
            }
            target.setEnumValue(patternType);
        }
    }
    
    @Override
    public void xsetPatternType(final STPatternType patternType) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPatternType target = null;
            target = (STPatternType)this.get_store().find_attribute_user(CTPatternFillImpl.PATTERNTYPE$4);
            if (target == null) {
                target = (STPatternType)this.get_store().add_attribute_user(CTPatternFillImpl.PATTERNTYPE$4);
            }
            target.set(patternType);
        }
    }
    
    @Override
    public void unsetPatternType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPatternFillImpl.PATTERNTYPE$4);
        }
    }
    
    static {
        FGCOLOR$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "fgColor");
        BGCOLOR$2 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "bgColor");
        PATTERNTYPE$4 = new QName("", "patternType");
    }
}
