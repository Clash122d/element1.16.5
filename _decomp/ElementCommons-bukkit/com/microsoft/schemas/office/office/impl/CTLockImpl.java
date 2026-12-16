// 
// Decompiled by Procyon v0.6.0
// 

package com.microsoft.schemas.office.office.impl;

import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STTrueFalse;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.apache.xmlbeans.SimpleValue;
import com.microsoft.schemas.vml.STExt;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import com.microsoft.schemas.office.office.CTLock;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTLockImpl extends XmlComplexContentImpl implements CTLock
{
    private static final long serialVersionUID = 1L;
    private static final QName EXT$0;
    private static final QName POSITION$2;
    private static final QName SELECTION$4;
    private static final QName GROUPING$6;
    private static final QName UNGROUPING$8;
    private static final QName ROTATION$10;
    private static final QName CROPPING$12;
    private static final QName VERTICIES$14;
    private static final QName ADJUSTHANDLES$16;
    private static final QName TEXT$18;
    private static final QName ASPECTRATIO$20;
    private static final QName SHAPETYPE$22;
    
    public CTLockImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public STExt.Enum getExt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLockImpl.EXT$0);
            if (target == null) {
                return null;
            }
            return (STExt.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STExt xgetExt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STExt target = null;
            target = (STExt)this.get_store().find_attribute_user(CTLockImpl.EXT$0);
            return target;
        }
    }
    
    @Override
    public boolean isSetExt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTLockImpl.EXT$0) != null;
        }
    }
    
    @Override
    public void setExt(final STExt.Enum ext) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLockImpl.EXT$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTLockImpl.EXT$0);
            }
            target.setEnumValue(ext);
        }
    }
    
    @Override
    public void xsetExt(final STExt ext) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STExt target = null;
            target = (STExt)this.get_store().find_attribute_user(CTLockImpl.EXT$0);
            if (target == null) {
                target = (STExt)this.get_store().add_attribute_user(CTLockImpl.EXT$0);
            }
            target.set(ext);
        }
    }
    
    @Override
    public void unsetExt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTLockImpl.EXT$0);
        }
    }
    
    @Override
    public STTrueFalse.Enum getPosition() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLockImpl.POSITION$2);
            if (target == null) {
                return null;
            }
            return (STTrueFalse.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTrueFalse xgetPosition() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTLockImpl.POSITION$2);
            return target;
        }
    }
    
    @Override
    public boolean isSetPosition() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTLockImpl.POSITION$2) != null;
        }
    }
    
    @Override
    public void setPosition(final STTrueFalse.Enum position) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLockImpl.POSITION$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTLockImpl.POSITION$2);
            }
            target.setEnumValue(position);
        }
    }
    
    @Override
    public void xsetPosition(final STTrueFalse position) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTLockImpl.POSITION$2);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTLockImpl.POSITION$2);
            }
            target.set(position);
        }
    }
    
    @Override
    public void unsetPosition() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTLockImpl.POSITION$2);
        }
    }
    
    @Override
    public STTrueFalse.Enum getSelection() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLockImpl.SELECTION$4);
            if (target == null) {
                return null;
            }
            return (STTrueFalse.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTrueFalse xgetSelection() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTLockImpl.SELECTION$4);
            return target;
        }
    }
    
    @Override
    public boolean isSetSelection() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTLockImpl.SELECTION$4) != null;
        }
    }
    
    @Override
    public void setSelection(final STTrueFalse.Enum selection) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLockImpl.SELECTION$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTLockImpl.SELECTION$4);
            }
            target.setEnumValue(selection);
        }
    }
    
    @Override
    public void xsetSelection(final STTrueFalse selection) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTLockImpl.SELECTION$4);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTLockImpl.SELECTION$4);
            }
            target.set(selection);
        }
    }
    
    @Override
    public void unsetSelection() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTLockImpl.SELECTION$4);
        }
    }
    
    @Override
    public STTrueFalse.Enum getGrouping() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLockImpl.GROUPING$6);
            if (target == null) {
                return null;
            }
            return (STTrueFalse.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTrueFalse xgetGrouping() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTLockImpl.GROUPING$6);
            return target;
        }
    }
    
    @Override
    public boolean isSetGrouping() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTLockImpl.GROUPING$6) != null;
        }
    }
    
    @Override
    public void setGrouping(final STTrueFalse.Enum grouping) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLockImpl.GROUPING$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTLockImpl.GROUPING$6);
            }
            target.setEnumValue(grouping);
        }
    }
    
    @Override
    public void xsetGrouping(final STTrueFalse grouping) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTLockImpl.GROUPING$6);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTLockImpl.GROUPING$6);
            }
            target.set(grouping);
        }
    }
    
    @Override
    public void unsetGrouping() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTLockImpl.GROUPING$6);
        }
    }
    
    @Override
    public STTrueFalse.Enum getUngrouping() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLockImpl.UNGROUPING$8);
            if (target == null) {
                return null;
            }
            return (STTrueFalse.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTrueFalse xgetUngrouping() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTLockImpl.UNGROUPING$8);
            return target;
        }
    }
    
    @Override
    public boolean isSetUngrouping() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTLockImpl.UNGROUPING$8) != null;
        }
    }
    
    @Override
    public void setUngrouping(final STTrueFalse.Enum ungrouping) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLockImpl.UNGROUPING$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTLockImpl.UNGROUPING$8);
            }
            target.setEnumValue(ungrouping);
        }
    }
    
    @Override
    public void xsetUngrouping(final STTrueFalse ungrouping) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTLockImpl.UNGROUPING$8);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTLockImpl.UNGROUPING$8);
            }
            target.set(ungrouping);
        }
    }
    
    @Override
    public void unsetUngrouping() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTLockImpl.UNGROUPING$8);
        }
    }
    
    @Override
    public STTrueFalse.Enum getRotation() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLockImpl.ROTATION$10);
            if (target == null) {
                return null;
            }
            return (STTrueFalse.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTrueFalse xgetRotation() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTLockImpl.ROTATION$10);
            return target;
        }
    }
    
    @Override
    public boolean isSetRotation() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTLockImpl.ROTATION$10) != null;
        }
    }
    
    @Override
    public void setRotation(final STTrueFalse.Enum rotation) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLockImpl.ROTATION$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTLockImpl.ROTATION$10);
            }
            target.setEnumValue(rotation);
        }
    }
    
    @Override
    public void xsetRotation(final STTrueFalse rotation) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTLockImpl.ROTATION$10);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTLockImpl.ROTATION$10);
            }
            target.set(rotation);
        }
    }
    
    @Override
    public void unsetRotation() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTLockImpl.ROTATION$10);
        }
    }
    
    @Override
    public STTrueFalse.Enum getCropping() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLockImpl.CROPPING$12);
            if (target == null) {
                return null;
            }
            return (STTrueFalse.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTrueFalse xgetCropping() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTLockImpl.CROPPING$12);
            return target;
        }
    }
    
    @Override
    public boolean isSetCropping() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTLockImpl.CROPPING$12) != null;
        }
    }
    
    @Override
    public void setCropping(final STTrueFalse.Enum cropping) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLockImpl.CROPPING$12);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTLockImpl.CROPPING$12);
            }
            target.setEnumValue(cropping);
        }
    }
    
    @Override
    public void xsetCropping(final STTrueFalse cropping) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTLockImpl.CROPPING$12);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTLockImpl.CROPPING$12);
            }
            target.set(cropping);
        }
    }
    
    @Override
    public void unsetCropping() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTLockImpl.CROPPING$12);
        }
    }
    
    @Override
    public STTrueFalse.Enum getVerticies() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLockImpl.VERTICIES$14);
            if (target == null) {
                return null;
            }
            return (STTrueFalse.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTrueFalse xgetVerticies() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTLockImpl.VERTICIES$14);
            return target;
        }
    }
    
    @Override
    public boolean isSetVerticies() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTLockImpl.VERTICIES$14) != null;
        }
    }
    
    @Override
    public void setVerticies(final STTrueFalse.Enum verticies) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLockImpl.VERTICIES$14);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTLockImpl.VERTICIES$14);
            }
            target.setEnumValue(verticies);
        }
    }
    
    @Override
    public void xsetVerticies(final STTrueFalse verticies) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTLockImpl.VERTICIES$14);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTLockImpl.VERTICIES$14);
            }
            target.set(verticies);
        }
    }
    
    @Override
    public void unsetVerticies() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTLockImpl.VERTICIES$14);
        }
    }
    
    @Override
    public STTrueFalse.Enum getAdjusthandles() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLockImpl.ADJUSTHANDLES$16);
            if (target == null) {
                return null;
            }
            return (STTrueFalse.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTrueFalse xgetAdjusthandles() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTLockImpl.ADJUSTHANDLES$16);
            return target;
        }
    }
    
    @Override
    public boolean isSetAdjusthandles() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTLockImpl.ADJUSTHANDLES$16) != null;
        }
    }
    
    @Override
    public void setAdjusthandles(final STTrueFalse.Enum adjusthandles) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLockImpl.ADJUSTHANDLES$16);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTLockImpl.ADJUSTHANDLES$16);
            }
            target.setEnumValue(adjusthandles);
        }
    }
    
    @Override
    public void xsetAdjusthandles(final STTrueFalse adjusthandles) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTLockImpl.ADJUSTHANDLES$16);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTLockImpl.ADJUSTHANDLES$16);
            }
            target.set(adjusthandles);
        }
    }
    
    @Override
    public void unsetAdjusthandles() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTLockImpl.ADJUSTHANDLES$16);
        }
    }
    
    @Override
    public STTrueFalse.Enum getText() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLockImpl.TEXT$18);
            if (target == null) {
                return null;
            }
            return (STTrueFalse.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTrueFalse xgetText() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTLockImpl.TEXT$18);
            return target;
        }
    }
    
    @Override
    public boolean isSetText() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTLockImpl.TEXT$18) != null;
        }
    }
    
    @Override
    public void setText(final STTrueFalse.Enum text) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLockImpl.TEXT$18);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTLockImpl.TEXT$18);
            }
            target.setEnumValue(text);
        }
    }
    
    @Override
    public void xsetText(final STTrueFalse text) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTLockImpl.TEXT$18);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTLockImpl.TEXT$18);
            }
            target.set(text);
        }
    }
    
    @Override
    public void unsetText() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTLockImpl.TEXT$18);
        }
    }
    
    @Override
    public STTrueFalse.Enum getAspectratio() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLockImpl.ASPECTRATIO$20);
            if (target == null) {
                return null;
            }
            return (STTrueFalse.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTrueFalse xgetAspectratio() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTLockImpl.ASPECTRATIO$20);
            return target;
        }
    }
    
    @Override
    public boolean isSetAspectratio() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTLockImpl.ASPECTRATIO$20) != null;
        }
    }
    
    @Override
    public void setAspectratio(final STTrueFalse.Enum aspectratio) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLockImpl.ASPECTRATIO$20);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTLockImpl.ASPECTRATIO$20);
            }
            target.setEnumValue(aspectratio);
        }
    }
    
    @Override
    public void xsetAspectratio(final STTrueFalse aspectratio) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTLockImpl.ASPECTRATIO$20);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTLockImpl.ASPECTRATIO$20);
            }
            target.set(aspectratio);
        }
    }
    
    @Override
    public void unsetAspectratio() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTLockImpl.ASPECTRATIO$20);
        }
    }
    
    @Override
    public STTrueFalse.Enum getShapetype() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLockImpl.SHAPETYPE$22);
            if (target == null) {
                return null;
            }
            return (STTrueFalse.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTrueFalse xgetShapetype() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTLockImpl.SHAPETYPE$22);
            return target;
        }
    }
    
    @Override
    public boolean isSetShapetype() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTLockImpl.SHAPETYPE$22) != null;
        }
    }
    
    @Override
    public void setShapetype(final STTrueFalse.Enum shapetype) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLockImpl.SHAPETYPE$22);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTLockImpl.SHAPETYPE$22);
            }
            target.setEnumValue(shapetype);
        }
    }
    
    @Override
    public void xsetShapetype(final STTrueFalse shapetype) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTLockImpl.SHAPETYPE$22);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTLockImpl.SHAPETYPE$22);
            }
            target.set(shapetype);
        }
    }
    
    @Override
    public void unsetShapetype() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTLockImpl.SHAPETYPE$22);
        }
    }
    
    static {
        EXT$0 = new QName("urn:schemas-microsoft-com:vml", "ext");
        POSITION$2 = new QName("", "position");
        SELECTION$4 = new QName("", "selection");
        GROUPING$6 = new QName("", "grouping");
        UNGROUPING$8 = new QName("", "ungrouping");
        ROTATION$10 = new QName("", "rotation");
        CROPPING$12 = new QName("", "cropping");
        VERTICIES$14 = new QName("", "verticies");
        ADJUSTHANDLES$16 = new QName("", "adjusthandles");
        TEXT$18 = new QName("", "text");
        ASPECTRATIO$20 = new QName("", "aspectratio");
        SHAPETYPE$22 = new QName("", "shapetype");
    }
}
