// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.openxmlformats.schemas.drawingml.x2006.main.CTCell3D;
import org.openxmlformats.schemas.drawingml.x2006.main.CTStyleMatrixReference;
import org.openxmlformats.schemas.drawingml.x2006.main.CTFillProperties;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTableCellBorderStyle;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTableStyleCellStyle;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTTableStyleCellStyleImpl extends XmlComplexContentImpl implements CTTableStyleCellStyle
{
    private static final long serialVersionUID = 1L;
    private static final QName TCBDR$0;
    private static final QName FILL$2;
    private static final QName FILLREF$4;
    private static final QName CELL3D$6;
    
    public CTTableStyleCellStyleImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTTableCellBorderStyle getTcBdr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTableCellBorderStyle target = null;
            target = (CTTableCellBorderStyle)this.get_store().find_element_user(CTTableStyleCellStyleImpl.TCBDR$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTcBdr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTableStyleCellStyleImpl.TCBDR$0) != 0;
        }
    }
    
    @Override
    public void setTcBdr(final CTTableCellBorderStyle tcBdr) {
        this.generatedSetterHelperImpl((XmlObject)tcBdr, CTTableStyleCellStyleImpl.TCBDR$0, 0, (short)1);
    }
    
    @Override
    public CTTableCellBorderStyle addNewTcBdr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTableCellBorderStyle target = null;
            target = (CTTableCellBorderStyle)this.get_store().add_element_user(CTTableStyleCellStyleImpl.TCBDR$0);
            return target;
        }
    }
    
    @Override
    public void unsetTcBdr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTableStyleCellStyleImpl.TCBDR$0, 0);
        }
    }
    
    @Override
    public CTFillProperties getFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFillProperties target = null;
            target = (CTFillProperties)this.get_store().find_element_user(CTTableStyleCellStyleImpl.FILL$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTableStyleCellStyleImpl.FILL$2) != 0;
        }
    }
    
    @Override
    public void setFill(final CTFillProperties fill) {
        this.generatedSetterHelperImpl(fill, CTTableStyleCellStyleImpl.FILL$2, 0, (short)1);
    }
    
    @Override
    public CTFillProperties addNewFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFillProperties target = null;
            target = (CTFillProperties)this.get_store().add_element_user(CTTableStyleCellStyleImpl.FILL$2);
            return target;
        }
    }
    
    @Override
    public void unsetFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTableStyleCellStyleImpl.FILL$2, 0);
        }
    }
    
    @Override
    public CTStyleMatrixReference getFillRef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTStyleMatrixReference target = null;
            target = (CTStyleMatrixReference)this.get_store().find_element_user(CTTableStyleCellStyleImpl.FILLREF$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetFillRef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTableStyleCellStyleImpl.FILLREF$4) != 0;
        }
    }
    
    @Override
    public void setFillRef(final CTStyleMatrixReference fillRef) {
        this.generatedSetterHelperImpl(fillRef, CTTableStyleCellStyleImpl.FILLREF$4, 0, (short)1);
    }
    
    @Override
    public CTStyleMatrixReference addNewFillRef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTStyleMatrixReference target = null;
            target = (CTStyleMatrixReference)this.get_store().add_element_user(CTTableStyleCellStyleImpl.FILLREF$4);
            return target;
        }
    }
    
    @Override
    public void unsetFillRef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTableStyleCellStyleImpl.FILLREF$4, 0);
        }
    }
    
    @Override
    public CTCell3D getCell3D() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCell3D target = null;
            target = (CTCell3D)this.get_store().find_element_user(CTTableStyleCellStyleImpl.CELL3D$6, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetCell3D() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTableStyleCellStyleImpl.CELL3D$6) != 0;
        }
    }
    
    @Override
    public void setCell3D(final CTCell3D cell3D) {
        this.generatedSetterHelperImpl((XmlObject)cell3D, CTTableStyleCellStyleImpl.CELL3D$6, 0, (short)1);
    }
    
    @Override
    public CTCell3D addNewCell3D() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCell3D target = null;
            target = (CTCell3D)this.get_store().add_element_user(CTTableStyleCellStyleImpl.CELL3D$6);
            return target;
        }
    }
    
    @Override
    public void unsetCell3D() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTableStyleCellStyleImpl.CELL3D$6, 0);
        }
    }
    
    static {
        TCBDR$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "tcBdr");
        FILL$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "fill");
        FILLREF$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "fillRef");
        CELL3D$6 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "cell3D");
    }
}
