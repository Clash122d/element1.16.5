// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.apache.xmlbeans.StringEnumAbstractBase;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.drawingml.x2006.main.STShapeType;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTGeomGuideList;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPresetGeometry2D;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTPresetGeometry2DImpl extends XmlComplexContentImpl implements CTPresetGeometry2D
{
    private static final long serialVersionUID = 1L;
    private static final QName AVLST$0;
    private static final QName PRST$2;
    
    public CTPresetGeometry2DImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTGeomGuideList getAvLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGeomGuideList target = null;
            target = (CTGeomGuideList)this.get_store().find_element_user(CTPresetGeometry2DImpl.AVLST$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetAvLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPresetGeometry2DImpl.AVLST$0) != 0;
        }
    }
    
    @Override
    public void setAvLst(final CTGeomGuideList avLst) {
        this.generatedSetterHelperImpl(avLst, CTPresetGeometry2DImpl.AVLST$0, 0, (short)1);
    }
    
    @Override
    public CTGeomGuideList addNewAvLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGeomGuideList target = null;
            target = (CTGeomGuideList)this.get_store().add_element_user(CTPresetGeometry2DImpl.AVLST$0);
            return target;
        }
    }
    
    @Override
    public void unsetAvLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPresetGeometry2DImpl.AVLST$0, 0);
        }
    }
    
    @Override
    public STShapeType.Enum getPrst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPresetGeometry2DImpl.PRST$2);
            if (target == null) {
                return null;
            }
            return (STShapeType.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STShapeType xgetPrst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STShapeType target = null;
            target = (STShapeType)this.get_store().find_attribute_user(CTPresetGeometry2DImpl.PRST$2);
            return target;
        }
    }
    
    @Override
    public void setPrst(final STShapeType.Enum prst) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPresetGeometry2DImpl.PRST$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPresetGeometry2DImpl.PRST$2);
            }
            target.setEnumValue(prst);
        }
    }
    
    @Override
    public void xsetPrst(final STShapeType prst) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STShapeType target = null;
            target = (STShapeType)this.get_store().find_attribute_user(CTPresetGeometry2DImpl.PRST$2);
            if (target == null) {
                target = (STShapeType)this.get_store().add_attribute_user(CTPresetGeometry2DImpl.PRST$2);
            }
            target.set(prst);
        }
    }
    
    static {
        AVLST$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "avLst");
        PRST$2 = new QName("", "prst");
    }
}
