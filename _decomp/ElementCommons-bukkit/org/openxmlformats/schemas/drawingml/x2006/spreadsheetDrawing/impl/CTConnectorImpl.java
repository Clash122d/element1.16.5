// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.impl;

import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.drawingml.x2006.main.CTShapeStyle;
import org.openxmlformats.schemas.drawingml.x2006.main.CTShapeProperties;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.CTConnectorNonVisual;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.CTConnector;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTConnectorImpl extends XmlComplexContentImpl implements CTConnector
{
    private static final long serialVersionUID = 1L;
    private static final QName NVCXNSPPR$0;
    private static final QName SPPR$2;
    private static final QName STYLE$4;
    private static final QName MACRO$6;
    private static final QName FPUBLISHED$8;
    
    public CTConnectorImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTConnectorNonVisual getNvCxnSpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTConnectorNonVisual target = null;
            target = (CTConnectorNonVisual)this.get_store().find_element_user(CTConnectorImpl.NVCXNSPPR$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setNvCxnSpPr(final CTConnectorNonVisual nvCxnSpPr) {
        this.generatedSetterHelperImpl(nvCxnSpPr, CTConnectorImpl.NVCXNSPPR$0, 0, (short)1);
    }
    
    @Override
    public CTConnectorNonVisual addNewNvCxnSpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTConnectorNonVisual target = null;
            target = (CTConnectorNonVisual)this.get_store().add_element_user(CTConnectorImpl.NVCXNSPPR$0);
            return target;
        }
    }
    
    @Override
    public CTShapeProperties getSpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShapeProperties target = null;
            target = (CTShapeProperties)this.get_store().find_element_user(CTConnectorImpl.SPPR$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setSpPr(final CTShapeProperties spPr) {
        this.generatedSetterHelperImpl(spPr, CTConnectorImpl.SPPR$2, 0, (short)1);
    }
    
    @Override
    public CTShapeProperties addNewSpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShapeProperties target = null;
            target = (CTShapeProperties)this.get_store().add_element_user(CTConnectorImpl.SPPR$2);
            return target;
        }
    }
    
    @Override
    public CTShapeStyle getStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShapeStyle target = null;
            target = (CTShapeStyle)this.get_store().find_element_user(CTConnectorImpl.STYLE$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTConnectorImpl.STYLE$4) != 0;
        }
    }
    
    @Override
    public void setStyle(final CTShapeStyle style) {
        this.generatedSetterHelperImpl(style, CTConnectorImpl.STYLE$4, 0, (short)1);
    }
    
    @Override
    public CTShapeStyle addNewStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShapeStyle target = null;
            target = (CTShapeStyle)this.get_store().add_element_user(CTConnectorImpl.STYLE$4);
            return target;
        }
    }
    
    @Override
    public void unsetStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTConnectorImpl.STYLE$4, 0);
        }
    }
    
    @Override
    public String getMacro() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTConnectorImpl.MACRO$6);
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
            target = (XmlString)this.get_store().find_attribute_user(CTConnectorImpl.MACRO$6);
            return target;
        }
    }
    
    @Override
    public boolean isSetMacro() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTConnectorImpl.MACRO$6) != null;
        }
    }
    
    @Override
    public void setMacro(final String macro) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTConnectorImpl.MACRO$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTConnectorImpl.MACRO$6);
            }
            target.setStringValue(macro);
        }
    }
    
    @Override
    public void xsetMacro(final XmlString macro) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTConnectorImpl.MACRO$6);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTConnectorImpl.MACRO$6);
            }
            target.set(macro);
        }
    }
    
    @Override
    public void unsetMacro() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTConnectorImpl.MACRO$6);
        }
    }
    
    @Override
    public boolean getFPublished() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTConnectorImpl.FPUBLISHED$8);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTConnectorImpl.FPUBLISHED$8);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetFPublished() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTConnectorImpl.FPUBLISHED$8);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTConnectorImpl.FPUBLISHED$8);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetFPublished() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTConnectorImpl.FPUBLISHED$8) != null;
        }
    }
    
    @Override
    public void setFPublished(final boolean fPublished) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTConnectorImpl.FPUBLISHED$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTConnectorImpl.FPUBLISHED$8);
            }
            target.setBooleanValue(fPublished);
        }
    }
    
    @Override
    public void xsetFPublished(final XmlBoolean fPublished) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTConnectorImpl.FPUBLISHED$8);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTConnectorImpl.FPUBLISHED$8);
            }
            target.set(fPublished);
        }
    }
    
    @Override
    public void unsetFPublished() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTConnectorImpl.FPUBLISHED$8);
        }
    }
    
    static {
        NVCXNSPPR$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/spreadsheetDrawing", "nvCxnSpPr");
        SPPR$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/spreadsheetDrawing", "spPr");
        STYLE$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/spreadsheetDrawing", "style");
        MACRO$6 = new QName("", "macro");
        FPUBLISHED$8 = new QName("", "fPublished");
    }
}
