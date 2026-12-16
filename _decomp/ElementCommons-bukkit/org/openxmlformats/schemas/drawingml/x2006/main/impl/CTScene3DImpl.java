// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.openxmlformats.schemas.drawingml.x2006.main.CTOfficeArtExtensionList;
import org.openxmlformats.schemas.drawingml.x2006.main.CTBackdrop;
import org.openxmlformats.schemas.drawingml.x2006.main.CTLightRig;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTCamera;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTScene3D;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTScene3DImpl extends XmlComplexContentImpl implements CTScene3D
{
    private static final long serialVersionUID = 1L;
    private static final QName CAMERA$0;
    private static final QName LIGHTRIG$2;
    private static final QName BACKDROP$4;
    private static final QName EXTLST$6;
    
    public CTScene3DImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTCamera getCamera() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCamera target = null;
            target = (CTCamera)this.get_store().find_element_user(CTScene3DImpl.CAMERA$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setCamera(final CTCamera camera) {
        this.generatedSetterHelperImpl((XmlObject)camera, CTScene3DImpl.CAMERA$0, 0, (short)1);
    }
    
    @Override
    public CTCamera addNewCamera() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCamera target = null;
            target = (CTCamera)this.get_store().add_element_user(CTScene3DImpl.CAMERA$0);
            return target;
        }
    }
    
    @Override
    public CTLightRig getLightRig() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLightRig target = null;
            target = (CTLightRig)this.get_store().find_element_user(CTScene3DImpl.LIGHTRIG$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setLightRig(final CTLightRig lightRig) {
        this.generatedSetterHelperImpl((XmlObject)lightRig, CTScene3DImpl.LIGHTRIG$2, 0, (short)1);
    }
    
    @Override
    public CTLightRig addNewLightRig() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLightRig target = null;
            target = (CTLightRig)this.get_store().add_element_user(CTScene3DImpl.LIGHTRIG$2);
            return target;
        }
    }
    
    @Override
    public CTBackdrop getBackdrop() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBackdrop target = null;
            target = (CTBackdrop)this.get_store().find_element_user(CTScene3DImpl.BACKDROP$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetBackdrop() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTScene3DImpl.BACKDROP$4) != 0;
        }
    }
    
    @Override
    public void setBackdrop(final CTBackdrop backdrop) {
        this.generatedSetterHelperImpl((XmlObject)backdrop, CTScene3DImpl.BACKDROP$4, 0, (short)1);
    }
    
    @Override
    public CTBackdrop addNewBackdrop() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBackdrop target = null;
            target = (CTBackdrop)this.get_store().add_element_user(CTScene3DImpl.BACKDROP$4);
            return target;
        }
    }
    
    @Override
    public void unsetBackdrop() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTScene3DImpl.BACKDROP$4, 0);
        }
    }
    
    @Override
    public CTOfficeArtExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOfficeArtExtensionList target = null;
            target = (CTOfficeArtExtensionList)this.get_store().find_element_user(CTScene3DImpl.EXTLST$6, 0);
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
            return this.get_store().count_elements(CTScene3DImpl.EXTLST$6) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTOfficeArtExtensionList extLst) {
        this.generatedSetterHelperImpl(extLst, CTScene3DImpl.EXTLST$6, 0, (short)1);
    }
    
    @Override
    public CTOfficeArtExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOfficeArtExtensionList target = null;
            target = (CTOfficeArtExtensionList)this.get_store().add_element_user(CTScene3DImpl.EXTLST$6);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTScene3DImpl.EXTLST$6, 0);
        }
    }
    
    static {
        CAMERA$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "camera");
        LIGHTRIG$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "lightRig");
        BACKDROP$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "backdrop");
        EXTLST$6 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "extLst");
    }
}
