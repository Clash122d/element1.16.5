// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTblWidth;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTblCellMar;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTTblCellMarImpl extends XmlComplexContentImpl implements CTTblCellMar
{
    private static final long serialVersionUID = 1L;
    private static final QName TOP$0;
    private static final QName START$2;
    private static final QName LEFT$4;
    private static final QName BOTTOM$6;
    private static final QName END$8;
    private static final QName RIGHT$10;
    
    public CTTblCellMarImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTTblWidth getTop() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTblWidth target = null;
            target = (CTTblWidth)this.get_store().find_element_user(CTTblCellMarImpl.TOP$0, 0);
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
            return this.get_store().count_elements(CTTblCellMarImpl.TOP$0) != 0;
        }
    }
    
    @Override
    public void setTop(final CTTblWidth top) {
        this.generatedSetterHelperImpl(top, CTTblCellMarImpl.TOP$0, 0, (short)1);
    }
    
    @Override
    public CTTblWidth addNewTop() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTblWidth target = null;
            target = (CTTblWidth)this.get_store().add_element_user(CTTblCellMarImpl.TOP$0);
            return target;
        }
    }
    
    @Override
    public void unsetTop() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTblCellMarImpl.TOP$0, 0);
        }
    }
    
    @Override
    public CTTblWidth getStart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTblWidth target = null;
            target = (CTTblWidth)this.get_store().find_element_user(CTTblCellMarImpl.START$2, 0);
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
            return this.get_store().count_elements(CTTblCellMarImpl.START$2) != 0;
        }
    }
    
    @Override
    public void setStart(final CTTblWidth start) {
        this.generatedSetterHelperImpl(start, CTTblCellMarImpl.START$2, 0, (short)1);
    }
    
    @Override
    public CTTblWidth addNewStart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTblWidth target = null;
            target = (CTTblWidth)this.get_store().add_element_user(CTTblCellMarImpl.START$2);
            return target;
        }
    }
    
    @Override
    public void unsetStart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTblCellMarImpl.START$2, 0);
        }
    }
    
    @Override
    public CTTblWidth getLeft() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTblWidth target = null;
            target = (CTTblWidth)this.get_store().find_element_user(CTTblCellMarImpl.LEFT$4, 0);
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
            return this.get_store().count_elements(CTTblCellMarImpl.LEFT$4) != 0;
        }
    }
    
    @Override
    public void setLeft(final CTTblWidth left) {
        this.generatedSetterHelperImpl(left, CTTblCellMarImpl.LEFT$4, 0, (short)1);
    }
    
    @Override
    public CTTblWidth addNewLeft() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTblWidth target = null;
            target = (CTTblWidth)this.get_store().add_element_user(CTTblCellMarImpl.LEFT$4);
            return target;
        }
    }
    
    @Override
    public void unsetLeft() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTblCellMarImpl.LEFT$4, 0);
        }
    }
    
    @Override
    public CTTblWidth getBottom() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTblWidth target = null;
            target = (CTTblWidth)this.get_store().find_element_user(CTTblCellMarImpl.BOTTOM$6, 0);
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
            return this.get_store().count_elements(CTTblCellMarImpl.BOTTOM$6) != 0;
        }
    }
    
    @Override
    public void setBottom(final CTTblWidth bottom) {
        this.generatedSetterHelperImpl(bottom, CTTblCellMarImpl.BOTTOM$6, 0, (short)1);
    }
    
    @Override
    public CTTblWidth addNewBottom() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTblWidth target = null;
            target = (CTTblWidth)this.get_store().add_element_user(CTTblCellMarImpl.BOTTOM$6);
            return target;
        }
    }
    
    @Override
    public void unsetBottom() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTblCellMarImpl.BOTTOM$6, 0);
        }
    }
    
    @Override
    public CTTblWidth getEnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTblWidth target = null;
            target = (CTTblWidth)this.get_store().find_element_user(CTTblCellMarImpl.END$8, 0);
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
            return this.get_store().count_elements(CTTblCellMarImpl.END$8) != 0;
        }
    }
    
    @Override
    public void setEnd(final CTTblWidth end) {
        this.generatedSetterHelperImpl(end, CTTblCellMarImpl.END$8, 0, (short)1);
    }
    
    @Override
    public CTTblWidth addNewEnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTblWidth target = null;
            target = (CTTblWidth)this.get_store().add_element_user(CTTblCellMarImpl.END$8);
            return target;
        }
    }
    
    @Override
    public void unsetEnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTblCellMarImpl.END$8, 0);
        }
    }
    
    @Override
    public CTTblWidth getRight() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTblWidth target = null;
            target = (CTTblWidth)this.get_store().find_element_user(CTTblCellMarImpl.RIGHT$10, 0);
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
            return this.get_store().count_elements(CTTblCellMarImpl.RIGHT$10) != 0;
        }
    }
    
    @Override
    public void setRight(final CTTblWidth right) {
        this.generatedSetterHelperImpl(right, CTTblCellMarImpl.RIGHT$10, 0, (short)1);
    }
    
    @Override
    public CTTblWidth addNewRight() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTblWidth target = null;
            target = (CTTblWidth)this.get_store().add_element_user(CTTblCellMarImpl.RIGHT$10);
            return target;
        }
    }
    
    @Override
    public void unsetRight() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTblCellMarImpl.RIGHT$10, 0);
        }
    }
    
    static {
        TOP$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "top");
        START$2 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "start");
        LEFT$4 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "left");
        BOTTOM$6 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "bottom");
        END$8 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "end");
        RIGHT$10 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "right");
    }
}
