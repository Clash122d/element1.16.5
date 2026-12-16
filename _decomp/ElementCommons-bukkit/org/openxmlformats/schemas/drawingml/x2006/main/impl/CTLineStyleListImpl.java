// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.drawingml.x2006.main.CTLineProperties;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTLineStyleList;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTLineStyleListImpl extends XmlComplexContentImpl implements CTLineStyleList
{
    private static final long serialVersionUID = 1L;
    private static final QName LN$0;
    
    public CTLineStyleListImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTLineProperties> getLnList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class LnList extends AbstractList<CTLineProperties>
            {
                @Override
                public CTLineProperties get(final int i) {
                    return CTLineStyleListImpl.this.getLnArray(i);
                }
                
                @Override
                public CTLineProperties set(final int i, final CTLineProperties o) {
                    final CTLineProperties old = CTLineStyleListImpl.this.getLnArray(i);
                    CTLineStyleListImpl.this.setLnArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTLineProperties o) {
                    CTLineStyleListImpl.this.insertNewLn(i).set(o);
                }
                
                @Override
                public CTLineProperties remove(final int i) {
                    final CTLineProperties old = CTLineStyleListImpl.this.getLnArray(i);
                    CTLineStyleListImpl.this.removeLn(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTLineStyleListImpl.this.sizeOfLnArray();
                }
            }
            return new LnList();
        }
    }
    
    @Override
    public CTLineProperties[] getLnArray() {
        return this.getXmlObjectArray(CTLineStyleListImpl.LN$0, new CTLineProperties[0]);
    }
    
    @Override
    public CTLineProperties getLnArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLineProperties target = null;
            target = (CTLineProperties)this.get_store().find_element_user(CTLineStyleListImpl.LN$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfLnArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTLineStyleListImpl.LN$0);
        }
    }
    
    @Override
    public void setLnArray(final CTLineProperties[] lnArray) {
        this.check_orphaned();
        this.arraySetterHelper(lnArray, CTLineStyleListImpl.LN$0);
    }
    
    @Override
    public void setLnArray(final int i, final CTLineProperties ln) {
        this.generatedSetterHelperImpl(ln, CTLineStyleListImpl.LN$0, i, (short)2);
    }
    
    @Override
    public CTLineProperties insertNewLn(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLineProperties target = null;
            target = (CTLineProperties)this.get_store().insert_element_user(CTLineStyleListImpl.LN$0, i);
            return target;
        }
    }
    
    @Override
    public CTLineProperties addNewLn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLineProperties target = null;
            target = (CTLineProperties)this.get_store().add_element_user(CTLineStyleListImpl.LN$0);
            return target;
        }
    }
    
    @Override
    public void removeLn(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTLineStyleListImpl.LN$0, i);
        }
    }
    
    static {
        LN$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "ln");
    }
}
