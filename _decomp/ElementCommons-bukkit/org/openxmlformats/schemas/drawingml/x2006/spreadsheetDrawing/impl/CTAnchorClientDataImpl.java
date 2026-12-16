// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.impl;

import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.CTAnchorClientData;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTAnchorClientDataImpl extends XmlComplexContentImpl implements CTAnchorClientData
{
    private static final long serialVersionUID = 1L;
    private static final QName FLOCKSWITHSHEET$0;
    private static final QName FPRINTSWITHSHEET$2;
    
    public CTAnchorClientDataImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public boolean getFLocksWithSheet() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTAnchorClientDataImpl.FLOCKSWITHSHEET$0);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTAnchorClientDataImpl.FLOCKSWITHSHEET$0);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetFLocksWithSheet() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTAnchorClientDataImpl.FLOCKSWITHSHEET$0);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTAnchorClientDataImpl.FLOCKSWITHSHEET$0);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetFLocksWithSheet() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTAnchorClientDataImpl.FLOCKSWITHSHEET$0) != null;
        }
    }
    
    @Override
    public void setFLocksWithSheet(final boolean fLocksWithSheet) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTAnchorClientDataImpl.FLOCKSWITHSHEET$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTAnchorClientDataImpl.FLOCKSWITHSHEET$0);
            }
            target.setBooleanValue(fLocksWithSheet);
        }
    }
    
    @Override
    public void xsetFLocksWithSheet(final XmlBoolean fLocksWithSheet) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTAnchorClientDataImpl.FLOCKSWITHSHEET$0);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTAnchorClientDataImpl.FLOCKSWITHSHEET$0);
            }
            target.set(fLocksWithSheet);
        }
    }
    
    @Override
    public void unsetFLocksWithSheet() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTAnchorClientDataImpl.FLOCKSWITHSHEET$0);
        }
    }
    
    @Override
    public boolean getFPrintsWithSheet() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTAnchorClientDataImpl.FPRINTSWITHSHEET$2);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTAnchorClientDataImpl.FPRINTSWITHSHEET$2);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetFPrintsWithSheet() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTAnchorClientDataImpl.FPRINTSWITHSHEET$2);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTAnchorClientDataImpl.FPRINTSWITHSHEET$2);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetFPrintsWithSheet() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTAnchorClientDataImpl.FPRINTSWITHSHEET$2) != null;
        }
    }
    
    @Override
    public void setFPrintsWithSheet(final boolean fPrintsWithSheet) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTAnchorClientDataImpl.FPRINTSWITHSHEET$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTAnchorClientDataImpl.FPRINTSWITHSHEET$2);
            }
            target.setBooleanValue(fPrintsWithSheet);
        }
    }
    
    @Override
    public void xsetFPrintsWithSheet(final XmlBoolean fPrintsWithSheet) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTAnchorClientDataImpl.FPRINTSWITHSHEET$2);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTAnchorClientDataImpl.FPRINTSWITHSHEET$2);
            }
            target.set(fPrintsWithSheet);
        }
    }
    
    @Override
    public void unsetFPrintsWithSheet() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTAnchorClientDataImpl.FPRINTSWITHSHEET$2);
        }
    }
    
    static {
        FLOCKSWITHSHEET$0 = new QName("", "fLocksWithSheet");
        FPRINTSWITHSHEET$2 = new QName("", "fPrintsWithSheet");
    }
}
