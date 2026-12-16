// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.wordprocessingDrawing.impl;

import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.XmlBoolean;
import org.openxmlformats.schemas.drawingml.x2006.wordprocessingDrawing.STWrapDistance;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.drawingml.x2006.main.CTGraphicalObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTNonVisualGraphicFrameProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTNonVisualDrawingProps;
import org.openxmlformats.schemas.drawingml.x2006.wordprocessingDrawing.CTWrapTopBottom;
import org.openxmlformats.schemas.drawingml.x2006.wordprocessingDrawing.CTWrapThrough;
import org.openxmlformats.schemas.drawingml.x2006.wordprocessingDrawing.CTWrapTight;
import org.openxmlformats.schemas.drawingml.x2006.wordprocessingDrawing.CTWrapSquare;
import org.openxmlformats.schemas.drawingml.x2006.wordprocessingDrawing.CTWrapNone;
import org.openxmlformats.schemas.drawingml.x2006.wordprocessingDrawing.CTEffectExtent;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPositiveSize2D;
import org.openxmlformats.schemas.drawingml.x2006.wordprocessingDrawing.CTPosV;
import org.openxmlformats.schemas.drawingml.x2006.wordprocessingDrawing.CTPosH;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPoint2D;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.wordprocessingDrawing.CTAnchor;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTAnchorImpl extends XmlComplexContentImpl implements CTAnchor
{
    private static final long serialVersionUID = 1L;
    private static final QName SIMPLEPOS$0;
    private static final QName POSITIONH$2;
    private static final QName POSITIONV$4;
    private static final QName EXTENT$6;
    private static final QName EFFECTEXTENT$8;
    private static final QName WRAPNONE$10;
    private static final QName WRAPSQUARE$12;
    private static final QName WRAPTIGHT$14;
    private static final QName WRAPTHROUGH$16;
    private static final QName WRAPTOPANDBOTTOM$18;
    private static final QName DOCPR$20;
    private static final QName CNVGRAPHICFRAMEPR$22;
    private static final QName GRAPHIC$24;
    private static final QName DISTT$26;
    private static final QName DISTB$28;
    private static final QName DISTL$30;
    private static final QName DISTR$32;
    private static final QName SIMPLEPOS2$34;
    private static final QName RELATIVEHEIGHT$36;
    private static final QName BEHINDDOC$38;
    private static final QName LOCKED$40;
    private static final QName LAYOUTINCELL$42;
    private static final QName HIDDEN$44;
    private static final QName ALLOWOVERLAP$46;
    
    public CTAnchorImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTPoint2D getSimplePos() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPoint2D target = null;
            target = (CTPoint2D)this.get_store().find_element_user(CTAnchorImpl.SIMPLEPOS$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setSimplePos(final CTPoint2D simplePos) {
        this.generatedSetterHelperImpl(simplePos, CTAnchorImpl.SIMPLEPOS$0, 0, (short)1);
    }
    
    @Override
    public CTPoint2D addNewSimplePos() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPoint2D target = null;
            target = (CTPoint2D)this.get_store().add_element_user(CTAnchorImpl.SIMPLEPOS$0);
            return target;
        }
    }
    
    @Override
    public CTPosH getPositionH() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPosH target = null;
            target = (CTPosH)this.get_store().find_element_user(CTAnchorImpl.POSITIONH$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setPositionH(final CTPosH positionH) {
        this.generatedSetterHelperImpl((XmlObject)positionH, CTAnchorImpl.POSITIONH$2, 0, (short)1);
    }
    
    @Override
    public CTPosH addNewPositionH() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPosH target = null;
            target = (CTPosH)this.get_store().add_element_user(CTAnchorImpl.POSITIONH$2);
            return target;
        }
    }
    
    @Override
    public CTPosV getPositionV() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPosV target = null;
            target = (CTPosV)this.get_store().find_element_user(CTAnchorImpl.POSITIONV$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setPositionV(final CTPosV positionV) {
        this.generatedSetterHelperImpl((XmlObject)positionV, CTAnchorImpl.POSITIONV$4, 0, (short)1);
    }
    
    @Override
    public CTPosV addNewPositionV() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPosV target = null;
            target = (CTPosV)this.get_store().add_element_user(CTAnchorImpl.POSITIONV$4);
            return target;
        }
    }
    
    @Override
    public CTPositiveSize2D getExtent() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPositiveSize2D target = null;
            target = (CTPositiveSize2D)this.get_store().find_element_user(CTAnchorImpl.EXTENT$6, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setExtent(final CTPositiveSize2D extent) {
        this.generatedSetterHelperImpl(extent, CTAnchorImpl.EXTENT$6, 0, (short)1);
    }
    
    @Override
    public CTPositiveSize2D addNewExtent() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPositiveSize2D target = null;
            target = (CTPositiveSize2D)this.get_store().add_element_user(CTAnchorImpl.EXTENT$6);
            return target;
        }
    }
    
    @Override
    public CTEffectExtent getEffectExtent() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEffectExtent target = null;
            target = (CTEffectExtent)this.get_store().find_element_user(CTAnchorImpl.EFFECTEXTENT$8, 0);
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
            return this.get_store().count_elements(CTAnchorImpl.EFFECTEXTENT$8) != 0;
        }
    }
    
    @Override
    public void setEffectExtent(final CTEffectExtent effectExtent) {
        this.generatedSetterHelperImpl((XmlObject)effectExtent, CTAnchorImpl.EFFECTEXTENT$8, 0, (short)1);
    }
    
    @Override
    public CTEffectExtent addNewEffectExtent() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEffectExtent target = null;
            target = (CTEffectExtent)this.get_store().add_element_user(CTAnchorImpl.EFFECTEXTENT$8);
            return target;
        }
    }
    
    @Override
    public void unsetEffectExtent() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTAnchorImpl.EFFECTEXTENT$8, 0);
        }
    }
    
    @Override
    public CTWrapNone getWrapNone() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTWrapNone target = null;
            target = (CTWrapNone)this.get_store().find_element_user(CTAnchorImpl.WRAPNONE$10, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetWrapNone() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTAnchorImpl.WRAPNONE$10) != 0;
        }
    }
    
    @Override
    public void setWrapNone(final CTWrapNone wrapNone) {
        this.generatedSetterHelperImpl((XmlObject)wrapNone, CTAnchorImpl.WRAPNONE$10, 0, (short)1);
    }
    
    @Override
    public CTWrapNone addNewWrapNone() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTWrapNone target = null;
            target = (CTWrapNone)this.get_store().add_element_user(CTAnchorImpl.WRAPNONE$10);
            return target;
        }
    }
    
    @Override
    public void unsetWrapNone() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTAnchorImpl.WRAPNONE$10, 0);
        }
    }
    
    @Override
    public CTWrapSquare getWrapSquare() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTWrapSquare target = null;
            target = (CTWrapSquare)this.get_store().find_element_user(CTAnchorImpl.WRAPSQUARE$12, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetWrapSquare() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTAnchorImpl.WRAPSQUARE$12) != 0;
        }
    }
    
    @Override
    public void setWrapSquare(final CTWrapSquare wrapSquare) {
        this.generatedSetterHelperImpl((XmlObject)wrapSquare, CTAnchorImpl.WRAPSQUARE$12, 0, (short)1);
    }
    
    @Override
    public CTWrapSquare addNewWrapSquare() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTWrapSquare target = null;
            target = (CTWrapSquare)this.get_store().add_element_user(CTAnchorImpl.WRAPSQUARE$12);
            return target;
        }
    }
    
    @Override
    public void unsetWrapSquare() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTAnchorImpl.WRAPSQUARE$12, 0);
        }
    }
    
    @Override
    public CTWrapTight getWrapTight() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTWrapTight target = null;
            target = (CTWrapTight)this.get_store().find_element_user(CTAnchorImpl.WRAPTIGHT$14, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetWrapTight() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTAnchorImpl.WRAPTIGHT$14) != 0;
        }
    }
    
    @Override
    public void setWrapTight(final CTWrapTight wrapTight) {
        this.generatedSetterHelperImpl((XmlObject)wrapTight, CTAnchorImpl.WRAPTIGHT$14, 0, (short)1);
    }
    
    @Override
    public CTWrapTight addNewWrapTight() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTWrapTight target = null;
            target = (CTWrapTight)this.get_store().add_element_user(CTAnchorImpl.WRAPTIGHT$14);
            return target;
        }
    }
    
    @Override
    public void unsetWrapTight() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTAnchorImpl.WRAPTIGHT$14, 0);
        }
    }
    
    @Override
    public CTWrapThrough getWrapThrough() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTWrapThrough target = null;
            target = (CTWrapThrough)this.get_store().find_element_user(CTAnchorImpl.WRAPTHROUGH$16, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetWrapThrough() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTAnchorImpl.WRAPTHROUGH$16) != 0;
        }
    }
    
    @Override
    public void setWrapThrough(final CTWrapThrough wrapThrough) {
        this.generatedSetterHelperImpl((XmlObject)wrapThrough, CTAnchorImpl.WRAPTHROUGH$16, 0, (short)1);
    }
    
    @Override
    public CTWrapThrough addNewWrapThrough() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTWrapThrough target = null;
            target = (CTWrapThrough)this.get_store().add_element_user(CTAnchorImpl.WRAPTHROUGH$16);
            return target;
        }
    }
    
    @Override
    public void unsetWrapThrough() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTAnchorImpl.WRAPTHROUGH$16, 0);
        }
    }
    
    @Override
    public CTWrapTopBottom getWrapTopAndBottom() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTWrapTopBottom target = null;
            target = (CTWrapTopBottom)this.get_store().find_element_user(CTAnchorImpl.WRAPTOPANDBOTTOM$18, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetWrapTopAndBottom() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTAnchorImpl.WRAPTOPANDBOTTOM$18) != 0;
        }
    }
    
    @Override
    public void setWrapTopAndBottom(final CTWrapTopBottom wrapTopAndBottom) {
        this.generatedSetterHelperImpl((XmlObject)wrapTopAndBottom, CTAnchorImpl.WRAPTOPANDBOTTOM$18, 0, (short)1);
    }
    
    @Override
    public CTWrapTopBottom addNewWrapTopAndBottom() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTWrapTopBottom target = null;
            target = (CTWrapTopBottom)this.get_store().add_element_user(CTAnchorImpl.WRAPTOPANDBOTTOM$18);
            return target;
        }
    }
    
    @Override
    public void unsetWrapTopAndBottom() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTAnchorImpl.WRAPTOPANDBOTTOM$18, 0);
        }
    }
    
    @Override
    public CTNonVisualDrawingProps getDocPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNonVisualDrawingProps target = null;
            target = (CTNonVisualDrawingProps)this.get_store().find_element_user(CTAnchorImpl.DOCPR$20, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setDocPr(final CTNonVisualDrawingProps docPr) {
        this.generatedSetterHelperImpl(docPr, CTAnchorImpl.DOCPR$20, 0, (short)1);
    }
    
    @Override
    public CTNonVisualDrawingProps addNewDocPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNonVisualDrawingProps target = null;
            target = (CTNonVisualDrawingProps)this.get_store().add_element_user(CTAnchorImpl.DOCPR$20);
            return target;
        }
    }
    
    @Override
    public CTNonVisualGraphicFrameProperties getCNvGraphicFramePr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNonVisualGraphicFrameProperties target = null;
            target = (CTNonVisualGraphicFrameProperties)this.get_store().find_element_user(CTAnchorImpl.CNVGRAPHICFRAMEPR$22, 0);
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
            return this.get_store().count_elements(CTAnchorImpl.CNVGRAPHICFRAMEPR$22) != 0;
        }
    }
    
    @Override
    public void setCNvGraphicFramePr(final CTNonVisualGraphicFrameProperties cNvGraphicFramePr) {
        this.generatedSetterHelperImpl(cNvGraphicFramePr, CTAnchorImpl.CNVGRAPHICFRAMEPR$22, 0, (short)1);
    }
    
    @Override
    public CTNonVisualGraphicFrameProperties addNewCNvGraphicFramePr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNonVisualGraphicFrameProperties target = null;
            target = (CTNonVisualGraphicFrameProperties)this.get_store().add_element_user(CTAnchorImpl.CNVGRAPHICFRAMEPR$22);
            return target;
        }
    }
    
    @Override
    public void unsetCNvGraphicFramePr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTAnchorImpl.CNVGRAPHICFRAMEPR$22, 0);
        }
    }
    
    @Override
    public CTGraphicalObject getGraphic() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGraphicalObject target = null;
            target = (CTGraphicalObject)this.get_store().find_element_user(CTAnchorImpl.GRAPHIC$24, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setGraphic(final CTGraphicalObject graphic) {
        this.generatedSetterHelperImpl(graphic, CTAnchorImpl.GRAPHIC$24, 0, (short)1);
    }
    
    @Override
    public CTGraphicalObject addNewGraphic() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGraphicalObject target = null;
            target = (CTGraphicalObject)this.get_store().add_element_user(CTAnchorImpl.GRAPHIC$24);
            return target;
        }
    }
    
    @Override
    public long getDistT() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTAnchorImpl.DISTT$26);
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
            target = (STWrapDistance)this.get_store().find_attribute_user(CTAnchorImpl.DISTT$26);
            return target;
        }
    }
    
    @Override
    public boolean isSetDistT() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTAnchorImpl.DISTT$26) != null;
        }
    }
    
    @Override
    public void setDistT(final long distT) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTAnchorImpl.DISTT$26);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTAnchorImpl.DISTT$26);
            }
            target.setLongValue(distT);
        }
    }
    
    @Override
    public void xsetDistT(final STWrapDistance distT) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STWrapDistance target = null;
            target = (STWrapDistance)this.get_store().find_attribute_user(CTAnchorImpl.DISTT$26);
            if (target == null) {
                target = (STWrapDistance)this.get_store().add_attribute_user(CTAnchorImpl.DISTT$26);
            }
            target.set(distT);
        }
    }
    
    @Override
    public void unsetDistT() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTAnchorImpl.DISTT$26);
        }
    }
    
    @Override
    public long getDistB() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTAnchorImpl.DISTB$28);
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
            target = (STWrapDistance)this.get_store().find_attribute_user(CTAnchorImpl.DISTB$28);
            return target;
        }
    }
    
    @Override
    public boolean isSetDistB() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTAnchorImpl.DISTB$28) != null;
        }
    }
    
    @Override
    public void setDistB(final long distB) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTAnchorImpl.DISTB$28);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTAnchorImpl.DISTB$28);
            }
            target.setLongValue(distB);
        }
    }
    
    @Override
    public void xsetDistB(final STWrapDistance distB) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STWrapDistance target = null;
            target = (STWrapDistance)this.get_store().find_attribute_user(CTAnchorImpl.DISTB$28);
            if (target == null) {
                target = (STWrapDistance)this.get_store().add_attribute_user(CTAnchorImpl.DISTB$28);
            }
            target.set(distB);
        }
    }
    
    @Override
    public void unsetDistB() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTAnchorImpl.DISTB$28);
        }
    }
    
    @Override
    public long getDistL() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTAnchorImpl.DISTL$30);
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
            target = (STWrapDistance)this.get_store().find_attribute_user(CTAnchorImpl.DISTL$30);
            return target;
        }
    }
    
    @Override
    public boolean isSetDistL() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTAnchorImpl.DISTL$30) != null;
        }
    }
    
    @Override
    public void setDistL(final long distL) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTAnchorImpl.DISTL$30);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTAnchorImpl.DISTL$30);
            }
            target.setLongValue(distL);
        }
    }
    
    @Override
    public void xsetDistL(final STWrapDistance distL) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STWrapDistance target = null;
            target = (STWrapDistance)this.get_store().find_attribute_user(CTAnchorImpl.DISTL$30);
            if (target == null) {
                target = (STWrapDistance)this.get_store().add_attribute_user(CTAnchorImpl.DISTL$30);
            }
            target.set(distL);
        }
    }
    
    @Override
    public void unsetDistL() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTAnchorImpl.DISTL$30);
        }
    }
    
    @Override
    public long getDistR() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTAnchorImpl.DISTR$32);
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
            target = (STWrapDistance)this.get_store().find_attribute_user(CTAnchorImpl.DISTR$32);
            return target;
        }
    }
    
    @Override
    public boolean isSetDistR() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTAnchorImpl.DISTR$32) != null;
        }
    }
    
    @Override
    public void setDistR(final long distR) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTAnchorImpl.DISTR$32);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTAnchorImpl.DISTR$32);
            }
            target.setLongValue(distR);
        }
    }
    
    @Override
    public void xsetDistR(final STWrapDistance distR) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STWrapDistance target = null;
            target = (STWrapDistance)this.get_store().find_attribute_user(CTAnchorImpl.DISTR$32);
            if (target == null) {
                target = (STWrapDistance)this.get_store().add_attribute_user(CTAnchorImpl.DISTR$32);
            }
            target.set(distR);
        }
    }
    
    @Override
    public void unsetDistR() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTAnchorImpl.DISTR$32);
        }
    }
    
    @Override
    public boolean getSimplePos2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTAnchorImpl.SIMPLEPOS2$34);
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetSimplePos2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTAnchorImpl.SIMPLEPOS2$34);
            return target;
        }
    }
    
    @Override
    public boolean isSetSimplePos2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTAnchorImpl.SIMPLEPOS2$34) != null;
        }
    }
    
    @Override
    public void setSimplePos2(final boolean simplePos2) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTAnchorImpl.SIMPLEPOS2$34);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTAnchorImpl.SIMPLEPOS2$34);
            }
            target.setBooleanValue(simplePos2);
        }
    }
    
    @Override
    public void xsetSimplePos2(final XmlBoolean simplePos2) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTAnchorImpl.SIMPLEPOS2$34);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTAnchorImpl.SIMPLEPOS2$34);
            }
            target.set(simplePos2);
        }
    }
    
    @Override
    public void unsetSimplePos2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTAnchorImpl.SIMPLEPOS2$34);
        }
    }
    
    @Override
    public long getRelativeHeight() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTAnchorImpl.RELATIVEHEIGHT$36);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetRelativeHeight() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTAnchorImpl.RELATIVEHEIGHT$36);
            return target;
        }
    }
    
    @Override
    public void setRelativeHeight(final long relativeHeight) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTAnchorImpl.RELATIVEHEIGHT$36);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTAnchorImpl.RELATIVEHEIGHT$36);
            }
            target.setLongValue(relativeHeight);
        }
    }
    
    @Override
    public void xsetRelativeHeight(final XmlUnsignedInt relativeHeight) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTAnchorImpl.RELATIVEHEIGHT$36);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTAnchorImpl.RELATIVEHEIGHT$36);
            }
            target.set(relativeHeight);
        }
    }
    
    @Override
    public boolean getBehindDoc() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTAnchorImpl.BEHINDDOC$38);
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetBehindDoc() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTAnchorImpl.BEHINDDOC$38);
            return target;
        }
    }
    
    @Override
    public void setBehindDoc(final boolean behindDoc) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTAnchorImpl.BEHINDDOC$38);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTAnchorImpl.BEHINDDOC$38);
            }
            target.setBooleanValue(behindDoc);
        }
    }
    
    @Override
    public void xsetBehindDoc(final XmlBoolean behindDoc) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTAnchorImpl.BEHINDDOC$38);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTAnchorImpl.BEHINDDOC$38);
            }
            target.set(behindDoc);
        }
    }
    
    @Override
    public boolean getLocked() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTAnchorImpl.LOCKED$40);
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetLocked() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTAnchorImpl.LOCKED$40);
            return target;
        }
    }
    
    @Override
    public void setLocked(final boolean locked) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTAnchorImpl.LOCKED$40);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTAnchorImpl.LOCKED$40);
            }
            target.setBooleanValue(locked);
        }
    }
    
    @Override
    public void xsetLocked(final XmlBoolean locked) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTAnchorImpl.LOCKED$40);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTAnchorImpl.LOCKED$40);
            }
            target.set(locked);
        }
    }
    
    @Override
    public boolean getLayoutInCell() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTAnchorImpl.LAYOUTINCELL$42);
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetLayoutInCell() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTAnchorImpl.LAYOUTINCELL$42);
            return target;
        }
    }
    
    @Override
    public void setLayoutInCell(final boolean layoutInCell) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTAnchorImpl.LAYOUTINCELL$42);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTAnchorImpl.LAYOUTINCELL$42);
            }
            target.setBooleanValue(layoutInCell);
        }
    }
    
    @Override
    public void xsetLayoutInCell(final XmlBoolean layoutInCell) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTAnchorImpl.LAYOUTINCELL$42);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTAnchorImpl.LAYOUTINCELL$42);
            }
            target.set(layoutInCell);
        }
    }
    
    @Override
    public boolean getHidden() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTAnchorImpl.HIDDEN$44);
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetHidden() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTAnchorImpl.HIDDEN$44);
            return target;
        }
    }
    
    @Override
    public boolean isSetHidden() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTAnchorImpl.HIDDEN$44) != null;
        }
    }
    
    @Override
    public void setHidden(final boolean hidden) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTAnchorImpl.HIDDEN$44);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTAnchorImpl.HIDDEN$44);
            }
            target.setBooleanValue(hidden);
        }
    }
    
    @Override
    public void xsetHidden(final XmlBoolean hidden) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTAnchorImpl.HIDDEN$44);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTAnchorImpl.HIDDEN$44);
            }
            target.set(hidden);
        }
    }
    
    @Override
    public void unsetHidden() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTAnchorImpl.HIDDEN$44);
        }
    }
    
    @Override
    public boolean getAllowOverlap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTAnchorImpl.ALLOWOVERLAP$46);
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetAllowOverlap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTAnchorImpl.ALLOWOVERLAP$46);
            return target;
        }
    }
    
    @Override
    public void setAllowOverlap(final boolean allowOverlap) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTAnchorImpl.ALLOWOVERLAP$46);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTAnchorImpl.ALLOWOVERLAP$46);
            }
            target.setBooleanValue(allowOverlap);
        }
    }
    
    @Override
    public void xsetAllowOverlap(final XmlBoolean allowOverlap) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTAnchorImpl.ALLOWOVERLAP$46);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTAnchorImpl.ALLOWOVERLAP$46);
            }
            target.set(allowOverlap);
        }
    }
    
    static {
        SIMPLEPOS$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/wordprocessingDrawing", "simplePos");
        POSITIONH$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/wordprocessingDrawing", "positionH");
        POSITIONV$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/wordprocessingDrawing", "positionV");
        EXTENT$6 = new QName("http://schemas.openxmlformats.org/drawingml/2006/wordprocessingDrawing", "extent");
        EFFECTEXTENT$8 = new QName("http://schemas.openxmlformats.org/drawingml/2006/wordprocessingDrawing", "effectExtent");
        WRAPNONE$10 = new QName("http://schemas.openxmlformats.org/drawingml/2006/wordprocessingDrawing", "wrapNone");
        WRAPSQUARE$12 = new QName("http://schemas.openxmlformats.org/drawingml/2006/wordprocessingDrawing", "wrapSquare");
        WRAPTIGHT$14 = new QName("http://schemas.openxmlformats.org/drawingml/2006/wordprocessingDrawing", "wrapTight");
        WRAPTHROUGH$16 = new QName("http://schemas.openxmlformats.org/drawingml/2006/wordprocessingDrawing", "wrapThrough");
        WRAPTOPANDBOTTOM$18 = new QName("http://schemas.openxmlformats.org/drawingml/2006/wordprocessingDrawing", "wrapTopAndBottom");
        DOCPR$20 = new QName("http://schemas.openxmlformats.org/drawingml/2006/wordprocessingDrawing", "docPr");
        CNVGRAPHICFRAMEPR$22 = new QName("http://schemas.openxmlformats.org/drawingml/2006/wordprocessingDrawing", "cNvGraphicFramePr");
        GRAPHIC$24 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "graphic");
        DISTT$26 = new QName("", "distT");
        DISTB$28 = new QName("", "distB");
        DISTL$30 = new QName("", "distL");
        DISTR$32 = new QName("", "distR");
        SIMPLEPOS2$34 = new QName("", "simplePos");
        RELATIVEHEIGHT$36 = new QName("", "relativeHeight");
        BEHINDDOC$38 = new QName("", "behindDoc");
        LOCKED$40 = new QName("", "locked");
        LAYOUTINCELL$42 = new QName("", "layoutInCell");
        HIDDEN$44 = new QName("", "hidden");
        ALLOWOVERLAP$46 = new QName("", "allowOverlap");
    }
}
