// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.impl;

import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextBody;
import org.openxmlformats.schemas.drawingml.x2006.main.CTShapeStyle;
import org.openxmlformats.schemas.drawingml.x2006.main.CTShapeProperties;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.CTShapeNonVisual;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.CTShape;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTShapeImpl extends XmlComplexContentImpl implements CTShape
{
    private static final long serialVersionUID = 1L;
    private static final QName NVSPPR$0;
    private static final QName SPPR$2;
    private static final QName STYLE$4;
    private static final QName TXBODY$6;
    private static final QName MACRO$8;
    private static final QName TEXTLINK$10;
    private static final QName FLOCKSTEXT$12;
    private static final QName FPUBLISHED$14;
    
    public CTShapeImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTShapeNonVisual getNvSpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShapeNonVisual target = null;
            target = (CTShapeNonVisual)this.get_store().find_element_user(CTShapeImpl.NVSPPR$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setNvSpPr(final CTShapeNonVisual nvSpPr) {
        this.generatedSetterHelperImpl(nvSpPr, CTShapeImpl.NVSPPR$0, 0, (short)1);
    }
    
    @Override
    public CTShapeNonVisual addNewNvSpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShapeNonVisual target = null;
            target = (CTShapeNonVisual)this.get_store().add_element_user(CTShapeImpl.NVSPPR$0);
            return target;
        }
    }
    
    @Override
    public CTShapeProperties getSpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShapeProperties target = null;
            target = (CTShapeProperties)this.get_store().find_element_user(CTShapeImpl.SPPR$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setSpPr(final CTShapeProperties spPr) {
        this.generatedSetterHelperImpl(spPr, CTShapeImpl.SPPR$2, 0, (short)1);
    }
    
    @Override
    public CTShapeProperties addNewSpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShapeProperties target = null;
            target = (CTShapeProperties)this.get_store().add_element_user(CTShapeImpl.SPPR$2);
            return target;
        }
    }
    
    @Override
    public CTShapeStyle getStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShapeStyle target = null;
            target = (CTShapeStyle)this.get_store().find_element_user(CTShapeImpl.STYLE$4, 0);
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
            return this.get_store().count_elements(CTShapeImpl.STYLE$4) != 0;
        }
    }
    
    @Override
    public void setStyle(final CTShapeStyle style) {
        this.generatedSetterHelperImpl(style, CTShapeImpl.STYLE$4, 0, (short)1);
    }
    
    @Override
    public CTShapeStyle addNewStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShapeStyle target = null;
            target = (CTShapeStyle)this.get_store().add_element_user(CTShapeImpl.STYLE$4);
            return target;
        }
    }
    
    @Override
    public void unsetStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTShapeImpl.STYLE$4, 0);
        }
    }
    
    @Override
    public CTTextBody getTxBody() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextBody target = null;
            target = (CTTextBody)this.get_store().find_element_user(CTShapeImpl.TXBODY$6, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTxBody() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTShapeImpl.TXBODY$6) != 0;
        }
    }
    
    @Override
    public void setTxBody(final CTTextBody txBody) {
        this.generatedSetterHelperImpl(txBody, CTShapeImpl.TXBODY$6, 0, (short)1);
    }
    
    @Override
    public CTTextBody addNewTxBody() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextBody target = null;
            target = (CTTextBody)this.get_store().add_element_user(CTShapeImpl.TXBODY$6);
            return target;
        }
    }
    
    @Override
    public void unsetTxBody() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTShapeImpl.TXBODY$6, 0);
        }
    }
    
    @Override
    public String getMacro() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.MACRO$8);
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
            target = (XmlString)this.get_store().find_attribute_user(CTShapeImpl.MACRO$8);
            return target;
        }
    }
    
    @Override
    public boolean isSetMacro() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShapeImpl.MACRO$8) != null;
        }
    }
    
    @Override
    public void setMacro(final String macro) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.MACRO$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShapeImpl.MACRO$8);
            }
            target.setStringValue(macro);
        }
    }
    
    @Override
    public void xsetMacro(final XmlString macro) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTShapeImpl.MACRO$8);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTShapeImpl.MACRO$8);
            }
            target.set(macro);
        }
    }
    
    @Override
    public void unsetMacro() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShapeImpl.MACRO$8);
        }
    }
    
    @Override
    public String getTextlink() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.TEXTLINK$10);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetTextlink() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTShapeImpl.TEXTLINK$10);
            return target;
        }
    }
    
    @Override
    public boolean isSetTextlink() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShapeImpl.TEXTLINK$10) != null;
        }
    }
    
    @Override
    public void setTextlink(final String textlink) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.TEXTLINK$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShapeImpl.TEXTLINK$10);
            }
            target.setStringValue(textlink);
        }
    }
    
    @Override
    public void xsetTextlink(final XmlString textlink) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTShapeImpl.TEXTLINK$10);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTShapeImpl.TEXTLINK$10);
            }
            target.set(textlink);
        }
    }
    
    @Override
    public void unsetTextlink() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShapeImpl.TEXTLINK$10);
        }
    }
    
    @Override
    public boolean getFLocksText() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.FLOCKSTEXT$12);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTShapeImpl.FLOCKSTEXT$12);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetFLocksText() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTShapeImpl.FLOCKSTEXT$12);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTShapeImpl.FLOCKSTEXT$12);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetFLocksText() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShapeImpl.FLOCKSTEXT$12) != null;
        }
    }
    
    @Override
    public void setFLocksText(final boolean fLocksText) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.FLOCKSTEXT$12);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShapeImpl.FLOCKSTEXT$12);
            }
            target.setBooleanValue(fLocksText);
        }
    }
    
    @Override
    public void xsetFLocksText(final XmlBoolean fLocksText) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTShapeImpl.FLOCKSTEXT$12);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTShapeImpl.FLOCKSTEXT$12);
            }
            target.set(fLocksText);
        }
    }
    
    @Override
    public void unsetFLocksText() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShapeImpl.FLOCKSTEXT$12);
        }
    }
    
    @Override
    public boolean getFPublished() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.FPUBLISHED$14);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTShapeImpl.FPUBLISHED$14);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetFPublished() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTShapeImpl.FPUBLISHED$14);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTShapeImpl.FPUBLISHED$14);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetFPublished() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShapeImpl.FPUBLISHED$14) != null;
        }
    }
    
    @Override
    public void setFPublished(final boolean fPublished) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.FPUBLISHED$14);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShapeImpl.FPUBLISHED$14);
            }
            target.setBooleanValue(fPublished);
        }
    }
    
    @Override
    public void xsetFPublished(final XmlBoolean fPublished) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTShapeImpl.FPUBLISHED$14);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTShapeImpl.FPUBLISHED$14);
            }
            target.set(fPublished);
        }
    }
    
    @Override
    public void unsetFPublished() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShapeImpl.FPUBLISHED$14);
        }
    }
    
    static {
        NVSPPR$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/spreadsheetDrawing", "nvSpPr");
        SPPR$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/spreadsheetDrawing", "spPr");
        STYLE$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/spreadsheetDrawing", "style");
        TXBODY$6 = new QName("http://schemas.openxmlformats.org/drawingml/2006/spreadsheetDrawing", "txBody");
        MACRO$8 = new QName("", "macro");
        TEXTLINK$10 = new QName("", "textlink");
        FLOCKSTEXT$12 = new QName("", "fLocksText");
        FPUBLISHED$14 = new QName("", "fPublished");
    }
}
