// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.presentationml.x2006.main.impl;

import org.openxmlformats.schemas.presentationml.x2006.main.STTLTimeNodeType;
import org.apache.xmlbeans.XmlUnsignedInt;
import org.openxmlformats.schemas.presentationml.x2006.main.STTLTimeNodeMasterRelation;
import org.apache.xmlbeans.XmlString;
import org.openxmlformats.schemas.presentationml.x2006.main.STTLTimeNodeSyncType;
import org.openxmlformats.schemas.presentationml.x2006.main.STTLTimeNodeFillType;
import org.openxmlformats.schemas.presentationml.x2006.main.STTLTimeNodeRestartType;
import org.apache.xmlbeans.XmlBoolean;
import org.openxmlformats.schemas.drawingml.x2006.main.STPositiveFixedPercentage;
import org.openxmlformats.schemas.drawingml.x2006.main.STPercentage;
import org.openxmlformats.schemas.presentationml.x2006.main.STTLTime;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.openxmlformats.schemas.presentationml.x2006.main.STTLTimeNodePresetClassType;
import org.apache.xmlbeans.XmlInt;
import org.openxmlformats.schemas.presentationml.x2006.main.STTLTimeNodeID;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.presentationml.x2006.main.CTTimeNodeList;
import org.openxmlformats.schemas.presentationml.x2006.main.CTTLIterateData;
import org.openxmlformats.schemas.presentationml.x2006.main.CTTLTimeCondition;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.presentationml.x2006.main.CTTLTimeConditionList;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.presentationml.x2006.main.CTTLCommonTimeNodeData;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTTLCommonTimeNodeDataImpl extends XmlComplexContentImpl implements CTTLCommonTimeNodeData
{
    private static final long serialVersionUID = 1L;
    private static final QName STCONDLST$0;
    private static final QName ENDCONDLST$2;
    private static final QName ENDSYNC$4;
    private static final QName ITERATE$6;
    private static final QName CHILDTNLST$8;
    private static final QName SUBTNLST$10;
    private static final QName ID$12;
    private static final QName PRESETID$14;
    private static final QName PRESETCLASS$16;
    private static final QName PRESETSUBTYPE$18;
    private static final QName DUR$20;
    private static final QName REPEATCOUNT$22;
    private static final QName REPEATDUR$24;
    private static final QName SPD$26;
    private static final QName ACCEL$28;
    private static final QName DECEL$30;
    private static final QName AUTOREV$32;
    private static final QName RESTART$34;
    private static final QName FILL$36;
    private static final QName SYNCBEHAVIOR$38;
    private static final QName TMFILTER$40;
    private static final QName EVTFILTER$42;
    private static final QName DISPLAY$44;
    private static final QName MASTERREL$46;
    private static final QName BLDLVL$48;
    private static final QName GRPID$50;
    private static final QName AFTEREFFECT$52;
    private static final QName NODETYPE$54;
    private static final QName NODEPH$56;
    
    public CTTLCommonTimeNodeDataImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTTLTimeConditionList getStCondLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTLTimeConditionList target = null;
            target = (CTTLTimeConditionList)this.get_store().find_element_user(CTTLCommonTimeNodeDataImpl.STCONDLST$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetStCondLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTLCommonTimeNodeDataImpl.STCONDLST$0) != 0;
        }
    }
    
    @Override
    public void setStCondLst(final CTTLTimeConditionList stCondLst) {
        this.generatedSetterHelperImpl(stCondLst, CTTLCommonTimeNodeDataImpl.STCONDLST$0, 0, (short)1);
    }
    
    @Override
    public CTTLTimeConditionList addNewStCondLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTLTimeConditionList target = null;
            target = (CTTLTimeConditionList)this.get_store().add_element_user(CTTLCommonTimeNodeDataImpl.STCONDLST$0);
            return target;
        }
    }
    
    @Override
    public void unsetStCondLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTLCommonTimeNodeDataImpl.STCONDLST$0, 0);
        }
    }
    
    @Override
    public CTTLTimeConditionList getEndCondLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTLTimeConditionList target = null;
            target = (CTTLTimeConditionList)this.get_store().find_element_user(CTTLCommonTimeNodeDataImpl.ENDCONDLST$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetEndCondLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTLCommonTimeNodeDataImpl.ENDCONDLST$2) != 0;
        }
    }
    
    @Override
    public void setEndCondLst(final CTTLTimeConditionList endCondLst) {
        this.generatedSetterHelperImpl(endCondLst, CTTLCommonTimeNodeDataImpl.ENDCONDLST$2, 0, (short)1);
    }
    
    @Override
    public CTTLTimeConditionList addNewEndCondLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTLTimeConditionList target = null;
            target = (CTTLTimeConditionList)this.get_store().add_element_user(CTTLCommonTimeNodeDataImpl.ENDCONDLST$2);
            return target;
        }
    }
    
    @Override
    public void unsetEndCondLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTLCommonTimeNodeDataImpl.ENDCONDLST$2, 0);
        }
    }
    
    @Override
    public CTTLTimeCondition getEndSync() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTLTimeCondition target = null;
            target = (CTTLTimeCondition)this.get_store().find_element_user(CTTLCommonTimeNodeDataImpl.ENDSYNC$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetEndSync() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTLCommonTimeNodeDataImpl.ENDSYNC$4) != 0;
        }
    }
    
    @Override
    public void setEndSync(final CTTLTimeCondition endSync) {
        this.generatedSetterHelperImpl(endSync, CTTLCommonTimeNodeDataImpl.ENDSYNC$4, 0, (short)1);
    }
    
    @Override
    public CTTLTimeCondition addNewEndSync() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTLTimeCondition target = null;
            target = (CTTLTimeCondition)this.get_store().add_element_user(CTTLCommonTimeNodeDataImpl.ENDSYNC$4);
            return target;
        }
    }
    
    @Override
    public void unsetEndSync() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTLCommonTimeNodeDataImpl.ENDSYNC$4, 0);
        }
    }
    
    @Override
    public CTTLIterateData getIterate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTLIterateData target = null;
            target = (CTTLIterateData)this.get_store().find_element_user(CTTLCommonTimeNodeDataImpl.ITERATE$6, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetIterate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTLCommonTimeNodeDataImpl.ITERATE$6) != 0;
        }
    }
    
    @Override
    public void setIterate(final CTTLIterateData iterate) {
        this.generatedSetterHelperImpl((XmlObject)iterate, CTTLCommonTimeNodeDataImpl.ITERATE$6, 0, (short)1);
    }
    
    @Override
    public CTTLIterateData addNewIterate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTLIterateData target = null;
            target = (CTTLIterateData)this.get_store().add_element_user(CTTLCommonTimeNodeDataImpl.ITERATE$6);
            return target;
        }
    }
    
    @Override
    public void unsetIterate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTLCommonTimeNodeDataImpl.ITERATE$6, 0);
        }
    }
    
    @Override
    public CTTimeNodeList getChildTnLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTimeNodeList target = null;
            target = (CTTimeNodeList)this.get_store().find_element_user(CTTLCommonTimeNodeDataImpl.CHILDTNLST$8, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetChildTnLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTLCommonTimeNodeDataImpl.CHILDTNLST$8) != 0;
        }
    }
    
    @Override
    public void setChildTnLst(final CTTimeNodeList childTnLst) {
        this.generatedSetterHelperImpl(childTnLst, CTTLCommonTimeNodeDataImpl.CHILDTNLST$8, 0, (short)1);
    }
    
    @Override
    public CTTimeNodeList addNewChildTnLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTimeNodeList target = null;
            target = (CTTimeNodeList)this.get_store().add_element_user(CTTLCommonTimeNodeDataImpl.CHILDTNLST$8);
            return target;
        }
    }
    
    @Override
    public void unsetChildTnLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTLCommonTimeNodeDataImpl.CHILDTNLST$8, 0);
        }
    }
    
    @Override
    public CTTimeNodeList getSubTnLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTimeNodeList target = null;
            target = (CTTimeNodeList)this.get_store().find_element_user(CTTLCommonTimeNodeDataImpl.SUBTNLST$10, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSubTnLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTLCommonTimeNodeDataImpl.SUBTNLST$10) != 0;
        }
    }
    
    @Override
    public void setSubTnLst(final CTTimeNodeList subTnLst) {
        this.generatedSetterHelperImpl(subTnLst, CTTLCommonTimeNodeDataImpl.SUBTNLST$10, 0, (short)1);
    }
    
    @Override
    public CTTimeNodeList addNewSubTnLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTimeNodeList target = null;
            target = (CTTimeNodeList)this.get_store().add_element_user(CTTLCommonTimeNodeDataImpl.SUBTNLST$10);
            return target;
        }
    }
    
    @Override
    public void unsetSubTnLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTLCommonTimeNodeDataImpl.SUBTNLST$10, 0);
        }
    }
    
    @Override
    public long getId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.ID$12);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public STTLTimeNodeID xgetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTLTimeNodeID target = null;
            target = (STTLTimeNodeID)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.ID$12);
            return target;
        }
    }
    
    @Override
    public boolean isSetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.ID$12) != null;
        }
    }
    
    @Override
    public void setId(final long id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.ID$12);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTLCommonTimeNodeDataImpl.ID$12);
            }
            target.setLongValue(id);
        }
    }
    
    @Override
    public void xsetId(final STTLTimeNodeID id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTLTimeNodeID target = null;
            target = (STTLTimeNodeID)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.ID$12);
            if (target == null) {
                target = (STTLTimeNodeID)this.get_store().add_attribute_user(CTTLCommonTimeNodeDataImpl.ID$12);
            }
            target.set((XmlObject)id);
        }
    }
    
    @Override
    public void unsetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTLCommonTimeNodeDataImpl.ID$12);
        }
    }
    
    @Override
    public int getPresetID() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.PRESETID$14);
            if (target == null) {
                return 0;
            }
            return target.getIntValue();
        }
    }
    
    @Override
    public XmlInt xgetPresetID() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInt target = null;
            target = (XmlInt)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.PRESETID$14);
            return target;
        }
    }
    
    @Override
    public boolean isSetPresetID() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.PRESETID$14) != null;
        }
    }
    
    @Override
    public void setPresetID(final int presetID) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.PRESETID$14);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTLCommonTimeNodeDataImpl.PRESETID$14);
            }
            target.setIntValue(presetID);
        }
    }
    
    @Override
    public void xsetPresetID(final XmlInt presetID) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInt target = null;
            target = (XmlInt)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.PRESETID$14);
            if (target == null) {
                target = (XmlInt)this.get_store().add_attribute_user(CTTLCommonTimeNodeDataImpl.PRESETID$14);
            }
            target.set(presetID);
        }
    }
    
    @Override
    public void unsetPresetID() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTLCommonTimeNodeDataImpl.PRESETID$14);
        }
    }
    
    @Override
    public STTLTimeNodePresetClassType.Enum getPresetClass() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.PRESETCLASS$16);
            if (target == null) {
                return null;
            }
            return (STTLTimeNodePresetClassType.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTLTimeNodePresetClassType xgetPresetClass() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTLTimeNodePresetClassType target = null;
            target = (STTLTimeNodePresetClassType)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.PRESETCLASS$16);
            return target;
        }
    }
    
    @Override
    public boolean isSetPresetClass() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.PRESETCLASS$16) != null;
        }
    }
    
    @Override
    public void setPresetClass(final STTLTimeNodePresetClassType.Enum presetClass) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.PRESETCLASS$16);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTLCommonTimeNodeDataImpl.PRESETCLASS$16);
            }
            target.setEnumValue((StringEnumAbstractBase)presetClass);
        }
    }
    
    @Override
    public void xsetPresetClass(final STTLTimeNodePresetClassType presetClass) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTLTimeNodePresetClassType target = null;
            target = (STTLTimeNodePresetClassType)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.PRESETCLASS$16);
            if (target == null) {
                target = (STTLTimeNodePresetClassType)this.get_store().add_attribute_user(CTTLCommonTimeNodeDataImpl.PRESETCLASS$16);
            }
            target.set((XmlObject)presetClass);
        }
    }
    
    @Override
    public void unsetPresetClass() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTLCommonTimeNodeDataImpl.PRESETCLASS$16);
        }
    }
    
    @Override
    public int getPresetSubtype() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.PRESETSUBTYPE$18);
            if (target == null) {
                return 0;
            }
            return target.getIntValue();
        }
    }
    
    @Override
    public XmlInt xgetPresetSubtype() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInt target = null;
            target = (XmlInt)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.PRESETSUBTYPE$18);
            return target;
        }
    }
    
    @Override
    public boolean isSetPresetSubtype() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.PRESETSUBTYPE$18) != null;
        }
    }
    
    @Override
    public void setPresetSubtype(final int presetSubtype) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.PRESETSUBTYPE$18);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTLCommonTimeNodeDataImpl.PRESETSUBTYPE$18);
            }
            target.setIntValue(presetSubtype);
        }
    }
    
    @Override
    public void xsetPresetSubtype(final XmlInt presetSubtype) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInt target = null;
            target = (XmlInt)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.PRESETSUBTYPE$18);
            if (target == null) {
                target = (XmlInt)this.get_store().add_attribute_user(CTTLCommonTimeNodeDataImpl.PRESETSUBTYPE$18);
            }
            target.set(presetSubtype);
        }
    }
    
    @Override
    public void unsetPresetSubtype() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTLCommonTimeNodeDataImpl.PRESETSUBTYPE$18);
        }
    }
    
    @Override
    public Object getDur() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.DUR$20);
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STTLTime xgetDur() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTLTime target = null;
            target = (STTLTime)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.DUR$20);
            return target;
        }
    }
    
    @Override
    public boolean isSetDur() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.DUR$20) != null;
        }
    }
    
    @Override
    public void setDur(final Object dur) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.DUR$20);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTLCommonTimeNodeDataImpl.DUR$20);
            }
            target.setObjectValue(dur);
        }
    }
    
    @Override
    public void xsetDur(final STTLTime dur) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTLTime target = null;
            target = (STTLTime)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.DUR$20);
            if (target == null) {
                target = (STTLTime)this.get_store().add_attribute_user(CTTLCommonTimeNodeDataImpl.DUR$20);
            }
            target.set(dur);
        }
    }
    
    @Override
    public void unsetDur() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTLCommonTimeNodeDataImpl.DUR$20);
        }
    }
    
    @Override
    public Object getRepeatCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.REPEATCOUNT$22);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTTLCommonTimeNodeDataImpl.REPEATCOUNT$22);
            }
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STTLTime xgetRepeatCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTLTime target = null;
            target = (STTLTime)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.REPEATCOUNT$22);
            if (target == null) {
                target = (STTLTime)this.get_default_attribute_value(CTTLCommonTimeNodeDataImpl.REPEATCOUNT$22);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetRepeatCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.REPEATCOUNT$22) != null;
        }
    }
    
    @Override
    public void setRepeatCount(final Object repeatCount) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.REPEATCOUNT$22);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTLCommonTimeNodeDataImpl.REPEATCOUNT$22);
            }
            target.setObjectValue(repeatCount);
        }
    }
    
    @Override
    public void xsetRepeatCount(final STTLTime repeatCount) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTLTime target = null;
            target = (STTLTime)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.REPEATCOUNT$22);
            if (target == null) {
                target = (STTLTime)this.get_store().add_attribute_user(CTTLCommonTimeNodeDataImpl.REPEATCOUNT$22);
            }
            target.set(repeatCount);
        }
    }
    
    @Override
    public void unsetRepeatCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTLCommonTimeNodeDataImpl.REPEATCOUNT$22);
        }
    }
    
    @Override
    public Object getRepeatDur() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.REPEATDUR$24);
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STTLTime xgetRepeatDur() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTLTime target = null;
            target = (STTLTime)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.REPEATDUR$24);
            return target;
        }
    }
    
    @Override
    public boolean isSetRepeatDur() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.REPEATDUR$24) != null;
        }
    }
    
    @Override
    public void setRepeatDur(final Object repeatDur) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.REPEATDUR$24);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTLCommonTimeNodeDataImpl.REPEATDUR$24);
            }
            target.setObjectValue(repeatDur);
        }
    }
    
    @Override
    public void xsetRepeatDur(final STTLTime repeatDur) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTLTime target = null;
            target = (STTLTime)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.REPEATDUR$24);
            if (target == null) {
                target = (STTLTime)this.get_store().add_attribute_user(CTTLCommonTimeNodeDataImpl.REPEATDUR$24);
            }
            target.set(repeatDur);
        }
    }
    
    @Override
    public void unsetRepeatDur() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTLCommonTimeNodeDataImpl.REPEATDUR$24);
        }
    }
    
    @Override
    public Object getSpd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.SPD$26);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTTLCommonTimeNodeDataImpl.SPD$26);
            }
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STPercentage xgetSpd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPercentage target = null;
            target = (STPercentage)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.SPD$26);
            if (target == null) {
                target = (STPercentage)this.get_default_attribute_value(CTTLCommonTimeNodeDataImpl.SPD$26);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSpd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.SPD$26) != null;
        }
    }
    
    @Override
    public void setSpd(final Object spd) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.SPD$26);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTLCommonTimeNodeDataImpl.SPD$26);
            }
            target.setObjectValue(spd);
        }
    }
    
    @Override
    public void xsetSpd(final STPercentage spd) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPercentage target = null;
            target = (STPercentage)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.SPD$26);
            if (target == null) {
                target = (STPercentage)this.get_store().add_attribute_user(CTTLCommonTimeNodeDataImpl.SPD$26);
            }
            target.set(spd);
        }
    }
    
    @Override
    public void unsetSpd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTLCommonTimeNodeDataImpl.SPD$26);
        }
    }
    
    @Override
    public Object getAccel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.ACCEL$28);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTTLCommonTimeNodeDataImpl.ACCEL$28);
            }
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STPositiveFixedPercentage xgetAccel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPositiveFixedPercentage target = null;
            target = (STPositiveFixedPercentage)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.ACCEL$28);
            if (target == null) {
                target = (STPositiveFixedPercentage)this.get_default_attribute_value(CTTLCommonTimeNodeDataImpl.ACCEL$28);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetAccel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.ACCEL$28) != null;
        }
    }
    
    @Override
    public void setAccel(final Object accel) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.ACCEL$28);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTLCommonTimeNodeDataImpl.ACCEL$28);
            }
            target.setObjectValue(accel);
        }
    }
    
    @Override
    public void xsetAccel(final STPositiveFixedPercentage accel) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPositiveFixedPercentage target = null;
            target = (STPositiveFixedPercentage)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.ACCEL$28);
            if (target == null) {
                target = (STPositiveFixedPercentage)this.get_store().add_attribute_user(CTTLCommonTimeNodeDataImpl.ACCEL$28);
            }
            target.set(accel);
        }
    }
    
    @Override
    public void unsetAccel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTLCommonTimeNodeDataImpl.ACCEL$28);
        }
    }
    
    @Override
    public Object getDecel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.DECEL$30);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTTLCommonTimeNodeDataImpl.DECEL$30);
            }
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STPositiveFixedPercentage xgetDecel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPositiveFixedPercentage target = null;
            target = (STPositiveFixedPercentage)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.DECEL$30);
            if (target == null) {
                target = (STPositiveFixedPercentage)this.get_default_attribute_value(CTTLCommonTimeNodeDataImpl.DECEL$30);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDecel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.DECEL$30) != null;
        }
    }
    
    @Override
    public void setDecel(final Object decel) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.DECEL$30);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTLCommonTimeNodeDataImpl.DECEL$30);
            }
            target.setObjectValue(decel);
        }
    }
    
    @Override
    public void xsetDecel(final STPositiveFixedPercentage decel) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPositiveFixedPercentage target = null;
            target = (STPositiveFixedPercentage)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.DECEL$30);
            if (target == null) {
                target = (STPositiveFixedPercentage)this.get_store().add_attribute_user(CTTLCommonTimeNodeDataImpl.DECEL$30);
            }
            target.set(decel);
        }
    }
    
    @Override
    public void unsetDecel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTLCommonTimeNodeDataImpl.DECEL$30);
        }
    }
    
    @Override
    public boolean getAutoRev() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.AUTOREV$32);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTTLCommonTimeNodeDataImpl.AUTOREV$32);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetAutoRev() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.AUTOREV$32);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTTLCommonTimeNodeDataImpl.AUTOREV$32);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetAutoRev() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.AUTOREV$32) != null;
        }
    }
    
    @Override
    public void setAutoRev(final boolean autoRev) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.AUTOREV$32);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTLCommonTimeNodeDataImpl.AUTOREV$32);
            }
            target.setBooleanValue(autoRev);
        }
    }
    
    @Override
    public void xsetAutoRev(final XmlBoolean autoRev) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.AUTOREV$32);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTTLCommonTimeNodeDataImpl.AUTOREV$32);
            }
            target.set(autoRev);
        }
    }
    
    @Override
    public void unsetAutoRev() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTLCommonTimeNodeDataImpl.AUTOREV$32);
        }
    }
    
    @Override
    public STTLTimeNodeRestartType.Enum getRestart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.RESTART$34);
            if (target == null) {
                return null;
            }
            return (STTLTimeNodeRestartType.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTLTimeNodeRestartType xgetRestart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTLTimeNodeRestartType target = null;
            target = (STTLTimeNodeRestartType)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.RESTART$34);
            return target;
        }
    }
    
    @Override
    public boolean isSetRestart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.RESTART$34) != null;
        }
    }
    
    @Override
    public void setRestart(final STTLTimeNodeRestartType.Enum restart) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.RESTART$34);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTLCommonTimeNodeDataImpl.RESTART$34);
            }
            target.setEnumValue(restart);
        }
    }
    
    @Override
    public void xsetRestart(final STTLTimeNodeRestartType restart) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTLTimeNodeRestartType target = null;
            target = (STTLTimeNodeRestartType)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.RESTART$34);
            if (target == null) {
                target = (STTLTimeNodeRestartType)this.get_store().add_attribute_user(CTTLCommonTimeNodeDataImpl.RESTART$34);
            }
            target.set(restart);
        }
    }
    
    @Override
    public void unsetRestart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTLCommonTimeNodeDataImpl.RESTART$34);
        }
    }
    
    @Override
    public STTLTimeNodeFillType.Enum getFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.FILL$36);
            if (target == null) {
                return null;
            }
            return (STTLTimeNodeFillType.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTLTimeNodeFillType xgetFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTLTimeNodeFillType target = null;
            target = (STTLTimeNodeFillType)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.FILL$36);
            return target;
        }
    }
    
    @Override
    public boolean isSetFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.FILL$36) != null;
        }
    }
    
    @Override
    public void setFill(final STTLTimeNodeFillType.Enum fill) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.FILL$36);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTLCommonTimeNodeDataImpl.FILL$36);
            }
            target.setEnumValue(fill);
        }
    }
    
    @Override
    public void xsetFill(final STTLTimeNodeFillType fill) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTLTimeNodeFillType target = null;
            target = (STTLTimeNodeFillType)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.FILL$36);
            if (target == null) {
                target = (STTLTimeNodeFillType)this.get_store().add_attribute_user(CTTLCommonTimeNodeDataImpl.FILL$36);
            }
            target.set(fill);
        }
    }
    
    @Override
    public void unsetFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTLCommonTimeNodeDataImpl.FILL$36);
        }
    }
    
    @Override
    public STTLTimeNodeSyncType.Enum getSyncBehavior() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.SYNCBEHAVIOR$38);
            if (target == null) {
                return null;
            }
            return (STTLTimeNodeSyncType.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTLTimeNodeSyncType xgetSyncBehavior() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTLTimeNodeSyncType target = null;
            target = (STTLTimeNodeSyncType)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.SYNCBEHAVIOR$38);
            return target;
        }
    }
    
    @Override
    public boolean isSetSyncBehavior() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.SYNCBEHAVIOR$38) != null;
        }
    }
    
    @Override
    public void setSyncBehavior(final STTLTimeNodeSyncType.Enum syncBehavior) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.SYNCBEHAVIOR$38);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTLCommonTimeNodeDataImpl.SYNCBEHAVIOR$38);
            }
            target.setEnumValue((StringEnumAbstractBase)syncBehavior);
        }
    }
    
    @Override
    public void xsetSyncBehavior(final STTLTimeNodeSyncType syncBehavior) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTLTimeNodeSyncType target = null;
            target = (STTLTimeNodeSyncType)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.SYNCBEHAVIOR$38);
            if (target == null) {
                target = (STTLTimeNodeSyncType)this.get_store().add_attribute_user(CTTLCommonTimeNodeDataImpl.SYNCBEHAVIOR$38);
            }
            target.set((XmlObject)syncBehavior);
        }
    }
    
    @Override
    public void unsetSyncBehavior() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTLCommonTimeNodeDataImpl.SYNCBEHAVIOR$38);
        }
    }
    
    @Override
    public String getTmFilter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.TMFILTER$40);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetTmFilter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.TMFILTER$40);
            return target;
        }
    }
    
    @Override
    public boolean isSetTmFilter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.TMFILTER$40) != null;
        }
    }
    
    @Override
    public void setTmFilter(final String tmFilter) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.TMFILTER$40);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTLCommonTimeNodeDataImpl.TMFILTER$40);
            }
            target.setStringValue(tmFilter);
        }
    }
    
    @Override
    public void xsetTmFilter(final XmlString tmFilter) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.TMFILTER$40);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTTLCommonTimeNodeDataImpl.TMFILTER$40);
            }
            target.set(tmFilter);
        }
    }
    
    @Override
    public void unsetTmFilter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTLCommonTimeNodeDataImpl.TMFILTER$40);
        }
    }
    
    @Override
    public String getEvtFilter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.EVTFILTER$42);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetEvtFilter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.EVTFILTER$42);
            return target;
        }
    }
    
    @Override
    public boolean isSetEvtFilter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.EVTFILTER$42) != null;
        }
    }
    
    @Override
    public void setEvtFilter(final String evtFilter) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.EVTFILTER$42);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTLCommonTimeNodeDataImpl.EVTFILTER$42);
            }
            target.setStringValue(evtFilter);
        }
    }
    
    @Override
    public void xsetEvtFilter(final XmlString evtFilter) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.EVTFILTER$42);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTTLCommonTimeNodeDataImpl.EVTFILTER$42);
            }
            target.set(evtFilter);
        }
    }
    
    @Override
    public void unsetEvtFilter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTLCommonTimeNodeDataImpl.EVTFILTER$42);
        }
    }
    
    @Override
    public boolean getDisplay() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.DISPLAY$44);
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetDisplay() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.DISPLAY$44);
            return target;
        }
    }
    
    @Override
    public boolean isSetDisplay() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.DISPLAY$44) != null;
        }
    }
    
    @Override
    public void setDisplay(final boolean display) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.DISPLAY$44);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTLCommonTimeNodeDataImpl.DISPLAY$44);
            }
            target.setBooleanValue(display);
        }
    }
    
    @Override
    public void xsetDisplay(final XmlBoolean display) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.DISPLAY$44);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTTLCommonTimeNodeDataImpl.DISPLAY$44);
            }
            target.set(display);
        }
    }
    
    @Override
    public void unsetDisplay() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTLCommonTimeNodeDataImpl.DISPLAY$44);
        }
    }
    
    @Override
    public STTLTimeNodeMasterRelation.Enum getMasterRel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.MASTERREL$46);
            if (target == null) {
                return null;
            }
            return (STTLTimeNodeMasterRelation.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTLTimeNodeMasterRelation xgetMasterRel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTLTimeNodeMasterRelation target = null;
            target = (STTLTimeNodeMasterRelation)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.MASTERREL$46);
            return target;
        }
    }
    
    @Override
    public boolean isSetMasterRel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.MASTERREL$46) != null;
        }
    }
    
    @Override
    public void setMasterRel(final STTLTimeNodeMasterRelation.Enum masterRel) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.MASTERREL$46);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTLCommonTimeNodeDataImpl.MASTERREL$46);
            }
            target.setEnumValue((StringEnumAbstractBase)masterRel);
        }
    }
    
    @Override
    public void xsetMasterRel(final STTLTimeNodeMasterRelation masterRel) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTLTimeNodeMasterRelation target = null;
            target = (STTLTimeNodeMasterRelation)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.MASTERREL$46);
            if (target == null) {
                target = (STTLTimeNodeMasterRelation)this.get_store().add_attribute_user(CTTLCommonTimeNodeDataImpl.MASTERREL$46);
            }
            target.set((XmlObject)masterRel);
        }
    }
    
    @Override
    public void unsetMasterRel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTLCommonTimeNodeDataImpl.MASTERREL$46);
        }
    }
    
    @Override
    public int getBldLvl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.BLDLVL$48);
            if (target == null) {
                return 0;
            }
            return target.getIntValue();
        }
    }
    
    @Override
    public XmlInt xgetBldLvl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInt target = null;
            target = (XmlInt)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.BLDLVL$48);
            return target;
        }
    }
    
    @Override
    public boolean isSetBldLvl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.BLDLVL$48) != null;
        }
    }
    
    @Override
    public void setBldLvl(final int bldLvl) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.BLDLVL$48);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTLCommonTimeNodeDataImpl.BLDLVL$48);
            }
            target.setIntValue(bldLvl);
        }
    }
    
    @Override
    public void xsetBldLvl(final XmlInt bldLvl) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInt target = null;
            target = (XmlInt)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.BLDLVL$48);
            if (target == null) {
                target = (XmlInt)this.get_store().add_attribute_user(CTTLCommonTimeNodeDataImpl.BLDLVL$48);
            }
            target.set(bldLvl);
        }
    }
    
    @Override
    public void unsetBldLvl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTLCommonTimeNodeDataImpl.BLDLVL$48);
        }
    }
    
    @Override
    public long getGrpId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.GRPID$50);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetGrpId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.GRPID$50);
            return target;
        }
    }
    
    @Override
    public boolean isSetGrpId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.GRPID$50) != null;
        }
    }
    
    @Override
    public void setGrpId(final long grpId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.GRPID$50);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTLCommonTimeNodeDataImpl.GRPID$50);
            }
            target.setLongValue(grpId);
        }
    }
    
    @Override
    public void xsetGrpId(final XmlUnsignedInt grpId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.GRPID$50);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTTLCommonTimeNodeDataImpl.GRPID$50);
            }
            target.set(grpId);
        }
    }
    
    @Override
    public void unsetGrpId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTLCommonTimeNodeDataImpl.GRPID$50);
        }
    }
    
    @Override
    public boolean getAfterEffect() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.AFTEREFFECT$52);
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetAfterEffect() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.AFTEREFFECT$52);
            return target;
        }
    }
    
    @Override
    public boolean isSetAfterEffect() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.AFTEREFFECT$52) != null;
        }
    }
    
    @Override
    public void setAfterEffect(final boolean afterEffect) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.AFTEREFFECT$52);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTLCommonTimeNodeDataImpl.AFTEREFFECT$52);
            }
            target.setBooleanValue(afterEffect);
        }
    }
    
    @Override
    public void xsetAfterEffect(final XmlBoolean afterEffect) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.AFTEREFFECT$52);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTTLCommonTimeNodeDataImpl.AFTEREFFECT$52);
            }
            target.set(afterEffect);
        }
    }
    
    @Override
    public void unsetAfterEffect() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTLCommonTimeNodeDataImpl.AFTEREFFECT$52);
        }
    }
    
    @Override
    public STTLTimeNodeType.Enum getNodeType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.NODETYPE$54);
            if (target == null) {
                return null;
            }
            return (STTLTimeNodeType.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTLTimeNodeType xgetNodeType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTLTimeNodeType target = null;
            target = (STTLTimeNodeType)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.NODETYPE$54);
            return target;
        }
    }
    
    @Override
    public boolean isSetNodeType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.NODETYPE$54) != null;
        }
    }
    
    @Override
    public void setNodeType(final STTLTimeNodeType.Enum nodeType) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.NODETYPE$54);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTLCommonTimeNodeDataImpl.NODETYPE$54);
            }
            target.setEnumValue(nodeType);
        }
    }
    
    @Override
    public void xsetNodeType(final STTLTimeNodeType nodeType) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTLTimeNodeType target = null;
            target = (STTLTimeNodeType)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.NODETYPE$54);
            if (target == null) {
                target = (STTLTimeNodeType)this.get_store().add_attribute_user(CTTLCommonTimeNodeDataImpl.NODETYPE$54);
            }
            target.set(nodeType);
        }
    }
    
    @Override
    public void unsetNodeType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTLCommonTimeNodeDataImpl.NODETYPE$54);
        }
    }
    
    @Override
    public boolean getNodePh() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.NODEPH$56);
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetNodePh() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.NODEPH$56);
            return target;
        }
    }
    
    @Override
    public boolean isSetNodePh() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.NODEPH$56) != null;
        }
    }
    
    @Override
    public void setNodePh(final boolean nodePh) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.NODEPH$56);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTLCommonTimeNodeDataImpl.NODEPH$56);
            }
            target.setBooleanValue(nodePh);
        }
    }
    
    @Override
    public void xsetNodePh(final XmlBoolean nodePh) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTLCommonTimeNodeDataImpl.NODEPH$56);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTTLCommonTimeNodeDataImpl.NODEPH$56);
            }
            target.set(nodePh);
        }
    }
    
    @Override
    public void unsetNodePh() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTLCommonTimeNodeDataImpl.NODEPH$56);
        }
    }
    
    static {
        STCONDLST$0 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "stCondLst");
        ENDCONDLST$2 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "endCondLst");
        ENDSYNC$4 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "endSync");
        ITERATE$6 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "iterate");
        CHILDTNLST$8 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "childTnLst");
        SUBTNLST$10 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "subTnLst");
        ID$12 = new QName("", "id");
        PRESETID$14 = new QName("", "presetID");
        PRESETCLASS$16 = new QName("", "presetClass");
        PRESETSUBTYPE$18 = new QName("", "presetSubtype");
        DUR$20 = new QName("", "dur");
        REPEATCOUNT$22 = new QName("", "repeatCount");
        REPEATDUR$24 = new QName("", "repeatDur");
        SPD$26 = new QName("", "spd");
        ACCEL$28 = new QName("", "accel");
        DECEL$30 = new QName("", "decel");
        AUTOREV$32 = new QName("", "autoRev");
        RESTART$34 = new QName("", "restart");
        FILL$36 = new QName("", "fill");
        SYNCBEHAVIOR$38 = new QName("", "syncBehavior");
        TMFILTER$40 = new QName("", "tmFilter");
        EVTFILTER$42 = new QName("", "evtFilter");
        DISPLAY$44 = new QName("", "display");
        MASTERREL$46 = new QName("", "masterRel");
        BLDLVL$48 = new QName("", "bldLvl");
        GRPID$50 = new QName("", "grpId");
        AFTEREFFECT$52 = new QName("", "afterEffect");
        NODETYPE$54 = new QName("", "nodeType");
        NODEPH$56 = new QName("", "nodePh");
    }
}
