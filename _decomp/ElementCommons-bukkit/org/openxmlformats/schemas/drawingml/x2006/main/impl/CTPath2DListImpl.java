// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPath2D;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPath2DList;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTPath2DListImpl extends XmlComplexContentImpl implements CTPath2DList
{
    private static final long serialVersionUID = 1L;
    private static final QName PATH$0;
    
    public CTPath2DListImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTPath2D> getPathList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class PathList extends AbstractList<CTPath2D>
            {
                @Override
                public CTPath2D get(final int i) {
                    return CTPath2DListImpl.this.getPathArray(i);
                }
                
                @Override
                public CTPath2D set(final int i, final CTPath2D o) {
                    final CTPath2D old = CTPath2DListImpl.this.getPathArray(i);
                    CTPath2DListImpl.this.setPathArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTPath2D o) {
                    CTPath2DListImpl.this.insertNewPath(i).set(o);
                }
                
                @Override
                public CTPath2D remove(final int i) {
                    final CTPath2D old = CTPath2DListImpl.this.getPathArray(i);
                    CTPath2DListImpl.this.removePath(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTPath2DListImpl.this.sizeOfPathArray();
                }
            }
            return new PathList();
        }
    }
    
    @Override
    public CTPath2D[] getPathArray() {
        return this.getXmlObjectArray(CTPath2DListImpl.PATH$0, new CTPath2D[0]);
    }
    
    @Override
    public CTPath2D getPathArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPath2D target = null;
            target = (CTPath2D)this.get_store().find_element_user(CTPath2DListImpl.PATH$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfPathArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPath2DListImpl.PATH$0);
        }
    }
    
    @Override
    public void setPathArray(final CTPath2D[] pathArray) {
        this.check_orphaned();
        this.arraySetterHelper(pathArray, CTPath2DListImpl.PATH$0);
    }
    
    @Override
    public void setPathArray(final int i, final CTPath2D path) {
        this.generatedSetterHelperImpl(path, CTPath2DListImpl.PATH$0, i, (short)2);
    }
    
    @Override
    public CTPath2D insertNewPath(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPath2D target = null;
            target = (CTPath2D)this.get_store().insert_element_user(CTPath2DListImpl.PATH$0, i);
            return target;
        }
    }
    
    @Override
    public CTPath2D addNewPath() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPath2D target = null;
            target = (CTPath2D)this.get_store().add_element_user(CTPath2DListImpl.PATH$0);
            return target;
        }
    }
    
    @Override
    public void removePath(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPath2DListImpl.PATH$0, i);
        }
    }
    
    static {
        PATH$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "path");
    }
}
