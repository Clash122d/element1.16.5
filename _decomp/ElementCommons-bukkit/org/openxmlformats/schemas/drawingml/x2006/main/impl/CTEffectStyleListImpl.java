// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.drawingml.x2006.main.CTEffectStyleItem;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTEffectStyleList;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTEffectStyleListImpl extends XmlComplexContentImpl implements CTEffectStyleList
{
    private static final long serialVersionUID = 1L;
    private static final QName EFFECTSTYLE$0;
    
    public CTEffectStyleListImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTEffectStyleItem> getEffectStyleList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class EffectStyleList extends AbstractList<CTEffectStyleItem>
            {
                @Override
                public CTEffectStyleItem get(final int i) {
                    return CTEffectStyleListImpl.this.getEffectStyleArray(i);
                }
                
                @Override
                public CTEffectStyleItem set(final int i, final CTEffectStyleItem o) {
                    final CTEffectStyleItem old = CTEffectStyleListImpl.this.getEffectStyleArray(i);
                    CTEffectStyleListImpl.this.setEffectStyleArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTEffectStyleItem o) {
                    CTEffectStyleListImpl.this.insertNewEffectStyle(i).set(o);
                }
                
                @Override
                public CTEffectStyleItem remove(final int i) {
                    final CTEffectStyleItem old = CTEffectStyleListImpl.this.getEffectStyleArray(i);
                    CTEffectStyleListImpl.this.removeEffectStyle(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTEffectStyleListImpl.this.sizeOfEffectStyleArray();
                }
            }
            return new EffectStyleList();
        }
    }
    
    @Override
    public CTEffectStyleItem[] getEffectStyleArray() {
        return this.getXmlObjectArray(CTEffectStyleListImpl.EFFECTSTYLE$0, new CTEffectStyleItem[0]);
    }
    
    @Override
    public CTEffectStyleItem getEffectStyleArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEffectStyleItem target = null;
            target = (CTEffectStyleItem)this.get_store().find_element_user(CTEffectStyleListImpl.EFFECTSTYLE$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfEffectStyleArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTEffectStyleListImpl.EFFECTSTYLE$0);
        }
    }
    
    @Override
    public void setEffectStyleArray(final CTEffectStyleItem[] effectStyleArray) {
        this.check_orphaned();
        this.arraySetterHelper(effectStyleArray, CTEffectStyleListImpl.EFFECTSTYLE$0);
    }
    
    @Override
    public void setEffectStyleArray(final int i, final CTEffectStyleItem effectStyle) {
        this.generatedSetterHelperImpl(effectStyle, CTEffectStyleListImpl.EFFECTSTYLE$0, i, (short)2);
    }
    
    @Override
    public CTEffectStyleItem insertNewEffectStyle(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEffectStyleItem target = null;
            target = (CTEffectStyleItem)this.get_store().insert_element_user(CTEffectStyleListImpl.EFFECTSTYLE$0, i);
            return target;
        }
    }
    
    @Override
    public CTEffectStyleItem addNewEffectStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEffectStyleItem target = null;
            target = (CTEffectStyleItem)this.get_store().add_element_user(CTEffectStyleListImpl.EFFECTSTYLE$0);
            return target;
        }
    }
    
    @Override
    public void removeEffectStyle(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTEffectStyleListImpl.EFFECTSTYLE$0, i);
        }
    }
    
    static {
        EFFECTSTYLE$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "effectStyle");
    }
}
