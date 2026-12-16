// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.openxmlformats.schemas.wordprocessingml.x2006.main.STPTabLeader;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STPTabRelativeTo;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STPTabAlignment;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTPTab;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTPTabImpl extends XmlComplexContentImpl implements CTPTab
{
    private static final long serialVersionUID = 1L;
    private static final QName ALIGNMENT$0;
    private static final QName RELATIVETO$2;
    private static final QName LEADER$4;
    
    public CTPTabImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public STPTabAlignment.Enum getAlignment() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPTabImpl.ALIGNMENT$0);
            if (target == null) {
                return null;
            }
            return (STPTabAlignment.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STPTabAlignment xgetAlignment() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPTabAlignment target = null;
            target = (STPTabAlignment)this.get_store().find_attribute_user(CTPTabImpl.ALIGNMENT$0);
            return target;
        }
    }
    
    @Override
    public void setAlignment(final STPTabAlignment.Enum alignment) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPTabImpl.ALIGNMENT$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPTabImpl.ALIGNMENT$0);
            }
            target.setEnumValue((StringEnumAbstractBase)alignment);
        }
    }
    
    @Override
    public void xsetAlignment(final STPTabAlignment alignment) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPTabAlignment target = null;
            target = (STPTabAlignment)this.get_store().find_attribute_user(CTPTabImpl.ALIGNMENT$0);
            if (target == null) {
                target = (STPTabAlignment)this.get_store().add_attribute_user(CTPTabImpl.ALIGNMENT$0);
            }
            target.set((XmlObject)alignment);
        }
    }
    
    @Override
    public STPTabRelativeTo.Enum getRelativeTo() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPTabImpl.RELATIVETO$2);
            if (target == null) {
                return null;
            }
            return (STPTabRelativeTo.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STPTabRelativeTo xgetRelativeTo() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPTabRelativeTo target = null;
            target = (STPTabRelativeTo)this.get_store().find_attribute_user(CTPTabImpl.RELATIVETO$2);
            return target;
        }
    }
    
    @Override
    public void setRelativeTo(final STPTabRelativeTo.Enum relativeTo) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPTabImpl.RELATIVETO$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPTabImpl.RELATIVETO$2);
            }
            target.setEnumValue((StringEnumAbstractBase)relativeTo);
        }
    }
    
    @Override
    public void xsetRelativeTo(final STPTabRelativeTo relativeTo) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPTabRelativeTo target = null;
            target = (STPTabRelativeTo)this.get_store().find_attribute_user(CTPTabImpl.RELATIVETO$2);
            if (target == null) {
                target = (STPTabRelativeTo)this.get_store().add_attribute_user(CTPTabImpl.RELATIVETO$2);
            }
            target.set((XmlObject)relativeTo);
        }
    }
    
    @Override
    public STPTabLeader.Enum getLeader() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPTabImpl.LEADER$4);
            if (target == null) {
                return null;
            }
            return (STPTabLeader.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STPTabLeader xgetLeader() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPTabLeader target = null;
            target = (STPTabLeader)this.get_store().find_attribute_user(CTPTabImpl.LEADER$4);
            return target;
        }
    }
    
    @Override
    public void setLeader(final STPTabLeader.Enum leader) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPTabImpl.LEADER$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPTabImpl.LEADER$4);
            }
            target.setEnumValue((StringEnumAbstractBase)leader);
        }
    }
    
    @Override
    public void xsetLeader(final STPTabLeader leader) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPTabLeader target = null;
            target = (STPTabLeader)this.get_store().find_attribute_user(CTPTabImpl.LEADER$4);
            if (target == null) {
                target = (STPTabLeader)this.get_store().add_attribute_user(CTPTabImpl.LEADER$4);
            }
            target.set((XmlObject)leader);
        }
    }
    
    static {
        ALIGNMENT$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "alignment");
        RELATIVETO$2 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "relativeTo");
        LEADER$4 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "leader");
    }
}
