// 
// Decompiled by Procyon v0.6.0
// 

package com.microsoft.schemas.office.visio.x2012.main.impl;

import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import com.microsoft.schemas.office.visio.x2012.main.ShapeSheetType;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import com.microsoft.schemas.office.visio.x2012.main.ShapesType;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class ShapesTypeImpl extends XmlComplexContentImpl implements ShapesType
{
    private static final long serialVersionUID = 1L;
    private static final QName SHAPE$0;
    
    public ShapesTypeImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<ShapeSheetType> getShapeList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class ShapeList extends AbstractList<ShapeSheetType>
            {
                @Override
                public ShapeSheetType get(final int i) {
                    return ShapesTypeImpl.this.getShapeArray(i);
                }
                
                @Override
                public ShapeSheetType set(final int i, final ShapeSheetType o) {
                    final ShapeSheetType old = ShapesTypeImpl.this.getShapeArray(i);
                    ShapesTypeImpl.this.setShapeArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final ShapeSheetType o) {
                    ShapesTypeImpl.this.insertNewShape(i).set(o);
                }
                
                @Override
                public ShapeSheetType remove(final int i) {
                    final ShapeSheetType old = ShapesTypeImpl.this.getShapeArray(i);
                    ShapesTypeImpl.this.removeShape(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return ShapesTypeImpl.this.sizeOfShapeArray();
                }
            }
            return new ShapeList();
        }
    }
    
    @Override
    public ShapeSheetType[] getShapeArray() {
        return this.getXmlObjectArray(ShapesTypeImpl.SHAPE$0, new ShapeSheetType[0]);
    }
    
    @Override
    public ShapeSheetType getShapeArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            ShapeSheetType target = null;
            target = (ShapeSheetType)this.get_store().find_element_user(ShapesTypeImpl.SHAPE$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfShapeArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(ShapesTypeImpl.SHAPE$0);
        }
    }
    
    @Override
    public void setShapeArray(final ShapeSheetType[] shapeArray) {
        this.check_orphaned();
        this.arraySetterHelper(shapeArray, ShapesTypeImpl.SHAPE$0);
    }
    
    @Override
    public void setShapeArray(final int i, final ShapeSheetType shape) {
        this.generatedSetterHelperImpl(shape, ShapesTypeImpl.SHAPE$0, i, (short)2);
    }
    
    @Override
    public ShapeSheetType insertNewShape(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            ShapeSheetType target = null;
            target = (ShapeSheetType)this.get_store().insert_element_user(ShapesTypeImpl.SHAPE$0, i);
            return target;
        }
    }
    
    @Override
    public ShapeSheetType addNewShape() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            ShapeSheetType target = null;
            target = (ShapeSheetType)this.get_store().add_element_user(ShapesTypeImpl.SHAPE$0);
            return target;
        }
    }
    
    @Override
    public void removeShape(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(ShapesTypeImpl.SHAPE$0, i);
        }
    }
    
    static {
        SHAPE$0 = new QName("http://schemas.microsoft.com/office/visio/2012/main", "Shape");
    }
}
