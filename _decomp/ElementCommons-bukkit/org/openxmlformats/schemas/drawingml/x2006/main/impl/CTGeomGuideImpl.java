// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.openxmlformats.schemas.drawingml.x2006.main.STGeomGuideFormula;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.STGeomGuideName;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTGeomGuide;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTGeomGuideImpl extends XmlComplexContentImpl implements CTGeomGuide
{
    private static final long serialVersionUID = 1L;
    private static final QName NAME$0;
    private static final QName FMLA$2;
    
    public CTGeomGuideImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public String getName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGeomGuideImpl.NAME$0);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STGeomGuideName xgetName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STGeomGuideName target = null;
            target = (STGeomGuideName)this.get_store().find_attribute_user(CTGeomGuideImpl.NAME$0);
            return target;
        }
    }
    
    @Override
    public void setName(final String name) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGeomGuideImpl.NAME$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTGeomGuideImpl.NAME$0);
            }
            target.setStringValue(name);
        }
    }
    
    @Override
    public void xsetName(final STGeomGuideName name) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STGeomGuideName target = null;
            target = (STGeomGuideName)this.get_store().find_attribute_user(CTGeomGuideImpl.NAME$0);
            if (target == null) {
                target = (STGeomGuideName)this.get_store().add_attribute_user(CTGeomGuideImpl.NAME$0);
            }
            target.set(name);
        }
    }
    
    @Override
    public String getFmla() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGeomGuideImpl.FMLA$2);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STGeomGuideFormula xgetFmla() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STGeomGuideFormula target = null;
            target = (STGeomGuideFormula)this.get_store().find_attribute_user(CTGeomGuideImpl.FMLA$2);
            return target;
        }
    }
    
    @Override
    public void setFmla(final String fmla) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGeomGuideImpl.FMLA$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTGeomGuideImpl.FMLA$2);
            }
            target.setStringValue(fmla);
        }
    }
    
    @Override
    public void xsetFmla(final STGeomGuideFormula fmla) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STGeomGuideFormula target = null;
            target = (STGeomGuideFormula)this.get_store().find_attribute_user(CTGeomGuideImpl.FMLA$2);
            if (target == null) {
                target = (STGeomGuideFormula)this.get_store().add_attribute_user(CTGeomGuideImpl.FMLA$2);
            }
            target.set(fmla);
        }
    }
    
    static {
        NAME$0 = new QName("", "name");
        FMLA$2 = new QName("", "fmla");
    }
}
