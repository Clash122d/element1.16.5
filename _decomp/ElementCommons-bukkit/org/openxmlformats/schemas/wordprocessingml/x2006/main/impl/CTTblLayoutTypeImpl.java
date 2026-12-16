// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STTblLayoutType;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTblLayoutType;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTTblLayoutTypeImpl extends XmlComplexContentImpl implements CTTblLayoutType
{
    private static final long serialVersionUID = 1L;
    private static final QName TYPE$0;
    
    public CTTblLayoutTypeImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public STTblLayoutType.Enum getType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTblLayoutTypeImpl.TYPE$0);
            if (target == null) {
                return null;
            }
            return (STTblLayoutType.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTblLayoutType xgetType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTblLayoutType target = null;
            target = (STTblLayoutType)this.get_store().find_attribute_user(CTTblLayoutTypeImpl.TYPE$0);
            return target;
        }
    }
    
    @Override
    public boolean isSetType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTblLayoutTypeImpl.TYPE$0) != null;
        }
    }
    
    @Override
    public void setType(final STTblLayoutType.Enum type) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTblLayoutTypeImpl.TYPE$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTblLayoutTypeImpl.TYPE$0);
            }
            target.setEnumValue(type);
        }
    }
    
    @Override
    public void xsetType(final STTblLayoutType type) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTblLayoutType target = null;
            target = (STTblLayoutType)this.get_store().find_attribute_user(CTTblLayoutTypeImpl.TYPE$0);
            if (target == null) {
                target = (STTblLayoutType)this.get_store().add_attribute_user(CTTblLayoutTypeImpl.TYPE$0);
            }
            target.set(type);
        }
    }
    
    @Override
    public void unsetType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTblLayoutTypeImpl.TYPE$0);
        }
    }
    
    static {
        TYPE$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "type");
    }
}
