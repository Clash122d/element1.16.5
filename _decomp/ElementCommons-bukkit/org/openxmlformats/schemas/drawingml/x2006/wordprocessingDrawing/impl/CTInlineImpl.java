// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.wordprocessingDrawing.impl;

import org.openxmlformats.schemas.drawingml.x2006.wordprocessingDrawing.STWrapDistance;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.drawingml.x2006.main.CTGraphicalObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTNonVisualGraphicFrameProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTNonVisualDrawingProps;
import org.openxmlformats.schemas.drawingml.x2006.wordprocessingDrawing.CTEffectExtent;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPositiveSize2D;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.wordprocessingDrawing.CTInline;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTInlineImpl extends XmlComplexContentImpl implements CTInline
{
    private static final long serialVersionUID = 1L;
    private static final QName EXTENT$0;
    private static final QName EFFECTEXTENT$2;
    private static final QName DOCPR$4;
    private static final QName CNVGRAPHICFRAMEPR$6;
    private static final QName GRAPHIC$8;
    private static final QName DISTT$10;
    private static final QName DISTB$12;
    private static final QName DISTL$14;
    private static final QName DISTR$16;
    
    public CTInlineImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTPositiveSize2D getExtent() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPositiveSize2D target = null;
            target = (CTPositiveSize2D)this.get_store().find_element_user(CTInlineImpl.EXTENT$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setExtent(final CTPositiveSize2D extent) {
        this.generatedSetterHelperImpl(extent, CTInlineImpl.EXTENT$0, 0, (short)1);
    }
    
    @Override
    public CTPositiveSize2D addNewExtent() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPositiveSize2D target = null;
            target = (CTPositiveSize2D)this.get_store().add_element_user(CTInlineImpl.EXTENT$0);
            return target;
        }
    }
    
    @Override
    public CTEffectExtent getEffectExtent() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEffectExtent target = null;
            target = (CTEffectExtent)this.get_store().find_element_user(CTInlineImpl.EFFECTEXTENT$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetEffectExtent() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTInlineImpl.EFFECTEXTENT$2) != 0;
        }
    }
    
    @Override
    public void setEffectExtent(final CTEffectExtent effectExtent) {
        this.generatedSetterHelperImpl((XmlObject)effectExtent, CTInlineImpl.EFFECTEXTENT$2, 0, (short)1);
    }
    
    @Override
    public CTEffectExtent addNewEffectExtent() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEffectExtent target = null;
            target = (CTEffectExtent)this.get_store().add_element_user(CTInlineImpl.EFFECTEXTENT$2);
            return target;
        }
    }
    
    @Override
    public void unsetEffectExtent() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTInlineImpl.EFFECTEXTENT$2, 0);
        }
    }
    
    @Override
    public CTNonVisualDrawingProps getDocPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNonVisualDrawingProps target = null;
            target = (CTNonVisualDrawingProps)this.get_store().find_element_user(CTInlineImpl.DOCPR$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setDocPr(final CTNonVisualDrawingProps docPr) {
        this.generatedSetterHelperImpl(docPr, CTInlineImpl.DOCPR$4, 0, (short)1);
    }
    
    @Override
    public CTNonVisualDrawingProps addNewDocPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNonVisualDrawingProps target = null;
            target = (CTNonVisualDrawingProps)this.get_store().add_element_user(CTInlineImpl.DOCPR$4);
            return target;
        }
    }
    
    @Override
    public CTNonVisualGraphicFrameProperties getCNvGraphicFramePr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNonVisualGraphicFrameProperties target = null;
            target = (CTNonVisualGraphicFrameProperties)this.get_store().find_element_user(CTInlineImpl.CNVGRAPHICFRAMEPR$6, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetCNvGraphicFramePr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTInlineImpl.CNVGRAPHICFRAMEPR$6) != 0;
        }
    }
    
    @Override
    public void setCNvGraphicFramePr(final CTNonVisualGraphicFrameProperties cNvGraphicFramePr) {
        this.generatedSetterHelperImpl(cNvGraphicFramePr, CTInlineImpl.CNVGRAPHICFRAMEPR$6, 0, (short)1);
    }
    
    @Override
    public CTNonVisualGraphicFrameProperties addNewCNvGraphicFramePr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNonVisualGraphicFrameProperties target = null;
            target = (CTNonVisualGraphicFrameProperties)this.get_store().add_element_user(CTInlineImpl.CNVGRAPHICFRAMEPR$6);
            return target;
        }
    }
    
    @Override
    public void unsetCNvGraphicFramePr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTInlineImpl.CNVGRAPHICFRAMEPR$6, 0);
        }
    }
    
    @Override
    public CTGraphicalObject getGraphic() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGraphicalObject target = null;
            target = (CTGraphicalObject)this.get_store().find_element_user(CTInlineImpl.GRAPHIC$8, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setGraphic(final CTGraphicalObject graphic) {
        this.generatedSetterHelperImpl(graphic, CTInlineImpl.GRAPHIC$8, 0, (short)1);
    }
    
    @Override
    public CTGraphicalObject addNewGraphic() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGraphicalObject target = null;
            target = (CTGraphicalObject)this.get_store().add_element_user(CTInlineImpl.GRAPHIC$8);
            return target;
        }
    }
    
    @Override
    public long getDistT() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTInlineImpl.DISTT$10);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public STWrapDistance xgetDistT() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STWrapDistance target = null;
            target = (STWrapDistance)this.get_store().find_attribute_user(CTInlineImpl.DISTT$10);
            return target;
        }
    }
    
    @Override
    public boolean isSetDistT() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTInlineImpl.DISTT$10) != null;
        }
    }
    
    @Override
    public void setDistT(final long distT) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTInlineImpl.DISTT$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTInlineImpl.DISTT$10);
            }
            target.setLongValue(distT);
        }
    }
    
    @Override
    public void xsetDistT(final STWrapDistance distT) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STWrapDistance target = null;
            target = (STWrapDistance)this.get_store().find_attribute_user(CTInlineImpl.DISTT$10);
            if (target == null) {
                target = (STWrapDistance)this.get_store().add_attribute_user(CTInlineImpl.DISTT$10);
            }
            target.set(distT);
        }
    }
    
    @Override
    public void unsetDistT() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTInlineImpl.DISTT$10);
        }
    }
    
    @Override
    public long getDistB() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTInlineImpl.DISTB$12);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public STWrapDistance xgetDistB() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STWrapDistance target = null;
            target = (STWrapDistance)this.get_store().find_attribute_user(CTInlineImpl.DISTB$12);
            return target;
        }
    }
    
    @Override
    public boolean isSetDistB() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTInlineImpl.DISTB$12) != null;
        }
    }
    
    @Override
    public void setDistB(final long distB) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTInlineImpl.DISTB$12);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTInlineImpl.DISTB$12);
            }
            target.setLongValue(distB);
        }
    }
    
    @Override
    public void xsetDistB(final STWrapDistance distB) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STWrapDistance target = null;
            target = (STWrapDistance)this.get_store().find_attribute_user(CTInlineImpl.DISTB$12);
            if (target == null) {
                target = (STWrapDistance)this.get_store().add_attribute_user(CTInlineImpl.DISTB$12);
            }
            target.set(distB);
        }
    }
    
    @Override
    public void unsetDistB() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTInlineImpl.DISTB$12);
        }
    }
    
    @Override
    public long getDistL() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTInlineImpl.DISTL$14);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public STWrapDistance xgetDistL() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STWrapDistance target = null;
            target = (STWrapDistance)this.get_store().find_attribute_user(CTInlineImpl.DISTL$14);
            return target;
        }
    }
    
    @Override
    public boolean isSetDistL() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTInlineImpl.DISTL$14) != null;
        }
    }
    
    @Override
    public void setDistL(final long distL) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTInlineImpl.DISTL$14);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTInlineImpl.DISTL$14);
            }
            target.setLongValue(distL);
        }
    }
    
    @Override
    public void xsetDistL(final STWrapDistance distL) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STWrapDistance target = null;
            target = (STWrapDistance)this.get_store().find_attribute_user(CTInlineImpl.DISTL$14);
            if (target == null) {
                target = (STWrapDistance)this.get_store().add_attribute_user(CTInlineImpl.DISTL$14);
            }
            target.set(distL);
        }
    }
    
    @Override
    public void unsetDistL() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTInlineImpl.DISTL$14);
        }
    }
    
    @Override
    public long getDistR() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTInlineImpl.DISTR$16);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public STWrapDistance xgetDistR() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STWrapDistance target = null;
            target = (STWrapDistance)this.get_store().find_attribute_user(CTInlineImpl.DISTR$16);
            return target;
        }
    }
    
    @Override
    public boolean isSetDistR() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTInlineImpl.DISTR$16) != null;
        }
    }
    
    @Override
    public void setDistR(final long distR) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTInlineImpl.DISTR$16);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTInlineImpl.DISTR$16);
            }
            target.setLongValue(distR);
        }
    }
    
    @Override
    public void xsetDistR(final STWrapDistance distR) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STWrapDistance target = null;
            target = (STWrapDistance)this.get_store().find_attribute_user(CTInlineImpl.DISTR$16);
            if (target == null) {
                target = (STWrapDistance)this.get_store().add_attribute_user(CTInlineImpl.DISTR$16);
            }
            target.set(distR);
        }
    }
    
    @Override
    public void unsetDistR() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTInlineImpl.DISTR$16);
        }
    }
    
    static {
        EXTENT$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/wordprocessingDrawing", "extent");
        EFFECTEXTENT$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/wordprocessingDrawing", "effectExtent");
        DOCPR$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/wordprocessingDrawing", "docPr");
        CNVGRAPHICFRAMEPR$6 = new QName("http://schemas.openxmlformats.org/drawingml/2006/wordprocessingDrawing", "cNvGraphicFramePr");
        GRAPHIC$8 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "graphic");
        DISTT$10 = new QName("", "distT");
        DISTB$12 = new QName("", "distB");
        DISTL$14 = new QName("", "distL");
        DISTR$16 = new QName("", "distR");
    }
}
