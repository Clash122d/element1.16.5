// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlDouble;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STRefMode;
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STCalcMode;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTCalcPr;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTCalcPrImpl extends XmlComplexContentImpl implements CTCalcPr
{
    private static final long serialVersionUID = 1L;
    private static final QName CALCID$0;
    private static final QName CALCMODE$2;
    private static final QName FULLCALCONLOAD$4;
    private static final QName REFMODE$6;
    private static final QName ITERATE$8;
    private static final QName ITERATECOUNT$10;
    private static final QName ITERATEDELTA$12;
    private static final QName FULLPRECISION$14;
    private static final QName CALCCOMPLETED$16;
    private static final QName CALCONSAVE$18;
    private static final QName CONCURRENTCALC$20;
    private static final QName CONCURRENTMANUALCOUNT$22;
    private static final QName FORCEFULLCALC$24;
    
    public CTCalcPrImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public long getCalcId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCalcPrImpl.CALCID$0);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetCalcId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTCalcPrImpl.CALCID$0);
            return target;
        }
    }
    
    @Override
    public boolean isSetCalcId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTCalcPrImpl.CALCID$0) != null;
        }
    }
    
    @Override
    public void setCalcId(final long calcId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCalcPrImpl.CALCID$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCalcPrImpl.CALCID$0);
            }
            target.setLongValue(calcId);
        }
    }
    
    @Override
    public void xsetCalcId(final XmlUnsignedInt calcId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTCalcPrImpl.CALCID$0);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTCalcPrImpl.CALCID$0);
            }
            target.set(calcId);
        }
    }
    
    @Override
    public void unsetCalcId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTCalcPrImpl.CALCID$0);
        }
    }
    
    @Override
    public STCalcMode.Enum getCalcMode() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCalcPrImpl.CALCMODE$2);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTCalcPrImpl.CALCMODE$2);
            }
            if (target == null) {
                return null;
            }
            return (STCalcMode.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STCalcMode xgetCalcMode() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCalcMode target = null;
            target = (STCalcMode)this.get_store().find_attribute_user(CTCalcPrImpl.CALCMODE$2);
            if (target == null) {
                target = (STCalcMode)this.get_default_attribute_value(CTCalcPrImpl.CALCMODE$2);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetCalcMode() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTCalcPrImpl.CALCMODE$2) != null;
        }
    }
    
    @Override
    public void setCalcMode(final STCalcMode.Enum calcMode) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCalcPrImpl.CALCMODE$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCalcPrImpl.CALCMODE$2);
            }
            target.setEnumValue(calcMode);
        }
    }
    
    @Override
    public void xsetCalcMode(final STCalcMode calcMode) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCalcMode target = null;
            target = (STCalcMode)this.get_store().find_attribute_user(CTCalcPrImpl.CALCMODE$2);
            if (target == null) {
                target = (STCalcMode)this.get_store().add_attribute_user(CTCalcPrImpl.CALCMODE$2);
            }
            target.set(calcMode);
        }
    }
    
    @Override
    public void unsetCalcMode() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTCalcPrImpl.CALCMODE$2);
        }
    }
    
    @Override
    public boolean getFullCalcOnLoad() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCalcPrImpl.FULLCALCONLOAD$4);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTCalcPrImpl.FULLCALCONLOAD$4);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetFullCalcOnLoad() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTCalcPrImpl.FULLCALCONLOAD$4);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTCalcPrImpl.FULLCALCONLOAD$4);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetFullCalcOnLoad() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTCalcPrImpl.FULLCALCONLOAD$4) != null;
        }
    }
    
    @Override
    public void setFullCalcOnLoad(final boolean fullCalcOnLoad) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCalcPrImpl.FULLCALCONLOAD$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCalcPrImpl.FULLCALCONLOAD$4);
            }
            target.setBooleanValue(fullCalcOnLoad);
        }
    }
    
    @Override
    public void xsetFullCalcOnLoad(final XmlBoolean fullCalcOnLoad) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTCalcPrImpl.FULLCALCONLOAD$4);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTCalcPrImpl.FULLCALCONLOAD$4);
            }
            target.set(fullCalcOnLoad);
        }
    }
    
    @Override
    public void unsetFullCalcOnLoad() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTCalcPrImpl.FULLCALCONLOAD$4);
        }
    }
    
    @Override
    public STRefMode.Enum getRefMode() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCalcPrImpl.REFMODE$6);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTCalcPrImpl.REFMODE$6);
            }
            if (target == null) {
                return null;
            }
            return (STRefMode.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STRefMode xgetRefMode() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STRefMode target = null;
            target = (STRefMode)this.get_store().find_attribute_user(CTCalcPrImpl.REFMODE$6);
            if (target == null) {
                target = (STRefMode)this.get_default_attribute_value(CTCalcPrImpl.REFMODE$6);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetRefMode() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTCalcPrImpl.REFMODE$6) != null;
        }
    }
    
    @Override
    public void setRefMode(final STRefMode.Enum refMode) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCalcPrImpl.REFMODE$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCalcPrImpl.REFMODE$6);
            }
            target.setEnumValue((StringEnumAbstractBase)refMode);
        }
    }
    
    @Override
    public void xsetRefMode(final STRefMode refMode) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STRefMode target = null;
            target = (STRefMode)this.get_store().find_attribute_user(CTCalcPrImpl.REFMODE$6);
            if (target == null) {
                target = (STRefMode)this.get_store().add_attribute_user(CTCalcPrImpl.REFMODE$6);
            }
            target.set((XmlObject)refMode);
        }
    }
    
    @Override
    public void unsetRefMode() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTCalcPrImpl.REFMODE$6);
        }
    }
    
    @Override
    public boolean getIterate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCalcPrImpl.ITERATE$8);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTCalcPrImpl.ITERATE$8);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetIterate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTCalcPrImpl.ITERATE$8);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTCalcPrImpl.ITERATE$8);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetIterate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTCalcPrImpl.ITERATE$8) != null;
        }
    }
    
    @Override
    public void setIterate(final boolean iterate) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCalcPrImpl.ITERATE$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCalcPrImpl.ITERATE$8);
            }
            target.setBooleanValue(iterate);
        }
    }
    
    @Override
    public void xsetIterate(final XmlBoolean iterate) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTCalcPrImpl.ITERATE$8);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTCalcPrImpl.ITERATE$8);
            }
            target.set(iterate);
        }
    }
    
    @Override
    public void unsetIterate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTCalcPrImpl.ITERATE$8);
        }
    }
    
    @Override
    public long getIterateCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCalcPrImpl.ITERATECOUNT$10);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTCalcPrImpl.ITERATECOUNT$10);
            }
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetIterateCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTCalcPrImpl.ITERATECOUNT$10);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_default_attribute_value(CTCalcPrImpl.ITERATECOUNT$10);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetIterateCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTCalcPrImpl.ITERATECOUNT$10) != null;
        }
    }
    
    @Override
    public void setIterateCount(final long iterateCount) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCalcPrImpl.ITERATECOUNT$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCalcPrImpl.ITERATECOUNT$10);
            }
            target.setLongValue(iterateCount);
        }
    }
    
    @Override
    public void xsetIterateCount(final XmlUnsignedInt iterateCount) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTCalcPrImpl.ITERATECOUNT$10);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTCalcPrImpl.ITERATECOUNT$10);
            }
            target.set(iterateCount);
        }
    }
    
    @Override
    public void unsetIterateCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTCalcPrImpl.ITERATECOUNT$10);
        }
    }
    
    @Override
    public double getIterateDelta() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCalcPrImpl.ITERATEDELTA$12);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTCalcPrImpl.ITERATEDELTA$12);
            }
            if (target == null) {
                return 0.0;
            }
            return target.getDoubleValue();
        }
    }
    
    @Override
    public XmlDouble xgetIterateDelta() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDouble target = null;
            target = (XmlDouble)this.get_store().find_attribute_user(CTCalcPrImpl.ITERATEDELTA$12);
            if (target == null) {
                target = (XmlDouble)this.get_default_attribute_value(CTCalcPrImpl.ITERATEDELTA$12);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetIterateDelta() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTCalcPrImpl.ITERATEDELTA$12) != null;
        }
    }
    
    @Override
    public void setIterateDelta(final double iterateDelta) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCalcPrImpl.ITERATEDELTA$12);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCalcPrImpl.ITERATEDELTA$12);
            }
            target.setDoubleValue(iterateDelta);
        }
    }
    
    @Override
    public void xsetIterateDelta(final XmlDouble iterateDelta) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDouble target = null;
            target = (XmlDouble)this.get_store().find_attribute_user(CTCalcPrImpl.ITERATEDELTA$12);
            if (target == null) {
                target = (XmlDouble)this.get_store().add_attribute_user(CTCalcPrImpl.ITERATEDELTA$12);
            }
            target.set(iterateDelta);
        }
    }
    
    @Override
    public void unsetIterateDelta() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTCalcPrImpl.ITERATEDELTA$12);
        }
    }
    
    @Override
    public boolean getFullPrecision() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCalcPrImpl.FULLPRECISION$14);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTCalcPrImpl.FULLPRECISION$14);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetFullPrecision() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTCalcPrImpl.FULLPRECISION$14);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTCalcPrImpl.FULLPRECISION$14);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetFullPrecision() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTCalcPrImpl.FULLPRECISION$14) != null;
        }
    }
    
    @Override
    public void setFullPrecision(final boolean fullPrecision) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCalcPrImpl.FULLPRECISION$14);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCalcPrImpl.FULLPRECISION$14);
            }
            target.setBooleanValue(fullPrecision);
        }
    }
    
    @Override
    public void xsetFullPrecision(final XmlBoolean fullPrecision) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTCalcPrImpl.FULLPRECISION$14);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTCalcPrImpl.FULLPRECISION$14);
            }
            target.set(fullPrecision);
        }
    }
    
    @Override
    public void unsetFullPrecision() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTCalcPrImpl.FULLPRECISION$14);
        }
    }
    
    @Override
    public boolean getCalcCompleted() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCalcPrImpl.CALCCOMPLETED$16);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTCalcPrImpl.CALCCOMPLETED$16);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetCalcCompleted() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTCalcPrImpl.CALCCOMPLETED$16);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTCalcPrImpl.CALCCOMPLETED$16);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetCalcCompleted() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTCalcPrImpl.CALCCOMPLETED$16) != null;
        }
    }
    
    @Override
    public void setCalcCompleted(final boolean calcCompleted) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCalcPrImpl.CALCCOMPLETED$16);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCalcPrImpl.CALCCOMPLETED$16);
            }
            target.setBooleanValue(calcCompleted);
        }
    }
    
    @Override
    public void xsetCalcCompleted(final XmlBoolean calcCompleted) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTCalcPrImpl.CALCCOMPLETED$16);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTCalcPrImpl.CALCCOMPLETED$16);
            }
            target.set(calcCompleted);
        }
    }
    
    @Override
    public void unsetCalcCompleted() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTCalcPrImpl.CALCCOMPLETED$16);
        }
    }
    
    @Override
    public boolean getCalcOnSave() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCalcPrImpl.CALCONSAVE$18);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTCalcPrImpl.CALCONSAVE$18);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetCalcOnSave() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTCalcPrImpl.CALCONSAVE$18);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTCalcPrImpl.CALCONSAVE$18);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetCalcOnSave() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTCalcPrImpl.CALCONSAVE$18) != null;
        }
    }
    
    @Override
    public void setCalcOnSave(final boolean calcOnSave) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCalcPrImpl.CALCONSAVE$18);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCalcPrImpl.CALCONSAVE$18);
            }
            target.setBooleanValue(calcOnSave);
        }
    }
    
    @Override
    public void xsetCalcOnSave(final XmlBoolean calcOnSave) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTCalcPrImpl.CALCONSAVE$18);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTCalcPrImpl.CALCONSAVE$18);
            }
            target.set(calcOnSave);
        }
    }
    
    @Override
    public void unsetCalcOnSave() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTCalcPrImpl.CALCONSAVE$18);
        }
    }
    
    @Override
    public boolean getConcurrentCalc() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCalcPrImpl.CONCURRENTCALC$20);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTCalcPrImpl.CONCURRENTCALC$20);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetConcurrentCalc() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTCalcPrImpl.CONCURRENTCALC$20);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTCalcPrImpl.CONCURRENTCALC$20);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetConcurrentCalc() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTCalcPrImpl.CONCURRENTCALC$20) != null;
        }
    }
    
    @Override
    public void setConcurrentCalc(final boolean concurrentCalc) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCalcPrImpl.CONCURRENTCALC$20);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCalcPrImpl.CONCURRENTCALC$20);
            }
            target.setBooleanValue(concurrentCalc);
        }
    }
    
    @Override
    public void xsetConcurrentCalc(final XmlBoolean concurrentCalc) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTCalcPrImpl.CONCURRENTCALC$20);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTCalcPrImpl.CONCURRENTCALC$20);
            }
            target.set(concurrentCalc);
        }
    }
    
    @Override
    public void unsetConcurrentCalc() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTCalcPrImpl.CONCURRENTCALC$20);
        }
    }
    
    @Override
    public long getConcurrentManualCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCalcPrImpl.CONCURRENTMANUALCOUNT$22);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetConcurrentManualCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTCalcPrImpl.CONCURRENTMANUALCOUNT$22);
            return target;
        }
    }
    
    @Override
    public boolean isSetConcurrentManualCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTCalcPrImpl.CONCURRENTMANUALCOUNT$22) != null;
        }
    }
    
    @Override
    public void setConcurrentManualCount(final long concurrentManualCount) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCalcPrImpl.CONCURRENTMANUALCOUNT$22);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCalcPrImpl.CONCURRENTMANUALCOUNT$22);
            }
            target.setLongValue(concurrentManualCount);
        }
    }
    
    @Override
    public void xsetConcurrentManualCount(final XmlUnsignedInt concurrentManualCount) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTCalcPrImpl.CONCURRENTMANUALCOUNT$22);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTCalcPrImpl.CONCURRENTMANUALCOUNT$22);
            }
            target.set(concurrentManualCount);
        }
    }
    
    @Override
    public void unsetConcurrentManualCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTCalcPrImpl.CONCURRENTMANUALCOUNT$22);
        }
    }
    
    @Override
    public boolean getForceFullCalc() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCalcPrImpl.FORCEFULLCALC$24);
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetForceFullCalc() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTCalcPrImpl.FORCEFULLCALC$24);
            return target;
        }
    }
    
    @Override
    public boolean isSetForceFullCalc() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTCalcPrImpl.FORCEFULLCALC$24) != null;
        }
    }
    
    @Override
    public void setForceFullCalc(final boolean forceFullCalc) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCalcPrImpl.FORCEFULLCALC$24);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCalcPrImpl.FORCEFULLCALC$24);
            }
            target.setBooleanValue(forceFullCalc);
        }
    }
    
    @Override
    public void xsetForceFullCalc(final XmlBoolean forceFullCalc) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTCalcPrImpl.FORCEFULLCALC$24);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTCalcPrImpl.FORCEFULLCALC$24);
            }
            target.set(forceFullCalc);
        }
    }
    
    @Override
    public void unsetForceFullCalc() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTCalcPrImpl.FORCEFULLCALC$24);
        }
    }
    
    static {
        CALCID$0 = new QName("", "calcId");
        CALCMODE$2 = new QName("", "calcMode");
        FULLCALCONLOAD$4 = new QName("", "fullCalcOnLoad");
        REFMODE$6 = new QName("", "refMode");
        ITERATE$8 = new QName("", "iterate");
        ITERATECOUNT$10 = new QName("", "iterateCount");
        ITERATEDELTA$12 = new QName("", "iterateDelta");
        FULLPRECISION$14 = new QName("", "fullPrecision");
        CALCCOMPLETED$16 = new QName("", "calcCompleted");
        CALCONSAVE$18 = new QName("", "calcOnSave");
        CONCURRENTCALC$20 = new QName("", "concurrentCalc");
        CONCURRENTMANUALCOUNT$22 = new QName("", "concurrentManualCount");
        FORCEFULLCALC$24 = new QName("", "forceFullCalc");
    }
}
