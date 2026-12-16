// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlDouble;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTPageMargins;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTPageMarginsImpl extends XmlComplexContentImpl implements CTPageMargins
{
    private static final long serialVersionUID = 1L;
    private static final QName LEFT$0;
    private static final QName RIGHT$2;
    private static final QName TOP$4;
    private static final QName BOTTOM$6;
    private static final QName HEADER$8;
    private static final QName FOOTER$10;
    
    public CTPageMarginsImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public double getLeft() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageMarginsImpl.LEFT$0);
            if (target == null) {
                return 0.0;
            }
            return target.getDoubleValue();
        }
    }
    
    @Override
    public XmlDouble xgetLeft() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDouble target = null;
            target = (XmlDouble)this.get_store().find_attribute_user(CTPageMarginsImpl.LEFT$0);
            return target;
        }
    }
    
    @Override
    public void setLeft(final double left) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageMarginsImpl.LEFT$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPageMarginsImpl.LEFT$0);
            }
            target.setDoubleValue(left);
        }
    }
    
    @Override
    public void xsetLeft(final XmlDouble left) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDouble target = null;
            target = (XmlDouble)this.get_store().find_attribute_user(CTPageMarginsImpl.LEFT$0);
            if (target == null) {
                target = (XmlDouble)this.get_store().add_attribute_user(CTPageMarginsImpl.LEFT$0);
            }
            target.set(left);
        }
    }
    
    @Override
    public double getRight() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageMarginsImpl.RIGHT$2);
            if (target == null) {
                return 0.0;
            }
            return target.getDoubleValue();
        }
    }
    
    @Override
    public XmlDouble xgetRight() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDouble target = null;
            target = (XmlDouble)this.get_store().find_attribute_user(CTPageMarginsImpl.RIGHT$2);
            return target;
        }
    }
    
    @Override
    public void setRight(final double right) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageMarginsImpl.RIGHT$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPageMarginsImpl.RIGHT$2);
            }
            target.setDoubleValue(right);
        }
    }
    
    @Override
    public void xsetRight(final XmlDouble right) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDouble target = null;
            target = (XmlDouble)this.get_store().find_attribute_user(CTPageMarginsImpl.RIGHT$2);
            if (target == null) {
                target = (XmlDouble)this.get_store().add_attribute_user(CTPageMarginsImpl.RIGHT$2);
            }
            target.set(right);
        }
    }
    
    @Override
    public double getTop() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageMarginsImpl.TOP$4);
            if (target == null) {
                return 0.0;
            }
            return target.getDoubleValue();
        }
    }
    
    @Override
    public XmlDouble xgetTop() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDouble target = null;
            target = (XmlDouble)this.get_store().find_attribute_user(CTPageMarginsImpl.TOP$4);
            return target;
        }
    }
    
    @Override
    public void setTop(final double top) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageMarginsImpl.TOP$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPageMarginsImpl.TOP$4);
            }
            target.setDoubleValue(top);
        }
    }
    
    @Override
    public void xsetTop(final XmlDouble top) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDouble target = null;
            target = (XmlDouble)this.get_store().find_attribute_user(CTPageMarginsImpl.TOP$4);
            if (target == null) {
                target = (XmlDouble)this.get_store().add_attribute_user(CTPageMarginsImpl.TOP$4);
            }
            target.set(top);
        }
    }
    
    @Override
    public double getBottom() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageMarginsImpl.BOTTOM$6);
            if (target == null) {
                return 0.0;
            }
            return target.getDoubleValue();
        }
    }
    
    @Override
    public XmlDouble xgetBottom() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDouble target = null;
            target = (XmlDouble)this.get_store().find_attribute_user(CTPageMarginsImpl.BOTTOM$6);
            return target;
        }
    }
    
    @Override
    public void setBottom(final double bottom) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageMarginsImpl.BOTTOM$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPageMarginsImpl.BOTTOM$6);
            }
            target.setDoubleValue(bottom);
        }
    }
    
    @Override
    public void xsetBottom(final XmlDouble bottom) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDouble target = null;
            target = (XmlDouble)this.get_store().find_attribute_user(CTPageMarginsImpl.BOTTOM$6);
            if (target == null) {
                target = (XmlDouble)this.get_store().add_attribute_user(CTPageMarginsImpl.BOTTOM$6);
            }
            target.set(bottom);
        }
    }
    
    @Override
    public double getHeader() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageMarginsImpl.HEADER$8);
            if (target == null) {
                return 0.0;
            }
            return target.getDoubleValue();
        }
    }
    
    @Override
    public XmlDouble xgetHeader() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDouble target = null;
            target = (XmlDouble)this.get_store().find_attribute_user(CTPageMarginsImpl.HEADER$8);
            return target;
        }
    }
    
    @Override
    public void setHeader(final double header) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageMarginsImpl.HEADER$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPageMarginsImpl.HEADER$8);
            }
            target.setDoubleValue(header);
        }
    }
    
    @Override
    public void xsetHeader(final XmlDouble header) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDouble target = null;
            target = (XmlDouble)this.get_store().find_attribute_user(CTPageMarginsImpl.HEADER$8);
            if (target == null) {
                target = (XmlDouble)this.get_store().add_attribute_user(CTPageMarginsImpl.HEADER$8);
            }
            target.set(header);
        }
    }
    
    @Override
    public double getFooter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageMarginsImpl.FOOTER$10);
            if (target == null) {
                return 0.0;
            }
            return target.getDoubleValue();
        }
    }
    
    @Override
    public XmlDouble xgetFooter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDouble target = null;
            target = (XmlDouble)this.get_store().find_attribute_user(CTPageMarginsImpl.FOOTER$10);
            return target;
        }
    }
    
    @Override
    public void setFooter(final double footer) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageMarginsImpl.FOOTER$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPageMarginsImpl.FOOTER$10);
            }
            target.setDoubleValue(footer);
        }
    }
    
    @Override
    public void xsetFooter(final XmlDouble footer) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDouble target = null;
            target = (XmlDouble)this.get_store().find_attribute_user(CTPageMarginsImpl.FOOTER$10);
            if (target == null) {
                target = (XmlDouble)this.get_store().add_attribute_user(CTPageMarginsImpl.FOOTER$10);
            }
            target.set(footer);
        }
    }
    
    static {
        LEFT$0 = new QName("", "left");
        RIGHT$2 = new QName("", "right");
        TOP$4 = new QName("", "top");
        BOTTOM$6 = new QName("", "bottom");
        HEADER$8 = new QName("", "header");
        FOOTER$10 = new QName("", "footer");
    }
}
