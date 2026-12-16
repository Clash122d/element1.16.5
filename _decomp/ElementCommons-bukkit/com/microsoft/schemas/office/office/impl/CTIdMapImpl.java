// 
// Decompiled by Procyon v0.6.0
// 

package com.microsoft.schemas.office.office.impl;

import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.apache.xmlbeans.SimpleValue;
import com.microsoft.schemas.vml.STExt;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import com.microsoft.schemas.office.office.CTIdMap;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTIdMapImpl extends XmlComplexContentImpl implements CTIdMap
{
    private static final long serialVersionUID = 1L;
    private static final QName EXT$0;
    private static final QName DATA$2;
    
    public CTIdMapImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public STExt.Enum getExt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTIdMapImpl.EXT$0);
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
            target = (STExt)this.get_store().find_attribute_user(CTIdMapImpl.EXT$0);
            return target;
        }
    }
    
    @Override
    public boolean isSetExt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTIdMapImpl.EXT$0) != null;
        }
    }
    
    @Override
    public void setExt(final STExt.Enum ext) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTIdMapImpl.EXT$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTIdMapImpl.EXT$0);
            }
            target.setEnumValue(ext);
        }
    }
    
    @Override
    public void xsetExt(final STExt ext) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STExt target = null;
            target = (STExt)this.get_store().find_attribute_user(CTIdMapImpl.EXT$0);
            if (target == null) {
                target = (STExt)this.get_store().add_attribute_user(CTIdMapImpl.EXT$0);
            }
            target.set(ext);
        }
    }
    
    @Override
    public void unsetExt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTIdMapImpl.EXT$0);
        }
    }
    
    @Override
    public String getData() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTIdMapImpl.DATA$2);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetData() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTIdMapImpl.DATA$2);
            return target;
        }
    }
    
    @Override
    public boolean isSetData() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTIdMapImpl.DATA$2) != null;
        }
    }
    
    @Override
    public void setData(final String data) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTIdMapImpl.DATA$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTIdMapImpl.DATA$2);
            }
            target.setStringValue(data);
        }
    }
    
    @Override
    public void xsetData(final XmlString data) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTIdMapImpl.DATA$2);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTIdMapImpl.DATA$2);
            }
            target.set(data);
        }
    }
    
    @Override
    public void unsetData() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTIdMapImpl.DATA$2);
        }
    }
    
    static {
        EXT$0 = new QName("urn:schemas-microsoft-com:vml", "ext");
        DATA$2 = new QName("", "data");
    }
}
