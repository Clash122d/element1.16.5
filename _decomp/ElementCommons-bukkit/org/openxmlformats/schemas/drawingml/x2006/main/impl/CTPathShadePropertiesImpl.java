// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.apache.xmlbeans.StringEnumAbstractBase;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.drawingml.x2006.main.STPathShadeType;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTRelativeRect;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPathShadeProperties;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTPathShadePropertiesImpl extends XmlComplexContentImpl implements CTPathShadeProperties
{
    private static final long serialVersionUID = 1L;
    private static final QName FILLTORECT$0;
    private static final QName PATH$2;
    
    public CTPathShadePropertiesImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTRelativeRect getFillToRect() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRelativeRect target = null;
            target = (CTRelativeRect)this.get_store().find_element_user(CTPathShadePropertiesImpl.FILLTORECT$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetFillToRect() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPathShadePropertiesImpl.FILLTORECT$0) != 0;
        }
    }
    
    @Override
    public void setFillToRect(final CTRelativeRect fillToRect) {
        this.generatedSetterHelperImpl(fillToRect, CTPathShadePropertiesImpl.FILLTORECT$0, 0, (short)1);
    }
    
    @Override
    public CTRelativeRect addNewFillToRect() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRelativeRect target = null;
            target = (CTRelativeRect)this.get_store().add_element_user(CTPathShadePropertiesImpl.FILLTORECT$0);
            return target;
        }
    }
    
    @Override
    public void unsetFillToRect() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPathShadePropertiesImpl.FILLTORECT$0, 0);
        }
    }
    
    @Override
    public STPathShadeType.Enum getPath() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPathShadePropertiesImpl.PATH$2);
            if (target == null) {
                return null;
            }
            return (STPathShadeType.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STPathShadeType xgetPath() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPathShadeType target = null;
            target = (STPathShadeType)this.get_store().find_attribute_user(CTPathShadePropertiesImpl.PATH$2);
            return target;
        }
    }
    
    @Override
    public boolean isSetPath() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPathShadePropertiesImpl.PATH$2) != null;
        }
    }
    
    @Override
    public void setPath(final STPathShadeType.Enum path) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPathShadePropertiesImpl.PATH$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPathShadePropertiesImpl.PATH$2);
            }
            target.setEnumValue(path);
        }
    }
    
    @Override
    public void xsetPath(final STPathShadeType path) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPathShadeType target = null;
            target = (STPathShadeType)this.get_store().find_attribute_user(CTPathShadePropertiesImpl.PATH$2);
            if (target == null) {
                target = (STPathShadeType)this.get_store().add_attribute_user(CTPathShadePropertiesImpl.PATH$2);
            }
            target.set(path);
        }
    }
    
    @Override
    public void unsetPath() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPathShadePropertiesImpl.PATH$2);
        }
    }
    
    static {
        FILLTORECT$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "fillToRect");
        PATH$2 = new QName("", "path");
    }
}
