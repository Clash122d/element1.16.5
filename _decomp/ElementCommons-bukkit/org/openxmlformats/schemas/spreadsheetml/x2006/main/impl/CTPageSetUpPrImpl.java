// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTPageSetUpPr;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTPageSetUpPrImpl extends XmlComplexContentImpl implements CTPageSetUpPr
{
    private static final long serialVersionUID = 1L;
    private static final QName AUTOPAGEBREAKS$0;
    private static final QName FITTOPAGE$2;
    
    public CTPageSetUpPrImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public boolean getAutoPageBreaks() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageSetUpPrImpl.AUTOPAGEBREAKS$0);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPageSetUpPrImpl.AUTOPAGEBREAKS$0);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetAutoPageBreaks() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPageSetUpPrImpl.AUTOPAGEBREAKS$0);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPageSetUpPrImpl.AUTOPAGEBREAKS$0);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetAutoPageBreaks() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPageSetUpPrImpl.AUTOPAGEBREAKS$0) != null;
        }
    }
    
    @Override
    public void setAutoPageBreaks(final boolean autoPageBreaks) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageSetUpPrImpl.AUTOPAGEBREAKS$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPageSetUpPrImpl.AUTOPAGEBREAKS$0);
            }
            target.setBooleanValue(autoPageBreaks);
        }
    }
    
    @Override
    public void xsetAutoPageBreaks(final XmlBoolean autoPageBreaks) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPageSetUpPrImpl.AUTOPAGEBREAKS$0);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPageSetUpPrImpl.AUTOPAGEBREAKS$0);
            }
            target.set(autoPageBreaks);
        }
    }
    
    @Override
    public void unsetAutoPageBreaks() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPageSetUpPrImpl.AUTOPAGEBREAKS$0);
        }
    }
    
    @Override
    public boolean getFitToPage() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageSetUpPrImpl.FITTOPAGE$2);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPageSetUpPrImpl.FITTOPAGE$2);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetFitToPage() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPageSetUpPrImpl.FITTOPAGE$2);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPageSetUpPrImpl.FITTOPAGE$2);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetFitToPage() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPageSetUpPrImpl.FITTOPAGE$2) != null;
        }
    }
    
    @Override
    public void setFitToPage(final boolean fitToPage) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageSetUpPrImpl.FITTOPAGE$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPageSetUpPrImpl.FITTOPAGE$2);
            }
            target.setBooleanValue(fitToPage);
        }
    }
    
    @Override
    public void xsetFitToPage(final XmlBoolean fitToPage) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPageSetUpPrImpl.FITTOPAGE$2);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPageSetUpPrImpl.FITTOPAGE$2);
            }
            target.set(fitToPage);
        }
    }
    
    @Override
    public void unsetFitToPage() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPageSetUpPrImpl.FITTOPAGE$2);
        }
    }
    
    static {
        AUTOPAGEBREAKS$0 = new QName("", "autoPageBreaks");
        FITTOPAGE$2 = new QName("", "fitToPage");
    }
}
