// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.presentationml.x2006.main.impl;

import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.XmlBoolean;
import org.openxmlformats.schemas.drawingml.x2006.main.STPositiveFixedPercentage;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.presentationml.x2006.main.CTTLTimeTargetElement;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.presentationml.x2006.main.CTTLCommonTimeNodeData;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.presentationml.x2006.main.CTTLCommonMediaNodeData;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTTLCommonMediaNodeDataImpl extends XmlComplexContentImpl implements CTTLCommonMediaNodeData
{
    private static final long serialVersionUID = 1L;
    private static final QName CTN$0;
    private static final QName TGTEL$2;
    private static final QName VOL$4;
    private static final QName MUTE$6;
    private static final QName NUMSLD$8;
    private static final QName SHOWWHENSTOPPED$10;
    
    public CTTLCommonMediaNodeDataImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTTLCommonTimeNodeData getCTn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTLCommonTimeNodeData target = null;
            target = (CTTLCommonTimeNodeData)this.get_store().find_element_user(CTTLCommonMediaNodeDataImpl.CTN$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setCTn(final CTTLCommonTimeNodeData cTn) {
        this.generatedSetterHelperImpl(cTn, CTTLCommonMediaNodeDataImpl.CTN$0, 0, (short)1);
    }
    
    @Override
    public CTTLCommonTimeNodeData addNewCTn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTLCommonTimeNodeData target = null;
            target = (CTTLCommonTimeNodeData)this.get_store().add_element_user(CTTLCommonMediaNodeDataImpl.CTN$0);
            return target;
        }
    }
    
    @Override
    public CTTLTimeTargetElement getTgtEl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTLTimeTargetElement target = null;
            target = (CTTLTimeTargetElement)this.get_store().find_element_user(CTTLCommonMediaNodeDataImpl.TGTEL$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setTgtEl(final CTTLTimeTargetElement tgtEl) {
        this.generatedSetterHelperImpl(tgtEl, CTTLCommonMediaNodeDataImpl.TGTEL$2, 0, (short)1);
    }
    
    @Override
    public CTTLTimeTargetElement addNewTgtEl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTLTimeTargetElement target = null;
            target = (CTTLTimeTargetElement)this.get_store().add_element_user(CTTLCommonMediaNodeDataImpl.TGTEL$2);
            return target;
        }
    }
    
    @Override
    public Object getVol() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTLCommonMediaNodeDataImpl.VOL$4);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTTLCommonMediaNodeDataImpl.VOL$4);
            }
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STPositiveFixedPercentage xgetVol() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPositiveFixedPercentage target = null;
            target = (STPositiveFixedPercentage)this.get_store().find_attribute_user(CTTLCommonMediaNodeDataImpl.VOL$4);
            if (target == null) {
                target = (STPositiveFixedPercentage)this.get_default_attribute_value(CTTLCommonMediaNodeDataImpl.VOL$4);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetVol() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTLCommonMediaNodeDataImpl.VOL$4) != null;
        }
    }
    
    @Override
    public void setVol(final Object vol) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTLCommonMediaNodeDataImpl.VOL$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTLCommonMediaNodeDataImpl.VOL$4);
            }
            target.setObjectValue(vol);
        }
    }
    
    @Override
    public void xsetVol(final STPositiveFixedPercentage vol) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPositiveFixedPercentage target = null;
            target = (STPositiveFixedPercentage)this.get_store().find_attribute_user(CTTLCommonMediaNodeDataImpl.VOL$4);
            if (target == null) {
                target = (STPositiveFixedPercentage)this.get_store().add_attribute_user(CTTLCommonMediaNodeDataImpl.VOL$4);
            }
            target.set(vol);
        }
    }
    
    @Override
    public void unsetVol() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTLCommonMediaNodeDataImpl.VOL$4);
        }
    }
    
    @Override
    public boolean getMute() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTLCommonMediaNodeDataImpl.MUTE$6);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTTLCommonMediaNodeDataImpl.MUTE$6);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetMute() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTLCommonMediaNodeDataImpl.MUTE$6);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTTLCommonMediaNodeDataImpl.MUTE$6);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetMute() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTLCommonMediaNodeDataImpl.MUTE$6) != null;
        }
    }
    
    @Override
    public void setMute(final boolean mute) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTLCommonMediaNodeDataImpl.MUTE$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTLCommonMediaNodeDataImpl.MUTE$6);
            }
            target.setBooleanValue(mute);
        }
    }
    
    @Override
    public void xsetMute(final XmlBoolean mute) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTLCommonMediaNodeDataImpl.MUTE$6);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTTLCommonMediaNodeDataImpl.MUTE$6);
            }
            target.set(mute);
        }
    }
    
    @Override
    public void unsetMute() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTLCommonMediaNodeDataImpl.MUTE$6);
        }
    }
    
    @Override
    public long getNumSld() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTLCommonMediaNodeDataImpl.NUMSLD$8);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTTLCommonMediaNodeDataImpl.NUMSLD$8);
            }
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetNumSld() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTTLCommonMediaNodeDataImpl.NUMSLD$8);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_default_attribute_value(CTTLCommonMediaNodeDataImpl.NUMSLD$8);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetNumSld() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTLCommonMediaNodeDataImpl.NUMSLD$8) != null;
        }
    }
    
    @Override
    public void setNumSld(final long numSld) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTLCommonMediaNodeDataImpl.NUMSLD$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTLCommonMediaNodeDataImpl.NUMSLD$8);
            }
            target.setLongValue(numSld);
        }
    }
    
    @Override
    public void xsetNumSld(final XmlUnsignedInt numSld) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTTLCommonMediaNodeDataImpl.NUMSLD$8);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTTLCommonMediaNodeDataImpl.NUMSLD$8);
            }
            target.set(numSld);
        }
    }
    
    @Override
    public void unsetNumSld() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTLCommonMediaNodeDataImpl.NUMSLD$8);
        }
    }
    
    @Override
    public boolean getShowWhenStopped() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTLCommonMediaNodeDataImpl.SHOWWHENSTOPPED$10);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTTLCommonMediaNodeDataImpl.SHOWWHENSTOPPED$10);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetShowWhenStopped() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTLCommonMediaNodeDataImpl.SHOWWHENSTOPPED$10);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTTLCommonMediaNodeDataImpl.SHOWWHENSTOPPED$10);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetShowWhenStopped() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTLCommonMediaNodeDataImpl.SHOWWHENSTOPPED$10) != null;
        }
    }
    
    @Override
    public void setShowWhenStopped(final boolean showWhenStopped) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTLCommonMediaNodeDataImpl.SHOWWHENSTOPPED$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTLCommonMediaNodeDataImpl.SHOWWHENSTOPPED$10);
            }
            target.setBooleanValue(showWhenStopped);
        }
    }
    
    @Override
    public void xsetShowWhenStopped(final XmlBoolean showWhenStopped) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTLCommonMediaNodeDataImpl.SHOWWHENSTOPPED$10);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTTLCommonMediaNodeDataImpl.SHOWWHENSTOPPED$10);
            }
            target.set(showWhenStopped);
        }
    }
    
    @Override
    public void unsetShowWhenStopped() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTLCommonMediaNodeDataImpl.SHOWWHENSTOPPED$10);
        }
    }
    
    static {
        CTN$0 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "cTn");
        TGTEL$2 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "tgtEl");
        VOL$4 = new QName("", "vol");
        MUTE$6 = new QName("", "mute");
        NUMSLD$8 = new QName("", "numSld");
        SHOWWHENSTOPPED$10 = new QName("", "showWhenStopped");
    }
}
