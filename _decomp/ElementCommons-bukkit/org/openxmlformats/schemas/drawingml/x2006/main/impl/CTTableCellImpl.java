// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.XmlInt;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.drawingml.x2006.main.CTOfficeArtExtensionList;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTableCellProperties;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextBody;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTableCell;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTTableCellImpl extends XmlComplexContentImpl implements CTTableCell
{
    private static final long serialVersionUID = 1L;
    private static final QName TXBODY$0;
    private static final QName TCPR$2;
    private static final QName EXTLST$4;
    private static final QName ROWSPAN$6;
    private static final QName GRIDSPAN$8;
    private static final QName HMERGE$10;
    private static final QName VMERGE$12;
    private static final QName ID$14;
    
    public CTTableCellImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTTextBody getTxBody() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextBody target = null;
            target = (CTTextBody)this.get_store().find_element_user(CTTableCellImpl.TXBODY$0, 0);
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
            return this.get_store().count_elements(CTTableCellImpl.TXBODY$0) != 0;
        }
    }
    
    @Override
    public void setTxBody(final CTTextBody txBody) {
        this.generatedSetterHelperImpl(txBody, CTTableCellImpl.TXBODY$0, 0, (short)1);
    }
    
    @Override
    public CTTextBody addNewTxBody() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextBody target = null;
            target = (CTTextBody)this.get_store().add_element_user(CTTableCellImpl.TXBODY$0);
            return target;
        }
    }
    
    @Override
    public void unsetTxBody() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTableCellImpl.TXBODY$0, 0);
        }
    }
    
    @Override
    public CTTableCellProperties getTcPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTableCellProperties target = null;
            target = (CTTableCellProperties)this.get_store().find_element_user(CTTableCellImpl.TCPR$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTcPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTableCellImpl.TCPR$2) != 0;
        }
    }
    
    @Override
    public void setTcPr(final CTTableCellProperties tcPr) {
        this.generatedSetterHelperImpl(tcPr, CTTableCellImpl.TCPR$2, 0, (short)1);
    }
    
    @Override
    public CTTableCellProperties addNewTcPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTableCellProperties target = null;
            target = (CTTableCellProperties)this.get_store().add_element_user(CTTableCellImpl.TCPR$2);
            return target;
        }
    }
    
    @Override
    public void unsetTcPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTableCellImpl.TCPR$2, 0);
        }
    }
    
    @Override
    public CTOfficeArtExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOfficeArtExtensionList target = null;
            target = (CTOfficeArtExtensionList)this.get_store().find_element_user(CTTableCellImpl.EXTLST$4, 0);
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
            return this.get_store().count_elements(CTTableCellImpl.EXTLST$4) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTOfficeArtExtensionList extLst) {
        this.generatedSetterHelperImpl(extLst, CTTableCellImpl.EXTLST$4, 0, (short)1);
    }
    
    @Override
    public CTOfficeArtExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOfficeArtExtensionList target = null;
            target = (CTOfficeArtExtensionList)this.get_store().add_element_user(CTTableCellImpl.EXTLST$4);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTableCellImpl.EXTLST$4, 0);
        }
    }
    
    @Override
    public int getRowSpan() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableCellImpl.ROWSPAN$6);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTTableCellImpl.ROWSPAN$6);
            }
            if (target == null) {
                return 0;
            }
            return target.getIntValue();
        }
    }
    
    @Override
    public XmlInt xgetRowSpan() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInt target = null;
            target = (XmlInt)this.get_store().find_attribute_user(CTTableCellImpl.ROWSPAN$6);
            if (target == null) {
                target = (XmlInt)this.get_default_attribute_value(CTTableCellImpl.ROWSPAN$6);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetRowSpan() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTableCellImpl.ROWSPAN$6) != null;
        }
    }
    
    @Override
    public void setRowSpan(final int rowSpan) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableCellImpl.ROWSPAN$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTableCellImpl.ROWSPAN$6);
            }
            target.setIntValue(rowSpan);
        }
    }
    
    @Override
    public void xsetRowSpan(final XmlInt rowSpan) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInt target = null;
            target = (XmlInt)this.get_store().find_attribute_user(CTTableCellImpl.ROWSPAN$6);
            if (target == null) {
                target = (XmlInt)this.get_store().add_attribute_user(CTTableCellImpl.ROWSPAN$6);
            }
            target.set(rowSpan);
        }
    }
    
    @Override
    public void unsetRowSpan() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTableCellImpl.ROWSPAN$6);
        }
    }
    
    @Override
    public int getGridSpan() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableCellImpl.GRIDSPAN$8);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTTableCellImpl.GRIDSPAN$8);
            }
            if (target == null) {
                return 0;
            }
            return target.getIntValue();
        }
    }
    
    @Override
    public XmlInt xgetGridSpan() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInt target = null;
            target = (XmlInt)this.get_store().find_attribute_user(CTTableCellImpl.GRIDSPAN$8);
            if (target == null) {
                target = (XmlInt)this.get_default_attribute_value(CTTableCellImpl.GRIDSPAN$8);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetGridSpan() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTableCellImpl.GRIDSPAN$8) != null;
        }
    }
    
    @Override
    public void setGridSpan(final int gridSpan) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableCellImpl.GRIDSPAN$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTableCellImpl.GRIDSPAN$8);
            }
            target.setIntValue(gridSpan);
        }
    }
    
    @Override
    public void xsetGridSpan(final XmlInt gridSpan) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInt target = null;
            target = (XmlInt)this.get_store().find_attribute_user(CTTableCellImpl.GRIDSPAN$8);
            if (target == null) {
                target = (XmlInt)this.get_store().add_attribute_user(CTTableCellImpl.GRIDSPAN$8);
            }
            target.set(gridSpan);
        }
    }
    
    @Override
    public void unsetGridSpan() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTableCellImpl.GRIDSPAN$8);
        }
    }
    
    @Override
    public boolean getHMerge() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableCellImpl.HMERGE$10);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTTableCellImpl.HMERGE$10);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetHMerge() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTableCellImpl.HMERGE$10);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTTableCellImpl.HMERGE$10);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetHMerge() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTableCellImpl.HMERGE$10) != null;
        }
    }
    
    @Override
    public void setHMerge(final boolean hMerge) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableCellImpl.HMERGE$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTableCellImpl.HMERGE$10);
            }
            target.setBooleanValue(hMerge);
        }
    }
    
    @Override
    public void xsetHMerge(final XmlBoolean hMerge) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTableCellImpl.HMERGE$10);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTTableCellImpl.HMERGE$10);
            }
            target.set(hMerge);
        }
    }
    
    @Override
    public void unsetHMerge() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTableCellImpl.HMERGE$10);
        }
    }
    
    @Override
    public boolean getVMerge() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableCellImpl.VMERGE$12);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTTableCellImpl.VMERGE$12);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetVMerge() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTableCellImpl.VMERGE$12);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTTableCellImpl.VMERGE$12);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetVMerge() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTableCellImpl.VMERGE$12) != null;
        }
    }
    
    @Override
    public void setVMerge(final boolean vMerge) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableCellImpl.VMERGE$12);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTableCellImpl.VMERGE$12);
            }
            target.setBooleanValue(vMerge);
        }
    }
    
    @Override
    public void xsetVMerge(final XmlBoolean vMerge) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTableCellImpl.VMERGE$12);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTTableCellImpl.VMERGE$12);
            }
            target.set(vMerge);
        }
    }
    
    @Override
    public void unsetVMerge() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTableCellImpl.VMERGE$12);
        }
    }
    
    @Override
    public String getId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableCellImpl.ID$14);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTTableCellImpl.ID$14);
            return target;
        }
    }
    
    @Override
    public boolean isSetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTableCellImpl.ID$14) != null;
        }
    }
    
    @Override
    public void setId(final String id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableCellImpl.ID$14);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTableCellImpl.ID$14);
            }
            target.setStringValue(id);
        }
    }
    
    @Override
    public void xsetId(final XmlString id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTTableCellImpl.ID$14);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTTableCellImpl.ID$14);
            }
            target.set(id);
        }
    }
    
    @Override
    public void unsetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTableCellImpl.ID$14);
        }
    }
    
    static {
        TXBODY$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "txBody");
        TCPR$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "tcPr");
        EXTLST$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "extLst");
        ROWSPAN$6 = new QName("", "rowSpan");
        GRIDSPAN$8 = new QName("", "gridSpan");
        HMERGE$10 = new QName("", "hMerge");
        VMERGE$12 = new QName("", "vMerge");
        ID$14 = new QName("", "id");
    }
}
