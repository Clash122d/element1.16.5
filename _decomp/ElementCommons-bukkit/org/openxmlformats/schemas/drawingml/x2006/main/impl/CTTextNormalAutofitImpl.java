// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.openxmlformats.schemas.drawingml.x2006.main.STTextSpacingPercentOrPercentString;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.STTextFontScalePercentOrPercentString;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextNormalAutofit;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTTextNormalAutofitImpl extends XmlComplexContentImpl implements CTTextNormalAutofit
{
    private static final long serialVersionUID = 1L;
    private static final QName FONTSCALE$0;
    private static final QName LNSPCREDUCTION$2;
    
    public CTTextNormalAutofitImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public Object getFontScale() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextNormalAutofitImpl.FONTSCALE$0);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTTextNormalAutofitImpl.FONTSCALE$0);
            }
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STTextFontScalePercentOrPercentString xgetFontScale() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTextFontScalePercentOrPercentString target = null;
            target = (STTextFontScalePercentOrPercentString)this.get_store().find_attribute_user(CTTextNormalAutofitImpl.FONTSCALE$0);
            if (target == null) {
                target = (STTextFontScalePercentOrPercentString)this.get_default_attribute_value(CTTextNormalAutofitImpl.FONTSCALE$0);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetFontScale() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTextNormalAutofitImpl.FONTSCALE$0) != null;
        }
    }
    
    @Override
    public void setFontScale(final Object fontScale) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextNormalAutofitImpl.FONTSCALE$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTextNormalAutofitImpl.FONTSCALE$0);
            }
            target.setObjectValue(fontScale);
        }
    }
    
    @Override
    public void xsetFontScale(final STTextFontScalePercentOrPercentString fontScale) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTextFontScalePercentOrPercentString target = null;
            target = (STTextFontScalePercentOrPercentString)this.get_store().find_attribute_user(CTTextNormalAutofitImpl.FONTSCALE$0);
            if (target == null) {
                target = (STTextFontScalePercentOrPercentString)this.get_store().add_attribute_user(CTTextNormalAutofitImpl.FONTSCALE$0);
            }
            target.set(fontScale);
        }
    }
    
    @Override
    public void unsetFontScale() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTextNormalAutofitImpl.FONTSCALE$0);
        }
    }
    
    @Override
    public Object getLnSpcReduction() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextNormalAutofitImpl.LNSPCREDUCTION$2);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTTextNormalAutofitImpl.LNSPCREDUCTION$2);
            }
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STTextSpacingPercentOrPercentString xgetLnSpcReduction() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTextSpacingPercentOrPercentString target = null;
            target = (STTextSpacingPercentOrPercentString)this.get_store().find_attribute_user(CTTextNormalAutofitImpl.LNSPCREDUCTION$2);
            if (target == null) {
                target = (STTextSpacingPercentOrPercentString)this.get_default_attribute_value(CTTextNormalAutofitImpl.LNSPCREDUCTION$2);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetLnSpcReduction() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTextNormalAutofitImpl.LNSPCREDUCTION$2) != null;
        }
    }
    
    @Override
    public void setLnSpcReduction(final Object lnSpcReduction) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextNormalAutofitImpl.LNSPCREDUCTION$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTextNormalAutofitImpl.LNSPCREDUCTION$2);
            }
            target.setObjectValue(lnSpcReduction);
        }
    }
    
    @Override
    public void xsetLnSpcReduction(final STTextSpacingPercentOrPercentString lnSpcReduction) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTextSpacingPercentOrPercentString target = null;
            target = (STTextSpacingPercentOrPercentString)this.get_store().find_attribute_user(CTTextNormalAutofitImpl.LNSPCREDUCTION$2);
            if (target == null) {
                target = (STTextSpacingPercentOrPercentString)this.get_store().add_attribute_user(CTTextNormalAutofitImpl.LNSPCREDUCTION$2);
            }
            target.set(lnSpcReduction);
        }
    }
    
    @Override
    public void unsetLnSpcReduction() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTextNormalAutofitImpl.LNSPCREDUCTION$2);
        }
    }
    
    static {
        FONTSCALE$0 = new QName("", "fontScale");
        LNSPCREDUCTION$2 = new QName("", "lnSpcReduction");
    }
}
