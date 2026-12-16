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
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTFootnotes;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTFootnotesImpl extends XmlComplexContentImpl implements CTFootnotes
{
    private static final long serialVersionUID = 1L;
    private static final QName FOOTNOTE$0;
    
    public CTFootnotesImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTFtnEdn> getFootnoteList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class FootnoteList extends AbstractList<CTFtnEdn>
            {
                @Override
                public CTFtnEdn get(final int i) {
                    return CTFootnotesImpl.this.getFootnoteArray(i);
                }
                
                @Override
                public CTFtnEdn set(final int i, final CTFtnEdn o) {
                    final CTFtnEdn old = CTFootnotesImpl.this.getFootnoteArray(i);
                    CTFootnotesImpl.this.setFootnoteArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTFtnEdn o) {
                    CTFootnotesImpl.this.insertNewFootnote(i).set(o);
                }
                
                @Override
                public CTFtnEdn remove(final int i) {
                    final CTFtnEdn old = CTFootnotesImpl.this.getFootnoteArray(i);
                    CTFootnotesImpl.this.removeFootnote(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTFootnotesImpl.this.sizeOfFootnoteArray();
                }
            }
            return new FootnoteList();
        }
    }
    
    @Override
    public CTFtnEdn[] getFootnoteArray() {
        return this.getXmlObjectArray(CTFootnotesImpl.FOOTNOTE$0, new CTFtnEdn[0]);
    }
    
    @Override
    public CTFtnEdn getFootnoteArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFtnEdn target = null;
            target = (CTFtnEdn)this.get_store().find_element_user(CTFootnotesImpl.FOOTNOTE$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfFootnoteArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTFootnotesImpl.FOOTNOTE$0);
        }
    }
    
    @Override
    public void setFootnoteArray(final CTFtnEdn[] footnoteArray) {
        this.check_orphaned();
        this.arraySetterHelper(footnoteArray, CTFootnotesImpl.FOOTNOTE$0);
    }
    
    @Override
    public void setFootnoteArray(final int i, final CTFtnEdn footnote) {
        this.generatedSetterHelperImpl(footnote, CTFootnotesImpl.FOOTNOTE$0, i, (short)2);
    }
    
    @Override
    public CTFtnEdn insertNewFootnote(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFtnEdn target = null;
            target = (CTFtnEdn)this.get_store().insert_element_user(CTFootnotesImpl.FOOTNOTE$0, i);
            return target;
        }
    }
    
    @Override
    public CTFtnEdn addNewFootnote() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFtnEdn target = null;
            target = (CTFtnEdn)this.get_store().add_element_user(CTFootnotesImpl.FOOTNOTE$0);
            return target;
        }
    }
    
    @Override
    public void removeFootnote(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTFootnotesImpl.FOOTNOTE$0, i);
        }
    }
    
    static {
        FOOTNOTE$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "footnote");
    }
}
