// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.presentationml.x2006.main.impl;

import org.apache.xmlbeans.StringEnumAbstractBase;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.drawingml.x2006.main.STBlackWhiteMode;
import org.openxmlformats.schemas.presentationml.x2006.main.CTExtensionListModify;
import org.openxmlformats.schemas.drawingml.x2006.main.CTGraphicalObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTransform2D;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.presentationml.x2006.main.CTGraphicalObjectFrameNonVisual;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.presentationml.x2006.main.CTGraphicalObjectFrame;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTGraphicalObjectFrameImpl extends XmlComplexContentImpl implements CTGraphicalObjectFrame
{
    private static final long serialVersionUID = 1L;
    private static final QName NVGRAPHICFRAMEPR$0;
    private static final QName XFRM$2;
    private static final QName GRAPHIC$4;
    private static final QName EXTLST$6;
    private static final QName BWMODE$8;
    
    public CTGraphicalObjectFrameImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTGraphicalObjectFrameNonVisual getNvGraphicFramePr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGraphicalObjectFrameNonVisual target = null;
            target = (CTGraphicalObjectFrameNonVisual)this.get_store().find_element_user(CTGraphicalObjectFrameImpl.NVGRAPHICFRAMEPR$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setNvGraphicFramePr(final CTGraphicalObjectFrameNonVisual nvGraphicFramePr) {
        this.generatedSetterHelperImpl(nvGraphicFramePr, CTGraphicalObjectFrameImpl.NVGRAPHICFRAMEPR$0, 0, (short)1);
    }
    
    @Override
    public CTGraphicalObjectFrameNonVisual addNewNvGraphicFramePr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGraphicalObjectFrameNonVisual target = null;
            target = (CTGraphicalObjectFrameNonVisual)this.get_store().add_element_user(CTGraphicalObjectFrameImpl.NVGRAPHICFRAMEPR$0);
            return target;
        }
    }
    
    @Override
    public CTTransform2D getXfrm() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTransform2D target = null;
            target = (CTTransform2D)this.get_store().find_element_user(CTGraphicalObjectFrameImpl.XFRM$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setXfrm(final CTTransform2D xfrm) {
        this.generatedSetterHelperImpl(xfrm, CTGraphicalObjectFrameImpl.XFRM$2, 0, (short)1);
    }
    
    @Override
    public CTTransform2D addNewXfrm() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTransform2D target = null;
            target = (CTTransform2D)this.get_store().add_element_user(CTGraphicalObjectFrameImpl.XFRM$2);
            return target;
        }
    }
    
    @Override
    public CTGraphicalObject getGraphic() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGraphicalObject target = null;
            target = (CTGraphicalObject)this.get_store().find_element_user(CTGraphicalObjectFrameImpl.GRAPHIC$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setGraphic(final CTGraphicalObject graphic) {
        this.generatedSetterHelperImpl(graphic, CTGraphicalObjectFrameImpl.GRAPHIC$4, 0, (short)1);
    }
    
    @Override
    public CTGraphicalObject addNewGraphic() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGraphicalObject target = null;
            target = (CTGraphicalObject)this.get_store().add_element_user(CTGraphicalObjectFrameImpl.GRAPHIC$4);
            return target;
        }
    }
    
    @Override
    public CTExtensionListModify getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionListModify target = null;
            target = (CTExtensionListModify)this.get_store().find_element_user(CTGraphicalObjectFrameImpl.EXTLST$6, 0);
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
            return this.get_store().count_elements(CTGraphicalObjectFrameImpl.EXTLST$6) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionListModify extLst) {
        this.generatedSetterHelperImpl((XmlObject)extLst, CTGraphicalObjectFrameImpl.EXTLST$6, 0, (short)1);
    }
    
    @Override
    public CTExtensionListModify addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionListModify target = null;
            target = (CTExtensionListModify)this.get_store().add_element_user(CTGraphicalObjectFrameImpl.EXTLST$6);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTGraphicalObjectFrameImpl.EXTLST$6, 0);
        }
    }
    
    @Override
    public STBlackWhiteMode.Enum getBwMode() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGraphicalObjectFrameImpl.BWMODE$8);
            if (target == null) {
                return null;
            }
            return (STBlackWhiteMode.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STBlackWhiteMode xgetBwMode() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STBlackWhiteMode target = null;
            target = (STBlackWhiteMode)this.get_store().find_attribute_user(CTGraphicalObjectFrameImpl.BWMODE$8);
            return target;
        }
    }
    
    @Override
    public boolean isSetBwMode() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTGraphicalObjectFrameImpl.BWMODE$8) != null;
        }
    }
    
    @Override
    public void setBwMode(final STBlackWhiteMode.Enum bwMode) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGraphicalObjectFrameImpl.BWMODE$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTGraphicalObjectFrameImpl.BWMODE$8);
            }
            target.setEnumValue(bwMode);
        }
    }
    
    @Override
    public void xsetBwMode(final STBlackWhiteMode bwMode) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STBlackWhiteMode target = null;
            target = (STBlackWhiteMode)this.get_store().find_attribute_user(CTGraphicalObjectFrameImpl.BWMODE$8);
            if (target == null) {
                target = (STBlackWhiteMode)this.get_store().add_attribute_user(CTGraphicalObjectFrameImpl.BWMODE$8);
            }
            target.set(bwMode);
        }
    }
    
    @Override
    public void unsetBwMode() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTGraphicalObjectFrameImpl.BWMODE$8);
        }
    }
    
    static {
        NVGRAPHICFRAMEPR$0 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "nvGraphicFramePr");
        XFRM$2 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "xfrm");
        GRAPHIC$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "graphic");
        EXTLST$6 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "extLst");
        BWMODE$8 = new QName("", "bwMode");
    }
}
