// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTOfficeArtExtensionList;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTGraphicalObjectFrameLocking;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTGraphicalObjectFrameLockingImpl extends XmlComplexContentImpl implements CTGraphicalObjectFrameLocking
{
    private static final long serialVersionUID = 1L;
    private static final QName EXTLST$0;
    private static final QName NOGRP$2;
    private static final QName NODRILLDOWN$4;
    private static final QName NOSELECT$6;
    private static final QName NOCHANGEASPECT$8;
    private static final QName NOMOVE$10;
    private static final QName NORESIZE$12;
    
    public CTGraphicalObjectFrameLockingImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTOfficeArtExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOfficeArtExtensionList target = null;
            target = (CTOfficeArtExtensionList)this.get_store().find_element_user(CTGraphicalObjectFrameLockingImpl.EXTLST$0, 0);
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
            return this.get_store().count_elements(CTGraphicalObjectFrameLockingImpl.EXTLST$0) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTOfficeArtExtensionList extLst) {
        this.generatedSetterHelperImpl(extLst, CTGraphicalObjectFrameLockingImpl.EXTLST$0, 0, (short)1);
    }
    
    @Override
    public CTOfficeArtExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOfficeArtExtensionList target = null;
            target = (CTOfficeArtExtensionList)this.get_store().add_element_user(CTGraphicalObjectFrameLockingImpl.EXTLST$0);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTGraphicalObjectFrameLockingImpl.EXTLST$0, 0);
        }
    }
    
    @Override
    public boolean getNoGrp() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGraphicalObjectFrameLockingImpl.NOGRP$2);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTGraphicalObjectFrameLockingImpl.NOGRP$2);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetNoGrp() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTGraphicalObjectFrameLockingImpl.NOGRP$2);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTGraphicalObjectFrameLockingImpl.NOGRP$2);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetNoGrp() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTGraphicalObjectFrameLockingImpl.NOGRP$2) != null;
        }
    }
    
    @Override
    public void setNoGrp(final boolean noGrp) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGraphicalObjectFrameLockingImpl.NOGRP$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTGraphicalObjectFrameLockingImpl.NOGRP$2);
            }
            target.setBooleanValue(noGrp);
        }
    }
    
    @Override
    public void xsetNoGrp(final XmlBoolean noGrp) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTGraphicalObjectFrameLockingImpl.NOGRP$2);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTGraphicalObjectFrameLockingImpl.NOGRP$2);
            }
            target.set(noGrp);
        }
    }
    
    @Override
    public void unsetNoGrp() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTGraphicalObjectFrameLockingImpl.NOGRP$2);
        }
    }
    
    @Override
    public boolean getNoDrilldown() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGraphicalObjectFrameLockingImpl.NODRILLDOWN$4);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTGraphicalObjectFrameLockingImpl.NODRILLDOWN$4);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetNoDrilldown() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTGraphicalObjectFrameLockingImpl.NODRILLDOWN$4);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTGraphicalObjectFrameLockingImpl.NODRILLDOWN$4);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetNoDrilldown() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTGraphicalObjectFrameLockingImpl.NODRILLDOWN$4) != null;
        }
    }
    
    @Override
    public void setNoDrilldown(final boolean noDrilldown) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGraphicalObjectFrameLockingImpl.NODRILLDOWN$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTGraphicalObjectFrameLockingImpl.NODRILLDOWN$4);
            }
            target.setBooleanValue(noDrilldown);
        }
    }
    
    @Override
    public void xsetNoDrilldown(final XmlBoolean noDrilldown) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTGraphicalObjectFrameLockingImpl.NODRILLDOWN$4);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTGraphicalObjectFrameLockingImpl.NODRILLDOWN$4);
            }
            target.set(noDrilldown);
        }
    }
    
    @Override
    public void unsetNoDrilldown() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTGraphicalObjectFrameLockingImpl.NODRILLDOWN$4);
        }
    }
    
    @Override
    public boolean getNoSelect() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGraphicalObjectFrameLockingImpl.NOSELECT$6);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTGraphicalObjectFrameLockingImpl.NOSELECT$6);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetNoSelect() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTGraphicalObjectFrameLockingImpl.NOSELECT$6);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTGraphicalObjectFrameLockingImpl.NOSELECT$6);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetNoSelect() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTGraphicalObjectFrameLockingImpl.NOSELECT$6) != null;
        }
    }
    
    @Override
    public void setNoSelect(final boolean noSelect) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGraphicalObjectFrameLockingImpl.NOSELECT$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTGraphicalObjectFrameLockingImpl.NOSELECT$6);
            }
            target.setBooleanValue(noSelect);
        }
    }
    
    @Override
    public void xsetNoSelect(final XmlBoolean noSelect) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTGraphicalObjectFrameLockingImpl.NOSELECT$6);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTGraphicalObjectFrameLockingImpl.NOSELECT$6);
            }
            target.set(noSelect);
        }
    }
    
    @Override
    public void unsetNoSelect() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTGraphicalObjectFrameLockingImpl.NOSELECT$6);
        }
    }
    
    @Override
    public boolean getNoChangeAspect() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGraphicalObjectFrameLockingImpl.NOCHANGEASPECT$8);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTGraphicalObjectFrameLockingImpl.NOCHANGEASPECT$8);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetNoChangeAspect() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTGraphicalObjectFrameLockingImpl.NOCHANGEASPECT$8);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTGraphicalObjectFrameLockingImpl.NOCHANGEASPECT$8);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetNoChangeAspect() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTGraphicalObjectFrameLockingImpl.NOCHANGEASPECT$8) != null;
        }
    }
    
    @Override
    public void setNoChangeAspect(final boolean noChangeAspect) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGraphicalObjectFrameLockingImpl.NOCHANGEASPECT$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTGraphicalObjectFrameLockingImpl.NOCHANGEASPECT$8);
            }
            target.setBooleanValue(noChangeAspect);
        }
    }
    
    @Override
    public void xsetNoChangeAspect(final XmlBoolean noChangeAspect) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTGraphicalObjectFrameLockingImpl.NOCHANGEASPECT$8);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTGraphicalObjectFrameLockingImpl.NOCHANGEASPECT$8);
            }
            target.set(noChangeAspect);
        }
    }
    
    @Override
    public void unsetNoChangeAspect() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTGraphicalObjectFrameLockingImpl.NOCHANGEASPECT$8);
        }
    }
    
    @Override
    public boolean getNoMove() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGraphicalObjectFrameLockingImpl.NOMOVE$10);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTGraphicalObjectFrameLockingImpl.NOMOVE$10);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetNoMove() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTGraphicalObjectFrameLockingImpl.NOMOVE$10);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTGraphicalObjectFrameLockingImpl.NOMOVE$10);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetNoMove() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTGraphicalObjectFrameLockingImpl.NOMOVE$10) != null;
        }
    }
    
    @Override
    public void setNoMove(final boolean noMove) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGraphicalObjectFrameLockingImpl.NOMOVE$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTGraphicalObjectFrameLockingImpl.NOMOVE$10);
            }
            target.setBooleanValue(noMove);
        }
    }
    
    @Override
    public void xsetNoMove(final XmlBoolean noMove) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTGraphicalObjectFrameLockingImpl.NOMOVE$10);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTGraphicalObjectFrameLockingImpl.NOMOVE$10);
            }
            target.set(noMove);
        }
    }
    
    @Override
    public void unsetNoMove() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTGraphicalObjectFrameLockingImpl.NOMOVE$10);
        }
    }
    
    @Override
    public boolean getNoResize() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGraphicalObjectFrameLockingImpl.NORESIZE$12);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTGraphicalObjectFrameLockingImpl.NORESIZE$12);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetNoResize() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTGraphicalObjectFrameLockingImpl.NORESIZE$12);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTGraphicalObjectFrameLockingImpl.NORESIZE$12);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetNoResize() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTGraphicalObjectFrameLockingImpl.NORESIZE$12) != null;
        }
    }
    
    @Override
    public void setNoResize(final boolean noResize) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGraphicalObjectFrameLockingImpl.NORESIZE$12);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTGraphicalObjectFrameLockingImpl.NORESIZE$12);
            }
            target.setBooleanValue(noResize);
        }
    }
    
    @Override
    public void xsetNoResize(final XmlBoolean noResize) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTGraphicalObjectFrameLockingImpl.NORESIZE$12);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTGraphicalObjectFrameLockingImpl.NORESIZE$12);
            }
            target.set(noResize);
        }
    }
    
    @Override
    public void unsetNoResize() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTGraphicalObjectFrameLockingImpl.NORESIZE$12);
        }
    }
    
    static {
        EXTLST$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "extLst");
        NOGRP$2 = new QName("", "noGrp");
        NODRILLDOWN$4 = new QName("", "noDrilldown");
        NOSELECT$6 = new QName("", "noSelect");
        NOCHANGEASPECT$8 = new QName("", "noChangeAspect");
        NOMOVE$10 = new QName("", "noMove");
        NORESIZE$12 = new QName("", "noResize");
    }
}
