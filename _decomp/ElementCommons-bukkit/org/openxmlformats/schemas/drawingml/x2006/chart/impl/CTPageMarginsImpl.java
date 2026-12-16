// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.chart.impl;

import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlDouble;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTPageMargins;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTPageMarginsImpl extends XmlComplexContentImpl implements CTPageMargins
{
    private static final long serialVersionUID = 1L;
    private static final QName L$0;
    private static final QName R$2;
    private static final QName T$4;
    private static final QName B$6;
    private static final QName HEADER$8;
    private static final QName FOOTER$10;
    
    public CTPageMarginsImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public double getL() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageMarginsImpl.L$0);
            if (target == null) {
                return 0.0;
            }
            return target.getDoubleValue();
        }
    }
    
    @Override
    public XmlDouble xgetL() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDouble target = null;
            target = (XmlDouble)this.get_store().find_attribute_user(CTPageMarginsImpl.L$0);
            return target;
        }
    }
    
    @Override
    public void setL(final double l) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageMarginsImpl.L$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPageMarginsImpl.L$0);
            }
            target.setDoubleValue(l);
        }
    }
    
    @Override
    public void xsetL(final XmlDouble l) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDouble target = null;
            target = (XmlDouble)this.get_store().find_attribute_user(CTPageMarginsImpl.L$0);
            if (target == null) {
                target = (XmlDouble)this.get_store().add_attribute_user(CTPageMarginsImpl.L$0);
            }
            target.set(l);
        }
    }
    
    @Override
    public double getR() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageMarginsImpl.R$2);
            if (target == null) {
                return 0.0;
            }
            return target.getDoubleValue();
        }
    }
    
    @Override
    public XmlDouble xgetR() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDouble target = null;
            target = (XmlDouble)this.get_store().find_attribute_user(CTPageMarginsImpl.R$2);
            return target;
        }
    }
    
    @Override
    public void setR(final double r) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageMarginsImpl.R$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPageMarginsImpl.R$2);
            }
            target.setDoubleValue(r);
        }
    }
    
    @Override
    public void xsetR(final XmlDouble r) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDouble target = null;
            target = (XmlDouble)this.get_store().find_attribute_user(CTPageMarginsImpl.R$2);
            if (target == null) {
                target = (XmlDouble)this.get_store().add_attribute_user(CTPageMarginsImpl.R$2);
            }
            target.set(r);
        }
    }
    
    @Override
    public double getT() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageMarginsImpl.T$4);
            if (target == null) {
                return 0.0;
            }
            return target.getDoubleValue();
        }
    }
    
    @Override
    public XmlDouble xgetT() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDouble target = null;
            target = (XmlDouble)this.get_store().find_attribute_user(CTPageMarginsImpl.T$4);
            return target;
        }
    }
    
    @Override
    public void setT(final double t) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageMarginsImpl.T$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPageMarginsImpl.T$4);
            }
            target.setDoubleValue(t);
        }
    }
    
    @Override
    public void xsetT(final XmlDouble t) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDouble target = null;
            target = (XmlDouble)this.get_store().find_attribute_user(CTPageMarginsImpl.T$4);
            if (target == null) {
                target = (XmlDouble)this.get_store().add_attribute_user(CTPageMarginsImpl.T$4);
            }
            target.set(t);
        }
    }
    
    @Override
    public double getB() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageMarginsImpl.B$6);
            if (target == null) {
                return 0.0;
            }
            return target.getDoubleValue();
        }
    }
    
    @Override
    public XmlDouble xgetB() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDouble target = null;
            target = (XmlDouble)this.get_store().find_attribute_user(CTPageMarginsImpl.B$6);
            return target;
        }
    }
    
    @Override
    public void setB(final double b) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageMarginsImpl.B$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPageMarginsImpl.B$6);
            }
            target.setDoubleValue(b);
        }
    }
    
    @Override
    public void xsetB(final XmlDouble b) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDouble target = null;
            target = (XmlDouble)this.get_store().find_attribute_user(CTPageMarginsImpl.B$6);
            if (target == null) {
                target = (XmlDouble)this.get_store().add_attribute_user(CTPageMarginsImpl.B$6);
            }
            target.set(b);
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
        L$0 = new QName("", "l");
        R$2 = new QName("", "r");
        T$4 = new QName("", "t");
        B$6 = new QName("", "b");
        HEADER$8 = new QName("", "header");
        FOOTER$10 = new QName("", "footer");
    }
}
