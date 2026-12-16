// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.presentationml.x2006.main.impl;

import org.openxmlformats.schemas.presentationml.x2006.main.CTApplicationNonVisualDrawingProps;
import org.openxmlformats.schemas.drawingml.x2006.main.CTNonVisualGraphicFrameProperties;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTNonVisualDrawingProps;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.presentationml.x2006.main.CTGraphicalObjectFrameNonVisual;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTGraphicalObjectFrameNonVisualImpl extends XmlComplexContentImpl implements CTGraphicalObjectFrameNonVisual
{
    private static final long serialVersionUID = 1L;
    private static final QName CNVPR$0;
    private static final QName CNVGRAPHICFRAMEPR$2;
    private static final QName NVPR$4;
    
    public CTGraphicalObjectFrameNonVisualImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTNonVisualDrawingProps getCNvPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNonVisualDrawingProps target = null;
            target = (CTNonVisualDrawingProps)this.get_store().find_element_user(CTGraphicalObjectFrameNonVisualImpl.CNVPR$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setCNvPr(final CTNonVisualDrawingProps cNvPr) {
        this.generatedSetterHelperImpl(cNvPr, CTGraphicalObjectFrameNonVisualImpl.CNVPR$0, 0, (short)1);
    }
    
    @Override
    public CTNonVisualDrawingProps addNewCNvPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNonVisualDrawingProps target = null;
            target = (CTNonVisualDrawingProps)this.get_store().add_element_user(CTGraphicalObjectFrameNonVisualImpl.CNVPR$0);
            return target;
        }
    }
    
    @Override
    public CTNonVisualGraphicFrameProperties getCNvGraphicFramePr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNonVisualGraphicFrameProperties target = null;
            target = (CTNonVisualGraphicFrameProperties)this.get_store().find_element_user(CTGraphicalObjectFrameNonVisualImpl.CNVGRAPHICFRAMEPR$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setCNvGraphicFramePr(final CTNonVisualGraphicFrameProperties cNvGraphicFramePr) {
        this.generatedSetterHelperImpl(cNvGraphicFramePr, CTGraphicalObjectFrameNonVisualImpl.CNVGRAPHICFRAMEPR$2, 0, (short)1);
    }
    
    @Override
    public CTNonVisualGraphicFrameProperties addNewCNvGraphicFramePr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNonVisualGraphicFrameProperties target = null;
            target = (CTNonVisualGraphicFrameProperties)this.get_store().add_element_user(CTGraphicalObjectFrameNonVisualImpl.CNVGRAPHICFRAMEPR$2);
            return target;
        }
    }
    
    @Override
    public CTApplicationNonVisualDrawingProps getNvPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTApplicationNonVisualDrawingProps target = null;
            target = (CTApplicationNonVisualDrawingProps)this.get_store().find_element_user(CTGraphicalObjectFrameNonVisualImpl.NVPR$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setNvPr(final CTApplicationNonVisualDrawingProps nvPr) {
        this.generatedSetterHelperImpl(nvPr, CTGraphicalObjectFrameNonVisualImpl.NVPR$4, 0, (short)1);
    }
    
    @Override
    public CTApplicationNonVisualDrawingProps addNewNvPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTApplicationNonVisualDrawingProps target = null;
            target = (CTApplicationNonVisualDrawingProps)this.get_store().add_element_user(CTGraphicalObjectFrameNonVisualImpl.NVPR$4);
            return target;
        }
    }
    
    static {
        CNVPR$0 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "cNvPr");
        CNVGRAPHICFRAMEPR$2 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "cNvGraphicFramePr");
        NVPR$4 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "nvPr");
    }
}
