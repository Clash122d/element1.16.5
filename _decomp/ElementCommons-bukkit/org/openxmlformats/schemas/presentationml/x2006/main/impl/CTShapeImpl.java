// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.presentationml.x2006.main.impl;

import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.presentationml.x2006.main.CTExtensionListModify;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextBody;
import org.openxmlformats.schemas.drawingml.x2006.main.CTShapeStyle;
import org.openxmlformats.schemas.drawingml.x2006.main.CTShapeProperties;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.presentationml.x2006.main.CTShapeNonVisual;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.presentationml.x2006.main.CTShape;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTShapeImpl extends XmlComplexContentImpl implements CTShape
{
    private static final long serialVersionUID = 1L;
    private static final QName NVSPPR$0;
    private static final QName SPPR$2;
    private static final QName STYLE$4;
    private static final QName TXBODY$6;
    private static final QName EXTLST$8;
    private static final QName USEBGFILL$10;
    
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
    public CTExtensionListModify getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionListModify target = null;
            target = (CTExtensionListModify)this.get_store().find_element_user(CTShapeImpl.EXTLST$8, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTShapeImpl.EXTLST$8) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionListModify extLst) {
        this.generatedSetterHelperImpl((XmlObject)extLst, CTShapeImpl.EXTLST$8, 0, (short)1);
    }
    
    @Override
    public CTExtensionListModify addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionListModify target = null;
            target = (CTExtensionListModify)this.get_store().add_element_user(CTShapeImpl.EXTLST$8);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTShapeImpl.EXTLST$8, 0);
        }
    }
    
    @Override
    public boolean getUseBgFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.USEBGFILL$10);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTShapeImpl.USEBGFILL$10);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetUseBgFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTShapeImpl.USEBGFILL$10);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTShapeImpl.USEBGFILL$10);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetUseBgFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShapeImpl.USEBGFILL$10) != null;
        }
    }
    
    @Override
    public void setUseBgFill(final boolean useBgFill) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.USEBGFILL$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShapeImpl.USEBGFILL$10);
            }
            target.setBooleanValue(useBgFill);
        }
    }
    
    @Override
    public void xsetUseBgFill(final XmlBoolean useBgFill) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTShapeImpl.USEBGFILL$10);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTShapeImpl.USEBGFILL$10);
            }
            target.set(useBgFill);
        }
    }
    
    @Override
    public void unsetUseBgFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShapeImpl.USEBGFILL$10);
        }
    }
    
    static {
        NVSPPR$0 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "nvSpPr");
        SPPR$2 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "spPr");
        STYLE$4 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "style");
        TXBODY$6 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "txBody");
        EXTLST$8 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "extLst");
        USEBGFILL$10 = new QName("", "useBgFill");
    }
}
