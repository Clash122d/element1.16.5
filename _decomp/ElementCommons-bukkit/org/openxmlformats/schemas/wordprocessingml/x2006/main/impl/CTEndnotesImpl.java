// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTFtnEdn;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTEndnotes;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTEndnotesImpl extends XmlComplexContentImpl implements CTEndnotes
{
    private static final long serialVersionUID = 1L;
    private static final QName ENDNOTE$0;
    
    public CTEndnotesImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTFtnEdn> getEndnoteList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class EndnoteList extends AbstractList<CTFtnEdn>
            {
                @Override
                public CTFtnEdn get(final int i) {
                    return CTEndnotesImpl.this.getEndnoteArray(i);
                }
                
                @Override
                public CTFtnEdn set(final int i, final CTFtnEdn o) {
                    final CTFtnEdn old = CTEndnotesImpl.this.getEndnoteArray(i);
                    CTEndnotesImpl.this.setEndnoteArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTFtnEdn o) {
                    CTEndnotesImpl.this.insertNewEndnote(i).set(o);
                }
                
                @Override
                public CTFtnEdn remove(final int i) {
                    final CTFtnEdn old = CTEndnotesImpl.this.getEndnoteArray(i);
                    CTEndnotesImpl.this.removeEndnote(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTEndnotesImpl.this.sizeOfEndnoteArray();
                }
            }
            return new EndnoteList();
        }
    }
    
    @Override
    public CTFtnEdn[] getEndnoteArray() {
        return this.getXmlObjectArray(CTEndnotesImpl.ENDNOTE$0, new CTFtnEdn[0]);
    }
    
    @Override
    public CTFtnEdn getEndnoteArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFtnEdn target = null;
            target = (CTFtnEdn)this.get_store().find_element_user(CTEndnotesImpl.ENDNOTE$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfEndnoteArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTEndnotesImpl.ENDNOTE$0);
        }
    }
    
    @Override
    public void setEndnoteArray(final CTFtnEdn[] endnoteArray) {
        this.check_orphaned();
        this.arraySetterHelper(endnoteArray, CTEndnotesImpl.ENDNOTE$0);
    }
    
    @Override
    public void setEndnoteArray(final int i, final CTFtnEdn endnote) {
        this.generatedSetterHelperImpl(endnote, CTEndnotesImpl.ENDNOTE$0, i, (short)2);
    }
    
    @Override
    public CTFtnEdn insertNewEndnote(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFtnEdn target = null;
            target = (CTFtnEdn)this.get_store().insert_element_user(CTEndnotesImpl.ENDNOTE$0, i);
            return target;
        }
    }
    
    @Override
    public CTFtnEdn addNewEndnote() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFtnEdn target = null;
            target = (CTFtnEdn)this.get_store().add_element_user(CTEndnotesImpl.ENDNOTE$0);
            return target;
        }
    }
    
    @Override
    public void removeEndnote(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTEndnotesImpl.ENDNOTE$0, i);
        }
    }
    
    static {
        ENDNOTE$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "endnote");
    }
}
