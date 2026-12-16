// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STRef;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTSheetDimension;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTSheetDimensionImpl extends XmlComplexContentImpl implements CTSheetDimension
{
    private static final long serialVersionUID = 1L;
    private static final QName REF$0;
    
    public CTSheetDimensionImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public String getRef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetDimensionImpl.REF$0);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STRef xgetRef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STRef target = null;
            target = (STRef)this.get_store().find_attribute_user(CTSheetDimensionImpl.REF$0);
            return target;
        }
    }
    
    @Override
    public void setRef(final String ref) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetDimensionImpl.REF$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSheetDimensionImpl.REF$0);
            }
            target.setStringValue(ref);
        }
    }
    
    @Override
    public void xsetRef(final STRef ref) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STRef target = null;
            target = (STRef)this.get_store().find_attribute_user(CTSheetDimensionImpl.REF$0);
            if (target == null) {
                target = (STRef)this.get_store().add_attribute_user(CTSheetDimensionImpl.REF$0);
            }
            target.set(ref);
        }
    }
    
    static {
        REF$0 = new QName("", "ref");
    }
}
