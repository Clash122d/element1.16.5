// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.impl.xb.xmlschema.SpaceAttribute;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTText;
import org.apache.xmlbeans.impl.values.JavaStringHolderEx;

public class CTTextImpl extends JavaStringHolderEx implements CTText
{
    private static final long serialVersionUID = 1L;
    private static final QName SPACE$0;
    
    public CTTextImpl(final SchemaType sType) {
        super(sType, true);
    }
    
    protected CTTextImpl(final SchemaType sType, final boolean b) {
        super(sType, b);
    }
    
    @Override
    public SpaceAttribute.Space.Enum getSpace() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextImpl.SPACE$0);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTTextImpl.SPACE$0);
            }
            if (target == null) {
                return null;
            }
            return (SpaceAttribute.Space.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public SpaceAttribute.Space xgetSpace() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SpaceAttribute.Space target = null;
            target = (SpaceAttribute.Space)this.get_store().find_attribute_user(CTTextImpl.SPACE$0);
            if (target == null) {
                target = (SpaceAttribute.Space)this.get_default_attribute_value(CTTextImpl.SPACE$0);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSpace() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTextImpl.SPACE$0) != null;
        }
    }
    
    @Override
    public void setSpace(final SpaceAttribute.Space.Enum space) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextImpl.SPACE$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTextImpl.SPACE$0);
            }
            target.setEnumValue(space);
        }
    }
    
    @Override
    public void xsetSpace(final SpaceAttribute.Space space) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SpaceAttribute.Space target = null;
            target = (SpaceAttribute.Space)this.get_store().find_attribute_user(CTTextImpl.SPACE$0);
            if (target == null) {
                target = (SpaceAttribute.Space)this.get_store().add_attribute_user(CTTextImpl.SPACE$0);
            }
            target.set(space);
        }
    }
    
    @Override
    public void unsetSpace() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTextImpl.SPACE$0);
        }
    }
    
    static {
        SPACE$0 = new QName("http://www.w3.org/XML/1998/namespace", "space");
    }
}
