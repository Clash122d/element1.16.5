// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.officeDocument.x2006.customProperties.impl;

import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STGuid;
import org.openxmlformats.schemas.officeDocument.x2006.docPropsVTypes.CTVstream;
import org.openxmlformats.schemas.officeDocument.x2006.docPropsVTypes.STError;
import org.openxmlformats.schemas.officeDocument.x2006.docPropsVTypes.STCy;
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.XmlDateTime;
import java.util.Calendar;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.XmlDecimal;
import java.math.BigDecimal;
import org.apache.xmlbeans.XmlDouble;
import org.apache.xmlbeans.XmlFloat;
import org.apache.xmlbeans.XmlUnsignedLong;
import java.math.BigInteger;
import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.XmlUnsignedShort;
import org.apache.xmlbeans.XmlUnsignedByte;
import org.apache.xmlbeans.XmlLong;
import org.apache.xmlbeans.XmlInt;
import org.apache.xmlbeans.XmlShort;
import org.apache.xmlbeans.XmlByte;
import org.openxmlformats.schemas.officeDocument.x2006.docPropsVTypes.CTNull;
import org.openxmlformats.schemas.officeDocument.x2006.docPropsVTypes.CTEmpty;
import org.apache.xmlbeans.XmlBase64Binary;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.officeDocument.x2006.docPropsVTypes.CTArray;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.officeDocument.x2006.docPropsVTypes.CTVector;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.officeDocument.x2006.customProperties.CTProperty;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTPropertyImpl extends XmlComplexContentImpl implements CTProperty
{
    private static final long serialVersionUID = 1L;
    private static final QName VECTOR$0;
    private static final QName ARRAY$2;
    private static final QName BLOB$4;
    private static final QName OBLOB$6;
    private static final QName EMPTY$8;
    private static final QName NULL$10;
    private static final QName I1$12;
    private static final QName I2$14;
    private static final QName I4$16;
    private static final QName I8$18;
    private static final QName INT$20;
    private static final QName UI1$22;
    private static final QName UI2$24;
    private static final QName UI4$26;
    private static final QName UI8$28;
    private static final QName UINT$30;
    private static final QName R4$32;
    private static final QName R8$34;
    private static final QName DECIMAL$36;
    private static final QName LPSTR$38;
    private static final QName LPWSTR$40;
    private static final QName BSTR$42;
    private static final QName DATE$44;
    private static final QName FILETIME$46;
    private static final QName BOOL$48;
    private static final QName CY$50;
    private static final QName ERROR$52;
    private static final QName STREAM$54;
    private static final QName OSTREAM$56;
    private static final QName STORAGE$58;
    private static final QName OSTORAGE$60;
    private static final QName VSTREAM$62;
    private static final QName CLSID$64;
    private static final QName FMTID$66;
    private static final QName PID$68;
    private static final QName NAME$70;
    private static final QName LINKTARGET$72;
    
    public CTPropertyImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTVector getVector() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTVector target = null;
            target = (CTVector)this.get_store().find_element_user(CTPropertyImpl.VECTOR$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetVector() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPropertyImpl.VECTOR$0) != 0;
        }
    }
    
    @Override
    public void setVector(final CTVector vector) {
        this.generatedSetterHelperImpl(vector, CTPropertyImpl.VECTOR$0, 0, (short)1);
    }
    
    @Override
    public CTVector addNewVector() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTVector target = null;
            target = (CTVector)this.get_store().add_element_user(CTPropertyImpl.VECTOR$0);
            return target;
        }
    }
    
    @Override
    public void unsetVector() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPropertyImpl.VECTOR$0, 0);
        }
    }
    
    @Override
    public CTArray getArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTArray target = null;
            target = (CTArray)this.get_store().find_element_user(CTPropertyImpl.ARRAY$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPropertyImpl.ARRAY$2) != 0;
        }
    }
    
    @Override
    public void setArray(final CTArray array) {
        this.generatedSetterHelperImpl((XmlObject)array, CTPropertyImpl.ARRAY$2, 0, (short)1);
    }
    
    @Override
    public CTArray addNewArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTArray target = null;
            target = (CTArray)this.get_store().add_element_user(CTPropertyImpl.ARRAY$2);
            return target;
        }
    }
    
    @Override
    public void unsetArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPropertyImpl.ARRAY$2, 0);
        }
    }
    
    @Override
    public byte[] getBlob() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertyImpl.BLOB$4, 0);
            if (target == null) {
                return null;
            }
            return target.getByteArrayValue();
        }
    }
    
    @Override
    public XmlBase64Binary xgetBlob() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBase64Binary target = null;
            target = (XmlBase64Binary)this.get_store().find_element_user(CTPropertyImpl.BLOB$4, 0);
            return target;
        }
    }
    
    @Override
    public boolean isSetBlob() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPropertyImpl.BLOB$4) != 0;
        }
    }
    
    @Override
    public void setBlob(final byte[] blob) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertyImpl.BLOB$4, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTPropertyImpl.BLOB$4);
            }
            target.setByteArrayValue(blob);
        }
    }
    
    @Override
    public void xsetBlob(final XmlBase64Binary blob) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBase64Binary target = null;
            target = (XmlBase64Binary)this.get_store().find_element_user(CTPropertyImpl.BLOB$4, 0);
            if (target == null) {
                target = (XmlBase64Binary)this.get_store().add_element_user(CTPropertyImpl.BLOB$4);
            }
            target.set(blob);
        }
    }
    
    @Override
    public void unsetBlob() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPropertyImpl.BLOB$4, 0);
        }
    }
    
    @Override
    public byte[] getOblob() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertyImpl.OBLOB$6, 0);
            if (target == null) {
                return null;
            }
            return target.getByteArrayValue();
        }
    }
    
    @Override
    public XmlBase64Binary xgetOblob() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBase64Binary target = null;
            target = (XmlBase64Binary)this.get_store().find_element_user(CTPropertyImpl.OBLOB$6, 0);
            return target;
        }
    }
    
    @Override
    public boolean isSetOblob() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPropertyImpl.OBLOB$6) != 0;
        }
    }
    
    @Override
    public void setOblob(final byte[] oblob) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertyImpl.OBLOB$6, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTPropertyImpl.OBLOB$6);
            }
            target.setByteArrayValue(oblob);
        }
    }
    
    @Override
    public void xsetOblob(final XmlBase64Binary oblob) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBase64Binary target = null;
            target = (XmlBase64Binary)this.get_store().find_element_user(CTPropertyImpl.OBLOB$6, 0);
            if (target == null) {
                target = (XmlBase64Binary)this.get_store().add_element_user(CTPropertyImpl.OBLOB$6);
            }
            target.set(oblob);
        }
    }
    
    @Override
    public void unsetOblob() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPropertyImpl.OBLOB$6, 0);
        }
    }
    
    @Override
    public CTEmpty getEmpty() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmpty target = null;
            target = (CTEmpty)this.get_store().find_element_user(CTPropertyImpl.EMPTY$8, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetEmpty() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPropertyImpl.EMPTY$8) != 0;
        }
    }
    
    @Override
    public void setEmpty(final CTEmpty empty) {
        this.generatedSetterHelperImpl((XmlObject)empty, CTPropertyImpl.EMPTY$8, 0, (short)1);
    }
    
    @Override
    public CTEmpty addNewEmpty() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmpty target = null;
            target = (CTEmpty)this.get_store().add_element_user(CTPropertyImpl.EMPTY$8);
            return target;
        }
    }
    
    @Override
    public void unsetEmpty() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPropertyImpl.EMPTY$8, 0);
        }
    }
    
    @Override
    public CTNull getNull() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNull target = null;
            target = (CTNull)this.get_store().find_element_user(CTPropertyImpl.NULL$10, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetNull() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPropertyImpl.NULL$10) != 0;
        }
    }
    
    @Override
    public void setNull(final CTNull xnull) {
        this.generatedSetterHelperImpl((XmlObject)xnull, CTPropertyImpl.NULL$10, 0, (short)1);
    }
    
    @Override
    public CTNull addNewNull() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNull target = null;
            target = (CTNull)this.get_store().add_element_user(CTPropertyImpl.NULL$10);
            return target;
        }
    }
    
    @Override
    public void unsetNull() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPropertyImpl.NULL$10, 0);
        }
    }
    
    @Override
    public byte getI1() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertyImpl.I1$12, 0);
            if (target == null) {
                return 0;
            }
            return target.getByteValue();
        }
    }
    
    @Override
    public XmlByte xgetI1() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlByte target = null;
            target = (XmlByte)this.get_store().find_element_user(CTPropertyImpl.I1$12, 0);
            return target;
        }
    }
    
    @Override
    public boolean isSetI1() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPropertyImpl.I1$12) != 0;
        }
    }
    
    @Override
    public void setI1(final byte i1) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertyImpl.I1$12, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTPropertyImpl.I1$12);
            }
            target.setByteValue(i1);
        }
    }
    
    @Override
    public void xsetI1(final XmlByte i1) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlByte target = null;
            target = (XmlByte)this.get_store().find_element_user(CTPropertyImpl.I1$12, 0);
            if (target == null) {
                target = (XmlByte)this.get_store().add_element_user(CTPropertyImpl.I1$12);
            }
            target.set(i1);
        }
    }
    
    @Override
    public void unsetI1() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPropertyImpl.I1$12, 0);
        }
    }
    
    @Override
    public short getI2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertyImpl.I2$14, 0);
            if (target == null) {
                return 0;
            }
            return target.getShortValue();
        }
    }
    
    @Override
    public XmlShort xgetI2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlShort target = null;
            target = (XmlShort)this.get_store().find_element_user(CTPropertyImpl.I2$14, 0);
            return target;
        }
    }
    
    @Override
    public boolean isSetI2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPropertyImpl.I2$14) != 0;
        }
    }
    
    @Override
    public void setI2(final short i2) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertyImpl.I2$14, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTPropertyImpl.I2$14);
            }
            target.setShortValue(i2);
        }
    }
    
    @Override
    public void xsetI2(final XmlShort i2) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlShort target = null;
            target = (XmlShort)this.get_store().find_element_user(CTPropertyImpl.I2$14, 0);
            if (target == null) {
                target = (XmlShort)this.get_store().add_element_user(CTPropertyImpl.I2$14);
            }
            target.set(i2);
        }
    }
    
    @Override
    public void unsetI2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPropertyImpl.I2$14, 0);
        }
    }
    
    @Override
    public int getI4() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertyImpl.I4$16, 0);
            if (target == null) {
                return 0;
            }
            return target.getIntValue();
        }
    }
    
    @Override
    public XmlInt xgetI4() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInt target = null;
            target = (XmlInt)this.get_store().find_element_user(CTPropertyImpl.I4$16, 0);
            return target;
        }
    }
    
    @Override
    public boolean isSetI4() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPropertyImpl.I4$16) != 0;
        }
    }
    
    @Override
    public void setI4(final int i4) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertyImpl.I4$16, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTPropertyImpl.I4$16);
            }
            target.setIntValue(i4);
        }
    }
    
    @Override
    public void xsetI4(final XmlInt i4) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInt target = null;
            target = (XmlInt)this.get_store().find_element_user(CTPropertyImpl.I4$16, 0);
            if (target == null) {
                target = (XmlInt)this.get_store().add_element_user(CTPropertyImpl.I4$16);
            }
            target.set(i4);
        }
    }
    
    @Override
    public void unsetI4() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPropertyImpl.I4$16, 0);
        }
    }
    
    @Override
    public long getI8() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertyImpl.I8$18, 0);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlLong xgetI8() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlLong target = null;
            target = (XmlLong)this.get_store().find_element_user(CTPropertyImpl.I8$18, 0);
            return target;
        }
    }
    
    @Override
    public boolean isSetI8() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPropertyImpl.I8$18) != 0;
        }
    }
    
    @Override
    public void setI8(final long i8) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertyImpl.I8$18, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTPropertyImpl.I8$18);
            }
            target.setLongValue(i8);
        }
    }
    
    @Override
    public void xsetI8(final XmlLong i8) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlLong target = null;
            target = (XmlLong)this.get_store().find_element_user(CTPropertyImpl.I8$18, 0);
            if (target == null) {
                target = (XmlLong)this.get_store().add_element_user(CTPropertyImpl.I8$18);
            }
            target.set(i8);
        }
    }
    
    @Override
    public void unsetI8() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPropertyImpl.I8$18, 0);
        }
    }
    
    @Override
    public int getInt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertyImpl.INT$20, 0);
            if (target == null) {
                return 0;
            }
            return target.getIntValue();
        }
    }
    
    @Override
    public XmlInt xgetInt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInt target = null;
            target = (XmlInt)this.get_store().find_element_user(CTPropertyImpl.INT$20, 0);
            return target;
        }
    }
    
    @Override
    public boolean isSetInt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPropertyImpl.INT$20) != 0;
        }
    }
    
    @Override
    public void setInt(final int xint) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertyImpl.INT$20, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTPropertyImpl.INT$20);
            }
            target.setIntValue(xint);
        }
    }
    
    @Override
    public void xsetInt(final XmlInt xint) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInt target = null;
            target = (XmlInt)this.get_store().find_element_user(CTPropertyImpl.INT$20, 0);
            if (target == null) {
                target = (XmlInt)this.get_store().add_element_user(CTPropertyImpl.INT$20);
            }
            target.set(xint);
        }
    }
    
    @Override
    public void unsetInt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPropertyImpl.INT$20, 0);
        }
    }
    
    @Override
    public short getUi1() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertyImpl.UI1$22, 0);
            if (target == null) {
                return 0;
            }
            return target.getShortValue();
        }
    }
    
    @Override
    public XmlUnsignedByte xgetUi1() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedByte target = null;
            target = (XmlUnsignedByte)this.get_store().find_element_user(CTPropertyImpl.UI1$22, 0);
            return target;
        }
    }
    
    @Override
    public boolean isSetUi1() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPropertyImpl.UI1$22) != 0;
        }
    }
    
    @Override
    public void setUi1(final short ui1) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertyImpl.UI1$22, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTPropertyImpl.UI1$22);
            }
            target.setShortValue(ui1);
        }
    }
    
    @Override
    public void xsetUi1(final XmlUnsignedByte ui1) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedByte target = null;
            target = (XmlUnsignedByte)this.get_store().find_element_user(CTPropertyImpl.UI1$22, 0);
            if (target == null) {
                target = (XmlUnsignedByte)this.get_store().add_element_user(CTPropertyImpl.UI1$22);
            }
            target.set(ui1);
        }
    }
    
    @Override
    public void unsetUi1() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPropertyImpl.UI1$22, 0);
        }
    }
    
    @Override
    public int getUi2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertyImpl.UI2$24, 0);
            if (target == null) {
                return 0;
            }
            return target.getIntValue();
        }
    }
    
    @Override
    public XmlUnsignedShort xgetUi2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedShort target = null;
            target = (XmlUnsignedShort)this.get_store().find_element_user(CTPropertyImpl.UI2$24, 0);
            return target;
        }
    }
    
    @Override
    public boolean isSetUi2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPropertyImpl.UI2$24) != 0;
        }
    }
    
    @Override
    public void setUi2(final int ui2) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertyImpl.UI2$24, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTPropertyImpl.UI2$24);
            }
            target.setIntValue(ui2);
        }
    }
    
    @Override
    public void xsetUi2(final XmlUnsignedShort ui2) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedShort target = null;
            target = (XmlUnsignedShort)this.get_store().find_element_user(CTPropertyImpl.UI2$24, 0);
            if (target == null) {
                target = (XmlUnsignedShort)this.get_store().add_element_user(CTPropertyImpl.UI2$24);
            }
            target.set(ui2);
        }
    }
    
    @Override
    public void unsetUi2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPropertyImpl.UI2$24, 0);
        }
    }
    
    @Override
    public long getUi4() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertyImpl.UI4$26, 0);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetUi4() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_element_user(CTPropertyImpl.UI4$26, 0);
            return target;
        }
    }
    
    @Override
    public boolean isSetUi4() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPropertyImpl.UI4$26) != 0;
        }
    }
    
    @Override
    public void setUi4(final long ui4) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertyImpl.UI4$26, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTPropertyImpl.UI4$26);
            }
            target.setLongValue(ui4);
        }
    }
    
    @Override
    public void xsetUi4(final XmlUnsignedInt ui4) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_element_user(CTPropertyImpl.UI4$26, 0);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_element_user(CTPropertyImpl.UI4$26);
            }
            target.set(ui4);
        }
    }
    
    @Override
    public void unsetUi4() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPropertyImpl.UI4$26, 0);
        }
    }
    
    @Override
    public BigInteger getUi8() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertyImpl.UI8$28, 0);
            if (target == null) {
                return null;
            }
            return target.getBigIntegerValue();
        }
    }
    
    @Override
    public XmlUnsignedLong xgetUi8() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedLong target = null;
            target = (XmlUnsignedLong)this.get_store().find_element_user(CTPropertyImpl.UI8$28, 0);
            return target;
        }
    }
    
    @Override
    public boolean isSetUi8() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPropertyImpl.UI8$28) != 0;
        }
    }
    
    @Override
    public void setUi8(final BigInteger ui8) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertyImpl.UI8$28, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTPropertyImpl.UI8$28);
            }
            target.setBigIntegerValue(ui8);
        }
    }
    
    @Override
    public void xsetUi8(final XmlUnsignedLong ui8) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedLong target = null;
            target = (XmlUnsignedLong)this.get_store().find_element_user(CTPropertyImpl.UI8$28, 0);
            if (target == null) {
                target = (XmlUnsignedLong)this.get_store().add_element_user(CTPropertyImpl.UI8$28);
            }
            target.set(ui8);
        }
    }
    
    @Override
    public void unsetUi8() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPropertyImpl.UI8$28, 0);
        }
    }
    
    @Override
    public long getUint() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertyImpl.UINT$30, 0);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetUint() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_element_user(CTPropertyImpl.UINT$30, 0);
            return target;
        }
    }
    
    @Override
    public boolean isSetUint() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPropertyImpl.UINT$30) != 0;
        }
    }
    
    @Override
    public void setUint(final long uint) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertyImpl.UINT$30, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTPropertyImpl.UINT$30);
            }
            target.setLongValue(uint);
        }
    }
    
    @Override
    public void xsetUint(final XmlUnsignedInt uint) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_element_user(CTPropertyImpl.UINT$30, 0);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_element_user(CTPropertyImpl.UINT$30);
            }
            target.set(uint);
        }
    }
    
    @Override
    public void unsetUint() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPropertyImpl.UINT$30, 0);
        }
    }
    
    @Override
    public float getR4() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertyImpl.R4$32, 0);
            if (target == null) {
                return 0.0f;
            }
            return target.getFloatValue();
        }
    }
    
    @Override
    public XmlFloat xgetR4() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlFloat target = null;
            target = (XmlFloat)this.get_store().find_element_user(CTPropertyImpl.R4$32, 0);
            return target;
        }
    }
    
    @Override
    public boolean isSetR4() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPropertyImpl.R4$32) != 0;
        }
    }
    
    @Override
    public void setR4(final float r4) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertyImpl.R4$32, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTPropertyImpl.R4$32);
            }
            target.setFloatValue(r4);
        }
    }
    
    @Override
    public void xsetR4(final XmlFloat r4) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlFloat target = null;
            target = (XmlFloat)this.get_store().find_element_user(CTPropertyImpl.R4$32, 0);
            if (target == null) {
                target = (XmlFloat)this.get_store().add_element_user(CTPropertyImpl.R4$32);
            }
            target.set(r4);
        }
    }
    
    @Override
    public void unsetR4() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPropertyImpl.R4$32, 0);
        }
    }
    
    @Override
    public double getR8() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertyImpl.R8$34, 0);
            if (target == null) {
                return 0.0;
            }
            return target.getDoubleValue();
        }
    }
    
    @Override
    public XmlDouble xgetR8() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDouble target = null;
            target = (XmlDouble)this.get_store().find_element_user(CTPropertyImpl.R8$34, 0);
            return target;
        }
    }
    
    @Override
    public boolean isSetR8() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPropertyImpl.R8$34) != 0;
        }
    }
    
    @Override
    public void setR8(final double r8) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertyImpl.R8$34, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTPropertyImpl.R8$34);
            }
            target.setDoubleValue(r8);
        }
    }
    
    @Override
    public void xsetR8(final XmlDouble r8) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDouble target = null;
            target = (XmlDouble)this.get_store().find_element_user(CTPropertyImpl.R8$34, 0);
            if (target == null) {
                target = (XmlDouble)this.get_store().add_element_user(CTPropertyImpl.R8$34);
            }
            target.set(r8);
        }
    }
    
    @Override
    public void unsetR8() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPropertyImpl.R8$34, 0);
        }
    }
    
    @Override
    public BigDecimal getDecimal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertyImpl.DECIMAL$36, 0);
            if (target == null) {
                return null;
            }
            return target.getBigDecimalValue();
        }
    }
    
    @Override
    public XmlDecimal xgetDecimal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDecimal target = null;
            target = (XmlDecimal)this.get_store().find_element_user(CTPropertyImpl.DECIMAL$36, 0);
            return target;
        }
    }
    
    @Override
    public boolean isSetDecimal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPropertyImpl.DECIMAL$36) != 0;
        }
    }
    
    @Override
    public void setDecimal(final BigDecimal decimal) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertyImpl.DECIMAL$36, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTPropertyImpl.DECIMAL$36);
            }
            target.setBigDecimalValue(decimal);
        }
    }
    
    @Override
    public void xsetDecimal(final XmlDecimal decimal) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDecimal target = null;
            target = (XmlDecimal)this.get_store().find_element_user(CTPropertyImpl.DECIMAL$36, 0);
            if (target == null) {
                target = (XmlDecimal)this.get_store().add_element_user(CTPropertyImpl.DECIMAL$36);
            }
            target.set(decimal);
        }
    }
    
    @Override
    public void unsetDecimal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPropertyImpl.DECIMAL$36, 0);
        }
    }
    
    @Override
    public String getLpstr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertyImpl.LPSTR$38, 0);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetLpstr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_element_user(CTPropertyImpl.LPSTR$38, 0);
            return target;
        }
    }
    
    @Override
    public boolean isSetLpstr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPropertyImpl.LPSTR$38) != 0;
        }
    }
    
    @Override
    public void setLpstr(final String lpstr) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertyImpl.LPSTR$38, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTPropertyImpl.LPSTR$38);
            }
            target.setStringValue(lpstr);
        }
    }
    
    @Override
    public void xsetLpstr(final XmlString lpstr) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_element_user(CTPropertyImpl.LPSTR$38, 0);
            if (target == null) {
                target = (XmlString)this.get_store().add_element_user(CTPropertyImpl.LPSTR$38);
            }
            target.set(lpstr);
        }
    }
    
    @Override
    public void unsetLpstr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPropertyImpl.LPSTR$38, 0);
        }
    }
    
    @Override
    public String getLpwstr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertyImpl.LPWSTR$40, 0);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetLpwstr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_element_user(CTPropertyImpl.LPWSTR$40, 0);
            return target;
        }
    }
    
    @Override
    public boolean isSetLpwstr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPropertyImpl.LPWSTR$40) != 0;
        }
    }
    
    @Override
    public void setLpwstr(final String lpwstr) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertyImpl.LPWSTR$40, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTPropertyImpl.LPWSTR$40);
            }
            target.setStringValue(lpwstr);
        }
    }
    
    @Override
    public void xsetLpwstr(final XmlString lpwstr) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_element_user(CTPropertyImpl.LPWSTR$40, 0);
            if (target == null) {
                target = (XmlString)this.get_store().add_element_user(CTPropertyImpl.LPWSTR$40);
            }
            target.set(lpwstr);
        }
    }
    
    @Override
    public void unsetLpwstr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPropertyImpl.LPWSTR$40, 0);
        }
    }
    
    @Override
    public String getBstr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertyImpl.BSTR$42, 0);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetBstr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_element_user(CTPropertyImpl.BSTR$42, 0);
            return target;
        }
    }
    
    @Override
    public boolean isSetBstr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPropertyImpl.BSTR$42) != 0;
        }
    }
    
    @Override
    public void setBstr(final String bstr) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertyImpl.BSTR$42, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTPropertyImpl.BSTR$42);
            }
            target.setStringValue(bstr);
        }
    }
    
    @Override
    public void xsetBstr(final XmlString bstr) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_element_user(CTPropertyImpl.BSTR$42, 0);
            if (target == null) {
                target = (XmlString)this.get_store().add_element_user(CTPropertyImpl.BSTR$42);
            }
            target.set(bstr);
        }
    }
    
    @Override
    public void unsetBstr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPropertyImpl.BSTR$42, 0);
        }
    }
    
    @Override
    public Calendar getDate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertyImpl.DATE$44, 0);
            if (target == null) {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    @Override
    public XmlDateTime xgetDate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDateTime target = null;
            target = (XmlDateTime)this.get_store().find_element_user(CTPropertyImpl.DATE$44, 0);
            return target;
        }
    }
    
    @Override
    public boolean isSetDate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPropertyImpl.DATE$44) != 0;
        }
    }
    
    @Override
    public void setDate(final Calendar date) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertyImpl.DATE$44, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTPropertyImpl.DATE$44);
            }
            target.setCalendarValue(date);
        }
    }
    
    @Override
    public void xsetDate(final XmlDateTime date) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDateTime target = null;
            target = (XmlDateTime)this.get_store().find_element_user(CTPropertyImpl.DATE$44, 0);
            if (target == null) {
                target = (XmlDateTime)this.get_store().add_element_user(CTPropertyImpl.DATE$44);
            }
            target.set(date);
        }
    }
    
    @Override
    public void unsetDate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPropertyImpl.DATE$44, 0);
        }
    }
    
    @Override
    public Calendar getFiletime() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertyImpl.FILETIME$46, 0);
            if (target == null) {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    @Override
    public XmlDateTime xgetFiletime() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDateTime target = null;
            target = (XmlDateTime)this.get_store().find_element_user(CTPropertyImpl.FILETIME$46, 0);
            return target;
        }
    }
    
    @Override
    public boolean isSetFiletime() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPropertyImpl.FILETIME$46) != 0;
        }
    }
    
    @Override
    public void setFiletime(final Calendar filetime) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertyImpl.FILETIME$46, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTPropertyImpl.FILETIME$46);
            }
            target.setCalendarValue(filetime);
        }
    }
    
    @Override
    public void xsetFiletime(final XmlDateTime filetime) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDateTime target = null;
            target = (XmlDateTime)this.get_store().find_element_user(CTPropertyImpl.FILETIME$46, 0);
            if (target == null) {
                target = (XmlDateTime)this.get_store().add_element_user(CTPropertyImpl.FILETIME$46);
            }
            target.set(filetime);
        }
    }
    
    @Override
    public void unsetFiletime() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPropertyImpl.FILETIME$46, 0);
        }
    }
    
    @Override
    public boolean getBool() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertyImpl.BOOL$48, 0);
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetBool() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_element_user(CTPropertyImpl.BOOL$48, 0);
            return target;
        }
    }
    
    @Override
    public boolean isSetBool() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPropertyImpl.BOOL$48) != 0;
        }
    }
    
    @Override
    public void setBool(final boolean bool) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertyImpl.BOOL$48, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTPropertyImpl.BOOL$48);
            }
            target.setBooleanValue(bool);
        }
    }
    
    @Override
    public void xsetBool(final XmlBoolean bool) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_element_user(CTPropertyImpl.BOOL$48, 0);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_element_user(CTPropertyImpl.BOOL$48);
            }
            target.set(bool);
        }
    }
    
    @Override
    public void unsetBool() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPropertyImpl.BOOL$48, 0);
        }
    }
    
    @Override
    public String getCy() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertyImpl.CY$50, 0);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STCy xgetCy() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCy target = null;
            target = (STCy)this.get_store().find_element_user(CTPropertyImpl.CY$50, 0);
            return target;
        }
    }
    
    @Override
    public boolean isSetCy() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPropertyImpl.CY$50) != 0;
        }
    }
    
    @Override
    public void setCy(final String cy) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertyImpl.CY$50, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTPropertyImpl.CY$50);
            }
            target.setStringValue(cy);
        }
    }
    
    @Override
    public void xsetCy(final STCy cy) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCy target = null;
            target = (STCy)this.get_store().find_element_user(CTPropertyImpl.CY$50, 0);
            if (target == null) {
                target = (STCy)this.get_store().add_element_user(CTPropertyImpl.CY$50);
            }
            target.set((XmlObject)cy);
        }
    }
    
    @Override
    public void unsetCy() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPropertyImpl.CY$50, 0);
        }
    }
    
    @Override
    public String getError() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertyImpl.ERROR$52, 0);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STError xgetError() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STError target = null;
            target = (STError)this.get_store().find_element_user(CTPropertyImpl.ERROR$52, 0);
            return target;
        }
    }
    
    @Override
    public boolean isSetError() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPropertyImpl.ERROR$52) != 0;
        }
    }
    
    @Override
    public void setError(final String error) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertyImpl.ERROR$52, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTPropertyImpl.ERROR$52);
            }
            target.setStringValue(error);
        }
    }
    
    @Override
    public void xsetError(final STError error) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STError target = null;
            target = (STError)this.get_store().find_element_user(CTPropertyImpl.ERROR$52, 0);
            if (target == null) {
                target = (STError)this.get_store().add_element_user(CTPropertyImpl.ERROR$52);
            }
            target.set((XmlObject)error);
        }
    }
    
    @Override
    public void unsetError() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPropertyImpl.ERROR$52, 0);
        }
    }
    
    @Override
    public byte[] getStream() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertyImpl.STREAM$54, 0);
            if (target == null) {
                return null;
            }
            return target.getByteArrayValue();
        }
    }
    
    @Override
    public XmlBase64Binary xgetStream() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBase64Binary target = null;
            target = (XmlBase64Binary)this.get_store().find_element_user(CTPropertyImpl.STREAM$54, 0);
            return target;
        }
    }
    
    @Override
    public boolean isSetStream() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPropertyImpl.STREAM$54) != 0;
        }
    }
    
    @Override
    public void setStream(final byte[] stream) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertyImpl.STREAM$54, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTPropertyImpl.STREAM$54);
            }
            target.setByteArrayValue(stream);
        }
    }
    
    @Override
    public void xsetStream(final XmlBase64Binary stream) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBase64Binary target = null;
            target = (XmlBase64Binary)this.get_store().find_element_user(CTPropertyImpl.STREAM$54, 0);
            if (target == null) {
                target = (XmlBase64Binary)this.get_store().add_element_user(CTPropertyImpl.STREAM$54);
            }
            target.set(stream);
        }
    }
    
    @Override
    public void unsetStream() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPropertyImpl.STREAM$54, 0);
        }
    }
    
    @Override
    public byte[] getOstream() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertyImpl.OSTREAM$56, 0);
            if (target == null) {
                return null;
            }
            return target.getByteArrayValue();
        }
    }
    
    @Override
    public XmlBase64Binary xgetOstream() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBase64Binary target = null;
            target = (XmlBase64Binary)this.get_store().find_element_user(CTPropertyImpl.OSTREAM$56, 0);
            return target;
        }
    }
    
    @Override
    public boolean isSetOstream() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPropertyImpl.OSTREAM$56) != 0;
        }
    }
    
    @Override
    public void setOstream(final byte[] ostream) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertyImpl.OSTREAM$56, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTPropertyImpl.OSTREAM$56);
            }
            target.setByteArrayValue(ostream);
        }
    }
    
    @Override
    public void xsetOstream(final XmlBase64Binary ostream) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBase64Binary target = null;
            target = (XmlBase64Binary)this.get_store().find_element_user(CTPropertyImpl.OSTREAM$56, 0);
            if (target == null) {
                target = (XmlBase64Binary)this.get_store().add_element_user(CTPropertyImpl.OSTREAM$56);
            }
            target.set(ostream);
        }
    }
    
    @Override
    public void unsetOstream() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPropertyImpl.OSTREAM$56, 0);
        }
    }
    
    @Override
    public byte[] getStorage() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertyImpl.STORAGE$58, 0);
            if (target == null) {
                return null;
            }
            return target.getByteArrayValue();
        }
    }
    
    @Override
    public XmlBase64Binary xgetStorage() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBase64Binary target = null;
            target = (XmlBase64Binary)this.get_store().find_element_user(CTPropertyImpl.STORAGE$58, 0);
            return target;
        }
    }
    
    @Override
    public boolean isSetStorage() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPropertyImpl.STORAGE$58) != 0;
        }
    }
    
    @Override
    public void setStorage(final byte[] storage) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertyImpl.STORAGE$58, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTPropertyImpl.STORAGE$58);
            }
            target.setByteArrayValue(storage);
        }
    }
    
    @Override
    public void xsetStorage(final XmlBase64Binary storage) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBase64Binary target = null;
            target = (XmlBase64Binary)this.get_store().find_element_user(CTPropertyImpl.STORAGE$58, 0);
            if (target == null) {
                target = (XmlBase64Binary)this.get_store().add_element_user(CTPropertyImpl.STORAGE$58);
            }
            target.set(storage);
        }
    }
    
    @Override
    public void unsetStorage() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPropertyImpl.STORAGE$58, 0);
        }
    }
    
    @Override
    public byte[] getOstorage() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertyImpl.OSTORAGE$60, 0);
            if (target == null) {
                return null;
            }
            return target.getByteArrayValue();
        }
    }
    
    @Override
    public XmlBase64Binary xgetOstorage() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBase64Binary target = null;
            target = (XmlBase64Binary)this.get_store().find_element_user(CTPropertyImpl.OSTORAGE$60, 0);
            return target;
        }
    }
    
    @Override
    public boolean isSetOstorage() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPropertyImpl.OSTORAGE$60) != 0;
        }
    }
    
    @Override
    public void setOstorage(final byte[] ostorage) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertyImpl.OSTORAGE$60, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTPropertyImpl.OSTORAGE$60);
            }
            target.setByteArrayValue(ostorage);
        }
    }
    
    @Override
    public void xsetOstorage(final XmlBase64Binary ostorage) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBase64Binary target = null;
            target = (XmlBase64Binary)this.get_store().find_element_user(CTPropertyImpl.OSTORAGE$60, 0);
            if (target == null) {
                target = (XmlBase64Binary)this.get_store().add_element_user(CTPropertyImpl.OSTORAGE$60);
            }
            target.set(ostorage);
        }
    }
    
    @Override
    public void unsetOstorage() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPropertyImpl.OSTORAGE$60, 0);
        }
    }
    
    @Override
    public CTVstream getVstream() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTVstream target = null;
            target = (CTVstream)this.get_store().find_element_user(CTPropertyImpl.VSTREAM$62, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetVstream() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPropertyImpl.VSTREAM$62) != 0;
        }
    }
    
    @Override
    public void setVstream(final CTVstream vstream) {
        this.generatedSetterHelperImpl((XmlObject)vstream, CTPropertyImpl.VSTREAM$62, 0, (short)1);
    }
    
    @Override
    public CTVstream addNewVstream() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTVstream target = null;
            target = (CTVstream)this.get_store().add_element_user(CTPropertyImpl.VSTREAM$62);
            return target;
        }
    }
    
    @Override
    public void unsetVstream() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPropertyImpl.VSTREAM$62, 0);
        }
    }
    
    @Override
    public String getClsid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertyImpl.CLSID$64, 0);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STGuid xgetClsid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STGuid target = null;
            target = (STGuid)this.get_store().find_element_user(CTPropertyImpl.CLSID$64, 0);
            return target;
        }
    }
    
    @Override
    public boolean isSetClsid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPropertyImpl.CLSID$64) != 0;
        }
    }
    
    @Override
    public void setClsid(final String clsid) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertyImpl.CLSID$64, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTPropertyImpl.CLSID$64);
            }
            target.setStringValue(clsid);
        }
    }
    
    @Override
    public void xsetClsid(final STGuid clsid) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STGuid target = null;
            target = (STGuid)this.get_store().find_element_user(CTPropertyImpl.CLSID$64, 0);
            if (target == null) {
                target = (STGuid)this.get_store().add_element_user(CTPropertyImpl.CLSID$64);
            }
            target.set(clsid);
        }
    }
    
    @Override
    public void unsetClsid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPropertyImpl.CLSID$64, 0);
        }
    }
    
    @Override
    public String getFmtid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPropertyImpl.FMTID$66);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STGuid xgetFmtid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STGuid target = null;
            target = (STGuid)this.get_store().find_attribute_user(CTPropertyImpl.FMTID$66);
            return target;
        }
    }
    
    @Override
    public void setFmtid(final String fmtid) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPropertyImpl.FMTID$66);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPropertyImpl.FMTID$66);
            }
            target.setStringValue(fmtid);
        }
    }
    
    @Override
    public void xsetFmtid(final STGuid fmtid) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STGuid target = null;
            target = (STGuid)this.get_store().find_attribute_user(CTPropertyImpl.FMTID$66);
            if (target == null) {
                target = (STGuid)this.get_store().add_attribute_user(CTPropertyImpl.FMTID$66);
            }
            target.set(fmtid);
        }
    }
    
    @Override
    public int getPid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPropertyImpl.PID$68);
            if (target == null) {
                return 0;
            }
            return target.getIntValue();
        }
    }
    
    @Override
    public XmlInt xgetPid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInt target = null;
            target = (XmlInt)this.get_store().find_attribute_user(CTPropertyImpl.PID$68);
            return target;
        }
    }
    
    @Override
    public void setPid(final int pid) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPropertyImpl.PID$68);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPropertyImpl.PID$68);
            }
            target.setIntValue(pid);
        }
    }
    
    @Override
    public void xsetPid(final XmlInt pid) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInt target = null;
            target = (XmlInt)this.get_store().find_attribute_user(CTPropertyImpl.PID$68);
            if (target == null) {
                target = (XmlInt)this.get_store().add_attribute_user(CTPropertyImpl.PID$68);
            }
            target.set(pid);
        }
    }
    
    @Override
    public String getName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPropertyImpl.NAME$70);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTPropertyImpl.NAME$70);
            return target;
        }
    }
    
    @Override
    public boolean isSetName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPropertyImpl.NAME$70) != null;
        }
    }
    
    @Override
    public void setName(final String name) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPropertyImpl.NAME$70);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPropertyImpl.NAME$70);
            }
            target.setStringValue(name);
        }
    }
    
    @Override
    public void xsetName(final XmlString name) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTPropertyImpl.NAME$70);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTPropertyImpl.NAME$70);
            }
            target.set(name);
        }
    }
    
    @Override
    public void unsetName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPropertyImpl.NAME$70);
        }
    }
    
    @Override
    public String getLinkTarget() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPropertyImpl.LINKTARGET$72);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetLinkTarget() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTPropertyImpl.LINKTARGET$72);
            return target;
        }
    }
    
    @Override
    public boolean isSetLinkTarget() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPropertyImpl.LINKTARGET$72) != null;
        }
    }
    
    @Override
    public void setLinkTarget(final String linkTarget) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPropertyImpl.LINKTARGET$72);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPropertyImpl.LINKTARGET$72);
            }
            target.setStringValue(linkTarget);
        }
    }
    
    @Override
    public void xsetLinkTarget(final XmlString linkTarget) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTPropertyImpl.LINKTARGET$72);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTPropertyImpl.LINKTARGET$72);
            }
            target.set(linkTarget);
        }
    }
    
    @Override
    public void unsetLinkTarget() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPropertyImpl.LINKTARGET$72);
        }
    }
    
    static {
        VECTOR$0 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/docPropsVTypes", "vector");
        ARRAY$2 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/docPropsVTypes", "array");
        BLOB$4 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/docPropsVTypes", "blob");
        OBLOB$6 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/docPropsVTypes", "oblob");
        EMPTY$8 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/docPropsVTypes", "empty");
        NULL$10 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/docPropsVTypes", "null");
        I1$12 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/docPropsVTypes", "i1");
        I2$14 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/docPropsVTypes", "i2");
        I4$16 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/docPropsVTypes", "i4");
        I8$18 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/docPropsVTypes", "i8");
        INT$20 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/docPropsVTypes", "int");
        UI1$22 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/docPropsVTypes", "ui1");
        UI2$24 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/docPropsVTypes", "ui2");
        UI4$26 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/docPropsVTypes", "ui4");
        UI8$28 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/docPropsVTypes", "ui8");
        UINT$30 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/docPropsVTypes", "uint");
        R4$32 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/docPropsVTypes", "r4");
        R8$34 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/docPropsVTypes", "r8");
        DECIMAL$36 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/docPropsVTypes", "decimal");
        LPSTR$38 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/docPropsVTypes", "lpstr");
        LPWSTR$40 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/docPropsVTypes", "lpwstr");
        BSTR$42 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/docPropsVTypes", "bstr");
        DATE$44 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/docPropsVTypes", "date");
        FILETIME$46 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/docPropsVTypes", "filetime");
        BOOL$48 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/docPropsVTypes", "bool");
        CY$50 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/docPropsVTypes", "cy");
        ERROR$52 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/docPropsVTypes", "error");
        STREAM$54 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/docPropsVTypes", "stream");
        OSTREAM$56 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/docPropsVTypes", "ostream");
        STORAGE$58 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/docPropsVTypes", "storage");
        OSTORAGE$60 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/docPropsVTypes", "ostorage");
        VSTREAM$62 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/docPropsVTypes", "vstream");
        CLSID$64 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/docPropsVTypes", "clsid");
        FMTID$66 = new QName("", "fmtid");
        PID$68 = new QName("", "pid");
        NAME$70 = new QName("", "name");
        LINKTARGET$72 = new QName("", "linkTarget");
    }
}
