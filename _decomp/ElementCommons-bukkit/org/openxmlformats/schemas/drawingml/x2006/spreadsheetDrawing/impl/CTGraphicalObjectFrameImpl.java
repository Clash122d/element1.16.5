// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.impl;

import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.drawingml.x2006.main.CTGraphicalObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTransform2D;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.CTGraphicalObjectFrameNonVisual;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.CTGraphicalObjectFrame;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTGraphicalObjectFrameImpl extends XmlComplexContentImpl implements CTGraphicalObjectFrame
{
    private static final long serialVersionUID = 1L;
    private static final QName NVGRAPHICFRAMEPR$0;
    private static final QName XFRM$2;
    private static final QName GRAPHIC$4;
    private static final QName MACRO$6;
    private static final QName FPUBLISHED$8;
    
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
    public String getMacro() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGraphicalObjectFrameImpl.MACRO$6);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetMacro() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTGraphicalObjectFrameImpl.MACRO$6);
            return target;
        }
    }
    
    @Override
    public boolean isSetMacro() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTGraphicalObjectFrameImpl.MACRO$6) != null;
        }
    }
    
    @Override
    public void setMacro(final String macro) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGraphicalObjectFrameImpl.MACRO$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTGraphicalObjectFrameImpl.MACRO$6);
            }
            target.setStringValue(macro);
        }
    }
    
    @Override
    public void xsetMacro(final XmlString macro) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTGraphicalObjectFrameImpl.MACRO$6);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTGraphicalObjectFrameImpl.MACRO$6);
            }
            target.set(macro);
        }
    }
    
    @Override
    public void unsetMacro() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTGraphicalObjectFrameImpl.MACRO$6);
        }
    }
    
    @Override
    public boolean getFPublished() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGraphicalObjectFrameImpl.FPUBLISHED$8);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTGraphicalObjectFrameImpl.FPUBLISHED$8);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetFPublished() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTGraphicalObjectFrameImpl.FPUBLISHED$8);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTGraphicalObjectFrameImpl.FPUBLISHED$8);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetFPublished() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTGraphicalObjectFrameImpl.FPUBLISHED$8) != null;
        }
    }
    
    @Override
    public void setFPublished(final boolean fPublished) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGraphicalObjectFrameImpl.FPUBLISHED$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTGraphicalObjectFrameImpl.FPUBLISHED$8);
            }
            target.setBooleanValue(fPublished);
        }
    }
    
    @Override
    public void xsetFPublished(final XmlBoolean fPublished) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTGraphicalObjectFrameImpl.FPUBLISHED$8);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTGraphicalObjectFrameImpl.FPUBLISHED$8);
            }
            target.set(fPublished);
        }
    }
    
    @Override
    public void unsetFPublished() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTGraphicalObjectFrameImpl.FPUBLISHED$8);
        }
    }
    
    static {
        NVGRAPHICFRAMEPR$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/spreadsheetDrawing", "nvGraphicFramePr");
        XFRM$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/spreadsheetDrawing", "xfrm");
        GRAPHIC$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "graphic");
        MACRO$6 = new QName("", "macro");
        FPUBLISHED$8 = new QName("", "fPublished");
    }
}
