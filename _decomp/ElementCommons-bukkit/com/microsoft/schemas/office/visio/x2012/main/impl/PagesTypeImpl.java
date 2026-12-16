// 
// Decompiled by Procyon v0.6.0
// 

package com.microsoft.schemas.office.visio.x2012.main.impl;

import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import com.microsoft.schemas.office.visio.x2012.main.PageType;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import com.microsoft.schemas.office.visio.x2012.main.PagesType;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class PagesTypeImpl extends XmlComplexContentImpl implements PagesType
{
    private static final long serialVersionUID = 1L;
    private static final QName PAGE$0;
    
    public PagesTypeImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<PageType> getPageList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class PageList extends AbstractList<PageType>
            {
                @Override
                public PageType get(final int i) {
                    return PagesTypeImpl.this.getPageArray(i);
                }
                
                @Override
                public PageType set(final int i, final PageType o) {
                    final PageType old = PagesTypeImpl.this.getPageArray(i);
                    PagesTypeImpl.this.setPageArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final PageType o) {
                    PagesTypeImpl.this.insertNewPage(i).set(o);
                }
                
                @Override
                public PageType remove(final int i) {
                    final PageType old = PagesTypeImpl.this.getPageArray(i);
                    PagesTypeImpl.this.removePage(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return PagesTypeImpl.this.sizeOfPageArray();
                }
            }
            return new PageList();
        }
    }
    
    @Override
    public PageType[] getPageArray() {
        return this.getXmlObjectArray(PagesTypeImpl.PAGE$0, new PageType[0]);
    }
    
    @Override
    public PageType getPageArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            PageType target = null;
            target = (PageType)this.get_store().find_element_user(PagesTypeImpl.PAGE$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfPageArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(PagesTypeImpl.PAGE$0);
        }
    }
    
    @Override
    public void setPageArray(final PageType[] pageArray) {
        this.check_orphaned();
        this.arraySetterHelper(pageArray, PagesTypeImpl.PAGE$0);
    }
    
    @Override
    public void setPageArray(final int i, final PageType page) {
        this.generatedSetterHelperImpl(page, PagesTypeImpl.PAGE$0, i, (short)2);
    }
    
    @Override
    public PageType insertNewPage(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            PageType target = null;
            target = (PageType)this.get_store().insert_element_user(PagesTypeImpl.PAGE$0, i);
            return target;
        }
    }
    
    @Override
    public PageType addNewPage() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            PageType target = null;
            target = (PageType)this.get_store().add_element_user(PagesTypeImpl.PAGE$0);
            return target;
        }
    }
    
    @Override
    public void removePage(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(PagesTypeImpl.PAGE$0, i);
        }
    }
    
    static {
        PAGE$0 = new QName("http://schemas.microsoft.com/office/visio/2012/main", "Page");
    }
}
