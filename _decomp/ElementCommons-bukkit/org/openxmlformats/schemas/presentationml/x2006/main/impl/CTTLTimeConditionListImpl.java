// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.presentationml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.presentationml.x2006.main.CTTLTimeCondition;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.presentationml.x2006.main.CTTLTimeConditionList;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTTLTimeConditionListImpl extends XmlComplexContentImpl implements CTTLTimeConditionList
{
    private static final long serialVersionUID = 1L;
    private static final QName COND$0;
    
    public CTTLTimeConditionListImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTTLTimeCondition> getCondList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class CondList extends AbstractList<CTTLTimeCondition>
            {
                @Override
                public CTTLTimeCondition get(final int i) {
                    return CTTLTimeConditionListImpl.this.getCondArray(i);
                }
                
                @Override
                public CTTLTimeCondition set(final int i, final CTTLTimeCondition o) {
                    final CTTLTimeCondition old = CTTLTimeConditionListImpl.this.getCondArray(i);
                    CTTLTimeConditionListImpl.this.setCondArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTTLTimeCondition o) {
                    CTTLTimeConditionListImpl.this.insertNewCond(i).set(o);
                }
                
                @Override
                public CTTLTimeCondition remove(final int i) {
                    final CTTLTimeCondition old = CTTLTimeConditionListImpl.this.getCondArray(i);
                    CTTLTimeConditionListImpl.this.removeCond(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTTLTimeConditionListImpl.this.sizeOfCondArray();
                }
            }
            return new CondList();
        }
    }
    
    @Override
    public CTTLTimeCondition[] getCondArray() {
        return this.getXmlObjectArray(CTTLTimeConditionListImpl.COND$0, new CTTLTimeCondition[0]);
    }
    
    @Override
    public CTTLTimeCondition getCondArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTLTimeCondition target = null;
            target = (CTTLTimeCondition)this.get_store().find_element_user(CTTLTimeConditionListImpl.COND$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfCondArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTLTimeConditionListImpl.COND$0);
        }
    }
    
    @Override
    public void setCondArray(final CTTLTimeCondition[] condArray) {
        this.check_orphaned();
        this.arraySetterHelper(condArray, CTTLTimeConditionListImpl.COND$0);
    }
    
    @Override
    public void setCondArray(final int i, final CTTLTimeCondition cond) {
        this.generatedSetterHelperImpl(cond, CTTLTimeConditionListImpl.COND$0, i, (short)2);
    }
    
    @Override
    public CTTLTimeCondition insertNewCond(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTLTimeCondition target = null;
            target = (CTTLTimeCondition)this.get_store().insert_element_user(CTTLTimeConditionListImpl.COND$0, i);
            return target;
        }
    }
    
    @Override
    public CTTLTimeCondition addNewCond() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTLTimeCondition target = null;
            target = (CTTLTimeCondition)this.get_store().add_element_user(CTTLTimeConditionListImpl.COND$0);
            return target;
        }
    }
    
    @Override
    public void removeCond(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTLTimeConditionListImpl.COND$0, i);
        }
    }
    
    static {
        COND$0 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "cond");
    }
}
