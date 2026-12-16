// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.openxmlformats.schemas.wordprocessingml.x2006.main.STBrClear;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STBrType;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTBr;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTBrImpl extends XmlComplexContentImpl implements CTBr
{
    private static final long serialVersionUID = 1L;
    private static final QName TYPE$0;
    private static final QName CLEAR$2;
    
    public CTBrImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public STBrType.Enum getType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBrImpl.TYPE$0);
            if (target == null) {
                return null;
            }
            return (STBrType.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STBrType xgetType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STBrType target = null;
            target = (STBrType)this.get_store().find_attribute_user(CTBrImpl.TYPE$0);
            return target;
        }
    }
    
    @Override
    public boolean isSetType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTBrImpl.TYPE$0) != null;
        }
    }
    
    @Override
    public void setType(final STBrType.Enum type) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBrImpl.TYPE$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTBrImpl.TYPE$0);
            }
            target.setEnumValue(type);
        }
    }
    
    @Override
    public void xsetType(final STBrType type) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STBrType target = null;
            target = (STBrType)this.get_store().find_attribute_user(CTBrImpl.TYPE$0);
            if (target == null) {
                target = (STBrType)this.get_store().add_attribute_user(CTBrImpl.TYPE$0);
            }
            target.set(type);
        }
    }
    
    @Override
    public void unsetType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTBrImpl.TYPE$0);
        }
    }
    
    @Override
    public STBrClear.Enum getClear() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBrImpl.CLEAR$2);
            if (target == null) {
                return null;
            }
            return (STBrClear.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STBrClear xgetClear() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STBrClear target = null;
            target = (STBrClear)this.get_store().find_attribute_user(CTBrImpl.CLEAR$2);
            return target;
        }
    }
    
    @Override
    public boolean isSetClear() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTBrImpl.CLEAR$2) != null;
        }
    }
    
    @Override
    public void setClear(final STBrClear.Enum clear) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBrImpl.CLEAR$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTBrImpl.CLEAR$2);
            }
            target.setEnumValue(clear);
        }
    }
    
    @Override
    public void xsetClear(final STBrClear clear) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STBrClear target = null;
            target = (STBrClear)this.get_store().find_attribute_user(CTBrImpl.CLEAR$2);
            if (target == null) {
                target = (STBrClear)this.get_store().add_attribute_user(CTBrImpl.CLEAR$2);
            }
            target.set(clear);
        }
    }
    
    @Override
    public void unsetClear() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTBrImpl.CLEAR$2);
        }
    }
    
    static {
        TYPE$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "type");
        CLEAR$2 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "clear");
    }
}
