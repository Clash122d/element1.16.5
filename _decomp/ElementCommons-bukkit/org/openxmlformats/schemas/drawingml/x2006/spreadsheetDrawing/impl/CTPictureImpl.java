// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.impl;

import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.drawingml.x2006.main.CTShapeStyle;
import org.openxmlformats.schemas.drawingml.x2006.main.CTShapeProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTBlipFillProperties;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.CTPictureNonVisual;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.CTPicture;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTPictureImpl extends XmlComplexContentImpl implements CTPicture
{
    private static final long serialVersionUID = 1L;
    private static final QName NVPICPR$0;
    private static final QName BLIPFILL$2;
    private static final QName SPPR$4;
    private static final QName STYLE$6;
    private static final QName MACRO$8;
    private static final QName FPUBLISHED$10;
    
    public CTPictureImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTPictureNonVisual getNvPicPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPictureNonVisual target = null;
            target = (CTPictureNonVisual)this.get_store().find_element_user(CTPictureImpl.NVPICPR$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setNvPicPr(final CTPictureNonVisual nvPicPr) {
        this.generatedSetterHelperImpl(nvPicPr, CTPictureImpl.NVPICPR$0, 0, (short)1);
    }
    
    @Override
    public CTPictureNonVisual addNewNvPicPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPictureNonVisual target = null;
            target = (CTPictureNonVisual)this.get_store().add_element_user(CTPictureImpl.NVPICPR$0);
            return target;
        }
    }
    
    @Override
    public CTBlipFillProperties getBlipFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBlipFillProperties target = null;
            target = (CTBlipFillProperties)this.get_store().find_element_user(CTPictureImpl.BLIPFILL$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setBlipFill(final CTBlipFillProperties blipFill) {
        this.generatedSetterHelperImpl(blipFill, CTPictureImpl.BLIPFILL$2, 0, (short)1);
    }
    
    @Override
    public CTBlipFillProperties addNewBlipFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBlipFillProperties target = null;
            target = (CTBlipFillProperties)this.get_store().add_element_user(CTPictureImpl.BLIPFILL$2);
            return target;
        }
    }
    
    @Override
    public CTShapeProperties getSpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShapeProperties target = null;
            target = (CTShapeProperties)this.get_store().find_element_user(CTPictureImpl.SPPR$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setSpPr(final CTShapeProperties spPr) {
        this.generatedSetterHelperImpl(spPr, CTPictureImpl.SPPR$4, 0, (short)1);
    }
    
    @Override
    public CTShapeProperties addNewSpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShapeProperties target = null;
            target = (CTShapeProperties)this.get_store().add_element_user(CTPictureImpl.SPPR$4);
            return target;
        }
    }
    
    @Override
    public CTShapeStyle getStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShapeStyle target = null;
            target = (CTShapeStyle)this.get_store().find_element_user(CTPictureImpl.STYLE$6, 0);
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
            return this.get_store().count_elements(CTPictureImpl.STYLE$6) != 0;
        }
    }
    
    @Override
    public void setStyle(final CTShapeStyle style) {
        this.generatedSetterHelperImpl(style, CTPictureImpl.STYLE$6, 0, (short)1);
    }
    
    @Override
    public CTShapeStyle addNewStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShapeStyle target = null;
            target = (CTShapeStyle)this.get_store().add_element_user(CTPictureImpl.STYLE$6);
            return target;
        }
    }
    
    @Override
    public void unsetStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPictureImpl.STYLE$6, 0);
        }
    }
    
    @Override
    public String getMacro() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPictureImpl.MACRO$8);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPictureImpl.MACRO$8);
            }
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
            target = (XmlString)this.get_store().find_attribute_user(CTPictureImpl.MACRO$8);
            if (target == null) {
                target = (XmlString)this.get_default_attribute_value(CTPictureImpl.MACRO$8);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetMacro() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPictureImpl.MACRO$8) != null;
        }
    }
    
    @Override
    public void setMacro(final String macro) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPictureImpl.MACRO$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPictureImpl.MACRO$8);
            }
            target.setStringValue(macro);
        }
    }
    
    @Override
    public void xsetMacro(final XmlString macro) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTPictureImpl.MACRO$8);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTPictureImpl.MACRO$8);
            }
            target.set(macro);
        }
    }
    
    @Override
    public void unsetMacro() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPictureImpl.MACRO$8);
        }
    }
    
    @Override
    public boolean getFPublished() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPictureImpl.FPUBLISHED$10);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPictureImpl.FPUBLISHED$10);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetFPublished() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPictureImpl.FPUBLISHED$10);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPictureImpl.FPUBLISHED$10);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetFPublished() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPictureImpl.FPUBLISHED$10) != null;
        }
    }
    
    @Override
    public void setFPublished(final boolean fPublished) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPictureImpl.FPUBLISHED$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPictureImpl.FPUBLISHED$10);
            }
            target.setBooleanValue(fPublished);
        }
    }
    
    @Override
    public void xsetFPublished(final XmlBoolean fPublished) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPictureImpl.FPUBLISHED$10);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPictureImpl.FPUBLISHED$10);
            }
            target.set(fPublished);
        }
    }
    
    @Override
    public void unsetFPublished() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPictureImpl.FPUBLISHED$10);
        }
    }
    
    static {
        NVPICPR$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/spreadsheetDrawing", "nvPicPr");
        BLIPFILL$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/spreadsheetDrawing", "blipFill");
        SPPR$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/spreadsheetDrawing", "spPr");
        STYLE$6 = new QName("http://schemas.openxmlformats.org/drawingml/2006/spreadsheetDrawing", "style");
        MACRO$8 = new QName("", "macro");
        FPUBLISHED$10 = new QName("", "fPublished");
    }
}
