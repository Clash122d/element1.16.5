// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTAttr;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTSmartTagPr;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTSmartTagPrImpl extends XmlComplexContentImpl implements CTSmartTagPr
{
    private static final long serialVersionUID = 1L;
    private static final QName ATTR$0;
    
    public CTSmartTagPrImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTAttr> getAttrList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class AttrList extends AbstractList<CTAttr>
            {
                @Override
                public CTAttr get(final int i) {
                    return CTSmartTagPrImpl.this.getAttrArray(i);
                }
                
                @Override
                public CTAttr set(final int i, final CTAttr o) {
                    final CTAttr old = CTSmartTagPrImpl.this.getAttrArray(i);
                    CTSmartTagPrImpl.this.setAttrArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTAttr o) {
                    CTSmartTagPrImpl.this.insertNewAttr(i).set((XmlObject)o);
                }
                
                @Override
                public CTAttr remove(final int i) {
                    final CTAttr old = CTSmartTagPrImpl.this.getAttrArray(i);
                    CTSmartTagPrImpl.this.removeAttr(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSmartTagPrImpl.this.sizeOfAttrArray();
                }
            }
            return new AttrList();
        }
    }
    
    @Override
    public CTAttr[] getAttrArray() {
        return this.getXmlObjectArray(CTSmartTagPrImpl.ATTR$0, new CTAttr[0]);
    }
    
    @Override
    public CTAttr getAttrArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAttr target = null;
            target = (CTAttr)this.get_store().find_element_user(CTSmartTagPrImpl.ATTR$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfAttrArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSmartTagPrImpl.ATTR$0);
        }
    }
    
    @Override
    public void setAttrArray(final CTAttr[] attrArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])attrArray, CTSmartTagPrImpl.ATTR$0);
    }
    
    @Override
    public void setAttrArray(final int i, final CTAttr attr) {
        this.generatedSetterHelperImpl((XmlObject)attr, CTSmartTagPrImpl.ATTR$0, i, (short)2);
    }
    
    @Override
    public CTAttr insertNewAttr(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAttr target = null;
            target = (CTAttr)this.get_store().insert_element_user(CTSmartTagPrImpl.ATTR$0, i);
            return target;
        }
    }
    
    @Override
    public CTAttr addNewAttr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAttr target = null;
            target = (CTAttr)this.get_store().add_element_user(CTSmartTagPrImpl.ATTR$0);
            return target;
        }
    }
    
    @Override
    public void removeAttr(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSmartTagPrImpl.ATTR$0, i);
        }
    }
    
    static {
        ATTR$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "attr");
    }
}
