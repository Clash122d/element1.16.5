// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTMRUColors;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTIndexedColors;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTColors;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTColorsImpl extends XmlComplexContentImpl implements CTColors
{
    private static final long serialVersionUID = 1L;
    private static final QName INDEXEDCOLORS$0;
    private static final QName MRUCOLORS$2;
    
    public CTColorsImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTIndexedColors getIndexedColors() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTIndexedColors target = null;
            target = (CTIndexedColors)this.get_store().find_element_user(CTColorsImpl.INDEXEDCOLORS$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetIndexedColors() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTColorsImpl.INDEXEDCOLORS$0) != 0;
        }
    }
    
    @Override
    public void setIndexedColors(final CTIndexedColors indexedColors) {
        this.generatedSetterHelperImpl(indexedColors, CTColorsImpl.INDEXEDCOLORS$0, 0, (short)1);
    }
    
    @Override
    public CTIndexedColors addNewIndexedColors() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTIndexedColors target = null;
            target = (CTIndexedColors)this.get_store().add_element_user(CTColorsImpl.INDEXEDCOLORS$0);
            return target;
        }
    }
    
    @Override
    public void unsetIndexedColors() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTColorsImpl.INDEXEDCOLORS$0, 0);
        }
    }
    
    @Override
    public CTMRUColors getMruColors() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMRUColors target = null;
            target = (CTMRUColors)this.get_store().find_element_user(CTColorsImpl.MRUCOLORS$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetMruColors() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTColorsImpl.MRUCOLORS$2) != 0;
        }
    }
    
    @Override
    public void setMruColors(final CTMRUColors mruColors) {
        this.generatedSetterHelperImpl((XmlObject)mruColors, CTColorsImpl.MRUCOLORS$2, 0, (short)1);
    }
    
    @Override
    public CTMRUColors addNewMruColors() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMRUColors target = null;
            target = (CTMRUColors)this.get_store().add_element_user(CTColorsImpl.MRUCOLORS$2);
            return target;
        }
    }
    
    @Override
    public void unsetMruColors() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTColorsImpl.MRUCOLORS$2, 0);
        }
    }
    
    static {
        INDEXEDCOLORS$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "indexedColors");
        MRUCOLORS$2 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "mruColors");
    }
}
