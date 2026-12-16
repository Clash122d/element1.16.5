// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.drawingml.x2006.main.CTOfficeArtExtensionList;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTShapeLocking;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTNonVisualDrawingShapeProps;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTNonVisualDrawingShapePropsImpl extends XmlComplexContentImpl implements CTNonVisualDrawingShapeProps
{
    private static final long serialVersionUID = 1L;
    private static final QName SPLOCKS$0;
    private static final QName EXTLST$2;
    private static final QName TXBOX$4;
    
    public CTNonVisualDrawingShapePropsImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTShapeLocking getSpLocks() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShapeLocking target = null;
            target = (CTShapeLocking)this.get_store().find_element_user(CTNonVisualDrawingShapePropsImpl.SPLOCKS$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSpLocks() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTNonVisualDrawingShapePropsImpl.SPLOCKS$0) != 0;
        }
    }
    
    @Override
    public void setSpLocks(final CTShapeLocking spLocks) {
        this.generatedSetterHelperImpl((XmlObject)spLocks, CTNonVisualDrawingShapePropsImpl.SPLOCKS$0, 0, (short)1);
    }
    
    @Override
    public CTShapeLocking addNewSpLocks() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShapeLocking target = null;
            target = (CTShapeLocking)this.get_store().add_element_user(CTNonVisualDrawingShapePropsImpl.SPLOCKS$0);
            return target;
        }
    }
    
    @Override
    public void unsetSpLocks() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTNonVisualDrawingShapePropsImpl.SPLOCKS$0, 0);
        }
    }
    
    @Override
    public CTOfficeArtExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOfficeArtExtensionList target = null;
            target = (CTOfficeArtExtensionList)this.get_store().find_element_user(CTNonVisualDrawingShapePropsImpl.EXTLST$2, 0);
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
            return this.get_store().count_elements(CTNonVisualDrawingShapePropsImpl.EXTLST$2) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTOfficeArtExtensionList extLst) {
        this.generatedSetterHelperImpl(extLst, CTNonVisualDrawingShapePropsImpl.EXTLST$2, 0, (short)1);
    }
    
    @Override
    public CTOfficeArtExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOfficeArtExtensionList target = null;
            target = (CTOfficeArtExtensionList)this.get_store().add_element_user(CTNonVisualDrawingShapePropsImpl.EXTLST$2);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTNonVisualDrawingShapePropsImpl.EXTLST$2, 0);
        }
    }
    
    @Override
    public boolean getTxBox() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTNonVisualDrawingShapePropsImpl.TXBOX$4);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTNonVisualDrawingShapePropsImpl.TXBOX$4);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetTxBox() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTNonVisualDrawingShapePropsImpl.TXBOX$4);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTNonVisualDrawingShapePropsImpl.TXBOX$4);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTxBox() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTNonVisualDrawingShapePropsImpl.TXBOX$4) != null;
        }
    }
    
    @Override
    public void setTxBox(final boolean txBox) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTNonVisualDrawingShapePropsImpl.TXBOX$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTNonVisualDrawingShapePropsImpl.TXBOX$4);
            }
            target.setBooleanValue(txBox);
        }
    }
    
    @Override
    public void xsetTxBox(final XmlBoolean txBox) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTNonVisualDrawingShapePropsImpl.TXBOX$4);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTNonVisualDrawingShapePropsImpl.TXBOX$4);
            }
            target.set(txBox);
        }
    }
    
    @Override
    public void unsetTxBox() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTNonVisualDrawingShapePropsImpl.TXBOX$4);
        }
    }
    
    static {
        SPLOCKS$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "spLocks");
        EXTLST$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "extLst");
        TXBOX$4 = new QName("", "txBox");
    }
}
