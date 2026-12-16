// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STProofErr;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTProofErr;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTProofErrImpl extends XmlComplexContentImpl implements CTProofErr
{
    private static final long serialVersionUID = 1L;
    private static final QName TYPE$0;
    
    public CTProofErrImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public STProofErr.Enum getType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTProofErrImpl.TYPE$0);
            if (target == null) {
                return null;
            }
            return (STProofErr.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STProofErr xgetType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STProofErr target = null;
            target = (STProofErr)this.get_store().find_attribute_user(CTProofErrImpl.TYPE$0);
            return target;
        }
    }
    
    @Override
    public void setType(final STProofErr.Enum type) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTProofErrImpl.TYPE$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTProofErrImpl.TYPE$0);
            }
            target.setEnumValue((StringEnumAbstractBase)type);
        }
    }
    
    @Override
    public void xsetType(final STProofErr type) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STProofErr target = null;
            target = (STProofErr)this.get_store().find_attribute_user(CTProofErrImpl.TYPE$0);
            if (target == null) {
                target = (STProofErr)this.get_store().add_attribute_user(CTProofErrImpl.TYPE$0);
            }
            target.set((XmlObject)type);
        }
    }
    
    static {
        TYPE$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "type");
    }
}
