// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTNumFmt;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTNumFmts;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTNumFmtsImpl extends XmlComplexContentImpl implements CTNumFmts
{
    private static final long serialVersionUID = 1L;
    private static final QName NUMFMT$0;
    private static final QName COUNT$2;
    
    public CTNumFmtsImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTNumFmt> getNumFmtList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class NumFmtList extends AbstractList<CTNumFmt>
            {
                @Override
                public CTNumFmt get(final int i) {
                    return CTNumFmtsImpl.this.getNumFmtArray(i);
                }
                
                @Override
                public CTNumFmt set(final int i, final CTNumFmt o) {
                    final CTNumFmt old = CTNumFmtsImpl.this.getNumFmtArray(i);
                    CTNumFmtsImpl.this.setNumFmtArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTNumFmt o) {
                    CTNumFmtsImpl.this.insertNewNumFmt(i).set(o);
                }
                
                @Override
                public CTNumFmt remove(final int i) {
                    final CTNumFmt old = CTNumFmtsImpl.this.getNumFmtArray(i);
                    CTNumFmtsImpl.this.removeNumFmt(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTNumFmtsImpl.this.sizeOfNumFmtArray();
                }
            }
            return new NumFmtList();
        }
    }
    
    @Override
    public CTNumFmt[] getNumFmtArray() {
        return this.getXmlObjectArray(CTNumFmtsImpl.NUMFMT$0, new CTNumFmt[0]);
    }
    
    @Override
    public CTNumFmt getNumFmtArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNumFmt target = null;
            target = (CTNumFmt)this.get_store().find_element_user(CTNumFmtsImpl.NUMFMT$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfNumFmtArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTNumFmtsImpl.NUMFMT$0);
        }
    }
    
    @Override
    public void setNumFmtArray(final CTNumFmt[] numFmtArray) {
        this.check_orphaned();
        this.arraySetterHelper(numFmtArray, CTNumFmtsImpl.NUMFMT$0);
    }
    
    @Override
    public void setNumFmtArray(final int i, final CTNumFmt numFmt) {
        this.generatedSetterHelperImpl(numFmt, CTNumFmtsImpl.NUMFMT$0, i, (short)2);
    }
    
    @Override
    public CTNumFmt insertNewNumFmt(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNumFmt target = null;
            target = (CTNumFmt)this.get_store().insert_element_user(CTNumFmtsImpl.NUMFMT$0, i);
            return target;
        }
    }
    
    @Override
    public CTNumFmt addNewNumFmt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNumFmt target = null;
            target = (CTNumFmt)this.get_store().add_element_user(CTNumFmtsImpl.NUMFMT$0);
            return target;
        }
    }
    
    @Override
    public void removeNumFmt(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTNumFmtsImpl.NUMFMT$0, i);
        }
    }
    
    @Override
    public long getCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTNumFmtsImpl.COUNT$2);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTNumFmtsImpl.COUNT$2);
            return target;
        }
    }
    
    @Override
    public boolean isSetCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTNumFmtsImpl.COUNT$2) != null;
        }
    }
    
    @Override
    public void setCount(final long count) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTNumFmtsImpl.COUNT$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTNumFmtsImpl.COUNT$2);
            }
            target.setLongValue(count);
        }
    }
    
    @Override
    public void xsetCount(final XmlUnsignedInt count) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTNumFmtsImpl.COUNT$2);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTNumFmtsImpl.COUNT$2);
            }
            target.set(count);
        }
    }
    
    @Override
    public void unsetCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTNumFmtsImpl.COUNT$2);
        }
    }
    
    static {
        NUMFMT$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "numFmt");
        COUNT$2 = new QName("", "count");
    }
}
