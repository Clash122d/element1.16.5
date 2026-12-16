// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.presentationml.x2006.main.impl;

import org.openxmlformats.schemas.presentationml.x2006.main.STTLTime;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.presentationml.x2006.main.STTLTriggerEvent;
import org.openxmlformats.schemas.presentationml.x2006.main.CTTLTriggerRuntimeNode;
import org.openxmlformats.schemas.presentationml.x2006.main.CTTLTriggerTimeNodeID;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.presentationml.x2006.main.CTTLTimeTargetElement;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.presentationml.x2006.main.CTTLTimeCondition;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTTLTimeConditionImpl extends XmlComplexContentImpl implements CTTLTimeCondition
{
    private static final long serialVersionUID = 1L;
    private static final QName TGTEL$0;
    private static final QName TN$2;
    private static final QName RTN$4;
    private static final QName EVT$6;
    private static final QName DELAY$8;
    
    public CTTLTimeConditionImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTTLTimeTargetElement getTgtEl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTLTimeTargetElement target = null;
            target = (CTTLTimeTargetElement)this.get_store().find_element_user(CTTLTimeConditionImpl.TGTEL$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTgtEl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTLTimeConditionImpl.TGTEL$0) != 0;
        }
    }
    
    @Override
    public void setTgtEl(final CTTLTimeTargetElement tgtEl) {
        this.generatedSetterHelperImpl(tgtEl, CTTLTimeConditionImpl.TGTEL$0, 0, (short)1);
    }
    
    @Override
    public CTTLTimeTargetElement addNewTgtEl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTLTimeTargetElement target = null;
            target = (CTTLTimeTargetElement)this.get_store().add_element_user(CTTLTimeConditionImpl.TGTEL$0);
            return target;
        }
    }
    
    @Override
    public void unsetTgtEl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTLTimeConditionImpl.TGTEL$0, 0);
        }
    }
    
    @Override
    public CTTLTriggerTimeNodeID getTn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTLTriggerTimeNodeID target = null;
            target = (CTTLTriggerTimeNodeID)this.get_store().find_element_user(CTTLTimeConditionImpl.TN$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTLTimeConditionImpl.TN$2) != 0;
        }
    }
    
    @Override
    public void setTn(final CTTLTriggerTimeNodeID tn) {
        this.generatedSetterHelperImpl((XmlObject)tn, CTTLTimeConditionImpl.TN$2, 0, (short)1);
    }
    
    @Override
    public CTTLTriggerTimeNodeID addNewTn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTLTriggerTimeNodeID target = null;
            target = (CTTLTriggerTimeNodeID)this.get_store().add_element_user(CTTLTimeConditionImpl.TN$2);
            return target;
        }
    }
    
    @Override
    public void unsetTn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTLTimeConditionImpl.TN$2, 0);
        }
    }
    
    @Override
    public CTTLTriggerRuntimeNode getRtn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTLTriggerRuntimeNode target = null;
            target = (CTTLTriggerRuntimeNode)this.get_store().find_element_user(CTTLTimeConditionImpl.RTN$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetRtn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTLTimeConditionImpl.RTN$4) != 0;
        }
    }
    
    @Override
    public void setRtn(final CTTLTriggerRuntimeNode rtn) {
        this.generatedSetterHelperImpl((XmlObject)rtn, CTTLTimeConditionImpl.RTN$4, 0, (short)1);
    }
    
    @Override
    public CTTLTriggerRuntimeNode addNewRtn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTLTriggerRuntimeNode target = null;
            target = (CTTLTriggerRuntimeNode)this.get_store().add_element_user(CTTLTimeConditionImpl.RTN$4);
            return target;
        }
    }
    
    @Override
    public void unsetRtn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTLTimeConditionImpl.RTN$4, 0);
        }
    }
    
    @Override
    public STTLTriggerEvent.Enum getEvt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTLTimeConditionImpl.EVT$6);
            if (target == null) {
                return null;
            }
            return (STTLTriggerEvent.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTLTriggerEvent xgetEvt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTLTriggerEvent target = null;
            target = (STTLTriggerEvent)this.get_store().find_attribute_user(CTTLTimeConditionImpl.EVT$6);
            return target;
        }
    }
    
    @Override
    public boolean isSetEvt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTLTimeConditionImpl.EVT$6) != null;
        }
    }
    
    @Override
    public void setEvt(final STTLTriggerEvent.Enum evt) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTLTimeConditionImpl.EVT$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTLTimeConditionImpl.EVT$6);
            }
            target.setEnumValue((StringEnumAbstractBase)evt);
        }
    }
    
    @Override
    public void xsetEvt(final STTLTriggerEvent evt) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTLTriggerEvent target = null;
            target = (STTLTriggerEvent)this.get_store().find_attribute_user(CTTLTimeConditionImpl.EVT$6);
            if (target == null) {
                target = (STTLTriggerEvent)this.get_store().add_attribute_user(CTTLTimeConditionImpl.EVT$6);
            }
            target.set((XmlObject)evt);
        }
    }
    
    @Override
    public void unsetEvt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTLTimeConditionImpl.EVT$6);
        }
    }
    
    @Override
    public Object getDelay() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTLTimeConditionImpl.DELAY$8);
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STTLTime xgetDelay() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTLTime target = null;
            target = (STTLTime)this.get_store().find_attribute_user(CTTLTimeConditionImpl.DELAY$8);
            return target;
        }
    }
    
    @Override
    public boolean isSetDelay() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTLTimeConditionImpl.DELAY$8) != null;
        }
    }
    
    @Override
    public void setDelay(final Object delay) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTLTimeConditionImpl.DELAY$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTLTimeConditionImpl.DELAY$8);
            }
            target.setObjectValue(delay);
        }
    }
    
    @Override
    public void xsetDelay(final STTLTime delay) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTLTime target = null;
            target = (STTLTime)this.get_store().find_attribute_user(CTTLTimeConditionImpl.DELAY$8);
            if (target == null) {
                target = (STTLTime)this.get_store().add_attribute_user(CTTLTimeConditionImpl.DELAY$8);
            }
            target.set(delay);
        }
    }
    
    @Override
    public void unsetDelay() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTLTimeConditionImpl.DELAY$8);
        }
    }
    
    static {
        TGTEL$0 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "tgtEl");
        TN$2 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "tn");
        RTN$4 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "rtn");
        EVT$6 = new QName("", "evt");
        DELAY$8 = new QName("", "delay");
    }
}
