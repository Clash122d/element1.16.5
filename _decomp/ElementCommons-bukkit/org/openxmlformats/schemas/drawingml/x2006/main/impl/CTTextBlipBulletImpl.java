// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTBlip;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextBlipBullet;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTTextBlipBulletImpl extends XmlComplexContentImpl implements CTTextBlipBullet
{
    private static final long serialVersionUID = 1L;
    private static final QName BLIP$0;
    
    public CTTextBlipBulletImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTBlip getBlip() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBlip target = null;
            target = (CTBlip)this.get_store().find_element_user(CTTextBlipBulletImpl.BLIP$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setBlip(final CTBlip blip) {
        this.generatedSetterHelperImpl(blip, CTTextBlipBulletImpl.BLIP$0, 0, (short)1);
    }
    
    @Override
    public CTBlip addNewBlip() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBlip target = null;
            target = (CTBlip)this.get_store().add_element_user(CTTextBlipBulletImpl.BLIP$0);
            return target;
        }
    }
    
    static {
        BLIP$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "blip");
    }
}
