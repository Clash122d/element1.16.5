// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.openxmlformats.schemas.drawingml.x2006.main.CTTextSpacingPoint;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextSpacingPercent;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextSpacing;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTTextSpacingImpl extends XmlComplexContentImpl implements CTTextSpacing
{
    private static final long serialVersionUID = 1L;
    private static final QName SPCPCT$0;
    private static final QName SPCPTS$2;
    
    public CTTextSpacingImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTTextSpacingPercent getSpcPct() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextSpacingPercent target = null;
            target = (CTTextSpacingPercent)this.get_store().find_element_user(CTTextSpacingImpl.SPCPCT$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSpcPct() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTextSpacingImpl.SPCPCT$0) != 0;
        }
    }
    
    @Override
    public void setSpcPct(final CTTextSpacingPercent spcPct) {
        this.generatedSetterHelperImpl(spcPct, CTTextSpacingImpl.SPCPCT$0, 0, (short)1);
    }
    
    @Override
    public CTTextSpacingPercent addNewSpcPct() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextSpacingPercent target = null;
            target = (CTTextSpacingPercent)this.get_store().add_element_user(CTTextSpacingImpl.SPCPCT$0);
            return target;
        }
    }
    
    @Override
    public void unsetSpcPct() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTextSpacingImpl.SPCPCT$0, 0);
        }
    }
    
    @Override
    public CTTextSpacingPoint getSpcPts() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextSpacingPoint target = null;
            target = (CTTextSpacingPoint)this.get_store().find_element_user(CTTextSpacingImpl.SPCPTS$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSpcPts() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTextSpacingImpl.SPCPTS$2) != 0;
        }
    }
    
    @Override
    public void setSpcPts(final CTTextSpacingPoint spcPts) {
        this.generatedSetterHelperImpl(spcPts, CTTextSpacingImpl.SPCPTS$2, 0, (short)1);
    }
    
    @Override
    public CTTextSpacingPoint addNewSpcPts() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextSpacingPoint target = null;
            target = (CTTextSpacingPoint)this.get_store().add_element_user(CTTextSpacingImpl.SPCPTS$2);
            return target;
        }
    }
    
    @Override
    public void unsetSpcPts() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTextSpacingImpl.SPCPTS$2, 0);
        }
    }
    
    static {
        SPCPCT$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "spcPct");
        SPCPTS$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "spcPts");
    }
}
