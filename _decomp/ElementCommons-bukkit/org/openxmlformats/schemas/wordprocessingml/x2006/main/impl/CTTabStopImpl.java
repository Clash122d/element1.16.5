// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.openxmlformats.schemas.wordprocessingml.x2006.main.STSignedTwipsMeasure;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STTabTlc;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STTabJc;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTabStop;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTTabStopImpl extends XmlComplexContentImpl implements CTTabStop
{
    private static final long serialVersionUID = 1L;
    private static final QName VAL$0;
    private static final QName LEADER$2;
    private static final QName POS$4;
    
    public CTTabStopImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public STTabJc.Enum getVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTabStopImpl.VAL$0);
            if (target == null) {
                return null;
            }
            return (STTabJc.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTabJc xgetVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTabJc target = null;
            target = (STTabJc)this.get_store().find_attribute_user(CTTabStopImpl.VAL$0);
            return target;
        }
    }
    
    @Override
    public void setVal(final STTabJc.Enum val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTabStopImpl.VAL$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTabStopImpl.VAL$0);
            }
            target.setEnumValue(val);
        }
    }
    
    @Override
    public void xsetVal(final STTabJc val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTabJc target = null;
            target = (STTabJc)this.get_store().find_attribute_user(CTTabStopImpl.VAL$0);
            if (target == null) {
                target = (STTabJc)this.get_store().add_attribute_user(CTTabStopImpl.VAL$0);
            }
            target.set(val);
        }
    }
    
    @Override
    public STTabTlc.Enum getLeader() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTabStopImpl.LEADER$2);
            if (target == null) {
                return null;
            }
            return (STTabTlc.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTabTlc xgetLeader() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTabTlc target = null;
            target = (STTabTlc)this.get_store().find_attribute_user(CTTabStopImpl.LEADER$2);
            return target;
        }
    }
    
    @Override
    public boolean isSetLeader() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTabStopImpl.LEADER$2) != null;
        }
    }
    
    @Override
    public void setLeader(final STTabTlc.Enum leader) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTabStopImpl.LEADER$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTabStopImpl.LEADER$2);
            }
            target.setEnumValue(leader);
        }
    }
    
    @Override
    public void xsetLeader(final STTabTlc leader) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTabTlc target = null;
            target = (STTabTlc)this.get_store().find_attribute_user(CTTabStopImpl.LEADER$2);
            if (target == null) {
                target = (STTabTlc)this.get_store().add_attribute_user(CTTabStopImpl.LEADER$2);
            }
            target.set(leader);
        }
    }
    
    @Override
    public void unsetLeader() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTabStopImpl.LEADER$2);
        }
    }
    
    @Override
    public Object getPos() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTabStopImpl.POS$4);
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STSignedTwipsMeasure xgetPos() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STSignedTwipsMeasure target = null;
            target = (STSignedTwipsMeasure)this.get_store().find_attribute_user(CTTabStopImpl.POS$4);
            return target;
        }
    }
    
    @Override
    public void setPos(final Object pos) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTabStopImpl.POS$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTabStopImpl.POS$4);
            }
            target.setObjectValue(pos);
        }
    }
    
    @Override
    public void xsetPos(final STSignedTwipsMeasure pos) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STSignedTwipsMeasure target = null;
            target = (STSignedTwipsMeasure)this.get_store().find_attribute_user(CTTabStopImpl.POS$4);
            if (target == null) {
                target = (STSignedTwipsMeasure)this.get_store().add_attribute_user(CTTabStopImpl.POS$4);
            }
            target.set(pos);
        }
    }
    
    static {
        VAL$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "val");
        LEADER$2 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "leader");
        POS$4 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "pos");
    }
}
