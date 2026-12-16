// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.STPositivePercentage;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTLineJoinMiterProperties;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTLineJoinMiterPropertiesImpl extends XmlComplexContentImpl implements CTLineJoinMiterProperties
{
    private static final long serialVersionUID = 1L;
    private static final QName LIM$0;
    
    public CTLineJoinMiterPropertiesImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public Object getLim() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLineJoinMiterPropertiesImpl.LIM$0);
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STPositivePercentage xgetLim() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPositivePercentage target = null;
            target = (STPositivePercentage)this.get_store().find_attribute_user(CTLineJoinMiterPropertiesImpl.LIM$0);
            return target;
        }
    }
    
    @Override
    public boolean isSetLim() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTLineJoinMiterPropertiesImpl.LIM$0) != null;
        }
    }
    
    @Override
    public void setLim(final Object lim) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLineJoinMiterPropertiesImpl.LIM$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTLineJoinMiterPropertiesImpl.LIM$0);
            }
            target.setObjectValue(lim);
        }
    }
    
    @Override
    public void xsetLim(final STPositivePercentage lim) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPositivePercentage target = null;
            target = (STPositivePercentage)this.get_store().find_attribute_user(CTLineJoinMiterPropertiesImpl.LIM$0);
            if (target == null) {
                target = (STPositivePercentage)this.get_store().add_attribute_user(CTLineJoinMiterPropertiesImpl.LIM$0);
            }
            target.set(lim);
        }
    }
    
    @Override
    public void unsetLim() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTLineJoinMiterPropertiesImpl.LIM$0);
        }
    }
    
    static {
        LIM$0 = new QName("", "lim");
    }
}
