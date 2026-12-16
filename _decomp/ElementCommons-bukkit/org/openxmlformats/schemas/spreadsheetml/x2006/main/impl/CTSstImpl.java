// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTExtensionList;
import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTRst;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTSst;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTSstImpl extends XmlComplexContentImpl implements CTSst
{
    private static final long serialVersionUID = 1L;
    private static final QName SI$0;
    private static final QName EXTLST$2;
    private static final QName COUNT$4;
    private static final QName UNIQUECOUNT$6;
    
    public CTSstImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTRst> getSiList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class SiList extends AbstractList<CTRst>
            {
                @Override
                public CTRst get(final int i) {
                    return CTSstImpl.this.getSiArray(i);
                }
                
                @Override
                public CTRst set(final int i, final CTRst o) {
                    final CTRst old = CTSstImpl.this.getSiArray(i);
                    CTSstImpl.this.setSiArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTRst o) {
                    CTSstImpl.this.insertNewSi(i).set(o);
                }
                
                @Override
                public CTRst remove(final int i) {
                    final CTRst old = CTSstImpl.this.getSiArray(i);
                    CTSstImpl.this.removeSi(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSstImpl.this.sizeOfSiArray();
                }
            }
            return new SiList();
        }
    }
    
    @Override
    public CTRst[] getSiArray() {
        return this.getXmlObjectArray(CTSstImpl.SI$0, new CTRst[0]);
    }
    
    @Override
    public CTRst getSiArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRst target = null;
            target = (CTRst)this.get_store().find_element_user(CTSstImpl.SI$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfSiArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSstImpl.SI$0);
        }
    }
    
    @Override
    public void setSiArray(final CTRst[] siArray) {
        this.check_orphaned();
        this.arraySetterHelper(siArray, CTSstImpl.SI$0);
    }
    
    @Override
    public void setSiArray(final int i, final CTRst si) {
        this.generatedSetterHelperImpl(si, CTSstImpl.SI$0, i, (short)2);
    }
    
    @Override
    public CTRst insertNewSi(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRst target = null;
            target = (CTRst)this.get_store().insert_element_user(CTSstImpl.SI$0, i);
            return target;
        }
    }
    
    @Override
    public CTRst addNewSi() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRst target = null;
            target = (CTRst)this.get_store().add_element_user(CTSstImpl.SI$0);
            return target;
        }
    }
    
    @Override
    public void removeSi(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSstImpl.SI$0, i);
        }
    }
    
    @Override
    public CTExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().find_element_user(CTSstImpl.EXTLST$2, 0);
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
            return this.get_store().count_elements(CTSstImpl.EXTLST$2) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionList extLst) {
        this.generatedSetterHelperImpl((XmlObject)extLst, CTSstImpl.EXTLST$2, 0, (short)1);
    }
    
    @Override
    public CTExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().add_element_user(CTSstImpl.EXTLST$2);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSstImpl.EXTLST$2, 0);
        }
    }
    
    @Override
    public long getCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSstImpl.COUNT$4);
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
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTSstImpl.COUNT$4);
            return target;
        }
    }
    
    @Override
    public boolean isSetCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSstImpl.COUNT$4) != null;
        }
    }
    
    @Override
    public void setCount(final long count) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSstImpl.COUNT$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSstImpl.COUNT$4);
            }
            target.setLongValue(count);
        }
    }
    
    @Override
    public void xsetCount(final XmlUnsignedInt count) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTSstImpl.COUNT$4);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTSstImpl.COUNT$4);
            }
            target.set(count);
        }
    }
    
    @Override
    public void unsetCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSstImpl.COUNT$4);
        }
    }
    
    @Override
    public long getUniqueCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSstImpl.UNIQUECOUNT$6);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetUniqueCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTSstImpl.UNIQUECOUNT$6);
            return target;
        }
    }
    
    @Override
    public boolean isSetUniqueCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSstImpl.UNIQUECOUNT$6) != null;
        }
    }
    
    @Override
    public void setUniqueCount(final long uniqueCount) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSstImpl.UNIQUECOUNT$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSstImpl.UNIQUECOUNT$6);
            }
            target.setLongValue(uniqueCount);
        }
    }
    
    @Override
    public void xsetUniqueCount(final XmlUnsignedInt uniqueCount) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTSstImpl.UNIQUECOUNT$6);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTSstImpl.UNIQUECOUNT$6);
            }
            target.set(uniqueCount);
        }
    }
    
    @Override
    public void unsetUniqueCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSstImpl.UNIQUECOUNT$6);
        }
    }
    
    static {
        SI$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "si");
        EXTLST$2 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "extLst");
        COUNT$4 = new QName("", "count");
        UNIQUECOUNT$6 = new QName("", "uniqueCount");
    }
}
