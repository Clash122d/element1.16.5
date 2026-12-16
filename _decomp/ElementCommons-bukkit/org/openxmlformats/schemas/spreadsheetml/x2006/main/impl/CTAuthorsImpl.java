// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STXstring;
import org.apache.xmlbeans.SimpleValue;
import java.util.AbstractList;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTAuthors;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTAuthorsImpl extends XmlComplexContentImpl implements CTAuthors
{
    private static final long serialVersionUID = 1L;
    private static final QName AUTHOR$0;
    
    public CTAuthorsImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<String> getAuthorList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class AuthorList extends AbstractList<String>
            {
                @Override
                public String get(final int i) {
                    return CTAuthorsImpl.this.getAuthorArray(i);
                }
                
                @Override
                public String set(final int i, final String o) {
                    final String old = CTAuthorsImpl.this.getAuthorArray(i);
                    CTAuthorsImpl.this.setAuthorArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final String o) {
                    CTAuthorsImpl.this.insertAuthor(i, o);
                }
                
                @Override
                public String remove(final int i) {
                    final String old = CTAuthorsImpl.this.getAuthorArray(i);
                    CTAuthorsImpl.this.removeAuthor(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTAuthorsImpl.this.sizeOfAuthorArray();
                }
            }
            return new AuthorList();
        }
    }
    
    @Override
    public String[] getAuthorArray() {
        return this.getObjectArray(CTAuthorsImpl.AUTHOR$0, SimpleValue::getStringValue, String[]::new);
    }
    
    @Override
    public String getAuthorArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTAuthorsImpl.AUTHOR$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public List<STXstring> xgetAuthorList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class AuthorList extends AbstractList<STXstring>
            {
                @Override
                public STXstring get(final int i) {
                    return CTAuthorsImpl.this.xgetAuthorArray(i);
                }
                
                @Override
                public STXstring set(final int i, final STXstring o) {
                    final STXstring old = CTAuthorsImpl.this.xgetAuthorArray(i);
                    CTAuthorsImpl.this.xsetAuthorArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final STXstring o) {
                    CTAuthorsImpl.this.insertNewAuthor(i).set(o);
                }
                
                @Override
                public STXstring remove(final int i) {
                    final STXstring old = CTAuthorsImpl.this.xgetAuthorArray(i);
                    CTAuthorsImpl.this.removeAuthor(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTAuthorsImpl.this.sizeOfAuthorArray();
                }
            }
            return new AuthorList();
        }
    }
    
    @Override
    public STXstring[] xgetAuthorArray() {
        return this.xgetArray(CTAuthorsImpl.AUTHOR$0, STXstring[]::new);
    }
    
    @Override
    public STXstring xgetAuthorArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_element_user(CTAuthorsImpl.AUTHOR$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfAuthorArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTAuthorsImpl.AUTHOR$0);
        }
    }
    
    @Override
    public void setAuthorArray(final String[] authorArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(authorArray, CTAuthorsImpl.AUTHOR$0);
        }
    }
    
    @Override
    public void setAuthorArray(final int i, final String author) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTAuthorsImpl.AUTHOR$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(author);
        }
    }
    
    @Override
    public void xsetAuthorArray(final STXstring[] authorArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(authorArray, CTAuthorsImpl.AUTHOR$0);
        }
    }
    
    @Override
    public void xsetAuthorArray(final int i, final STXstring author) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_element_user(CTAuthorsImpl.AUTHOR$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(author);
        }
    }
    
    @Override
    public void insertAuthor(final int i, final String author) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTAuthorsImpl.AUTHOR$0, i);
            target.setStringValue(author);
        }
    }
    
    @Override
    public void addAuthor(final String author) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTAuthorsImpl.AUTHOR$0);
            target.setStringValue(author);
        }
    }
    
    @Override
    public STXstring insertNewAuthor(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().insert_element_user(CTAuthorsImpl.AUTHOR$0, i);
            return target;
        }
    }
    
    @Override
    public STXstring addNewAuthor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().add_element_user(CTAuthorsImpl.AUTHOR$0);
            return target;
        }
    }
    
    @Override
    public void removeAuthor(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTAuthorsImpl.AUTHOR$0, i);
        }
    }
    
    static {
        AUTHOR$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "author");
    }
}
