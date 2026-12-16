// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextTabStop;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextTabStopList;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTTextTabStopListImpl extends XmlComplexContentImpl implements CTTextTabStopList
{
    private static final long serialVersionUID = 1L;
    private static final QName TAB$0;
    
    public CTTextTabStopListImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTTextTabStop> getTabList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class TabList extends AbstractList<CTTextTabStop>
            {
                @Override
                public CTTextTabStop get(final int i) {
                    return CTTextTabStopListImpl.this.getTabArray(i);
                }
                
                @Override
                public CTTextTabStop set(final int i, final CTTextTabStop o) {
                    final CTTextTabStop old = CTTextTabStopListImpl.this.getTabArray(i);
                    CTTextTabStopListImpl.this.setTabArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTTextTabStop o) {
                    CTTextTabStopListImpl.this.insertNewTab(i).set(o);
                }
                
                @Override
                public CTTextTabStop remove(final int i) {
                    final CTTextTabStop old = CTTextTabStopListImpl.this.getTabArray(i);
                    CTTextTabStopListImpl.this.removeTab(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTTextTabStopListImpl.this.sizeOfTabArray();
                }
            }
            return new TabList();
        }
    }
    
    @Override
    public CTTextTabStop[] getTabArray() {
        return this.getXmlObjectArray(CTTextTabStopListImpl.TAB$0, new CTTextTabStop[0]);
    }
    
    @Override
    public CTTextTabStop getTabArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextTabStop target = null;
            target = (CTTextTabStop)this.get_store().find_element_user(CTTextTabStopListImpl.TAB$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfTabArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTextTabStopListImpl.TAB$0);
        }
    }
    
    @Override
    public void setTabArray(final CTTextTabStop[] tabArray) {
        this.check_orphaned();
        this.arraySetterHelper(tabArray, CTTextTabStopListImpl.TAB$0);
    }
    
    @Override
    public void setTabArray(final int i, final CTTextTabStop tab) {
        this.generatedSetterHelperImpl(tab, CTTextTabStopListImpl.TAB$0, i, (short)2);
    }
    
    @Override
    public CTTextTabStop insertNewTab(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextTabStop target = null;
            target = (CTTextTabStop)this.get_store().insert_element_user(CTTextTabStopListImpl.TAB$0, i);
            return target;
        }
    }
    
    @Override
    public CTTextTabStop addNewTab() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextTabStop target = null;
            target = (CTTextTabStop)this.get_store().add_element_user(CTTextTabStopListImpl.TAB$0);
            return target;
        }
    }
    
    @Override
    public void removeTab(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTextTabStopListImpl.TAB$0, i);
        }
    }
    
    static {
        TAB$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "tab");
    }
}
