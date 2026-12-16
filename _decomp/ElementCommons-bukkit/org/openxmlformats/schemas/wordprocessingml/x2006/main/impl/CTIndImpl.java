// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STTwipsMeasure;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STDecimalNumber;
import java.math.BigInteger;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STSignedTwipsMeasure;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTInd;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTIndImpl extends XmlComplexContentImpl implements CTInd
{
    private static final long serialVersionUID = 1L;
    private static final QName START$0;
    private static final QName STARTCHARS$2;
    private static final QName END$4;
    private static final QName ENDCHARS$6;
    private static final QName LEFT$8;
    private static final QName LEFTCHARS$10;
    private static final QName RIGHT$12;
    private static final QName RIGHTCHARS$14;
    private static final QName HANGING$16;
    private static final QName HANGINGCHARS$18;
    private static final QName FIRSTLINE$20;
    private static final QName FIRSTLINECHARS$22;
    
    public CTIndImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public Object getStart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTIndImpl.START$0);
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STSignedTwipsMeasure xgetStart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STSignedTwipsMeasure target = null;
            target = (STSignedTwipsMeasure)this.get_store().find_attribute_user(CTIndImpl.START$0);
            return target;
        }
    }
    
    @Override
    public boolean isSetStart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTIndImpl.START$0) != null;
        }
    }
    
    @Override
    public void setStart(final Object start) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTIndImpl.START$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTIndImpl.START$0);
            }
            target.setObjectValue(start);
        }
    }
    
    @Override
    public void xsetStart(final STSignedTwipsMeasure start) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STSignedTwipsMeasure target = null;
            target = (STSignedTwipsMeasure)this.get_store().find_attribute_user(CTIndImpl.START$0);
            if (target == null) {
                target = (STSignedTwipsMeasure)this.get_store().add_attribute_user(CTIndImpl.START$0);
            }
            target.set(start);
        }
    }
    
    @Override
    public void unsetStart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTIndImpl.START$0);
        }
    }
    
    @Override
    public BigInteger getStartChars() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTIndImpl.STARTCHARS$2);
            if (target == null) {
                return null;
            }
            return target.getBigIntegerValue();
        }
    }
    
    @Override
    public STDecimalNumber xgetStartChars() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDecimalNumber target = null;
            target = (STDecimalNumber)this.get_store().find_attribute_user(CTIndImpl.STARTCHARS$2);
            return target;
        }
    }
    
    @Override
    public boolean isSetStartChars() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTIndImpl.STARTCHARS$2) != null;
        }
    }
    
    @Override
    public void setStartChars(final BigInteger startChars) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTIndImpl.STARTCHARS$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTIndImpl.STARTCHARS$2);
            }
            target.setBigIntegerValue(startChars);
        }
    }
    
    @Override
    public void xsetStartChars(final STDecimalNumber startChars) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDecimalNumber target = null;
            target = (STDecimalNumber)this.get_store().find_attribute_user(CTIndImpl.STARTCHARS$2);
            if (target == null) {
                target = (STDecimalNumber)this.get_store().add_attribute_user(CTIndImpl.STARTCHARS$2);
            }
            target.set(startChars);
        }
    }
    
    @Override
    public void unsetStartChars() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTIndImpl.STARTCHARS$2);
        }
    }
    
    @Override
    public Object getEnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTIndImpl.END$4);
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STSignedTwipsMeasure xgetEnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STSignedTwipsMeasure target = null;
            target = (STSignedTwipsMeasure)this.get_store().find_attribute_user(CTIndImpl.END$4);
            return target;
        }
    }
    
    @Override
    public boolean isSetEnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTIndImpl.END$4) != null;
        }
    }
    
    @Override
    public void setEnd(final Object end) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTIndImpl.END$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTIndImpl.END$4);
            }
            target.setObjectValue(end);
        }
    }
    
    @Override
    public void xsetEnd(final STSignedTwipsMeasure end) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STSignedTwipsMeasure target = null;
            target = (STSignedTwipsMeasure)this.get_store().find_attribute_user(CTIndImpl.END$4);
            if (target == null) {
                target = (STSignedTwipsMeasure)this.get_store().add_attribute_user(CTIndImpl.END$4);
            }
            target.set(end);
        }
    }
    
    @Override
    public void unsetEnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTIndImpl.END$4);
        }
    }
    
    @Override
    public BigInteger getEndChars() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTIndImpl.ENDCHARS$6);
            if (target == null) {
                return null;
            }
            return target.getBigIntegerValue();
        }
    }
    
    @Override
    public STDecimalNumber xgetEndChars() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDecimalNumber target = null;
            target = (STDecimalNumber)this.get_store().find_attribute_user(CTIndImpl.ENDCHARS$6);
            return target;
        }
    }
    
    @Override
    public boolean isSetEndChars() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTIndImpl.ENDCHARS$6) != null;
        }
    }
    
    @Override
    public void setEndChars(final BigInteger endChars) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTIndImpl.ENDCHARS$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTIndImpl.ENDCHARS$6);
            }
            target.setBigIntegerValue(endChars);
        }
    }
    
    @Override
    public void xsetEndChars(final STDecimalNumber endChars) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDecimalNumber target = null;
            target = (STDecimalNumber)this.get_store().find_attribute_user(CTIndImpl.ENDCHARS$6);
            if (target == null) {
                target = (STDecimalNumber)this.get_store().add_attribute_user(CTIndImpl.ENDCHARS$6);
            }
            target.set(endChars);
        }
    }
    
    @Override
    public void unsetEndChars() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTIndImpl.ENDCHARS$6);
        }
    }
    
    @Override
    public Object getLeft() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTIndImpl.LEFT$8);
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STSignedTwipsMeasure xgetLeft() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STSignedTwipsMeasure target = null;
            target = (STSignedTwipsMeasure)this.get_store().find_attribute_user(CTIndImpl.LEFT$8);
            return target;
        }
    }
    
    @Override
    public boolean isSetLeft() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTIndImpl.LEFT$8) != null;
        }
    }
    
    @Override
    public void setLeft(final Object left) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTIndImpl.LEFT$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTIndImpl.LEFT$8);
            }
            target.setObjectValue(left);
        }
    }
    
    @Override
    public void xsetLeft(final STSignedTwipsMeasure left) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STSignedTwipsMeasure target = null;
            target = (STSignedTwipsMeasure)this.get_store().find_attribute_user(CTIndImpl.LEFT$8);
            if (target == null) {
                target = (STSignedTwipsMeasure)this.get_store().add_attribute_user(CTIndImpl.LEFT$8);
            }
            target.set(left);
        }
    }
    
    @Override
    public void unsetLeft() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTIndImpl.LEFT$8);
        }
    }
    
    @Override
    public BigInteger getLeftChars() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTIndImpl.LEFTCHARS$10);
            if (target == null) {
                return null;
            }
            return target.getBigIntegerValue();
        }
    }
    
    @Override
    public STDecimalNumber xgetLeftChars() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDecimalNumber target = null;
            target = (STDecimalNumber)this.get_store().find_attribute_user(CTIndImpl.LEFTCHARS$10);
            return target;
        }
    }
    
    @Override
    public boolean isSetLeftChars() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTIndImpl.LEFTCHARS$10) != null;
        }
    }
    
    @Override
    public void setLeftChars(final BigInteger leftChars) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTIndImpl.LEFTCHARS$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTIndImpl.LEFTCHARS$10);
            }
            target.setBigIntegerValue(leftChars);
        }
    }
    
    @Override
    public void xsetLeftChars(final STDecimalNumber leftChars) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDecimalNumber target = null;
            target = (STDecimalNumber)this.get_store().find_attribute_user(CTIndImpl.LEFTCHARS$10);
            if (target == null) {
                target = (STDecimalNumber)this.get_store().add_attribute_user(CTIndImpl.LEFTCHARS$10);
            }
            target.set(leftChars);
        }
    }
    
    @Override
    public void unsetLeftChars() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTIndImpl.LEFTCHARS$10);
        }
    }
    
    @Override
    public Object getRight() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTIndImpl.RIGHT$12);
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STSignedTwipsMeasure xgetRight() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STSignedTwipsMeasure target = null;
            target = (STSignedTwipsMeasure)this.get_store().find_attribute_user(CTIndImpl.RIGHT$12);
            return target;
        }
    }
    
    @Override
    public boolean isSetRight() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTIndImpl.RIGHT$12) != null;
        }
    }
    
    @Override
    public void setRight(final Object right) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTIndImpl.RIGHT$12);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTIndImpl.RIGHT$12);
            }
            target.setObjectValue(right);
        }
    }
    
    @Override
    public void xsetRight(final STSignedTwipsMeasure right) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STSignedTwipsMeasure target = null;
            target = (STSignedTwipsMeasure)this.get_store().find_attribute_user(CTIndImpl.RIGHT$12);
            if (target == null) {
                target = (STSignedTwipsMeasure)this.get_store().add_attribute_user(CTIndImpl.RIGHT$12);
            }
            target.set(right);
        }
    }
    
    @Override
    public void unsetRight() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTIndImpl.RIGHT$12);
        }
    }
    
    @Override
    public BigInteger getRightChars() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTIndImpl.RIGHTCHARS$14);
            if (target == null) {
                return null;
            }
            return target.getBigIntegerValue();
        }
    }
    
    @Override
    public STDecimalNumber xgetRightChars() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDecimalNumber target = null;
            target = (STDecimalNumber)this.get_store().find_attribute_user(CTIndImpl.RIGHTCHARS$14);
            return target;
        }
    }
    
    @Override
    public boolean isSetRightChars() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTIndImpl.RIGHTCHARS$14) != null;
        }
    }
    
    @Override
    public void setRightChars(final BigInteger rightChars) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTIndImpl.RIGHTCHARS$14);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTIndImpl.RIGHTCHARS$14);
            }
            target.setBigIntegerValue(rightChars);
        }
    }
    
    @Override
    public void xsetRightChars(final STDecimalNumber rightChars) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDecimalNumber target = null;
            target = (STDecimalNumber)this.get_store().find_attribute_user(CTIndImpl.RIGHTCHARS$14);
            if (target == null) {
                target = (STDecimalNumber)this.get_store().add_attribute_user(CTIndImpl.RIGHTCHARS$14);
            }
            target.set(rightChars);
        }
    }
    
    @Override
    public void unsetRightChars() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTIndImpl.RIGHTCHARS$14);
        }
    }
    
    @Override
    public Object getHanging() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTIndImpl.HANGING$16);
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STTwipsMeasure xgetHanging() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTwipsMeasure target = null;
            target = (STTwipsMeasure)this.get_store().find_attribute_user(CTIndImpl.HANGING$16);
            return target;
        }
    }
    
    @Override
    public boolean isSetHanging() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTIndImpl.HANGING$16) != null;
        }
    }
    
    @Override
    public void setHanging(final Object hanging) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTIndImpl.HANGING$16);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTIndImpl.HANGING$16);
            }
            target.setObjectValue(hanging);
        }
    }
    
    @Override
    public void xsetHanging(final STTwipsMeasure hanging) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTwipsMeasure target = null;
            target = (STTwipsMeasure)this.get_store().find_attribute_user(CTIndImpl.HANGING$16);
            if (target == null) {
                target = (STTwipsMeasure)this.get_store().add_attribute_user(CTIndImpl.HANGING$16);
            }
            target.set(hanging);
        }
    }
    
    @Override
    public void unsetHanging() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTIndImpl.HANGING$16);
        }
    }
    
    @Override
    public BigInteger getHangingChars() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTIndImpl.HANGINGCHARS$18);
            if (target == null) {
                return null;
            }
            return target.getBigIntegerValue();
        }
    }
    
    @Override
    public STDecimalNumber xgetHangingChars() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDecimalNumber target = null;
            target = (STDecimalNumber)this.get_store().find_attribute_user(CTIndImpl.HANGINGCHARS$18);
            return target;
        }
    }
    
    @Override
    public boolean isSetHangingChars() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTIndImpl.HANGINGCHARS$18) != null;
        }
    }
    
    @Override
    public void setHangingChars(final BigInteger hangingChars) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTIndImpl.HANGINGCHARS$18);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTIndImpl.HANGINGCHARS$18);
            }
            target.setBigIntegerValue(hangingChars);
        }
    }
    
    @Override
    public void xsetHangingChars(final STDecimalNumber hangingChars) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDecimalNumber target = null;
            target = (STDecimalNumber)this.get_store().find_attribute_user(CTIndImpl.HANGINGCHARS$18);
            if (target == null) {
                target = (STDecimalNumber)this.get_store().add_attribute_user(CTIndImpl.HANGINGCHARS$18);
            }
            target.set(hangingChars);
        }
    }
    
    @Override
    public void unsetHangingChars() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTIndImpl.HANGINGCHARS$18);
        }
    }
    
    @Override
    public Object getFirstLine() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTIndImpl.FIRSTLINE$20);
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STTwipsMeasure xgetFirstLine() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTwipsMeasure target = null;
            target = (STTwipsMeasure)this.get_store().find_attribute_user(CTIndImpl.FIRSTLINE$20);
            return target;
        }
    }
    
    @Override
    public boolean isSetFirstLine() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTIndImpl.FIRSTLINE$20) != null;
        }
    }
    
    @Override
    public void setFirstLine(final Object firstLine) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTIndImpl.FIRSTLINE$20);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTIndImpl.FIRSTLINE$20);
            }
            target.setObjectValue(firstLine);
        }
    }
    
    @Override
    public void xsetFirstLine(final STTwipsMeasure firstLine) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTwipsMeasure target = null;
            target = (STTwipsMeasure)this.get_store().find_attribute_user(CTIndImpl.FIRSTLINE$20);
            if (target == null) {
                target = (STTwipsMeasure)this.get_store().add_attribute_user(CTIndImpl.FIRSTLINE$20);
            }
            target.set(firstLine);
        }
    }
    
    @Override
    public void unsetFirstLine() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTIndImpl.FIRSTLINE$20);
        }
    }
    
    @Override
    public BigInteger getFirstLineChars() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTIndImpl.FIRSTLINECHARS$22);
            if (target == null) {
                return null;
            }
            return target.getBigIntegerValue();
        }
    }
    
    @Override
    public STDecimalNumber xgetFirstLineChars() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDecimalNumber target = null;
            target = (STDecimalNumber)this.get_store().find_attribute_user(CTIndImpl.FIRSTLINECHARS$22);
            return target;
        }
    }
    
    @Override
    public boolean isSetFirstLineChars() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTIndImpl.FIRSTLINECHARS$22) != null;
        }
    }
    
    @Override
    public void setFirstLineChars(final BigInteger firstLineChars) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTIndImpl.FIRSTLINECHARS$22);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTIndImpl.FIRSTLINECHARS$22);
            }
            target.setBigIntegerValue(firstLineChars);
        }
    }
    
    @Override
    public void xsetFirstLineChars(final STDecimalNumber firstLineChars) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDecimalNumber target = null;
            target = (STDecimalNumber)this.get_store().find_attribute_user(CTIndImpl.FIRSTLINECHARS$22);
            if (target == null) {
                target = (STDecimalNumber)this.get_store().add_attribute_user(CTIndImpl.FIRSTLINECHARS$22);
            }
            target.set(firstLineChars);
        }
    }
    
    @Override
    public void unsetFirstLineChars() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTIndImpl.FIRSTLINECHARS$22);
        }
    }
    
    static {
        START$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "start");
        STARTCHARS$2 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "startChars");
        END$4 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "end");
        ENDCHARS$6 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "endChars");
        LEFT$8 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "left");
        LEFTCHARS$10 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "leftChars");
        RIGHT$12 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "right");
        RIGHTCHARS$14 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "rightChars");
        HANGING$16 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "hanging");
        HANGINGCHARS$18 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "hangingChars");
        FIRSTLINE$20 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "firstLine");
        FIRSTLINECHARS$22 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "firstLineChars");
    }
}
