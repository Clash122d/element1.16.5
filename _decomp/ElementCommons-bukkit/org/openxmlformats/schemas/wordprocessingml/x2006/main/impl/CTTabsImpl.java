// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTabStop;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTabs;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTTabsImpl extends XmlComplexContentImpl implements CTTabs
{
    private static final long serialVersionUID = 1L;
    private static final QName TAB$0;
    
    public CTTabsImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTTabStop> getTabList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class TabList extends AbstractList<CTTabStop>
            {
                @Override
                public CTTabStop get(final int i) {
                    return CTTabsImpl.this.getTabArray(i);
                }
                
                @Override
                public CTTabStop set(final int i, final CTTabStop o) {
                    final CTTabStop old = CTTabsImpl.this.getTabArray(i);
                    CTTabsImpl.this.setTabArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTTabStop o) {
                    CTTabsImpl.this.insertNewTab(i).set(o);
                }
                
                @Override
                public CTTabStop remove(final int i) {
                    final CTTabStop old = CTTabsImpl.this.getTabArray(i);
                    CTTabsImpl.this.removeTab(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTTabsImpl.this.sizeOfTabArray();
                }
            }
            return new TabList();
        }
    }
    
    @Override
    public CTTabStop[] getTabArray() {
        return this.getXmlObjectArray(CTTabsImpl.TAB$0, new CTTabStop[0]);
    }
    
    @Override
    public CTTabStop getTabArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTabStop target = null;
            target = (CTTabStop)this.get_store().find_element_user(CTTabsImpl.TAB$0, i);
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
            return this.get_store().count_elements(CTTabsImpl.TAB$0);
        }
    }
    
    @Override
    public void setTabArray(final CTTabStop[] tabArray) {
        this.check_orphaned();
        this.arraySetterHelper(tabArray, CTTabsImpl.TAB$0);
    }
    
    @Override
    public void setTabArray(final int i, final CTTabStop tab) {
        this.generatedSetterHelperImpl(tab, CTTabsImpl.TAB$0, i, (short)2);
    }
    
    @Override
    public CTTabStop insertNewTab(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTabStop target = null;
            target = (CTTabStop)this.get_store().insert_element_user(CTTabsImpl.TAB$0, i);
            return target;
        }
    }
    
    @Override
    public CTTabStop addNewTab() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTabStop target = null;
            target = (CTTabStop)this.get_store().add_element_user(CTTabsImpl.TAB$0);
            return target;
        }
    }
    
    @Override
    public void removeTab(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTabsImpl.TAB$0, i);
        }
    }
    
    static {
        TAB$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "tab");
    }
}
