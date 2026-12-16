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
import org.openxmlformats.schemas.drawingml.x2006.main.CTPictureLocking;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTPictureLockingImpl extends XmlComplexContentImpl implements CTPictureLocking
{
    private static final long serialVersionUID = 1L;
    private static final QName EXTLST$0;
    private static final QName NOGRP$2;
    private static final QName NOSELECT$4;
    private static final QName NOROT$6;
    private static final QName NOCHANGEASPECT$8;
    private static final QName NOMOVE$10;
    private static final QName NORESIZE$12;
    private static final QName NOEDITPOINTS$14;
    private static final QName NOADJUSTHANDLES$16;
    private static final QName NOCHANGEARROWHEADS$18;
    private static final QName NOCHANGESHAPETYPE$20;
    private static final QName NOCROP$22;
    
    public CTPictureLockingImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTOfficeArtExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOfficeArtExtensionList target = null;
            target = (CTOfficeArtExtensionList)this.get_store().find_element_user(CTPictureLockingImpl.EXTLST$0, 0);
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
            return this.get_store().count_elements(CTPictureLockingImpl.EXTLST$0) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTOfficeArtExtensionList extLst) {
        this.generatedSetterHelperImpl(extLst, CTPictureLockingImpl.EXTLST$0, 0, (short)1);
    }
    
    @Override
    public CTOfficeArtExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOfficeArtExtensionList target = null;
            target = (CTOfficeArtExtensionList)this.get_store().add_element_user(CTPictureLockingImpl.EXTLST$0);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPictureLockingImpl.EXTLST$0, 0);
        }
    }
    
    @Override
    public boolean getNoGrp() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPictureLockingImpl.NOGRP$2);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPictureLockingImpl.NOGRP$2);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetNoGrp() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPictureLockingImpl.NOGRP$2);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPictureLockingImpl.NOGRP$2);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetNoGrp() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPictureLockingImpl.NOGRP$2) != null;
        }
    }
    
    @Override
    public void setNoGrp(final boolean noGrp) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPictureLockingImpl.NOGRP$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPictureLockingImpl.NOGRP$2);
            }
            target.setBooleanValue(noGrp);
        }
    }
    
    @Override
    public void xsetNoGrp(final XmlBoolean noGrp) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPictureLockingImpl.NOGRP$2);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPictureLockingImpl.NOGRP$2);
            }
            target.set(noGrp);
        }
    }
    
    @Override
    public void unsetNoGrp() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPictureLockingImpl.NOGRP$2);
        }
    }
    
    @Override
    public boolean getNoSelect() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPictureLockingImpl.NOSELECT$4);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPictureLockingImpl.NOSELECT$4);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetNoSelect() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPictureLockingImpl.NOSELECT$4);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPictureLockingImpl.NOSELECT$4);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetNoSelect() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPictureLockingImpl.NOSELECT$4) != null;
        }
    }
    
    @Override
    public void setNoSelect(final boolean noSelect) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPictureLockingImpl.NOSELECT$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPictureLockingImpl.NOSELECT$4);
            }
            target.setBooleanValue(noSelect);
        }
    }
    
    @Override
    public void xsetNoSelect(final XmlBoolean noSelect) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPictureLockingImpl.NOSELECT$4);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPictureLockingImpl.NOSELECT$4);
            }
            target.set(noSelect);
        }
    }
    
    @Override
    public void unsetNoSelect() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPictureLockingImpl.NOSELECT$4);
        }
    }
    
    @Override
    public boolean getNoRot() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPictureLockingImpl.NOROT$6);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPictureLockingImpl.NOROT$6);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetNoRot() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPictureLockingImpl.NOROT$6);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPictureLockingImpl.NOROT$6);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetNoRot() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPictureLockingImpl.NOROT$6) != null;
        }
    }
    
    @Override
    public void setNoRot(final boolean noRot) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPictureLockingImpl.NOROT$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPictureLockingImpl.NOROT$6);
            }
            target.setBooleanValue(noRot);
        }
    }
    
    @Override
    public void xsetNoRot(final XmlBoolean noRot) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPictureLockingImpl.NOROT$6);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPictureLockingImpl.NOROT$6);
            }
            target.set(noRot);
        }
    }
    
    @Override
    public void unsetNoRot() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPictureLockingImpl.NOROT$6);
        }
    }
    
    @Override
    public boolean getNoChangeAspect() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPictureLockingImpl.NOCHANGEASPECT$8);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPictureLockingImpl.NOCHANGEASPECT$8);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetNoChangeAspect() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPictureLockingImpl.NOCHANGEASPECT$8);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPictureLockingImpl.NOCHANGEASPECT$8);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetNoChangeAspect() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPictureLockingImpl.NOCHANGEASPECT$8) != null;
        }
    }
    
    @Override
    public void setNoChangeAspect(final boolean noChangeAspect) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPictureLockingImpl.NOCHANGEASPECT$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPictureLockingImpl.NOCHANGEASPECT$8);
            }
            target.setBooleanValue(noChangeAspect);
        }
    }
    
    @Override
    public void xsetNoChangeAspect(final XmlBoolean noChangeAspect) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPictureLockingImpl.NOCHANGEASPECT$8);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPictureLockingImpl.NOCHANGEASPECT$8);
            }
            target.set(noChangeAspect);
        }
    }
    
    @Override
    public void unsetNoChangeAspect() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPictureLockingImpl.NOCHANGEASPECT$8);
        }
    }
    
    @Override
    public boolean getNoMove() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPictureLockingImpl.NOMOVE$10);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPictureLockingImpl.NOMOVE$10);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetNoMove() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPictureLockingImpl.NOMOVE$10);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPictureLockingImpl.NOMOVE$10);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetNoMove() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPictureLockingImpl.NOMOVE$10) != null;
        }
    }
    
    @Override
    public void setNoMove(final boolean noMove) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPictureLockingImpl.NOMOVE$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPictureLockingImpl.NOMOVE$10);
            }
            target.setBooleanValue(noMove);
        }
    }
    
    @Override
    public void xsetNoMove(final XmlBoolean noMove) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPictureLockingImpl.NOMOVE$10);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPictureLockingImpl.NOMOVE$10);
            }
            target.set(noMove);
        }
    }
    
    @Override
    public void unsetNoMove() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPictureLockingImpl.NOMOVE$10);
        }
    }
    
    @Override
    public boolean getNoResize() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPictureLockingImpl.NORESIZE$12);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPictureLockingImpl.NORESIZE$12);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetNoResize() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPictureLockingImpl.NORESIZE$12);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPictureLockingImpl.NORESIZE$12);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetNoResize() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPictureLockingImpl.NORESIZE$12) != null;
        }
    }
    
    @Override
    public void setNoResize(final boolean noResize) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPictureLockingImpl.NORESIZE$12);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPictureLockingImpl.NORESIZE$12);
            }
            target.setBooleanValue(noResize);
        }
    }
    
    @Override
    public void xsetNoResize(final XmlBoolean noResize) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPictureLockingImpl.NORESIZE$12);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPictureLockingImpl.NORESIZE$12);
            }
            target.set(noResize);
        }
    }
    
    @Override
    public void unsetNoResize() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPictureLockingImpl.NORESIZE$12);
        }
    }
    
    @Override
    public boolean getNoEditPoints() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPictureLockingImpl.NOEDITPOINTS$14);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPictureLockingImpl.NOEDITPOINTS$14);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetNoEditPoints() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPictureLockingImpl.NOEDITPOINTS$14);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPictureLockingImpl.NOEDITPOINTS$14);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetNoEditPoints() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPictureLockingImpl.NOEDITPOINTS$14) != null;
        }
    }
    
    @Override
    public void setNoEditPoints(final boolean noEditPoints) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPictureLockingImpl.NOEDITPOINTS$14);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPictureLockingImpl.NOEDITPOINTS$14);
            }
            target.setBooleanValue(noEditPoints);
        }
    }
    
    @Override
    public void xsetNoEditPoints(final XmlBoolean noEditPoints) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPictureLockingImpl.NOEDITPOINTS$14);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPictureLockingImpl.NOEDITPOINTS$14);
            }
            target.set(noEditPoints);
        }
    }
    
    @Override
    public void unsetNoEditPoints() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPictureLockingImpl.NOEDITPOINTS$14);
        }
    }
    
    @Override
    public boolean getNoAdjustHandles() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPictureLockingImpl.NOADJUSTHANDLES$16);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPictureLockingImpl.NOADJUSTHANDLES$16);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetNoAdjustHandles() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPictureLockingImpl.NOADJUSTHANDLES$16);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPictureLockingImpl.NOADJUSTHANDLES$16);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetNoAdjustHandles() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPictureLockingImpl.NOADJUSTHANDLES$16) != null;
        }
    }
    
    @Override
    public void setNoAdjustHandles(final boolean noAdjustHandles) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPictureLockingImpl.NOADJUSTHANDLES$16);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPictureLockingImpl.NOADJUSTHANDLES$16);
            }
            target.setBooleanValue(noAdjustHandles);
        }
    }
    
    @Override
    public void xsetNoAdjustHandles(final XmlBoolean noAdjustHandles) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPictureLockingImpl.NOADJUSTHANDLES$16);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPictureLockingImpl.NOADJUSTHANDLES$16);
            }
            target.set(noAdjustHandles);
        }
    }
    
    @Override
    public void unsetNoAdjustHandles() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPictureLockingImpl.NOADJUSTHANDLES$16);
        }
    }
    
    @Override
    public boolean getNoChangeArrowheads() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPictureLockingImpl.NOCHANGEARROWHEADS$18);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPictureLockingImpl.NOCHANGEARROWHEADS$18);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetNoChangeArrowheads() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPictureLockingImpl.NOCHANGEARROWHEADS$18);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPictureLockingImpl.NOCHANGEARROWHEADS$18);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetNoChangeArrowheads() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPictureLockingImpl.NOCHANGEARROWHEADS$18) != null;
        }
    }
    
    @Override
    public void setNoChangeArrowheads(final boolean noChangeArrowheads) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPictureLockingImpl.NOCHANGEARROWHEADS$18);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPictureLockingImpl.NOCHANGEARROWHEADS$18);
            }
            target.setBooleanValue(noChangeArrowheads);
        }
    }
    
    @Override
    public void xsetNoChangeArrowheads(final XmlBoolean noChangeArrowheads) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPictureLockingImpl.NOCHANGEARROWHEADS$18);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPictureLockingImpl.NOCHANGEARROWHEADS$18);
            }
            target.set(noChangeArrowheads);
        }
    }
    
    @Override
    public void unsetNoChangeArrowheads() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPictureLockingImpl.NOCHANGEARROWHEADS$18);
        }
    }
    
    @Override
    public boolean getNoChangeShapeType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPictureLockingImpl.NOCHANGESHAPETYPE$20);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPictureLockingImpl.NOCHANGESHAPETYPE$20);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetNoChangeShapeType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPictureLockingImpl.NOCHANGESHAPETYPE$20);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPictureLockingImpl.NOCHANGESHAPETYPE$20);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetNoChangeShapeType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPictureLockingImpl.NOCHANGESHAPETYPE$20) != null;
        }
    }
    
    @Override
    public void setNoChangeShapeType(final boolean noChangeShapeType) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPictureLockingImpl.NOCHANGESHAPETYPE$20);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPictureLockingImpl.NOCHANGESHAPETYPE$20);
            }
            target.setBooleanValue(noChangeShapeType);
        }
    }
    
    @Override
    public void xsetNoChangeShapeType(final XmlBoolean noChangeShapeType) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPictureLockingImpl.NOCHANGESHAPETYPE$20);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPictureLockingImpl.NOCHANGESHAPETYPE$20);
            }
            target.set(noChangeShapeType);
        }
    }
    
    @Override
    public void unsetNoChangeShapeType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPictureLockingImpl.NOCHANGESHAPETYPE$20);
        }
    }
    
    @Override
    public boolean getNoCrop() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPictureLockingImpl.NOCROP$22);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPictureLockingImpl.NOCROP$22);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetNoCrop() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPictureLockingImpl.NOCROP$22);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPictureLockingImpl.NOCROP$22);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetNoCrop() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPictureLockingImpl.NOCROP$22) != null;
        }
    }
    
    @Override
    public void setNoCrop(final boolean noCrop) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPictureLockingImpl.NOCROP$22);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPictureLockingImpl.NOCROP$22);
            }
            target.setBooleanValue(noCrop);
        }
    }
    
    @Override
    public void xsetNoCrop(final XmlBoolean noCrop) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPictureLockingImpl.NOCROP$22);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPictureLockingImpl.NOCROP$22);
            }
            target.set(noCrop);
        }
    }
    
    @Override
    public void unsetNoCrop() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPictureLockingImpl.NOCROP$22);
        }
    }
    
    static {
        EXTLST$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "extLst");
        NOGRP$2 = new QName("", "noGrp");
        NOSELECT$4 = new QName("", "noSelect");
        NOROT$6 = new QName("", "noRot");
        NOCHANGEASPECT$8 = new QName("", "noChangeAspect");
        NOMOVE$10 = new QName("", "noMove");
        NORESIZE$12 = new QName("", "noResize");
        NOEDITPOINTS$14 = new QName("", "noEditPoints");
        NOADJUSTHANDLES$16 = new QName("", "noAdjustHandles");
        NOCHANGEARROWHEADS$18 = new QName("", "noChangeArrowheads");
        NOCHANGESHAPETYPE$20 = new QName("", "noChangeShapeType");
        NOCROP$22 = new QName("", "noCrop");
    }
}
