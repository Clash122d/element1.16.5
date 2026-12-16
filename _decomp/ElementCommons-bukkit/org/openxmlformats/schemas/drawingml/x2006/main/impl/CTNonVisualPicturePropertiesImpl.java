// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.drawingml.x2006.main.CTOfficeArtExtensionList;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPictureLocking;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTNonVisualPictureProperties;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTNonVisualPicturePropertiesImpl extends XmlComplexContentImpl implements CTNonVisualPictureProperties
{
    private static final long serialVersionUID = 1L;
    private static final QName PICLOCKS$0;
    private static final QName EXTLST$2;
    private static final QName PREFERRELATIVERESIZE$4;
    
    public CTNonVisualPicturePropertiesImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTPictureLocking getPicLocks() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPictureLocking target = null;
            target = (CTPictureLocking)this.get_store().find_element_user(CTNonVisualPicturePropertiesImpl.PICLOCKS$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPicLocks() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTNonVisualPicturePropertiesImpl.PICLOCKS$0) != 0;
        }
    }
    
    @Override
    public void setPicLocks(final CTPictureLocking picLocks) {
        this.generatedSetterHelperImpl(picLocks, CTNonVisualPicturePropertiesImpl.PICLOCKS$0, 0, (short)1);
    }
    
    @Override
    public CTPictureLocking addNewPicLocks() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPictureLocking target = null;
            target = (CTPictureLocking)this.get_store().add_element_user(CTNonVisualPicturePropertiesImpl.PICLOCKS$0);
            return target;
        }
    }
    
    @Override
    public void unsetPicLocks() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTNonVisualPicturePropertiesImpl.PICLOCKS$0, 0);
        }
    }
    
    @Override
    public CTOfficeArtExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOfficeArtExtensionList target = null;
            target = (CTOfficeArtExtensionList)this.get_store().find_element_user(CTNonVisualPicturePropertiesImpl.EXTLST$2, 0);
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
            return this.get_store().count_elements(CTNonVisualPicturePropertiesImpl.EXTLST$2) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTOfficeArtExtensionList extLst) {
        this.generatedSetterHelperImpl(extLst, CTNonVisualPicturePropertiesImpl.EXTLST$2, 0, (short)1);
    }
    
    @Override
    public CTOfficeArtExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOfficeArtExtensionList target = null;
            target = (CTOfficeArtExtensionList)this.get_store().add_element_user(CTNonVisualPicturePropertiesImpl.EXTLST$2);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTNonVisualPicturePropertiesImpl.EXTLST$2, 0);
        }
    }
    
    @Override
    public boolean getPreferRelativeResize() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTNonVisualPicturePropertiesImpl.PREFERRELATIVERESIZE$4);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTNonVisualPicturePropertiesImpl.PREFERRELATIVERESIZE$4);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetPreferRelativeResize() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTNonVisualPicturePropertiesImpl.PREFERRELATIVERESIZE$4);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTNonVisualPicturePropertiesImpl.PREFERRELATIVERESIZE$4);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPreferRelativeResize() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTNonVisualPicturePropertiesImpl.PREFERRELATIVERESIZE$4) != null;
        }
    }
    
    @Override
    public void setPreferRelativeResize(final boolean preferRelativeResize) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTNonVisualPicturePropertiesImpl.PREFERRELATIVERESIZE$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTNonVisualPicturePropertiesImpl.PREFERRELATIVERESIZE$4);
            }
            target.setBooleanValue(preferRelativeResize);
        }
    }
    
    @Override
    public void xsetPreferRelativeResize(final XmlBoolean preferRelativeResize) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTNonVisualPicturePropertiesImpl.PREFERRELATIVERESIZE$4);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTNonVisualPicturePropertiesImpl.PREFERRELATIVERESIZE$4);
            }
            target.set(preferRelativeResize);
        }
    }
    
    @Override
    public void unsetPreferRelativeResize() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTNonVisualPicturePropertiesImpl.PREFERRELATIVERESIZE$4);
        }
    }
    
    static {
        PICLOCKS$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "picLocks");
        EXTLST$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "extLst");
        PREFERRELATIVERESIZE$4 = new QName("", "preferRelativeResize");
    }
}
