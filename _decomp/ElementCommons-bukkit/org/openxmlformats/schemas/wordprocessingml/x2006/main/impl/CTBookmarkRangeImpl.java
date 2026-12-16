// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STDecimalNumber;
import org.apache.xmlbeans.SimpleValue;
import java.math.BigInteger;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTBookmarkRange;

public class CTBookmarkRangeImpl extends CTMarkupRangeImpl implements CTBookmarkRange
{
    private static final long serialVersionUID = 1L;
    private static final QName COLFIRST$0;
    private static final QName COLLAST$2;
    
    public CTBookmarkRangeImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public BigInteger getColFirst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBookmarkRangeImpl.COLFIRST$0);
            if (target == null) {
                return null;
            }
            return target.getBigIntegerValue();
        }
    }
    
    @Override
    public STDecimalNumber xgetColFirst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDecimalNumber target = null;
            target = (STDecimalNumber)this.get_store().find_attribute_user(CTBookmarkRangeImpl.COLFIRST$0);
            return target;
        }
    }
    
    @Override
    public boolean isSetColFirst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTBookmarkRangeImpl.COLFIRST$0) != null;
        }
    }
    
    @Override
    public void setColFirst(final BigInteger colFirst) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBookmarkRangeImpl.COLFIRST$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTBookmarkRangeImpl.COLFIRST$0);
            }
            target.setBigIntegerValue(colFirst);
        }
    }
    
    @Override
    public void xsetColFirst(final STDecimalNumber colFirst) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDecimalNumber target = null;
            target = (STDecimalNumber)this.get_store().find_attribute_user(CTBookmarkRangeImpl.COLFIRST$0);
            if (target == null) {
                target = (STDecimalNumber)this.get_store().add_attribute_user(CTBookmarkRangeImpl.COLFIRST$0);
            }
            target.set(colFirst);
        }
    }
    
    @Override
    public void unsetColFirst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTBookmarkRangeImpl.COLFIRST$0);
        }
    }
    
    @Override
    public BigInteger getColLast() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBookmarkRangeImpl.COLLAST$2);
            if (target == null) {
                return null;
            }
            return target.getBigIntegerValue();
        }
    }
    
    @Override
    public STDecimalNumber xgetColLast() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDecimalNumber target = null;
            target = (STDecimalNumber)this.get_store().find_attribute_user(CTBookmarkRangeImpl.COLLAST$2);
            return target;
        }
    }
    
    @Override
    public boolean isSetColLast() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTBookmarkRangeImpl.COLLAST$2) != null;
        }
    }
    
    @Override
    public void setColLast(final BigInteger colLast) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBookmarkRangeImpl.COLLAST$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTBookmarkRangeImpl.COLLAST$2);
            }
            target.setBigIntegerValue(colLast);
        }
    }
    
    @Override
    public void xsetColLast(final STDecimalNumber colLast) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDecimalNumber target = null;
            target = (STDecimalNumber)this.get_store().find_attribute_user(CTBookmarkRangeImpl.COLLAST$2);
            if (target == null) {
                target = (STDecimalNumber)this.get_store().add_attribute_user(CTBookmarkRangeImpl.COLLAST$2);
            }
            target.set(colLast);
        }
    }
    
    @Override
    public void unsetColLast() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTBookmarkRangeImpl.COLLAST$2);
        }
    }
    
    static {
        COLFIRST$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "colFirst");
        COLLAST$2 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "colLast");
    }
}
