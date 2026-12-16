// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTBorder;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTblBorders;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTTblBordersImpl extends XmlComplexContentImpl implements CTTblBorders
{
    private static final long serialVersionUID = 1L;
    private static final QName TOP$0;
    private static final QName START$2;
    private static final QName LEFT$4;
    private static final QName BOTTOM$6;
    private static final QName END$8;
    private static final QName RIGHT$10;
    private static final QName INSIDEH$12;
    private static final QName INSIDEV$14;
    
    public CTTblBordersImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTBorder getTop() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorder target = null;
            target = (CTBorder)this.get_store().find_element_user(CTTblBordersImpl.TOP$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTop() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTblBordersImpl.TOP$0) != 0;
        }
    }
    
    @Override
    public void setTop(final CTBorder top) {
        this.generatedSetterHelperImpl(top, CTTblBordersImpl.TOP$0, 0, (short)1);
    }
    
    @Override
    public CTBorder addNewTop() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorder target = null;
            target = (CTBorder)this.get_store().add_element_user(CTTblBordersImpl.TOP$0);
            return target;
        }
    }
    
    @Override
    public void unsetTop() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTblBordersImpl.TOP$0, 0);
        }
    }
    
    @Override
    public CTBorder getStart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorder target = null;
            target = (CTBorder)this.get_store().find_element_user(CTTblBordersImpl.START$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetStart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTblBordersImpl.START$2) != 0;
        }
    }
    
    @Override
    public void setStart(final CTBorder start) {
        this.generatedSetterHelperImpl(start, CTTblBordersImpl.START$2, 0, (short)1);
    }
    
    @Override
    public CTBorder addNewStart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorder target = null;
            target = (CTBorder)this.get_store().add_element_user(CTTblBordersImpl.START$2);
            return target;
        }
    }
    
    @Override
    public void unsetStart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTblBordersImpl.START$2, 0);
        }
    }
    
    @Override
    public CTBorder getLeft() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorder target = null;
            target = (CTBorder)this.get_store().find_element_user(CTTblBordersImpl.LEFT$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetLeft() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTblBordersImpl.LEFT$4) != 0;
        }
    }
    
    @Override
    public void setLeft(final CTBorder left) {
        this.generatedSetterHelperImpl(left, CTTblBordersImpl.LEFT$4, 0, (short)1);
    }
    
    @Override
    public CTBorder addNewLeft() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorder target = null;
            target = (CTBorder)this.get_store().add_element_user(CTTblBordersImpl.LEFT$4);
            return target;
        }
    }
    
    @Override
    public void unsetLeft() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTblBordersImpl.LEFT$4, 0);
        }
    }
    
    @Override
    public CTBorder getBottom() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorder target = null;
            target = (CTBorder)this.get_store().find_element_user(CTTblBordersImpl.BOTTOM$6, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetBottom() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTblBordersImpl.BOTTOM$6) != 0;
        }
    }
    
    @Override
    public void setBottom(final CTBorder bottom) {
        this.generatedSetterHelperImpl(bottom, CTTblBordersImpl.BOTTOM$6, 0, (short)1);
    }
    
    @Override
    public CTBorder addNewBottom() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorder target = null;
            target = (CTBorder)this.get_store().add_element_user(CTTblBordersImpl.BOTTOM$6);
            return target;
        }
    }
    
    @Override
    public void unsetBottom() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTblBordersImpl.BOTTOM$6, 0);
        }
    }
    
    @Override
    public CTBorder getEnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorder target = null;
            target = (CTBorder)this.get_store().find_element_user(CTTblBordersImpl.END$8, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetEnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTblBordersImpl.END$8) != 0;
        }
    }
    
    @Override
    public void setEnd(final CTBorder end) {
        this.generatedSetterHelperImpl(end, CTTblBordersImpl.END$8, 0, (short)1);
    }
    
    @Override
    public CTBorder addNewEnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorder target = null;
            target = (CTBorder)this.get_store().add_element_user(CTTblBordersImpl.END$8);
            return target;
        }
    }
    
    @Override
    public void unsetEnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTblBordersImpl.END$8, 0);
        }
    }
    
    @Override
    public CTBorder getRight() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorder target = null;
            target = (CTBorder)this.get_store().find_element_user(CTTblBordersImpl.RIGHT$10, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetRight() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTblBordersImpl.RIGHT$10) != 0;
        }
    }
    
    @Override
    public void setRight(final CTBorder right) {
        this.generatedSetterHelperImpl(right, CTTblBordersImpl.RIGHT$10, 0, (short)1);
    }
    
    @Override
    public CTBorder addNewRight() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorder target = null;
            target = (CTBorder)this.get_store().add_element_user(CTTblBordersImpl.RIGHT$10);
            return target;
        }
    }
    
    @Override
    public void unsetRight() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTblBordersImpl.RIGHT$10, 0);
        }
    }
    
    @Override
    public CTBorder getInsideH() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorder target = null;
            target = (CTBorder)this.get_store().find_element_user(CTTblBordersImpl.INSIDEH$12, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetInsideH() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTblBordersImpl.INSIDEH$12) != 0;
        }
    }
    
    @Override
    public void setInsideH(final CTBorder insideH) {
        this.generatedSetterHelperImpl(insideH, CTTblBordersImpl.INSIDEH$12, 0, (short)1);
    }
    
    @Override
    public CTBorder addNewInsideH() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorder target = null;
            target = (CTBorder)this.get_store().add_element_user(CTTblBordersImpl.INSIDEH$12);
            return target;
        }
    }
    
    @Override
    public void unsetInsideH() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTblBordersImpl.INSIDEH$12, 0);
        }
    }
    
    @Override
    public CTBorder getInsideV() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorder target = null;
            target = (CTBorder)this.get_store().find_element_user(CTTblBordersImpl.INSIDEV$14, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetInsideV() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTblBordersImpl.INSIDEV$14) != 0;
        }
    }
    
    @Override
    public void setInsideV(final CTBorder insideV) {
        this.generatedSetterHelperImpl(insideV, CTTblBordersImpl.INSIDEV$14, 0, (short)1);
    }
    
    @Override
    public CTBorder addNewInsideV() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorder target = null;
            target = (CTBorder)this.get_store().add_element_user(CTTblBordersImpl.INSIDEV$14);
            return target;
        }
    }
    
    @Override
    public void unsetInsideV() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTblBordersImpl.INSIDEV$14, 0);
        }
    }
    
    static {
        TOP$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "top");
        START$2 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "start");
        LEFT$4 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "left");
        BOTTOM$6 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "bottom");
        END$8 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "end");
        RIGHT$10 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "right");
        INSIDEH$12 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "insideH");
        INSIDEV$14 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "insideV");
    }
}
