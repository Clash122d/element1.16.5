// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STHdrFtr;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTHdrFtrRef;

public class CTHdrFtrRefImpl extends CTRelImpl implements CTHdrFtrRef
{
    private static final long serialVersionUID = 1L;
    private static final QName TYPE$0;
    
    public CTHdrFtrRefImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public STHdrFtr.Enum getType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTHdrFtrRefImpl.TYPE$0);
            if (target == null) {
                return null;
            }
            return (STHdrFtr.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STHdrFtr xgetType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STHdrFtr target = null;
            target = (STHdrFtr)this.get_store().find_attribute_user(CTHdrFtrRefImpl.TYPE$0);
            return target;
        }
    }
    
    @Override
    public void setType(final STHdrFtr.Enum type) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTHdrFtrRefImpl.TYPE$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTHdrFtrRefImpl.TYPE$0);
            }
            target.setEnumValue(type);
        }
    }
    
    @Override
    public void xsetType(final STHdrFtr type) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STHdrFtr target = null;
            target = (STHdrFtr)this.get_store().find_attribute_user(CTHdrFtrRefImpl.TYPE$0);
            if (target == null) {
                target = (STHdrFtr)this.get_store().add_attribute_user(CTHdrFtrRefImpl.TYPE$0);
            }
            target.set(type);
        }
    }
    
    static {
        TYPE$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "type");
    }
}
