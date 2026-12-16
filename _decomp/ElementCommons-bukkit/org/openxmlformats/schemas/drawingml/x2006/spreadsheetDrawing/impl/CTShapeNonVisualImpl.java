// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.impl;

import org.openxmlformats.schemas.drawingml.x2006.main.CTNonVisualDrawingShapeProps;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTNonVisualDrawingProps;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.CTShapeNonVisual;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTShapeNonVisualImpl extends XmlComplexContentImpl implements CTShapeNonVisual
{
    private static final long serialVersionUID = 1L;
    private static final QName CNVPR$0;
    private static final QName CNVSPPR$2;
    
    public CTShapeNonVisualImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTNonVisualDrawingProps getCNvPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNonVisualDrawingProps target = null;
            target = (CTNonVisualDrawingProps)this.get_store().find_element_user(CTShapeNonVisualImpl.CNVPR$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setCNvPr(final CTNonVisualDrawingProps cNvPr) {
        this.generatedSetterHelperImpl(cNvPr, CTShapeNonVisualImpl.CNVPR$0, 0, (short)1);
    }
    
    @Override
    public CTNonVisualDrawingProps addNewCNvPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNonVisualDrawingProps target = null;
            target = (CTNonVisualDrawingProps)this.get_store().add_element_user(CTShapeNonVisualImpl.CNVPR$0);
            return target;
        }
    }
    
    @Override
    public CTNonVisualDrawingShapeProps getCNvSpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNonVisualDrawingShapeProps target = null;
            target = (CTNonVisualDrawingShapeProps)this.get_store().find_element_user(CTShapeNonVisualImpl.CNVSPPR$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setCNvSpPr(final CTNonVisualDrawingShapeProps cNvSpPr) {
        this.generatedSetterHelperImpl(cNvSpPr, CTShapeNonVisualImpl.CNVSPPR$2, 0, (short)1);
    }
    
    @Override
    public CTNonVisualDrawingShapeProps addNewCNvSpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNonVisualDrawingShapeProps target = null;
            target = (CTNonVisualDrawingShapeProps)this.get_store().add_element_user(CTShapeNonVisualImpl.CNVSPPR$2);
            return target;
        }
    }
    
    static {
        CNVPR$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/spreadsheetDrawing", "cNvPr");
        CNVSPPR$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/spreadsheetDrawing", "cNvSpPr");
    }
}
