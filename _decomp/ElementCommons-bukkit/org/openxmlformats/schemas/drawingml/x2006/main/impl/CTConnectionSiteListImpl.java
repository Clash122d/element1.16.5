// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.drawingml.x2006.main.CTConnectionSite;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTConnectionSiteList;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTConnectionSiteListImpl extends XmlComplexContentImpl implements CTConnectionSiteList
{
    private static final long serialVersionUID = 1L;
    private static final QName CXN$0;
    
    public CTConnectionSiteListImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTConnectionSite> getCxnList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class CxnList extends AbstractList<CTConnectionSite>
            {
                @Override
                public CTConnectionSite get(final int i) {
                    return CTConnectionSiteListImpl.this.getCxnArray(i);
                }
                
                @Override
                public CTConnectionSite set(final int i, final CTConnectionSite o) {
                    final CTConnectionSite old = CTConnectionSiteListImpl.this.getCxnArray(i);
                    CTConnectionSiteListImpl.this.setCxnArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTConnectionSite o) {
                    CTConnectionSiteListImpl.this.insertNewCxn(i).set(o);
                }
                
                @Override
                public CTConnectionSite remove(final int i) {
                    final CTConnectionSite old = CTConnectionSiteListImpl.this.getCxnArray(i);
                    CTConnectionSiteListImpl.this.removeCxn(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTConnectionSiteListImpl.this.sizeOfCxnArray();
                }
            }
            return new CxnList();
        }
    }
    
    @Override
    public CTConnectionSite[] getCxnArray() {
        return this.getXmlObjectArray(CTConnectionSiteListImpl.CXN$0, new CTConnectionSite[0]);
    }
    
    @Override
    public CTConnectionSite getCxnArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTConnectionSite target = null;
            target = (CTConnectionSite)this.get_store().find_element_user(CTConnectionSiteListImpl.CXN$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfCxnArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTConnectionSiteListImpl.CXN$0);
        }
    }
    
    @Override
    public void setCxnArray(final CTConnectionSite[] cxnArray) {
        this.check_orphaned();
        this.arraySetterHelper(cxnArray, CTConnectionSiteListImpl.CXN$0);
    }
    
    @Override
    public void setCxnArray(final int i, final CTConnectionSite cxn) {
        this.generatedSetterHelperImpl(cxn, CTConnectionSiteListImpl.CXN$0, i, (short)2);
    }
    
    @Override
    public CTConnectionSite insertNewCxn(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTConnectionSite target = null;
            target = (CTConnectionSite)this.get_store().insert_element_user(CTConnectionSiteListImpl.CXN$0, i);
            return target;
        }
    }
    
    @Override
    public CTConnectionSite addNewCxn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTConnectionSite target = null;
            target = (CTConnectionSite)this.get_store().add_element_user(CTConnectionSiteListImpl.CXN$0);
            return target;
        }
    }
    
    @Override
    public void removeCxn(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTConnectionSiteListImpl.CXN$0, i);
        }
    }
    
    static {
        CXN$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "cxn");
    }
}
