// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.chart.impl;

import org.openxmlformats.schemas.drawingml.x2006.chart.CTExtensionList;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTPerspective;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTBoolean;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTDepthPercent;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTRotY;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTHPercent;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTRotX;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTView3D;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTView3DImpl extends XmlComplexContentImpl implements CTView3D
{
    private static final long serialVersionUID = 1L;
    private static final QName ROTX$0;
    private static final QName HPERCENT$2;
    private static final QName ROTY$4;
    private static final QName DEPTHPERCENT$6;
    private static final QName RANGAX$8;
    private static final QName PERSPECTIVE$10;
    private static final QName EXTLST$12;
    
    public CTView3DImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTRotX getRotX() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRotX target = null;
            target = (CTRotX)this.get_store().find_element_user(CTView3DImpl.ROTX$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetRotX() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTView3DImpl.ROTX$0) != 0;
        }
    }
    
    @Override
    public void setRotX(final CTRotX rotX) {
        this.generatedSetterHelperImpl(rotX, CTView3DImpl.ROTX$0, 0, (short)1);
    }
    
    @Override
    public CTRotX addNewRotX() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRotX target = null;
            target = (CTRotX)this.get_store().add_element_user(CTView3DImpl.ROTX$0);
            return target;
        }
    }
    
    @Override
    public void unsetRotX() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTView3DImpl.ROTX$0, 0);
        }
    }
    
    @Override
    public CTHPercent getHPercent() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHPercent target = null;
            target = (CTHPercent)this.get_store().find_element_user(CTView3DImpl.HPERCENT$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetHPercent() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTView3DImpl.HPERCENT$2) != 0;
        }
    }
    
    @Override
    public void setHPercent(final CTHPercent hPercent) {
        this.generatedSetterHelperImpl(hPercent, CTView3DImpl.HPERCENT$2, 0, (short)1);
    }
    
    @Override
    public CTHPercent addNewHPercent() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHPercent target = null;
            target = (CTHPercent)this.get_store().add_element_user(CTView3DImpl.HPERCENT$2);
            return target;
        }
    }
    
    @Override
    public void unsetHPercent() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTView3DImpl.HPERCENT$2, 0);
        }
    }
    
    @Override
    public CTRotY getRotY() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRotY target = null;
            target = (CTRotY)this.get_store().find_element_user(CTView3DImpl.ROTY$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetRotY() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTView3DImpl.ROTY$4) != 0;
        }
    }
    
    @Override
    public void setRotY(final CTRotY rotY) {
        this.generatedSetterHelperImpl(rotY, CTView3DImpl.ROTY$4, 0, (short)1);
    }
    
    @Override
    public CTRotY addNewRotY() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRotY target = null;
            target = (CTRotY)this.get_store().add_element_user(CTView3DImpl.ROTY$4);
            return target;
        }
    }
    
    @Override
    public void unsetRotY() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTView3DImpl.ROTY$4, 0);
        }
    }
    
    @Override
    public CTDepthPercent getDepthPercent() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDepthPercent target = null;
            target = (CTDepthPercent)this.get_store().find_element_user(CTView3DImpl.DEPTHPERCENT$6, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDepthPercent() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTView3DImpl.DEPTHPERCENT$6) != 0;
        }
    }
    
    @Override
    public void setDepthPercent(final CTDepthPercent depthPercent) {
        this.generatedSetterHelperImpl(depthPercent, CTView3DImpl.DEPTHPERCENT$6, 0, (short)1);
    }
    
    @Override
    public CTDepthPercent addNewDepthPercent() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDepthPercent target = null;
            target = (CTDepthPercent)this.get_store().add_element_user(CTView3DImpl.DEPTHPERCENT$6);
            return target;
        }
    }
    
    @Override
    public void unsetDepthPercent() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTView3DImpl.DEPTHPERCENT$6, 0);
        }
    }
    
    @Override
    public CTBoolean getRAngAx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBoolean target = null;
            target = (CTBoolean)this.get_store().find_element_user(CTView3DImpl.RANGAX$8, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetRAngAx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTView3DImpl.RANGAX$8) != 0;
        }
    }
    
    @Override
    public void setRAngAx(final CTBoolean rAngAx) {
        this.generatedSetterHelperImpl(rAngAx, CTView3DImpl.RANGAX$8, 0, (short)1);
    }
    
    @Override
    public CTBoolean addNewRAngAx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBoolean target = null;
            target = (CTBoolean)this.get_store().add_element_user(CTView3DImpl.RANGAX$8);
            return target;
        }
    }
    
    @Override
    public void unsetRAngAx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTView3DImpl.RANGAX$8, 0);
        }
    }
    
    @Override
    public CTPerspective getPerspective() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPerspective target = null;
            target = (CTPerspective)this.get_store().find_element_user(CTView3DImpl.PERSPECTIVE$10, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPerspective() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTView3DImpl.PERSPECTIVE$10) != 0;
        }
    }
    
    @Override
    public void setPerspective(final CTPerspective perspective) {
        this.generatedSetterHelperImpl(perspective, CTView3DImpl.PERSPECTIVE$10, 0, (short)1);
    }
    
    @Override
    public CTPerspective addNewPerspective() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPerspective target = null;
            target = (CTPerspective)this.get_store().add_element_user(CTView3DImpl.PERSPECTIVE$10);
            return target;
        }
    }
    
    @Override
    public void unsetPerspective() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTView3DImpl.PERSPECTIVE$10, 0);
        }
    }
    
    @Override
    public CTExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().find_element_user(CTView3DImpl.EXTLST$12, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTView3DImpl.EXTLST$12) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionList extLst) {
        this.generatedSetterHelperImpl(extLst, CTView3DImpl.EXTLST$12, 0, (short)1);
    }
    
    @Override
    public CTExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().add_element_user(CTView3DImpl.EXTLST$12);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTView3DImpl.EXTLST$12, 0);
        }
    }
    
    static {
        ROTX$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "rotX");
        HPERCENT$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "hPercent");
        ROTY$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "rotY");
        DEPTHPERCENT$6 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "depthPercent");
        RANGAX$8 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "rAngAx");
        PERSPECTIVE$10 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "perspective");
        EXTLST$12 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "extLst");
    }
}
