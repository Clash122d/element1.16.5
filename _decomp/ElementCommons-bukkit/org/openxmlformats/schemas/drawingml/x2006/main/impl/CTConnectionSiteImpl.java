// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.openxmlformats.schemas.drawingml.x2006.main.STAdjAngle;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTAdjPoint2D;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTConnectionSite;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTConnectionSiteImpl extends XmlComplexContentImpl implements CTConnectionSite
{
    private static final long serialVersionUID = 1L;
    private static final QName POS$0;
    private static final QName ANG$2;
    
    public CTConnectionSiteImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTAdjPoint2D getPos() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAdjPoint2D target = null;
            target = (CTAdjPoint2D)this.get_store().find_element_user(CTConnectionSiteImpl.POS$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setPos(final CTAdjPoint2D pos) {
        this.generatedSetterHelperImpl(pos, CTConnectionSiteImpl.POS$0, 0, (short)1);
    }
    
    @Override
    public CTAdjPoint2D addNewPos() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAdjPoint2D target = null;
            target = (CTAdjPoint2D)this.get_store().add_element_user(CTConnectionSiteImpl.POS$0);
            return target;
        }
    }
    
    @Override
    public Object getAng() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTConnectionSiteImpl.ANG$2);
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STAdjAngle xgetAng() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STAdjAngle target = null;
            target = (STAdjAngle)this.get_store().find_attribute_user(CTConnectionSiteImpl.ANG$2);
            return target;
        }
    }
    
    @Override
    public void setAng(final Object ang) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTConnectionSiteImpl.ANG$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTConnectionSiteImpl.ANG$2);
            }
            target.setObjectValue(ang);
        }
    }
    
    @Override
    public void xsetAng(final STAdjAngle ang) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STAdjAngle target = null;
            target = (STAdjAngle)this.get_store().find_attribute_user(CTConnectionSiteImpl.ANG$2);
            if (target == null) {
                target = (STAdjAngle)this.get_store().add_attribute_user(CTConnectionSiteImpl.ANG$2);
            }
            target.set((XmlObject)ang);
        }
    }
    
    static {
        POS$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "pos");
        ANG$2 = new QName("", "ang");
    }
}
