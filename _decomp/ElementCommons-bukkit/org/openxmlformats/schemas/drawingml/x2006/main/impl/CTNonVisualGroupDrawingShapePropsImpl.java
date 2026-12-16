// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.openxmlformats.schemas.drawingml.x2006.main.CTOfficeArtExtensionList;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTGroupLocking;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTNonVisualGroupDrawingShapeProps;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTNonVisualGroupDrawingShapePropsImpl extends XmlComplexContentImpl implements CTNonVisualGroupDrawingShapeProps
{
    private static final long serialVersionUID = 1L;
    private static final QName GRPSPLOCKS$0;
    private static final QName EXTLST$2;
    
    public CTNonVisualGroupDrawingShapePropsImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTGroupLocking getGrpSpLocks() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGroupLocking target = null;
            target = (CTGroupLocking)this.get_store().find_element_user(CTNonVisualGroupDrawingShapePropsImpl.GRPSPLOCKS$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetGrpSpLocks() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTNonVisualGroupDrawingShapePropsImpl.GRPSPLOCKS$0) != 0;
        }
    }
    
    @Override
    public void setGrpSpLocks(final CTGroupLocking grpSpLocks) {
        this.generatedSetterHelperImpl((XmlObject)grpSpLocks, CTNonVisualGroupDrawingShapePropsImpl.GRPSPLOCKS$0, 0, (short)1);
    }
    
    @Override
    public CTGroupLocking addNewGrpSpLocks() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGroupLocking target = null;
            target = (CTGroupLocking)this.get_store().add_element_user(CTNonVisualGroupDrawingShapePropsImpl.GRPSPLOCKS$0);
            return target;
        }
    }
    
    @Override
    public void unsetGrpSpLocks() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTNonVisualGroupDrawingShapePropsImpl.GRPSPLOCKS$0, 0);
        }
    }
    
    @Override
    public CTOfficeArtExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOfficeArtExtensionList target = null;
            target = (CTOfficeArtExtensionList)this.get_store().find_element_user(CTNonVisualGroupDrawingShapePropsImpl.EXTLST$2, 0);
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
            return this.get_store().count_elements(CTNonVisualGroupDrawingShapePropsImpl.EXTLST$2) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTOfficeArtExtensionList extLst) {
        this.generatedSetterHelperImpl(extLst, CTNonVisualGroupDrawingShapePropsImpl.EXTLST$2, 0, (short)1);
    }
    
    @Override
    public CTOfficeArtExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOfficeArtExtensionList target = null;
            target = (CTOfficeArtExtensionList)this.get_store().add_element_user(CTNonVisualGroupDrawingShapePropsImpl.EXTLST$2);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTNonVisualGroupDrawingShapePropsImpl.EXTLST$2, 0);
        }
    }
    
    static {
        GRPSPLOCKS$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "grpSpLocks");
        EXTLST$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "extLst");
    }
}
