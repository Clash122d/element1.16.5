// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.apache.xmlbeans.StringEnumAbstractBase;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STLineSpacingRule;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STSignedTwipsMeasure;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STOnOff;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STDecimalNumber;
import java.math.BigInteger;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STTwipsMeasure;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTSpacing;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTSpacingImpl extends XmlComplexContentImpl implements CTSpacing
{
    private static final long serialVersionUID = 1L;
    private static final QName BEFORE$0;
    private static final QName BEFORELINES$2;
    private static final QName BEFOREAUTOSPACING$4;
    private static final QName AFTER$6;
    private static final QName AFTERLINES$8;
    private static final QName AFTERAUTOSPACING$10;
    private static final QName LINE$12;
    private static final QName LINERULE$14;
    
    public CTSpacingImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public Object getBefore() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSpacingImpl.BEFORE$0);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTSpacingImpl.BEFORE$0);
            }
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STTwipsMeasure xgetBefore() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTwipsMeasure target = null;
            target = (STTwipsMeasure)this.get_store().find_attribute_user(CTSpacingImpl.BEFORE$0);
            if (target == null) {
                target = (STTwipsMeasure)this.get_default_attribute_value(CTSpacingImpl.BEFORE$0);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetBefore() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSpacingImpl.BEFORE$0) != null;
        }
    }
    
    @Override
    public void setBefore(final Object before) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSpacingImpl.BEFORE$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSpacingImpl.BEFORE$0);
            }
            target.setObjectValue(before);
        }
    }
    
    @Override
    public void xsetBefore(final STTwipsMeasure before) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTwipsMeasure target = null;
            target = (STTwipsMeasure)this.get_store().find_attribute_user(CTSpacingImpl.BEFORE$0);
            if (target == null) {
                target = (STTwipsMeasure)this.get_store().add_attribute_user(CTSpacingImpl.BEFORE$0);
            }
            target.set(before);
        }
    }
    
    @Override
    public void unsetBefore() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSpacingImpl.BEFORE$0);
        }
    }
    
    @Override
    public BigInteger getBeforeLines() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSpacingImpl.BEFORELINES$2);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTSpacingImpl.BEFORELINES$2);
            }
            if (target == null) {
                return null;
            }
            return target.getBigIntegerValue();
        }
    }
    
    @Override
    public STDecimalNumber xgetBeforeLines() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDecimalNumber target = null;
            target = (STDecimalNumber)this.get_store().find_attribute_user(CTSpacingImpl.BEFORELINES$2);
            if (target == null) {
                target = (STDecimalNumber)this.get_default_attribute_value(CTSpacingImpl.BEFORELINES$2);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetBeforeLines() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSpacingImpl.BEFORELINES$2) != null;
        }
    }
    
    @Override
    public void setBeforeLines(final BigInteger beforeLines) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSpacingImpl.BEFORELINES$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSpacingImpl.BEFORELINES$2);
            }
            target.setBigIntegerValue(beforeLines);
        }
    }
    
    @Override
    public void xsetBeforeLines(final STDecimalNumber beforeLines) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDecimalNumber target = null;
            target = (STDecimalNumber)this.get_store().find_attribute_user(CTSpacingImpl.BEFORELINES$2);
            if (target == null) {
                target = (STDecimalNumber)this.get_store().add_attribute_user(CTSpacingImpl.BEFORELINES$2);
            }
            target.set(beforeLines);
        }
    }
    
    @Override
    public void unsetBeforeLines() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSpacingImpl.BEFORELINES$2);
        }
    }
    
    @Override
    public Object getBeforeAutospacing() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSpacingImpl.BEFOREAUTOSPACING$4);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTSpacingImpl.BEFOREAUTOSPACING$4);
            }
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STOnOff xgetBeforeAutospacing() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STOnOff target = null;
            target = (STOnOff)this.get_store().find_attribute_user(CTSpacingImpl.BEFOREAUTOSPACING$4);
            if (target == null) {
                target = (STOnOff)this.get_default_attribute_value(CTSpacingImpl.BEFOREAUTOSPACING$4);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetBeforeAutospacing() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSpacingImpl.BEFOREAUTOSPACING$4) != null;
        }
    }
    
    @Override
    public void setBeforeAutospacing(final Object beforeAutospacing) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSpacingImpl.BEFOREAUTOSPACING$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSpacingImpl.BEFOREAUTOSPACING$4);
            }
            target.setObjectValue(beforeAutospacing);
        }
    }
    
    @Override
    public void xsetBeforeAutospacing(final STOnOff beforeAutospacing) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STOnOff target = null;
            target = (STOnOff)this.get_store().find_attribute_user(CTSpacingImpl.BEFOREAUTOSPACING$4);
            if (target == null) {
                target = (STOnOff)this.get_store().add_attribute_user(CTSpacingImpl.BEFOREAUTOSPACING$4);
            }
            target.set(beforeAutospacing);
        }
    }
    
    @Override
    public void unsetBeforeAutospacing() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSpacingImpl.BEFOREAUTOSPACING$4);
        }
    }
    
    @Override
    public Object getAfter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSpacingImpl.AFTER$6);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTSpacingImpl.AFTER$6);
            }
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STTwipsMeasure xgetAfter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTwipsMeasure target = null;
            target = (STTwipsMeasure)this.get_store().find_attribute_user(CTSpacingImpl.AFTER$6);
            if (target == null) {
                target = (STTwipsMeasure)this.get_default_attribute_value(CTSpacingImpl.AFTER$6);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetAfter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSpacingImpl.AFTER$6) != null;
        }
    }
    
    @Override
    public void setAfter(final Object after) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSpacingImpl.AFTER$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSpacingImpl.AFTER$6);
            }
            target.setObjectValue(after);
        }
    }
    
    @Override
    public void xsetAfter(final STTwipsMeasure after) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTwipsMeasure target = null;
            target = (STTwipsMeasure)this.get_store().find_attribute_user(CTSpacingImpl.AFTER$6);
            if (target == null) {
                target = (STTwipsMeasure)this.get_store().add_attribute_user(CTSpacingImpl.AFTER$6);
            }
            target.set(after);
        }
    }
    
    @Override
    public void unsetAfter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSpacingImpl.AFTER$6);
        }
    }
    
    @Override
    public BigInteger getAfterLines() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSpacingImpl.AFTERLINES$8);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTSpacingImpl.AFTERLINES$8);
            }
            if (target == null) {
                return null;
            }
            return target.getBigIntegerValue();
        }
    }
    
    @Override
    public STDecimalNumber xgetAfterLines() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDecimalNumber target = null;
            target = (STDecimalNumber)this.get_store().find_attribute_user(CTSpacingImpl.AFTERLINES$8);
            if (target == null) {
                target = (STDecimalNumber)this.get_default_attribute_value(CTSpacingImpl.AFTERLINES$8);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetAfterLines() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSpacingImpl.AFTERLINES$8) != null;
        }
    }
    
    @Override
    public void setAfterLines(final BigInteger afterLines) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSpacingImpl.AFTERLINES$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSpacingImpl.AFTERLINES$8);
            }
            target.setBigIntegerValue(afterLines);
        }
    }
    
    @Override
    public void xsetAfterLines(final STDecimalNumber afterLines) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDecimalNumber target = null;
            target = (STDecimalNumber)this.get_store().find_attribute_user(CTSpacingImpl.AFTERLINES$8);
            if (target == null) {
                target = (STDecimalNumber)this.get_store().add_attribute_user(CTSpacingImpl.AFTERLINES$8);
            }
            target.set(afterLines);
        }
    }
    
    @Override
    public void unsetAfterLines() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSpacingImpl.AFTERLINES$8);
        }
    }
    
    @Override
    public Object getAfterAutospacing() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSpacingImpl.AFTERAUTOSPACING$10);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTSpacingImpl.AFTERAUTOSPACING$10);
            }
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STOnOff xgetAfterAutospacing() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STOnOff target = null;
            target = (STOnOff)this.get_store().find_attribute_user(CTSpacingImpl.AFTERAUTOSPACING$10);
            if (target == null) {
                target = (STOnOff)this.get_default_attribute_value(CTSpacingImpl.AFTERAUTOSPACING$10);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetAfterAutospacing() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSpacingImpl.AFTERAUTOSPACING$10) != null;
        }
    }
    
    @Override
    public void setAfterAutospacing(final Object afterAutospacing) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSpacingImpl.AFTERAUTOSPACING$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSpacingImpl.AFTERAUTOSPACING$10);
            }
            target.setObjectValue(afterAutospacing);
        }
    }
    
    @Override
    public void xsetAfterAutospacing(final STOnOff afterAutospacing) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STOnOff target = null;
            target = (STOnOff)this.get_store().find_attribute_user(CTSpacingImpl.AFTERAUTOSPACING$10);
            if (target == null) {
                target = (STOnOff)this.get_store().add_attribute_user(CTSpacingImpl.AFTERAUTOSPACING$10);
            }
            target.set(afterAutospacing);
        }
    }
    
    @Override
    public void unsetAfterAutospacing() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSpacingImpl.AFTERAUTOSPACING$10);
        }
    }
    
    @Override
    public Object getLine() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSpacingImpl.LINE$12);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTSpacingImpl.LINE$12);
            }
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STSignedTwipsMeasure xgetLine() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STSignedTwipsMeasure target = null;
            target = (STSignedTwipsMeasure)this.get_store().find_attribute_user(CTSpacingImpl.LINE$12);
            if (target == null) {
                target = (STSignedTwipsMeasure)this.get_default_attribute_value(CTSpacingImpl.LINE$12);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetLine() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSpacingImpl.LINE$12) != null;
        }
    }
    
    @Override
    public void setLine(final Object line) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSpacingImpl.LINE$12);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSpacingImpl.LINE$12);
            }
            target.setObjectValue(line);
        }
    }
    
    @Override
    public void xsetLine(final STSignedTwipsMeasure line) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STSignedTwipsMeasure target = null;
            target = (STSignedTwipsMeasure)this.get_store().find_attribute_user(CTSpacingImpl.LINE$12);
            if (target == null) {
                target = (STSignedTwipsMeasure)this.get_store().add_attribute_user(CTSpacingImpl.LINE$12);
            }
            target.set(line);
        }
    }
    
    @Override
    public void unsetLine() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSpacingImpl.LINE$12);
        }
    }
    
    @Override
    public STLineSpacingRule.Enum getLineRule() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSpacingImpl.LINERULE$14);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTSpacingImpl.LINERULE$14);
            }
            if (target == null) {
                return null;
            }
            return (STLineSpacingRule.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STLineSpacingRule xgetLineRule() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STLineSpacingRule target = null;
            target = (STLineSpacingRule)this.get_store().find_attribute_user(CTSpacingImpl.LINERULE$14);
            if (target == null) {
                target = (STLineSpacingRule)this.get_default_attribute_value(CTSpacingImpl.LINERULE$14);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetLineRule() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSpacingImpl.LINERULE$14) != null;
        }
    }
    
    @Override
    public void setLineRule(final STLineSpacingRule.Enum lineRule) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSpacingImpl.LINERULE$14);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSpacingImpl.LINERULE$14);
            }
            target.setEnumValue(lineRule);
        }
    }
    
    @Override
    public void xsetLineRule(final STLineSpacingRule lineRule) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STLineSpacingRule target = null;
            target = (STLineSpacingRule)this.get_store().find_attribute_user(CTSpacingImpl.LINERULE$14);
            if (target == null) {
                target = (STLineSpacingRule)this.get_store().add_attribute_user(CTSpacingImpl.LINERULE$14);
            }
            target.set(lineRule);
        }
    }
    
    @Override
    public void unsetLineRule() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSpacingImpl.LINERULE$14);
        }
    }
    
    static {
        BEFORE$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "before");
        BEFORELINES$2 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "beforeLines");
        BEFOREAUTOSPACING$4 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "beforeAutospacing");
        AFTER$6 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "after");
        AFTERLINES$8 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "afterLines");
        AFTERAUTOSPACING$10 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "afterAutospacing");
        LINE$12 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "line");
        LINERULE$14 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "lineRule");
    }
}
