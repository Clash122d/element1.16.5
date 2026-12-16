// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.openxmlformats.schemas.drawingml.x2006.main.CTSoftEdgesEffect;
import org.openxmlformats.schemas.drawingml.x2006.main.CTReflectionEffect;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPresetShadowEffect;
import org.openxmlformats.schemas.drawingml.x2006.main.CTOuterShadowEffect;
import org.openxmlformats.schemas.drawingml.x2006.main.CTInnerShadowEffect;
import org.openxmlformats.schemas.drawingml.x2006.main.CTGlowEffect;
import org.openxmlformats.schemas.drawingml.x2006.main.CTFillOverlayEffect;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTBlurEffect;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTEffectList;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTEffectListImpl extends XmlComplexContentImpl implements CTEffectList
{
    private static final long serialVersionUID = 1L;
    private static final QName BLUR$0;
    private static final QName FILLOVERLAY$2;
    private static final QName GLOW$4;
    private static final QName INNERSHDW$6;
    private static final QName OUTERSHDW$8;
    private static final QName PRSTSHDW$10;
    private static final QName REFLECTION$12;
    private static final QName SOFTEDGE$14;
    
    public CTEffectListImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTBlurEffect getBlur() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBlurEffect target = null;
            target = (CTBlurEffect)this.get_store().find_element_user(CTEffectListImpl.BLUR$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetBlur() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTEffectListImpl.BLUR$0) != 0;
        }
    }
    
    @Override
    public void setBlur(final CTBlurEffect blur) {
        this.generatedSetterHelperImpl((XmlObject)blur, CTEffectListImpl.BLUR$0, 0, (short)1);
    }
    
    @Override
    public CTBlurEffect addNewBlur() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBlurEffect target = null;
            target = (CTBlurEffect)this.get_store().add_element_user(CTEffectListImpl.BLUR$0);
            return target;
        }
    }
    
    @Override
    public void unsetBlur() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTEffectListImpl.BLUR$0, 0);
        }
    }
    
    @Override
    public CTFillOverlayEffect getFillOverlay() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFillOverlayEffect target = null;
            target = (CTFillOverlayEffect)this.get_store().find_element_user(CTEffectListImpl.FILLOVERLAY$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetFillOverlay() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTEffectListImpl.FILLOVERLAY$2) != 0;
        }
    }
    
    @Override
    public void setFillOverlay(final CTFillOverlayEffect fillOverlay) {
        this.generatedSetterHelperImpl((XmlObject)fillOverlay, CTEffectListImpl.FILLOVERLAY$2, 0, (short)1);
    }
    
    @Override
    public CTFillOverlayEffect addNewFillOverlay() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFillOverlayEffect target = null;
            target = (CTFillOverlayEffect)this.get_store().add_element_user(CTEffectListImpl.FILLOVERLAY$2);
            return target;
        }
    }
    
    @Override
    public void unsetFillOverlay() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTEffectListImpl.FILLOVERLAY$2, 0);
        }
    }
    
    @Override
    public CTGlowEffect getGlow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGlowEffect target = null;
            target = (CTGlowEffect)this.get_store().find_element_user(CTEffectListImpl.GLOW$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetGlow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTEffectListImpl.GLOW$4) != 0;
        }
    }
    
    @Override
    public void setGlow(final CTGlowEffect glow) {
        this.generatedSetterHelperImpl((XmlObject)glow, CTEffectListImpl.GLOW$4, 0, (short)1);
    }
    
    @Override
    public CTGlowEffect addNewGlow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGlowEffect target = null;
            target = (CTGlowEffect)this.get_store().add_element_user(CTEffectListImpl.GLOW$4);
            return target;
        }
    }
    
    @Override
    public void unsetGlow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTEffectListImpl.GLOW$4, 0);
        }
    }
    
    @Override
    public CTInnerShadowEffect getInnerShdw() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTInnerShadowEffect target = null;
            target = (CTInnerShadowEffect)this.get_store().find_element_user(CTEffectListImpl.INNERSHDW$6, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetInnerShdw() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTEffectListImpl.INNERSHDW$6) != 0;
        }
    }
    
    @Override
    public void setInnerShdw(final CTInnerShadowEffect innerShdw) {
        this.generatedSetterHelperImpl((XmlObject)innerShdw, CTEffectListImpl.INNERSHDW$6, 0, (short)1);
    }
    
    @Override
    public CTInnerShadowEffect addNewInnerShdw() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTInnerShadowEffect target = null;
            target = (CTInnerShadowEffect)this.get_store().add_element_user(CTEffectListImpl.INNERSHDW$6);
            return target;
        }
    }
    
    @Override
    public void unsetInnerShdw() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTEffectListImpl.INNERSHDW$6, 0);
        }
    }
    
    @Override
    public CTOuterShadowEffect getOuterShdw() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOuterShadowEffect target = null;
            target = (CTOuterShadowEffect)this.get_store().find_element_user(CTEffectListImpl.OUTERSHDW$8, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetOuterShdw() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTEffectListImpl.OUTERSHDW$8) != 0;
        }
    }
    
    @Override
    public void setOuterShdw(final CTOuterShadowEffect outerShdw) {
        this.generatedSetterHelperImpl(outerShdw, CTEffectListImpl.OUTERSHDW$8, 0, (short)1);
    }
    
    @Override
    public CTOuterShadowEffect addNewOuterShdw() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOuterShadowEffect target = null;
            target = (CTOuterShadowEffect)this.get_store().add_element_user(CTEffectListImpl.OUTERSHDW$8);
            return target;
        }
    }
    
    @Override
    public void unsetOuterShdw() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTEffectListImpl.OUTERSHDW$8, 0);
        }
    }
    
    @Override
    public CTPresetShadowEffect getPrstShdw() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPresetShadowEffect target = null;
            target = (CTPresetShadowEffect)this.get_store().find_element_user(CTEffectListImpl.PRSTSHDW$10, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPrstShdw() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTEffectListImpl.PRSTSHDW$10) != 0;
        }
    }
    
    @Override
    public void setPrstShdw(final CTPresetShadowEffect prstShdw) {
        this.generatedSetterHelperImpl((XmlObject)prstShdw, CTEffectListImpl.PRSTSHDW$10, 0, (short)1);
    }
    
    @Override
    public CTPresetShadowEffect addNewPrstShdw() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPresetShadowEffect target = null;
            target = (CTPresetShadowEffect)this.get_store().add_element_user(CTEffectListImpl.PRSTSHDW$10);
            return target;
        }
    }
    
    @Override
    public void unsetPrstShdw() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTEffectListImpl.PRSTSHDW$10, 0);
        }
    }
    
    @Override
    public CTReflectionEffect getReflection() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTReflectionEffect target = null;
            target = (CTReflectionEffect)this.get_store().find_element_user(CTEffectListImpl.REFLECTION$12, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetReflection() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTEffectListImpl.REFLECTION$12) != 0;
        }
    }
    
    @Override
    public void setReflection(final CTReflectionEffect reflection) {
        this.generatedSetterHelperImpl((XmlObject)reflection, CTEffectListImpl.REFLECTION$12, 0, (short)1);
    }
    
    @Override
    public CTReflectionEffect addNewReflection() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTReflectionEffect target = null;
            target = (CTReflectionEffect)this.get_store().add_element_user(CTEffectListImpl.REFLECTION$12);
            return target;
        }
    }
    
    @Override
    public void unsetReflection() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTEffectListImpl.REFLECTION$12, 0);
        }
    }
    
    @Override
    public CTSoftEdgesEffect getSoftEdge() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSoftEdgesEffect target = null;
            target = (CTSoftEdgesEffect)this.get_store().find_element_user(CTEffectListImpl.SOFTEDGE$14, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSoftEdge() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTEffectListImpl.SOFTEDGE$14) != 0;
        }
    }
    
    @Override
    public void setSoftEdge(final CTSoftEdgesEffect softEdge) {
        this.generatedSetterHelperImpl((XmlObject)softEdge, CTEffectListImpl.SOFTEDGE$14, 0, (short)1);
    }
    
    @Override
    public CTSoftEdgesEffect addNewSoftEdge() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSoftEdgesEffect target = null;
            target = (CTSoftEdgesEffect)this.get_store().add_element_user(CTEffectListImpl.SOFTEDGE$14);
            return target;
        }
    }
    
    @Override
    public void unsetSoftEdge() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTEffectListImpl.SOFTEDGE$14, 0);
        }
    }
    
    static {
        BLUR$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "blur");
        FILLOVERLAY$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "fillOverlay");
        GLOW$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "glow");
        INNERSHDW$6 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "innerShdw");
        OUTERSHDW$8 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "outerShdw");
        PRSTSHDW$10 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "prstShdw");
        REFLECTION$12 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "reflection");
        SOFTEDGE$14 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "softEdge");
    }
}
