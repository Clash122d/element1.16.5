// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.openxmlformats.schemas.drawingml.x2006.main.STCoordinate;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTOfficeArtExtensionList;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTableCol;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTTableColImpl extends XmlComplexContentImpl implements CTTableCol
{
    private static final long serialVersionUID = 1L;
    private static final QName EXTLST$0;
    private static final QName W$2;
    
    public CTTableColImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTOfficeArtExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOfficeArtExtensionList target = null;
            target = (CTOfficeArtExtensionList)this.get_store().find_element_user(CTTableColImpl.EXTLST$0, 0);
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
            return this.get_store().count_elements(CTTableColImpl.EXTLST$0) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTOfficeArtExtensionList extLst) {
        this.generatedSetterHelperImpl(extLst, CTTableColImpl.EXTLST$0, 0, (short)1);
    }
    
    @Override
    public CTOfficeArtExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOfficeArtExtensionList target = null;
            target = (CTOfficeArtExtensionList)this.get_store().add_element_user(CTTableColImpl.EXTLST$0);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTableColImpl.EXTLST$0, 0);
        }
    }
    
    @Override
    public Object getW() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableColImpl.W$2);
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STCoordinate xgetW() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCoordinate target = null;
            target = (STCoordinate)this.get_store().find_attribute_user(CTTableColImpl.W$2);
            return target;
        }
    }
    
    @Override
    public void setW(final Object w) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableColImpl.W$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTableColImpl.W$2);
            }
            target.setObjectValue(w);
        }
    }
    
    @Override
    public void xsetW(final STCoordinate w) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCoordinate target = null;
            target = (STCoordinate)this.get_store().find_attribute_user(CTTableColImpl.W$2);
            if (target == null) {
                target = (STCoordinate)this.get_store().add_attribute_user(CTTableColImpl.W$2);
            }
            target.set(w);
        }
    }
    
    static {
        EXTLST$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "extLst");
        W$2 = new QName("", "w");
    }
}
