// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.impl;

import org.openxmlformats.schemas.drawingml.x2006.main.CTNonVisualGroupDrawingShapeProps;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTNonVisualDrawingProps;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.CTGroupShapeNonVisual;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTGroupShapeNonVisualImpl extends XmlComplexContentImpl implements CTGroupShapeNonVisual
{
    private static final long serialVersionUID = 1L;
    private static final QName CNVPR$0;
    private static final QName CNVGRPSPPR$2;
    
    public CTGroupShapeNonVisualImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTNonVisualDrawingProps getCNvPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNonVisualDrawingProps target = null;
            target = (CTNonVisualDrawingProps)this.get_store().find_element_user(CTGroupShapeNonVisualImpl.CNVPR$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setCNvPr(final CTNonVisualDrawingProps cNvPr) {
        this.generatedSetterHelperImpl(cNvPr, CTGroupShapeNonVisualImpl.CNVPR$0, 0, (short)1);
    }
    
    @Override
    public CTNonVisualDrawingProps addNewCNvPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNonVisualDrawingProps target = null;
            target = (CTNonVisualDrawingProps)this.get_store().add_element_user(CTGroupShapeNonVisualImpl.CNVPR$0);
            return target;
        }
    }
    
    @Override
    public CTNonVisualGroupDrawingShapeProps getCNvGrpSpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNonVisualGroupDrawingShapeProps target = null;
            target = (CTNonVisualGroupDrawingShapeProps)this.get_store().find_element_user(CTGroupShapeNonVisualImpl.CNVGRPSPPR$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setCNvGrpSpPr(final CTNonVisualGroupDrawingShapeProps cNvGrpSpPr) {
        this.generatedSetterHelperImpl(cNvGrpSpPr, CTGroupShapeNonVisualImpl.CNVGRPSPPR$2, 0, (short)1);
    }
    
    @Override
    public CTNonVisualGroupDrawingShapeProps addNewCNvGrpSpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNonVisualGroupDrawingShapeProps target = null;
            target = (CTNonVisualGroupDrawingShapeProps)this.get_store().add_element_user(CTGroupShapeNonVisualImpl.CNVGRPSPPR$2);
            return target;
        }
    }
    
    static {
        CNVPR$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/spreadsheetDrawing", "cNvPr");
        CNVGRPSPPR$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/spreadsheetDrawing", "cNvGrpSpPr");
    }
}
