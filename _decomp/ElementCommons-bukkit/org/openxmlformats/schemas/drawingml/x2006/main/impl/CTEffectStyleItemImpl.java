// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.openxmlformats.schemas.drawingml.x2006.main.CTShape3D;
import org.openxmlformats.schemas.drawingml.x2006.main.CTScene3D;
import org.openxmlformats.schemas.drawingml.x2006.main.CTEffectContainer;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTEffectList;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTEffectStyleItem;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTEffectStyleItemImpl extends XmlComplexContentImpl implements CTEffectStyleItem
{
    private static final long serialVersionUID = 1L;
    private static final QName EFFECTLST$0;
    private static final QName EFFECTDAG$2;
    private static final QName SCENE3D$4;
    private static final QName SP3D$6;
    
    public CTEffectStyleItemImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTEffectList getEffectLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEffectList target = null;
            target = (CTEffectList)this.get_store().find_element_user(CTEffectStyleItemImpl.EFFECTLST$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetEffectLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTEffectStyleItemImpl.EFFECTLST$0) != 0;
        }
    }
    
    @Override
    public void setEffectLst(final CTEffectList effectLst) {
        this.generatedSetterHelperImpl(effectLst, CTEffectStyleItemImpl.EFFECTLST$0, 0, (short)1);
    }
    
    @Override
    public CTEffectList addNewEffectLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEffectList target = null;
            target = (CTEffectList)this.get_store().add_element_user(CTEffectStyleItemImpl.EFFECTLST$0);
            return target;
        }
    }
    
    @Override
    public void unsetEffectLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTEffectStyleItemImpl.EFFECTLST$0, 0);
        }
    }
    
    @Override
    public CTEffectContainer getEffectDag() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEffectContainer target = null;
            target = (CTEffectContainer)this.get_store().find_element_user(CTEffectStyleItemImpl.EFFECTDAG$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetEffectDag() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTEffectStyleItemImpl.EFFECTDAG$2) != 0;
        }
    }
    
    @Override
    public void setEffectDag(final CTEffectContainer effectDag) {
        this.generatedSetterHelperImpl(effectDag, CTEffectStyleItemImpl.EFFECTDAG$2, 0, (short)1);
    }
    
    @Override
    public CTEffectContainer addNewEffectDag() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEffectContainer target = null;
            target = (CTEffectContainer)this.get_store().add_element_user(CTEffectStyleItemImpl.EFFECTDAG$2);
            return target;
        }
    }
    
    @Override
    public void unsetEffectDag() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTEffectStyleItemImpl.EFFECTDAG$2, 0);
        }
    }
    
    @Override
    public CTScene3D getScene3D() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTScene3D target = null;
            target = (CTScene3D)this.get_store().find_element_user(CTEffectStyleItemImpl.SCENE3D$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetScene3D() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTEffectStyleItemImpl.SCENE3D$4) != 0;
        }
    }
    
    @Override
    public void setScene3D(final CTScene3D scene3D) {
        this.generatedSetterHelperImpl(scene3D, CTEffectStyleItemImpl.SCENE3D$4, 0, (short)1);
    }
    
    @Override
    public CTScene3D addNewScene3D() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTScene3D target = null;
            target = (CTScene3D)this.get_store().add_element_user(CTEffectStyleItemImpl.SCENE3D$4);
            return target;
        }
    }
    
    @Override
    public void unsetScene3D() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTEffectStyleItemImpl.SCENE3D$4, 0);
        }
    }
    
    @Override
    public CTShape3D getSp3D() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShape3D target = null;
            target = (CTShape3D)this.get_store().find_element_user(CTEffectStyleItemImpl.SP3D$6, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSp3D() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTEffectStyleItemImpl.SP3D$6) != 0;
        }
    }
    
    @Override
    public void setSp3D(final CTShape3D sp3D) {
        this.generatedSetterHelperImpl(sp3D, CTEffectStyleItemImpl.SP3D$6, 0, (short)1);
    }
    
    @Override
    public CTShape3D addNewSp3D() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShape3D target = null;
            target = (CTShape3D)this.get_store().add_element_user(CTEffectStyleItemImpl.SP3D$6);
            return target;
        }
    }
    
    @Override
    public void unsetSp3D() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTEffectStyleItemImpl.SP3D$6, 0);
        }
    }
    
    static {
        EFFECTLST$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "effectLst");
        EFFECTDAG$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "effectDag");
        SCENE3D$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "scene3d");
        SP3D$6 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "sp3d");
    }
}
