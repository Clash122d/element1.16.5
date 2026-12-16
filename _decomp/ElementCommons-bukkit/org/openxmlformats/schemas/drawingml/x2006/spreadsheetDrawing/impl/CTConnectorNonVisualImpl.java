// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.impl;

import org.openxmlformats.schemas.drawingml.x2006.main.CTNonVisualConnectorProperties;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTNonVisualDrawingProps;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.CTConnectorNonVisual;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTConnectorNonVisualImpl extends XmlComplexContentImpl implements CTConnectorNonVisual
{
    private static final long serialVersionUID = 1L;
    private static final QName CNVPR$0;
    private static final QName CNVCXNSPPR$2;
    
    public CTConnectorNonVisualImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTNonVisualDrawingProps getCNvPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNonVisualDrawingProps target = null;
            target = (CTNonVisualDrawingProps)this.get_store().find_element_user(CTConnectorNonVisualImpl.CNVPR$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setCNvPr(final CTNonVisualDrawingProps cNvPr) {
        this.generatedSetterHelperImpl(cNvPr, CTConnectorNonVisualImpl.CNVPR$0, 0, (short)1);
    }
    
    @Override
    public CTNonVisualDrawingProps addNewCNvPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNonVisualDrawingProps target = null;
            target = (CTNonVisualDrawingProps)this.get_store().add_element_user(CTConnectorNonVisualImpl.CNVPR$0);
            return target;
        }
    }
    
    @Override
    public CTNonVisualConnectorProperties getCNvCxnSpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNonVisualConnectorProperties target = null;
            target = (CTNonVisualConnectorProperties)this.get_store().find_element_user(CTConnectorNonVisualImpl.CNVCXNSPPR$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setCNvCxnSpPr(final CTNonVisualConnectorProperties cNvCxnSpPr) {
        this.generatedSetterHelperImpl(cNvCxnSpPr, CTConnectorNonVisualImpl.CNVCXNSPPR$2, 0, (short)1);
    }
    
    @Override
    public CTNonVisualConnectorProperties addNewCNvCxnSpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNonVisualConnectorProperties target = null;
            target = (CTNonVisualConnectorProperties)this.get_store().add_element_user(CTConnectorNonVisualImpl.CNVCXNSPPR$2);
            return target;
        }
    }
    
    static {
        CNVPR$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/spreadsheetDrawing", "cNvPr");
        CNVCXNSPPR$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/spreadsheetDrawing", "cNvCxnSpPr");
    }
}
