// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.officeDocument.x2006.docPropsVTypes.impl;

import org.apache.xmlbeans.StringEnumAbstractBase;
import org.openxmlformats.schemas.officeDocument.x2006.docPropsVTypes.STVectorBaseType;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STGuid;
import org.openxmlformats.schemas.officeDocument.x2006.docPropsVTypes.STError;
import org.openxmlformats.schemas.officeDocument.x2006.docPropsVTypes.STCy;
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.XmlDateTime;
import java.util.Calendar;
import org.apache.xmlbeans.XmlString;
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
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.officeDocument.x2006.docPropsVTypes.CTVariant;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.officeDocument.x2006.docPropsVTypes.CTVector;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTVectorImpl extends XmlComplexContentImpl implements CTVector
{
    private static final long serialVersionUID = 1L;
    private static final QName VARIANT$0;
    private static final QName I1$2;
    private static final QName I2$4;
    private static final QName I4$6;
    private static final QName I8$8;
    private static final QName UI1$10;
    private static final QName UI2$12;
    private static final QName UI4$14;
    private static final QName UI8$16;
    private static final QName R4$18;
    private static final QName R8$20;
    private static final QName LPSTR$22;
    private static final QName LPWSTR$24;
    private static final QName BSTR$26;
    private static final QName DATE$28;
    private static final QName FILETIME$30;
    private static final QName BOOL$32;
    private static final QName CY$34;
    private static final QName ERROR$36;
    private static final QName CLSID$38;
    private static final QName BASETYPE$40;
    private static final QName SIZE$42;
    
    public CTVectorImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTVariant> getVariantList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class VariantList extends AbstractList<CTVariant>
            {
                @Override
                public CTVariant get(final int i) {
                    return CTVectorImpl.this.getVariantArray(i);
                }
                
                @Override
                public CTVariant set(final int i, final CTVariant o) {
                    final CTVariant old = CTVectorImpl.this.getVariantArray(i);
                    CTVectorImpl.this.setVariantArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTVariant o) {
                    CTVectorImpl.this.insertNewVariant(i).set(o);
                }
                
                @Override
                public CTVariant remove(final int i) {
                    final CTVariant old = CTVectorImpl.this.getVariantArray(i);
                    CTVectorImpl.this.removeVariant(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTVectorImpl.this.sizeOfVariantArray();
                }
            }
            return new VariantList();
        }
    }
    
    @Override
    public CTVariant[] getVariantArray() {
        return this.getXmlObjectArray(CTVectorImpl.VARIANT$0, new CTVariant[0]);
    }
    
    @Override
    public CTVariant getVariantArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTVariant target = null;
            target = (CTVariant)this.get_store().find_element_user(CTVectorImpl.VARIANT$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfVariantArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTVectorImpl.VARIANT$0);
        }
    }
    
    @Override
    public void setVariantArray(final CTVariant[] variantArray) {
        this.check_orphaned();
        this.arraySetterHelper(variantArray, CTVectorImpl.VARIANT$0);
    }
    
    @Override
    public void setVariantArray(final int i, final CTVariant variant) {
        this.generatedSetterHelperImpl(variant, CTVectorImpl.VARIANT$0, i, (short)2);
    }
    
    @Override
    public CTVariant insertNewVariant(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTVariant target = null;
            target = (CTVariant)this.get_store().insert_element_user(CTVectorImpl.VARIANT$0, i);
            return target;
        }
    }
    
    @Override
    public CTVariant addNewVariant() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTVariant target = null;
            target = (CTVariant)this.get_store().add_element_user(CTVectorImpl.VARIANT$0);
            return target;
        }
    }
    
    @Override
    public void removeVariant(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTVectorImpl.VARIANT$0, i);
        }
    }
    
    @Override
    public List<Byte> getI1List() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class I1List extends AbstractList<Byte>
            {
                @Override
                public Byte get(final int i) {
                    return CTVectorImpl.this.getI1Array(i);
                }
                
                @Override
                public Byte set(final int i, final Byte o) {
                    final Byte old = CTVectorImpl.this.getI1Array(i);
                    CTVectorImpl.this.setI1Array(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final Byte o) {
                    CTVectorImpl.this.insertI1(i, o);
                }
                
                @Override
                public Byte remove(final int i) {
                    final Byte old = CTVectorImpl.this.getI1Array(i);
                    CTVectorImpl.this.removeI1(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTVectorImpl.this.sizeOfI1Array();
                }
            }
            return new I1List();
        }
    }
    
    @Override
    public byte[] getI1Array() {
        return this.getByteArray(CTVectorImpl.I1$2);
    }
    
    @Override
    public byte getI1Array(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTVectorImpl.I1$2, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target.getByteValue();
        }
    }
    
    @Override
    public List<XmlByte> xgetI1List() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class I1List extends AbstractList<XmlByte>
            {
                @Override
                public XmlByte get(final int i) {
                    return CTVectorImpl.this.xgetI1Array(i);
                }
                
                @Override
                public XmlByte set(final int i, final XmlByte o) {
                    final XmlByte old = CTVectorImpl.this.xgetI1Array(i);
                    CTVectorImpl.this.xsetI1Array(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final XmlByte o) {
                    CTVectorImpl.this.insertNewI1(i).set(o);
                }
                
                @Override
                public XmlByte remove(final int i) {
                    final XmlByte old = CTVectorImpl.this.xgetI1Array(i);
                    CTVectorImpl.this.removeI1(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTVectorImpl.this.sizeOfI1Array();
                }
            }
            return new I1List();
        }
    }
    
    @Override
    public XmlByte[] xgetI1Array() {
        return this.xgetArray(CTVectorImpl.I1$2, XmlByte[]::new);
    }
    
    @Override
    public XmlByte xgetI1Array(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlByte target = null;
            target = (XmlByte)this.get_store().find_element_user(CTVectorImpl.I1$2, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfI1Array() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTVectorImpl.I1$2);
        }
    }
    
    @Override
    public void setI1Array(final byte[] i1Array) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(i1Array, CTVectorImpl.I1$2);
        }
    }
    
    @Override
    public void setI1Array(final int i, final byte i1) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTVectorImpl.I1$2, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setByteValue(i1);
        }
    }
    
    @Override
    public void xsetI1Array(final XmlByte[] i1Array) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(i1Array, CTVectorImpl.I1$2);
        }
    }
    
    @Override
    public void xsetI1Array(final int i, final XmlByte i1) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlByte target = null;
            target = (XmlByte)this.get_store().find_element_user(CTVectorImpl.I1$2, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(i1);
        }
    }
    
    @Override
    public void insertI1(final int i, final byte i1) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTVectorImpl.I1$2, i);
            target.setByteValue(i1);
        }
    }
    
    @Override
    public void addI1(final byte i1) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTVectorImpl.I1$2);
            target.setByteValue(i1);
        }
    }
    
    @Override
    public XmlByte insertNewI1(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlByte target = null;
            target = (XmlByte)this.get_store().insert_element_user(CTVectorImpl.I1$2, i);
            return target;
        }
    }
    
    @Override
    public XmlByte addNewI1() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlByte target = null;
            target = (XmlByte)this.get_store().add_element_user(CTVectorImpl.I1$2);
            return target;
        }
    }
    
    @Override
    public void removeI1(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTVectorImpl.I1$2, i);
        }
    }
    
    @Override
    public List<Short> getI2List() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class I2List extends AbstractList<Short>
            {
                @Override
                public Short get(final int i) {
                    return CTVectorImpl.this.getI2Array(i);
                }
                
                @Override
                public Short set(final int i, final Short o) {
                    final Short old = CTVectorImpl.this.getI2Array(i);
                    CTVectorImpl.this.setI2Array(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final Short o) {
                    CTVectorImpl.this.insertI2(i, o);
                }
                
                @Override
                public Short remove(final int i) {
                    final Short old = CTVectorImpl.this.getI2Array(i);
                    CTVectorImpl.this.removeI2(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTVectorImpl.this.sizeOfI2Array();
                }
            }
            return new I2List();
        }
    }
    
    @Override
    public short[] getI2Array() {
        return this.getShortArray(CTVectorImpl.I2$4);
    }
    
    @Override
    public short getI2Array(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTVectorImpl.I2$4, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target.getShortValue();
        }
    }
    
    @Override
    public List<XmlShort> xgetI2List() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class I2List extends AbstractList<XmlShort>
            {
                @Override
                public XmlShort get(final int i) {
                    return CTVectorImpl.this.xgetI2Array(i);
                }
                
                @Override
                public XmlShort set(final int i, final XmlShort o) {
                    final XmlShort old = CTVectorImpl.this.xgetI2Array(i);
                    CTVectorImpl.this.xsetI2Array(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final XmlShort o) {
                    CTVectorImpl.this.insertNewI2(i).set(o);
                }
                
                @Override
                public XmlShort remove(final int i) {
                    final XmlShort old = CTVectorImpl.this.xgetI2Array(i);
                    CTVectorImpl.this.removeI2(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTVectorImpl.this.sizeOfI2Array();
                }
            }
            return new I2List();
        }
    }
    
    @Override
    public XmlShort[] xgetI2Array() {
        return this.xgetArray(CTVectorImpl.I2$4, XmlShort[]::new);
    }
    
    @Override
    public XmlShort xgetI2Array(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlShort target = null;
            target = (XmlShort)this.get_store().find_element_user(CTVectorImpl.I2$4, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfI2Array() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTVectorImpl.I2$4);
        }
    }
    
    @Override
    public void setI2Array(final short[] i2Array) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(i2Array, CTVectorImpl.I2$4);
        }
    }
    
    @Override
    public void setI2Array(final int i, final short i2) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTVectorImpl.I2$4, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setShortValue(i2);
        }
    }
    
    @Override
    public void xsetI2Array(final XmlShort[] i2Array) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(i2Array, CTVectorImpl.I2$4);
        }
    }
    
    @Override
    public void xsetI2Array(final int i, final XmlShort i2) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlShort target = null;
            target = (XmlShort)this.get_store().find_element_user(CTVectorImpl.I2$4, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(i2);
        }
    }
    
    @Override
    public void insertI2(final int i, final short i2) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTVectorImpl.I2$4, i);
            target.setShortValue(i2);
        }
    }
    
    @Override
    public void addI2(final short i2) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTVectorImpl.I2$4);
            target.setShortValue(i2);
        }
    }
    
    @Override
    public XmlShort insertNewI2(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlShort target = null;
            target = (XmlShort)this.get_store().insert_element_user(CTVectorImpl.I2$4, i);
            return target;
        }
    }
    
    @Override
    public XmlShort addNewI2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlShort target = null;
            target = (XmlShort)this.get_store().add_element_user(CTVectorImpl.I2$4);
            return target;
        }
    }
    
    @Override
    public void removeI2(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTVectorImpl.I2$4, i);
        }
    }
    
    @Override
    public List<Integer> getI4List() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class I4List extends AbstractList<Integer>
            {
                @Override
                public Integer get(final int i) {
                    return CTVectorImpl.this.getI4Array(i);
                }
                
                @Override
                public Integer set(final int i, final Integer o) {
                    final Integer old = CTVectorImpl.this.getI4Array(i);
                    CTVectorImpl.this.setI4Array(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final Integer o) {
                    CTVectorImpl.this.insertI4(i, o);
                }
                
                @Override
                public Integer remove(final int i) {
                    final Integer old = CTVectorImpl.this.getI4Array(i);
                    CTVectorImpl.this.removeI4(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTVectorImpl.this.sizeOfI4Array();
                }
            }
            return new I4List();
        }
    }
    
    @Override
    public int[] getI4Array() {
        return this.getIntArray(CTVectorImpl.I4$6);
    }
    
    @Override
    public int getI4Array(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTVectorImpl.I4$6, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target.getIntValue();
        }
    }
    
    @Override
    public List<XmlInt> xgetI4List() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class I4List extends AbstractList<XmlInt>
            {
                @Override
                public XmlInt get(final int i) {
                    return CTVectorImpl.this.xgetI4Array(i);
                }
                
                @Override
                public XmlInt set(final int i, final XmlInt o) {
                    final XmlInt old = CTVectorImpl.this.xgetI4Array(i);
                    CTVectorImpl.this.xsetI4Array(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final XmlInt o) {
                    CTVectorImpl.this.insertNewI4(i).set(o);
                }
                
                @Override
                public XmlInt remove(final int i) {
                    final XmlInt old = CTVectorImpl.this.xgetI4Array(i);
                    CTVectorImpl.this.removeI4(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTVectorImpl.this.sizeOfI4Array();
                }
            }
            return new I4List();
        }
    }
    
    @Override
    public XmlInt[] xgetI4Array() {
        return this.xgetArray(CTVectorImpl.I4$6, XmlInt[]::new);
    }
    
    @Override
    public XmlInt xgetI4Array(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInt target = null;
            target = (XmlInt)this.get_store().find_element_user(CTVectorImpl.I4$6, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfI4Array() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTVectorImpl.I4$6);
        }
    }
    
    @Override
    public void setI4Array(final int[] i4Array) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(i4Array, CTVectorImpl.I4$6);
        }
    }
    
    @Override
    public void setI4Array(final int i, final int i4) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTVectorImpl.I4$6, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setIntValue(i4);
        }
    }
    
    @Override
    public void xsetI4Array(final XmlInt[] i4Array) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(i4Array, CTVectorImpl.I4$6);
        }
    }
    
    @Override
    public void xsetI4Array(final int i, final XmlInt i4) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInt target = null;
            target = (XmlInt)this.get_store().find_element_user(CTVectorImpl.I4$6, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(i4);
        }
    }
    
    @Override
    public void insertI4(final int i, final int i4) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTVectorImpl.I4$6, i);
            target.setIntValue(i4);
        }
    }
    
    @Override
    public void addI4(final int i4) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTVectorImpl.I4$6);
            target.setIntValue(i4);
        }
    }
    
    @Override
    public XmlInt insertNewI4(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInt target = null;
            target = (XmlInt)this.get_store().insert_element_user(CTVectorImpl.I4$6, i);
            return target;
        }
    }
    
    @Override
    public XmlInt addNewI4() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInt target = null;
            target = (XmlInt)this.get_store().add_element_user(CTVectorImpl.I4$6);
            return target;
        }
    }
    
    @Override
    public void removeI4(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTVectorImpl.I4$6, i);
        }
    }
    
    @Override
    public List<Long> getI8List() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class I8List extends AbstractList<Long>
            {
                @Override
                public Long get(final int i) {
                    return CTVectorImpl.this.getI8Array(i);
                }
                
                @Override
                public Long set(final int i, final Long o) {
                    final Long old = CTVectorImpl.this.getI8Array(i);
                    CTVectorImpl.this.setI8Array(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final Long o) {
                    CTVectorImpl.this.insertI8(i, o);
                }
                
                @Override
                public Long remove(final int i) {
                    final Long old = CTVectorImpl.this.getI8Array(i);
                    CTVectorImpl.this.removeI8(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTVectorImpl.this.sizeOfI8Array();
                }
            }
            return new I8List();
        }
    }
    
    @Override
    public long[] getI8Array() {
        return this.getLongArray(CTVectorImpl.I8$8);
    }
    
    @Override
    public long getI8Array(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTVectorImpl.I8$8, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public List<XmlLong> xgetI8List() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class I8List extends AbstractList<XmlLong>
            {
                @Override
                public XmlLong get(final int i) {
                    return CTVectorImpl.this.xgetI8Array(i);
                }
                
                @Override
                public XmlLong set(final int i, final XmlLong o) {
                    final XmlLong old = CTVectorImpl.this.xgetI8Array(i);
                    CTVectorImpl.this.xsetI8Array(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final XmlLong o) {
                    CTVectorImpl.this.insertNewI8(i).set(o);
                }
                
                @Override
                public XmlLong remove(final int i) {
                    final XmlLong old = CTVectorImpl.this.xgetI8Array(i);
                    CTVectorImpl.this.removeI8(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTVectorImpl.this.sizeOfI8Array();
                }
            }
            return new I8List();
        }
    }
    
    @Override
    public XmlLong[] xgetI8Array() {
        return this.xgetArray(CTVectorImpl.I8$8, XmlLong[]::new);
    }
    
    @Override
    public XmlLong xgetI8Array(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlLong target = null;
            target = (XmlLong)this.get_store().find_element_user(CTVectorImpl.I8$8, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfI8Array() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTVectorImpl.I8$8);
        }
    }
    
    @Override
    public void setI8Array(final long[] i8Array) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(i8Array, CTVectorImpl.I8$8);
        }
    }
    
    @Override
    public void setI8Array(final int i, final long i8) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTVectorImpl.I8$8, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setLongValue(i8);
        }
    }
    
    @Override
    public void xsetI8Array(final XmlLong[] i8Array) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(i8Array, CTVectorImpl.I8$8);
        }
    }
    
    @Override
    public void xsetI8Array(final int i, final XmlLong i8) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlLong target = null;
            target = (XmlLong)this.get_store().find_element_user(CTVectorImpl.I8$8, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(i8);
        }
    }
    
    @Override
    public void insertI8(final int i, final long i8) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTVectorImpl.I8$8, i);
            target.setLongValue(i8);
        }
    }
    
    @Override
    public void addI8(final long i8) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTVectorImpl.I8$8);
            target.setLongValue(i8);
        }
    }
    
    @Override
    public XmlLong insertNewI8(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlLong target = null;
            target = (XmlLong)this.get_store().insert_element_user(CTVectorImpl.I8$8, i);
            return target;
        }
    }
    
    @Override
    public XmlLong addNewI8() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlLong target = null;
            target = (XmlLong)this.get_store().add_element_user(CTVectorImpl.I8$8);
            return target;
        }
    }
    
    @Override
    public void removeI8(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTVectorImpl.I8$8, i);
        }
    }
    
    @Override
    public List<Short> getUi1List() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class Ui1List extends AbstractList<Short>
            {
                @Override
                public Short get(final int i) {
                    return CTVectorImpl.this.getUi1Array(i);
                }
                
                @Override
                public Short set(final int i, final Short o) {
                    final Short old = CTVectorImpl.this.getUi1Array(i);
                    CTVectorImpl.this.setUi1Array(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final Short o) {
                    CTVectorImpl.this.insertUi1(i, o);
                }
                
                @Override
                public Short remove(final int i) {
                    final Short old = CTVectorImpl.this.getUi1Array(i);
                    CTVectorImpl.this.removeUi1(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTVectorImpl.this.sizeOfUi1Array();
                }
            }
            return new Ui1List();
        }
    }
    
    @Override
    public short[] getUi1Array() {
        return this.getShortArray(CTVectorImpl.UI1$10);
    }
    
    @Override
    public short getUi1Array(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTVectorImpl.UI1$10, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target.getShortValue();
        }
    }
    
    @Override
    public List<XmlUnsignedByte> xgetUi1List() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class Ui1List extends AbstractList<XmlUnsignedByte>
            {
                @Override
                public XmlUnsignedByte get(final int i) {
                    return CTVectorImpl.this.xgetUi1Array(i);
                }
                
                @Override
                public XmlUnsignedByte set(final int i, final XmlUnsignedByte o) {
                    final XmlUnsignedByte old = CTVectorImpl.this.xgetUi1Array(i);
                    CTVectorImpl.this.xsetUi1Array(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final XmlUnsignedByte o) {
                    CTVectorImpl.this.insertNewUi1(i).set(o);
                }
                
                @Override
                public XmlUnsignedByte remove(final int i) {
                    final XmlUnsignedByte old = CTVectorImpl.this.xgetUi1Array(i);
                    CTVectorImpl.this.removeUi1(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTVectorImpl.this.sizeOfUi1Array();
                }
            }
            return new Ui1List();
        }
    }
    
    @Override
    public XmlUnsignedByte[] xgetUi1Array() {
        return this.xgetArray(CTVectorImpl.UI1$10, XmlUnsignedByte[]::new);
    }
    
    @Override
    public XmlUnsignedByte xgetUi1Array(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedByte target = null;
            target = (XmlUnsignedByte)this.get_store().find_element_user(CTVectorImpl.UI1$10, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfUi1Array() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTVectorImpl.UI1$10);
        }
    }
    
    @Override
    public void setUi1Array(final short[] ui1Array) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(ui1Array, CTVectorImpl.UI1$10);
        }
    }
    
    @Override
    public void setUi1Array(final int i, final short ui1) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTVectorImpl.UI1$10, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setShortValue(ui1);
        }
    }
    
    @Override
    public void xsetUi1Array(final XmlUnsignedByte[] ui1Array) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(ui1Array, CTVectorImpl.UI1$10);
        }
    }
    
    @Override
    public void xsetUi1Array(final int i, final XmlUnsignedByte ui1) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedByte target = null;
            target = (XmlUnsignedByte)this.get_store().find_element_user(CTVectorImpl.UI1$10, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(ui1);
        }
    }
    
    @Override
    public void insertUi1(final int i, final short ui1) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTVectorImpl.UI1$10, i);
            target.setShortValue(ui1);
        }
    }
    
    @Override
    public void addUi1(final short ui1) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTVectorImpl.UI1$10);
            target.setShortValue(ui1);
        }
    }
    
    @Override
    public XmlUnsignedByte insertNewUi1(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedByte target = null;
            target = (XmlUnsignedByte)this.get_store().insert_element_user(CTVectorImpl.UI1$10, i);
            return target;
        }
    }
    
    @Override
    public XmlUnsignedByte addNewUi1() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedByte target = null;
            target = (XmlUnsignedByte)this.get_store().add_element_user(CTVectorImpl.UI1$10);
            return target;
        }
    }
    
    @Override
    public void removeUi1(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTVectorImpl.UI1$10, i);
        }
    }
    
    @Override
    public List<Integer> getUi2List() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class Ui2List extends AbstractList<Integer>
            {
                @Override
                public Integer get(final int i) {
                    return CTVectorImpl.this.getUi2Array(i);
                }
                
                @Override
                public Integer set(final int i, final Integer o) {
                    final Integer old = CTVectorImpl.this.getUi2Array(i);
                    CTVectorImpl.this.setUi2Array(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final Integer o) {
                    CTVectorImpl.this.insertUi2(i, o);
                }
                
                @Override
                public Integer remove(final int i) {
                    final Integer old = CTVectorImpl.this.getUi2Array(i);
                    CTVectorImpl.this.removeUi2(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTVectorImpl.this.sizeOfUi2Array();
                }
            }
            return new Ui2List();
        }
    }
    
    @Override
    public int[] getUi2Array() {
        return this.getIntArray(CTVectorImpl.UI2$12);
    }
    
    @Override
    public int getUi2Array(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTVectorImpl.UI2$12, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target.getIntValue();
        }
    }
    
    @Override
    public List<XmlUnsignedShort> xgetUi2List() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class Ui2List extends AbstractList<XmlUnsignedShort>
            {
                @Override
                public XmlUnsignedShort get(final int i) {
                    return CTVectorImpl.this.xgetUi2Array(i);
                }
                
                @Override
                public XmlUnsignedShort set(final int i, final XmlUnsignedShort o) {
                    final XmlUnsignedShort old = CTVectorImpl.this.xgetUi2Array(i);
                    CTVectorImpl.this.xsetUi2Array(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final XmlUnsignedShort o) {
                    CTVectorImpl.this.insertNewUi2(i).set(o);
                }
                
                @Override
                public XmlUnsignedShort remove(final int i) {
                    final XmlUnsignedShort old = CTVectorImpl.this.xgetUi2Array(i);
                    CTVectorImpl.this.removeUi2(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTVectorImpl.this.sizeOfUi2Array();
                }
            }
            return new Ui2List();
        }
    }
    
    @Override
    public XmlUnsignedShort[] xgetUi2Array() {
        return this.xgetArray(CTVectorImpl.UI2$12, XmlUnsignedShort[]::new);
    }
    
    @Override
    public XmlUnsignedShort xgetUi2Array(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedShort target = null;
            target = (XmlUnsignedShort)this.get_store().find_element_user(CTVectorImpl.UI2$12, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfUi2Array() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTVectorImpl.UI2$12);
        }
    }
    
    @Override
    public void setUi2Array(final int[] ui2Array) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(ui2Array, CTVectorImpl.UI2$12);
        }
    }
    
    @Override
    public void setUi2Array(final int i, final int ui2) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTVectorImpl.UI2$12, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setIntValue(ui2);
        }
    }
    
    @Override
    public void xsetUi2Array(final XmlUnsignedShort[] ui2Array) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(ui2Array, CTVectorImpl.UI2$12);
        }
    }
    
    @Override
    public void xsetUi2Array(final int i, final XmlUnsignedShort ui2) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedShort target = null;
            target = (XmlUnsignedShort)this.get_store().find_element_user(CTVectorImpl.UI2$12, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(ui2);
        }
    }
    
    @Override
    public void insertUi2(final int i, final int ui2) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTVectorImpl.UI2$12, i);
            target.setIntValue(ui2);
        }
    }
    
    @Override
    public void addUi2(final int ui2) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTVectorImpl.UI2$12);
            target.setIntValue(ui2);
        }
    }
    
    @Override
    public XmlUnsignedShort insertNewUi2(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedShort target = null;
            target = (XmlUnsignedShort)this.get_store().insert_element_user(CTVectorImpl.UI2$12, i);
            return target;
        }
    }
    
    @Override
    public XmlUnsignedShort addNewUi2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedShort target = null;
            target = (XmlUnsignedShort)this.get_store().add_element_user(CTVectorImpl.UI2$12);
            return target;
        }
    }
    
    @Override
    public void removeUi2(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTVectorImpl.UI2$12, i);
        }
    }
    
    @Override
    public List<Long> getUi4List() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class Ui4List extends AbstractList<Long>
            {
                @Override
                public Long get(final int i) {
                    return CTVectorImpl.this.getUi4Array(i);
                }
                
                @Override
                public Long set(final int i, final Long o) {
                    final Long old = CTVectorImpl.this.getUi4Array(i);
                    CTVectorImpl.this.setUi4Array(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final Long o) {
                    CTVectorImpl.this.insertUi4(i, o);
                }
                
                @Override
                public Long remove(final int i) {
                    final Long old = CTVectorImpl.this.getUi4Array(i);
                    CTVectorImpl.this.removeUi4(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTVectorImpl.this.sizeOfUi4Array();
                }
            }
            return new Ui4List();
        }
    }
    
    @Override
    public long[] getUi4Array() {
        return this.getLongArray(CTVectorImpl.UI4$14);
    }
    
    @Override
    public long getUi4Array(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTVectorImpl.UI4$14, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public List<XmlUnsignedInt> xgetUi4List() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class Ui4List extends AbstractList<XmlUnsignedInt>
            {
                @Override
                public XmlUnsignedInt get(final int i) {
                    return CTVectorImpl.this.xgetUi4Array(i);
                }
                
                @Override
                public XmlUnsignedInt set(final int i, final XmlUnsignedInt o) {
                    final XmlUnsignedInt old = CTVectorImpl.this.xgetUi4Array(i);
                    CTVectorImpl.this.xsetUi4Array(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final XmlUnsignedInt o) {
                    CTVectorImpl.this.insertNewUi4(i).set(o);
                }
                
                @Override
                public XmlUnsignedInt remove(final int i) {
                    final XmlUnsignedInt old = CTVectorImpl.this.xgetUi4Array(i);
                    CTVectorImpl.this.removeUi4(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTVectorImpl.this.sizeOfUi4Array();
                }
            }
            return new Ui4List();
        }
    }
    
    @Override
    public XmlUnsignedInt[] xgetUi4Array() {
        return this.xgetArray(CTVectorImpl.UI4$14, XmlUnsignedInt[]::new);
    }
    
    @Override
    public XmlUnsignedInt xgetUi4Array(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_element_user(CTVectorImpl.UI4$14, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfUi4Array() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTVectorImpl.UI4$14);
        }
    }
    
    @Override
    public void setUi4Array(final long[] ui4Array) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(ui4Array, CTVectorImpl.UI4$14);
        }
    }
    
    @Override
    public void setUi4Array(final int i, final long ui4) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTVectorImpl.UI4$14, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setLongValue(ui4);
        }
    }
    
    @Override
    public void xsetUi4Array(final XmlUnsignedInt[] ui4Array) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(ui4Array, CTVectorImpl.UI4$14);
        }
    }
    
    @Override
    public void xsetUi4Array(final int i, final XmlUnsignedInt ui4) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_element_user(CTVectorImpl.UI4$14, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(ui4);
        }
    }
    
    @Override
    public void insertUi4(final int i, final long ui4) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTVectorImpl.UI4$14, i);
            target.setLongValue(ui4);
        }
    }
    
    @Override
    public void addUi4(final long ui4) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTVectorImpl.UI4$14);
            target.setLongValue(ui4);
        }
    }
    
    @Override
    public XmlUnsignedInt insertNewUi4(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().insert_element_user(CTVectorImpl.UI4$14, i);
            return target;
        }
    }
    
    @Override
    public XmlUnsignedInt addNewUi4() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().add_element_user(CTVectorImpl.UI4$14);
            return target;
        }
    }
    
    @Override
    public void removeUi4(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTVectorImpl.UI4$14, i);
        }
    }
    
    @Override
    public List<BigInteger> getUi8List() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class Ui8List extends AbstractList<BigInteger>
            {
                @Override
                public BigInteger get(final int i) {
                    return CTVectorImpl.this.getUi8Array(i);
                }
                
                @Override
                public BigInteger set(final int i, final BigInteger o) {
                    final BigInteger old = CTVectorImpl.this.getUi8Array(i);
                    CTVectorImpl.this.setUi8Array(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final BigInteger o) {
                    CTVectorImpl.this.insertUi8(i, o);
                }
                
                @Override
                public BigInteger remove(final int i) {
                    final BigInteger old = CTVectorImpl.this.getUi8Array(i);
                    CTVectorImpl.this.removeUi8(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTVectorImpl.this.sizeOfUi8Array();
                }
            }
            return new Ui8List();
        }
    }
    
    @Override
    public BigInteger[] getUi8Array() {
        return this.getObjectArray(CTVectorImpl.UI8$16, SimpleValue::getBigIntegerValue, BigInteger[]::new);
    }
    
    @Override
    public BigInteger getUi8Array(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTVectorImpl.UI8$16, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target.getBigIntegerValue();
        }
    }
    
    @Override
    public List<XmlUnsignedLong> xgetUi8List() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class Ui8List extends AbstractList<XmlUnsignedLong>
            {
                @Override
                public XmlUnsignedLong get(final int i) {
                    return CTVectorImpl.this.xgetUi8Array(i);
                }
                
                @Override
                public XmlUnsignedLong set(final int i, final XmlUnsignedLong o) {
                    final XmlUnsignedLong old = CTVectorImpl.this.xgetUi8Array(i);
                    CTVectorImpl.this.xsetUi8Array(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final XmlUnsignedLong o) {
                    CTVectorImpl.this.insertNewUi8(i).set(o);
                }
                
                @Override
                public XmlUnsignedLong remove(final int i) {
                    final XmlUnsignedLong old = CTVectorImpl.this.xgetUi8Array(i);
                    CTVectorImpl.this.removeUi8(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTVectorImpl.this.sizeOfUi8Array();
                }
            }
            return new Ui8List();
        }
    }
    
    @Override
    public XmlUnsignedLong[] xgetUi8Array() {
        return this.xgetArray(CTVectorImpl.UI8$16, XmlUnsignedLong[]::new);
    }
    
    @Override
    public XmlUnsignedLong xgetUi8Array(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedLong target = null;
            target = (XmlUnsignedLong)this.get_store().find_element_user(CTVectorImpl.UI8$16, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfUi8Array() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTVectorImpl.UI8$16);
        }
    }
    
    @Override
    public void setUi8Array(final BigInteger[] ui8Array) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(ui8Array, CTVectorImpl.UI8$16);
        }
    }
    
    @Override
    public void setUi8Array(final int i, final BigInteger ui8) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTVectorImpl.UI8$16, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setBigIntegerValue(ui8);
        }
    }
    
    @Override
    public void xsetUi8Array(final XmlUnsignedLong[] ui8Array) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(ui8Array, CTVectorImpl.UI8$16);
        }
    }
    
    @Override
    public void xsetUi8Array(final int i, final XmlUnsignedLong ui8) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedLong target = null;
            target = (XmlUnsignedLong)this.get_store().find_element_user(CTVectorImpl.UI8$16, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(ui8);
        }
    }
    
    @Override
    public void insertUi8(final int i, final BigInteger ui8) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTVectorImpl.UI8$16, i);
            target.setBigIntegerValue(ui8);
        }
    }
    
    @Override
    public void addUi8(final BigInteger ui8) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTVectorImpl.UI8$16);
            target.setBigIntegerValue(ui8);
        }
    }
    
    @Override
    public XmlUnsignedLong insertNewUi8(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedLong target = null;
            target = (XmlUnsignedLong)this.get_store().insert_element_user(CTVectorImpl.UI8$16, i);
            return target;
        }
    }
    
    @Override
    public XmlUnsignedLong addNewUi8() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedLong target = null;
            target = (XmlUnsignedLong)this.get_store().add_element_user(CTVectorImpl.UI8$16);
            return target;
        }
    }
    
    @Override
    public void removeUi8(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTVectorImpl.UI8$16, i);
        }
    }
    
    @Override
    public List<Float> getR4List() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class R4List extends AbstractList<Float>
            {
                @Override
                public Float get(final int i) {
                    return CTVectorImpl.this.getR4Array(i);
                }
                
                @Override
                public Float set(final int i, final Float o) {
                    final Float old = CTVectorImpl.this.getR4Array(i);
                    CTVectorImpl.this.setR4Array(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final Float o) {
                    CTVectorImpl.this.insertR4(i, o);
                }
                
                @Override
                public Float remove(final int i) {
                    final Float old = CTVectorImpl.this.getR4Array(i);
                    CTVectorImpl.this.removeR4(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTVectorImpl.this.sizeOfR4Array();
                }
            }
            return new R4List();
        }
    }
    
    @Override
    public float[] getR4Array() {
        return this.getFloatArray(CTVectorImpl.R4$18);
    }
    
    @Override
    public float getR4Array(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTVectorImpl.R4$18, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target.getFloatValue();
        }
    }
    
    @Override
    public List<XmlFloat> xgetR4List() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class R4List extends AbstractList<XmlFloat>
            {
                @Override
                public XmlFloat get(final int i) {
                    return CTVectorImpl.this.xgetR4Array(i);
                }
                
                @Override
                public XmlFloat set(final int i, final XmlFloat o) {
                    final XmlFloat old = CTVectorImpl.this.xgetR4Array(i);
                    CTVectorImpl.this.xsetR4Array(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final XmlFloat o) {
                    CTVectorImpl.this.insertNewR4(i).set(o);
                }
                
                @Override
                public XmlFloat remove(final int i) {
                    final XmlFloat old = CTVectorImpl.this.xgetR4Array(i);
                    CTVectorImpl.this.removeR4(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTVectorImpl.this.sizeOfR4Array();
                }
            }
            return new R4List();
        }
    }
    
    @Override
    public XmlFloat[] xgetR4Array() {
        return this.xgetArray(CTVectorImpl.R4$18, XmlFloat[]::new);
    }
    
    @Override
    public XmlFloat xgetR4Array(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlFloat target = null;
            target = (XmlFloat)this.get_store().find_element_user(CTVectorImpl.R4$18, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfR4Array() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTVectorImpl.R4$18);
        }
    }
    
    @Override
    public void setR4Array(final float[] r4Array) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(r4Array, CTVectorImpl.R4$18);
        }
    }
    
    @Override
    public void setR4Array(final int i, final float r4) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTVectorImpl.R4$18, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setFloatValue(r4);
        }
    }
    
    @Override
    public void xsetR4Array(final XmlFloat[] r4Array) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(r4Array, CTVectorImpl.R4$18);
        }
    }
    
    @Override
    public void xsetR4Array(final int i, final XmlFloat r4) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlFloat target = null;
            target = (XmlFloat)this.get_store().find_element_user(CTVectorImpl.R4$18, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(r4);
        }
    }
    
    @Override
    public void insertR4(final int i, final float r4) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTVectorImpl.R4$18, i);
            target.setFloatValue(r4);
        }
    }
    
    @Override
    public void addR4(final float r4) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTVectorImpl.R4$18);
            target.setFloatValue(r4);
        }
    }
    
    @Override
    public XmlFloat insertNewR4(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlFloat target = null;
            target = (XmlFloat)this.get_store().insert_element_user(CTVectorImpl.R4$18, i);
            return target;
        }
    }
    
    @Override
    public XmlFloat addNewR4() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlFloat target = null;
            target = (XmlFloat)this.get_store().add_element_user(CTVectorImpl.R4$18);
            return target;
        }
    }
    
    @Override
    public void removeR4(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTVectorImpl.R4$18, i);
        }
    }
    
    @Override
    public List<Double> getR8List() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class R8List extends AbstractList<Double>
            {
                @Override
                public Double get(final int i) {
                    return CTVectorImpl.this.getR8Array(i);
                }
                
                @Override
                public Double set(final int i, final Double o) {
                    final Double old = CTVectorImpl.this.getR8Array(i);
                    CTVectorImpl.this.setR8Array(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final Double o) {
                    CTVectorImpl.this.insertR8(i, o);
                }
                
                @Override
                public Double remove(final int i) {
                    final Double old = CTVectorImpl.this.getR8Array(i);
                    CTVectorImpl.this.removeR8(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTVectorImpl.this.sizeOfR8Array();
                }
            }
            return new R8List();
        }
    }
    
    @Override
    public double[] getR8Array() {
        return this.getDoubleArray(CTVectorImpl.R8$20);
    }
    
    @Override
    public double getR8Array(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTVectorImpl.R8$20, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target.getDoubleValue();
        }
    }
    
    @Override
    public List<XmlDouble> xgetR8List() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class R8List extends AbstractList<XmlDouble>
            {
                @Override
                public XmlDouble get(final int i) {
                    return CTVectorImpl.this.xgetR8Array(i);
                }
                
                @Override
                public XmlDouble set(final int i, final XmlDouble o) {
                    final XmlDouble old = CTVectorImpl.this.xgetR8Array(i);
                    CTVectorImpl.this.xsetR8Array(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final XmlDouble o) {
                    CTVectorImpl.this.insertNewR8(i).set(o);
                }
                
                @Override
                public XmlDouble remove(final int i) {
                    final XmlDouble old = CTVectorImpl.this.xgetR8Array(i);
                    CTVectorImpl.this.removeR8(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTVectorImpl.this.sizeOfR8Array();
                }
            }
            return new R8List();
        }
    }
    
    @Override
    public XmlDouble[] xgetR8Array() {
        return this.xgetArray(CTVectorImpl.R8$20, XmlDouble[]::new);
    }
    
    @Override
    public XmlDouble xgetR8Array(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDouble target = null;
            target = (XmlDouble)this.get_store().find_element_user(CTVectorImpl.R8$20, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfR8Array() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTVectorImpl.R8$20);
        }
    }
    
    @Override
    public void setR8Array(final double[] r8Array) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(r8Array, CTVectorImpl.R8$20);
        }
    }
    
    @Override
    public void setR8Array(final int i, final double r8) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTVectorImpl.R8$20, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setDoubleValue(r8);
        }
    }
    
    @Override
    public void xsetR8Array(final XmlDouble[] r8Array) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(r8Array, CTVectorImpl.R8$20);
        }
    }
    
    @Override
    public void xsetR8Array(final int i, final XmlDouble r8) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDouble target = null;
            target = (XmlDouble)this.get_store().find_element_user(CTVectorImpl.R8$20, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(r8);
        }
    }
    
    @Override
    public void insertR8(final int i, final double r8) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTVectorImpl.R8$20, i);
            target.setDoubleValue(r8);
        }
    }
    
    @Override
    public void addR8(final double r8) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTVectorImpl.R8$20);
            target.setDoubleValue(r8);
        }
    }
    
    @Override
    public XmlDouble insertNewR8(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDouble target = null;
            target = (XmlDouble)this.get_store().insert_element_user(CTVectorImpl.R8$20, i);
            return target;
        }
    }
    
    @Override
    public XmlDouble addNewR8() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDouble target = null;
            target = (XmlDouble)this.get_store().add_element_user(CTVectorImpl.R8$20);
            return target;
        }
    }
    
    @Override
    public void removeR8(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTVectorImpl.R8$20, i);
        }
    }
    
    @Override
    public List<String> getLpstrList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class LpstrList extends AbstractList<String>
            {
                @Override
                public String get(final int i) {
                    return CTVectorImpl.this.getLpstrArray(i);
                }
                
                @Override
                public String set(final int i, final String o) {
                    final String old = CTVectorImpl.this.getLpstrArray(i);
                    CTVectorImpl.this.setLpstrArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final String o) {
                    CTVectorImpl.this.insertLpstr(i, o);
                }
                
                @Override
                public String remove(final int i) {
                    final String old = CTVectorImpl.this.getLpstrArray(i);
                    CTVectorImpl.this.removeLpstr(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTVectorImpl.this.sizeOfLpstrArray();
                }
            }
            return new LpstrList();
        }
    }
    
    @Override
    public String[] getLpstrArray() {
        return this.getObjectArray(CTVectorImpl.LPSTR$22, SimpleValue::getStringValue, String[]::new);
    }
    
    @Override
    public String getLpstrArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTVectorImpl.LPSTR$22, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public List<XmlString> xgetLpstrList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class LpstrList extends AbstractList<XmlString>
            {
                @Override
                public XmlString get(final int i) {
                    return CTVectorImpl.this.xgetLpstrArray(i);
                }
                
                @Override
                public XmlString set(final int i, final XmlString o) {
                    final XmlString old = CTVectorImpl.this.xgetLpstrArray(i);
                    CTVectorImpl.this.xsetLpstrArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final XmlString o) {
                    CTVectorImpl.this.insertNewLpstr(i).set(o);
                }
                
                @Override
                public XmlString remove(final int i) {
                    final XmlString old = CTVectorImpl.this.xgetLpstrArray(i);
                    CTVectorImpl.this.removeLpstr(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTVectorImpl.this.sizeOfLpstrArray();
                }
            }
            return new LpstrList();
        }
    }
    
    @Override
    public XmlString[] xgetLpstrArray() {
        return this.xgetArray(CTVectorImpl.LPSTR$22, XmlString[]::new);
    }
    
    @Override
    public XmlString xgetLpstrArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_element_user(CTVectorImpl.LPSTR$22, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfLpstrArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTVectorImpl.LPSTR$22);
        }
    }
    
    @Override
    public void setLpstrArray(final String[] lpstrArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(lpstrArray, CTVectorImpl.LPSTR$22);
        }
    }
    
    @Override
    public void setLpstrArray(final int i, final String lpstr) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTVectorImpl.LPSTR$22, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(lpstr);
        }
    }
    
    @Override
    public void xsetLpstrArray(final XmlString[] lpstrArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(lpstrArray, CTVectorImpl.LPSTR$22);
        }
    }
    
    @Override
    public void xsetLpstrArray(final int i, final XmlString lpstr) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_element_user(CTVectorImpl.LPSTR$22, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(lpstr);
        }
    }
    
    @Override
    public void insertLpstr(final int i, final String lpstr) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTVectorImpl.LPSTR$22, i);
            target.setStringValue(lpstr);
        }
    }
    
    @Override
    public void addLpstr(final String lpstr) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTVectorImpl.LPSTR$22);
            target.setStringValue(lpstr);
        }
    }
    
    @Override
    public XmlString insertNewLpstr(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().insert_element_user(CTVectorImpl.LPSTR$22, i);
            return target;
        }
    }
    
    @Override
    public XmlString addNewLpstr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().add_element_user(CTVectorImpl.LPSTR$22);
            return target;
        }
    }
    
    @Override
    public void removeLpstr(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTVectorImpl.LPSTR$22, i);
        }
    }
    
    @Override
    public List<String> getLpwstrList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class LpwstrList extends AbstractList<String>
            {
                @Override
                public String get(final int i) {
                    return CTVectorImpl.this.getLpwstrArray(i);
                }
                
                @Override
                public String set(final int i, final String o) {
                    final String old = CTVectorImpl.this.getLpwstrArray(i);
                    CTVectorImpl.this.setLpwstrArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final String o) {
                    CTVectorImpl.this.insertLpwstr(i, o);
                }
                
                @Override
                public String remove(final int i) {
                    final String old = CTVectorImpl.this.getLpwstrArray(i);
                    CTVectorImpl.this.removeLpwstr(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTVectorImpl.this.sizeOfLpwstrArray();
                }
            }
            return new LpwstrList();
        }
    }
    
    @Override
    public String[] getLpwstrArray() {
        return this.getObjectArray(CTVectorImpl.LPWSTR$24, SimpleValue::getStringValue, String[]::new);
    }
    
    @Override
    public String getLpwstrArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTVectorImpl.LPWSTR$24, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public List<XmlString> xgetLpwstrList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class LpwstrList extends AbstractList<XmlString>
            {
                @Override
                public XmlString get(final int i) {
                    return CTVectorImpl.this.xgetLpwstrArray(i);
                }
                
                @Override
                public XmlString set(final int i, final XmlString o) {
                    final XmlString old = CTVectorImpl.this.xgetLpwstrArray(i);
                    CTVectorImpl.this.xsetLpwstrArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final XmlString o) {
                    CTVectorImpl.this.insertNewLpwstr(i).set(o);
                }
                
                @Override
                public XmlString remove(final int i) {
                    final XmlString old = CTVectorImpl.this.xgetLpwstrArray(i);
                    CTVectorImpl.this.removeLpwstr(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTVectorImpl.this.sizeOfLpwstrArray();
                }
            }
            return new LpwstrList();
        }
    }
    
    @Override
    public XmlString[] xgetLpwstrArray() {
        return this.xgetArray(CTVectorImpl.LPWSTR$24, XmlString[]::new);
    }
    
    @Override
    public XmlString xgetLpwstrArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_element_user(CTVectorImpl.LPWSTR$24, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfLpwstrArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTVectorImpl.LPWSTR$24);
        }
    }
    
    @Override
    public void setLpwstrArray(final String[] lpwstrArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(lpwstrArray, CTVectorImpl.LPWSTR$24);
        }
    }
    
    @Override
    public void setLpwstrArray(final int i, final String lpwstr) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTVectorImpl.LPWSTR$24, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(lpwstr);
        }
    }
    
    @Override
    public void xsetLpwstrArray(final XmlString[] lpwstrArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(lpwstrArray, CTVectorImpl.LPWSTR$24);
        }
    }
    
    @Override
    public void xsetLpwstrArray(final int i, final XmlString lpwstr) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_element_user(CTVectorImpl.LPWSTR$24, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(lpwstr);
        }
    }
    
    @Override
    public void insertLpwstr(final int i, final String lpwstr) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTVectorImpl.LPWSTR$24, i);
            target.setStringValue(lpwstr);
        }
    }
    
    @Override
    public void addLpwstr(final String lpwstr) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTVectorImpl.LPWSTR$24);
            target.setStringValue(lpwstr);
        }
    }
    
    @Override
    public XmlString insertNewLpwstr(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().insert_element_user(CTVectorImpl.LPWSTR$24, i);
            return target;
        }
    }
    
    @Override
    public XmlString addNewLpwstr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().add_element_user(CTVectorImpl.LPWSTR$24);
            return target;
        }
    }
    
    @Override
    public void removeLpwstr(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTVectorImpl.LPWSTR$24, i);
        }
    }
    
    @Override
    public List<String> getBstrList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class BstrList extends AbstractList<String>
            {
                @Override
                public String get(final int i) {
                    return CTVectorImpl.this.getBstrArray(i);
                }
                
                @Override
                public String set(final int i, final String o) {
                    final String old = CTVectorImpl.this.getBstrArray(i);
                    CTVectorImpl.this.setBstrArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final String o) {
                    CTVectorImpl.this.insertBstr(i, o);
                }
                
                @Override
                public String remove(final int i) {
                    final String old = CTVectorImpl.this.getBstrArray(i);
                    CTVectorImpl.this.removeBstr(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTVectorImpl.this.sizeOfBstrArray();
                }
            }
            return new BstrList();
        }
    }
    
    @Override
    public String[] getBstrArray() {
        return this.getObjectArray(CTVectorImpl.BSTR$26, SimpleValue::getStringValue, String[]::new);
    }
    
    @Override
    public String getBstrArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTVectorImpl.BSTR$26, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public List<XmlString> xgetBstrList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class BstrList extends AbstractList<XmlString>
            {
                @Override
                public XmlString get(final int i) {
                    return CTVectorImpl.this.xgetBstrArray(i);
                }
                
                @Override
                public XmlString set(final int i, final XmlString o) {
                    final XmlString old = CTVectorImpl.this.xgetBstrArray(i);
                    CTVectorImpl.this.xsetBstrArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final XmlString o) {
                    CTVectorImpl.this.insertNewBstr(i).set(o);
                }
                
                @Override
                public XmlString remove(final int i) {
                    final XmlString old = CTVectorImpl.this.xgetBstrArray(i);
                    CTVectorImpl.this.removeBstr(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTVectorImpl.this.sizeOfBstrArray();
                }
            }
            return new BstrList();
        }
    }
    
    @Override
    public XmlString[] xgetBstrArray() {
        return this.xgetArray(CTVectorImpl.BSTR$26, XmlString[]::new);
    }
    
    @Override
    public XmlString xgetBstrArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_element_user(CTVectorImpl.BSTR$26, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfBstrArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTVectorImpl.BSTR$26);
        }
    }
    
    @Override
    public void setBstrArray(final String[] bstrArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(bstrArray, CTVectorImpl.BSTR$26);
        }
    }
    
    @Override
    public void setBstrArray(final int i, final String bstr) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTVectorImpl.BSTR$26, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(bstr);
        }
    }
    
    @Override
    public void xsetBstrArray(final XmlString[] bstrArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(bstrArray, CTVectorImpl.BSTR$26);
        }
    }
    
    @Override
    public void xsetBstrArray(final int i, final XmlString bstr) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_element_user(CTVectorImpl.BSTR$26, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(bstr);
        }
    }
    
    @Override
    public void insertBstr(final int i, final String bstr) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTVectorImpl.BSTR$26, i);
            target.setStringValue(bstr);
        }
    }
    
    @Override
    public void addBstr(final String bstr) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTVectorImpl.BSTR$26);
            target.setStringValue(bstr);
        }
    }
    
    @Override
    public XmlString insertNewBstr(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().insert_element_user(CTVectorImpl.BSTR$26, i);
            return target;
        }
    }
    
    @Override
    public XmlString addNewBstr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().add_element_user(CTVectorImpl.BSTR$26);
            return target;
        }
    }
    
    @Override
    public void removeBstr(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTVectorImpl.BSTR$26, i);
        }
    }
    
    @Override
    public List<Calendar> getDateList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class DateList extends AbstractList<Calendar>
            {
                @Override
                public Calendar get(final int i) {
                    return CTVectorImpl.this.getDateArray(i);
                }
                
                @Override
                public Calendar set(final int i, final Calendar o) {
                    final Calendar old = CTVectorImpl.this.getDateArray(i);
                    CTVectorImpl.this.setDateArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final Calendar o) {
                    CTVectorImpl.this.insertDate(i, o);
                }
                
                @Override
                public Calendar remove(final int i) {
                    final Calendar old = CTVectorImpl.this.getDateArray(i);
                    CTVectorImpl.this.removeDate(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTVectorImpl.this.sizeOfDateArray();
                }
            }
            return new DateList();
        }
    }
    
    @Override
    public Calendar[] getDateArray() {
        return this.getObjectArray(CTVectorImpl.DATE$28, SimpleValue::getCalendarValue, Calendar[]::new);
    }
    
    @Override
    public Calendar getDateArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTVectorImpl.DATE$28, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target.getCalendarValue();
        }
    }
    
    @Override
    public List<XmlDateTime> xgetDateList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class DateList extends AbstractList<XmlDateTime>
            {
                @Override
                public XmlDateTime get(final int i) {
                    return CTVectorImpl.this.xgetDateArray(i);
                }
                
                @Override
                public XmlDateTime set(final int i, final XmlDateTime o) {
                    final XmlDateTime old = CTVectorImpl.this.xgetDateArray(i);
                    CTVectorImpl.this.xsetDateArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final XmlDateTime o) {
                    CTVectorImpl.this.insertNewDate(i).set(o);
                }
                
                @Override
                public XmlDateTime remove(final int i) {
                    final XmlDateTime old = CTVectorImpl.this.xgetDateArray(i);
                    CTVectorImpl.this.removeDate(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTVectorImpl.this.sizeOfDateArray();
                }
            }
            return new DateList();
        }
    }
    
    @Override
    public XmlDateTime[] xgetDateArray() {
        return this.xgetArray(CTVectorImpl.DATE$28, XmlDateTime[]::new);
    }
    
    @Override
    public XmlDateTime xgetDateArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDateTime target = null;
            target = (XmlDateTime)this.get_store().find_element_user(CTVectorImpl.DATE$28, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfDateArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTVectorImpl.DATE$28);
        }
    }
    
    @Override
    public void setDateArray(final Calendar[] dateArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(dateArray, CTVectorImpl.DATE$28);
        }
    }
    
    @Override
    public void setDateArray(final int i, final Calendar date) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTVectorImpl.DATE$28, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setCalendarValue(date);
        }
    }
    
    @Override
    public void xsetDateArray(final XmlDateTime[] dateArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(dateArray, CTVectorImpl.DATE$28);
        }
    }
    
    @Override
    public void xsetDateArray(final int i, final XmlDateTime date) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDateTime target = null;
            target = (XmlDateTime)this.get_store().find_element_user(CTVectorImpl.DATE$28, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(date);
        }
    }
    
    @Override
    public void insertDate(final int i, final Calendar date) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTVectorImpl.DATE$28, i);
            target.setCalendarValue(date);
        }
    }
    
    @Override
    public void addDate(final Calendar date) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTVectorImpl.DATE$28);
            target.setCalendarValue(date);
        }
    }
    
    @Override
    public XmlDateTime insertNewDate(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDateTime target = null;
            target = (XmlDateTime)this.get_store().insert_element_user(CTVectorImpl.DATE$28, i);
            return target;
        }
    }
    
    @Override
    public XmlDateTime addNewDate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDateTime target = null;
            target = (XmlDateTime)this.get_store().add_element_user(CTVectorImpl.DATE$28);
            return target;
        }
    }
    
    @Override
    public void removeDate(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTVectorImpl.DATE$28, i);
        }
    }
    
    @Override
    public List<Calendar> getFiletimeList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class FiletimeList extends AbstractList<Calendar>
            {
                @Override
                public Calendar get(final int i) {
                    return CTVectorImpl.this.getFiletimeArray(i);
                }
                
                @Override
                public Calendar set(final int i, final Calendar o) {
                    final Calendar old = CTVectorImpl.this.getFiletimeArray(i);
                    CTVectorImpl.this.setFiletimeArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final Calendar o) {
                    CTVectorImpl.this.insertFiletime(i, o);
                }
                
                @Override
                public Calendar remove(final int i) {
                    final Calendar old = CTVectorImpl.this.getFiletimeArray(i);
                    CTVectorImpl.this.removeFiletime(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTVectorImpl.this.sizeOfFiletimeArray();
                }
            }
            return new FiletimeList();
        }
    }
    
    @Override
    public Calendar[] getFiletimeArray() {
        return this.getObjectArray(CTVectorImpl.FILETIME$30, SimpleValue::getCalendarValue, Calendar[]::new);
    }
    
    @Override
    public Calendar getFiletimeArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTVectorImpl.FILETIME$30, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target.getCalendarValue();
        }
    }
    
    @Override
    public List<XmlDateTime> xgetFiletimeList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class FiletimeList extends AbstractList<XmlDateTime>
            {
                @Override
                public XmlDateTime get(final int i) {
                    return CTVectorImpl.this.xgetFiletimeArray(i);
                }
                
                @Override
                public XmlDateTime set(final int i, final XmlDateTime o) {
                    final XmlDateTime old = CTVectorImpl.this.xgetFiletimeArray(i);
                    CTVectorImpl.this.xsetFiletimeArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final XmlDateTime o) {
                    CTVectorImpl.this.insertNewFiletime(i).set(o);
                }
                
                @Override
                public XmlDateTime remove(final int i) {
                    final XmlDateTime old = CTVectorImpl.this.xgetFiletimeArray(i);
                    CTVectorImpl.this.removeFiletime(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTVectorImpl.this.sizeOfFiletimeArray();
                }
            }
            return new FiletimeList();
        }
    }
    
    @Override
    public XmlDateTime[] xgetFiletimeArray() {
        return this.xgetArray(CTVectorImpl.FILETIME$30, XmlDateTime[]::new);
    }
    
    @Override
    public XmlDateTime xgetFiletimeArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDateTime target = null;
            target = (XmlDateTime)this.get_store().find_element_user(CTVectorImpl.FILETIME$30, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfFiletimeArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTVectorImpl.FILETIME$30);
        }
    }
    
    @Override
    public void setFiletimeArray(final Calendar[] filetimeArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(filetimeArray, CTVectorImpl.FILETIME$30);
        }
    }
    
    @Override
    public void setFiletimeArray(final int i, final Calendar filetime) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTVectorImpl.FILETIME$30, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setCalendarValue(filetime);
        }
    }
    
    @Override
    public void xsetFiletimeArray(final XmlDateTime[] filetimeArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(filetimeArray, CTVectorImpl.FILETIME$30);
        }
    }
    
    @Override
    public void xsetFiletimeArray(final int i, final XmlDateTime filetime) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDateTime target = null;
            target = (XmlDateTime)this.get_store().find_element_user(CTVectorImpl.FILETIME$30, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(filetime);
        }
    }
    
    @Override
    public void insertFiletime(final int i, final Calendar filetime) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTVectorImpl.FILETIME$30, i);
            target.setCalendarValue(filetime);
        }
    }
    
    @Override
    public void addFiletime(final Calendar filetime) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTVectorImpl.FILETIME$30);
            target.setCalendarValue(filetime);
        }
    }
    
    @Override
    public XmlDateTime insertNewFiletime(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDateTime target = null;
            target = (XmlDateTime)this.get_store().insert_element_user(CTVectorImpl.FILETIME$30, i);
            return target;
        }
    }
    
    @Override
    public XmlDateTime addNewFiletime() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDateTime target = null;
            target = (XmlDateTime)this.get_store().add_element_user(CTVectorImpl.FILETIME$30);
            return target;
        }
    }
    
    @Override
    public void removeFiletime(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTVectorImpl.FILETIME$30, i);
        }
    }
    
    @Override
    public List<Boolean> getBoolList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class BoolList extends AbstractList<Boolean>
            {
                @Override
                public Boolean get(final int i) {
                    return CTVectorImpl.this.getBoolArray(i);
                }
                
                @Override
                public Boolean set(final int i, final Boolean o) {
                    final Boolean old = CTVectorImpl.this.getBoolArray(i);
                    CTVectorImpl.this.setBoolArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final Boolean o) {
                    CTVectorImpl.this.insertBool(i, o);
                }
                
                @Override
                public Boolean remove(final int i) {
                    final Boolean old = CTVectorImpl.this.getBoolArray(i);
                    CTVectorImpl.this.removeBool(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTVectorImpl.this.sizeOfBoolArray();
                }
            }
            return new BoolList();
        }
    }
    
    @Override
    public boolean[] getBoolArray() {
        return this.getBooleanArray(CTVectorImpl.BOOL$32);
    }
    
    @Override
    public boolean getBoolArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTVectorImpl.BOOL$32, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target.getBooleanValue();
        }
    }
    
    @Override
    public List<XmlBoolean> xgetBoolList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class BoolList extends AbstractList<XmlBoolean>
            {
                @Override
                public XmlBoolean get(final int i) {
                    return CTVectorImpl.this.xgetBoolArray(i);
                }
                
                @Override
                public XmlBoolean set(final int i, final XmlBoolean o) {
                    final XmlBoolean old = CTVectorImpl.this.xgetBoolArray(i);
                    CTVectorImpl.this.xsetBoolArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final XmlBoolean o) {
                    CTVectorImpl.this.insertNewBool(i).set(o);
                }
                
                @Override
                public XmlBoolean remove(final int i) {
                    final XmlBoolean old = CTVectorImpl.this.xgetBoolArray(i);
                    CTVectorImpl.this.removeBool(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTVectorImpl.this.sizeOfBoolArray();
                }
            }
            return new BoolList();
        }
    }
    
    @Override
    public XmlBoolean[] xgetBoolArray() {
        return this.xgetArray(CTVectorImpl.BOOL$32, XmlBoolean[]::new);
    }
    
    @Override
    public XmlBoolean xgetBoolArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_element_user(CTVectorImpl.BOOL$32, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfBoolArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTVectorImpl.BOOL$32);
        }
    }
    
    @Override
    public void setBoolArray(final boolean[] boolArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(boolArray, CTVectorImpl.BOOL$32);
        }
    }
    
    @Override
    public void setBoolArray(final int i, final boolean bool) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTVectorImpl.BOOL$32, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setBooleanValue(bool);
        }
    }
    
    @Override
    public void xsetBoolArray(final XmlBoolean[] boolArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(boolArray, CTVectorImpl.BOOL$32);
        }
    }
    
    @Override
    public void xsetBoolArray(final int i, final XmlBoolean bool) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_element_user(CTVectorImpl.BOOL$32, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(bool);
        }
    }
    
    @Override
    public void insertBool(final int i, final boolean bool) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTVectorImpl.BOOL$32, i);
            target.setBooleanValue(bool);
        }
    }
    
    @Override
    public void addBool(final boolean bool) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTVectorImpl.BOOL$32);
            target.setBooleanValue(bool);
        }
    }
    
    @Override
    public XmlBoolean insertNewBool(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().insert_element_user(CTVectorImpl.BOOL$32, i);
            return target;
        }
    }
    
    @Override
    public XmlBoolean addNewBool() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().add_element_user(CTVectorImpl.BOOL$32);
            return target;
        }
    }
    
    @Override
    public void removeBool(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTVectorImpl.BOOL$32, i);
        }
    }
    
    @Override
    public List<String> getCyList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class CyList extends AbstractList<String>
            {
                @Override
                public String get(final int i) {
                    return CTVectorImpl.this.getCyArray(i);
                }
                
                @Override
                public String set(final int i, final String o) {
                    final String old = CTVectorImpl.this.getCyArray(i);
                    CTVectorImpl.this.setCyArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final String o) {
                    CTVectorImpl.this.insertCy(i, o);
                }
                
                @Override
                public String remove(final int i) {
                    final String old = CTVectorImpl.this.getCyArray(i);
                    CTVectorImpl.this.removeCy(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTVectorImpl.this.sizeOfCyArray();
                }
            }
            return new CyList();
        }
    }
    
    @Override
    public String[] getCyArray() {
        return this.getObjectArray(CTVectorImpl.CY$34, SimpleValue::getStringValue, String[]::new);
    }
    
    @Override
    public String getCyArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTVectorImpl.CY$34, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public List<STCy> xgetCyList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class CyList extends AbstractList<STCy>
            {
                @Override
                public STCy get(final int i) {
                    return CTVectorImpl.this.xgetCyArray(i);
                }
                
                @Override
                public STCy set(final int i, final STCy o) {
                    final STCy old = CTVectorImpl.this.xgetCyArray(i);
                    CTVectorImpl.this.xsetCyArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final STCy o) {
                    CTVectorImpl.this.insertNewCy(i).set((XmlObject)o);
                }
                
                @Override
                public STCy remove(final int i) {
                    final STCy old = CTVectorImpl.this.xgetCyArray(i);
                    CTVectorImpl.this.removeCy(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTVectorImpl.this.sizeOfCyArray();
                }
            }
            return new CyList();
        }
    }
    
    @Override
    public STCy[] xgetCyArray() {
        return this.xgetArray(CTVectorImpl.CY$34, STCy[]::new);
    }
    
    @Override
    public STCy xgetCyArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCy target = null;
            target = (STCy)this.get_store().find_element_user(CTVectorImpl.CY$34, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfCyArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTVectorImpl.CY$34);
        }
    }
    
    @Override
    public void setCyArray(final String[] cyArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(cyArray, CTVectorImpl.CY$34);
        }
    }
    
    @Override
    public void setCyArray(final int i, final String cy) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTVectorImpl.CY$34, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(cy);
        }
    }
    
    @Override
    public void xsetCyArray(final STCy[] cyArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper((XmlObject[])cyArray, CTVectorImpl.CY$34);
        }
    }
    
    @Override
    public void xsetCyArray(final int i, final STCy cy) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCy target = null;
            target = (STCy)this.get_store().find_element_user(CTVectorImpl.CY$34, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set((XmlObject)cy);
        }
    }
    
    @Override
    public void insertCy(final int i, final String cy) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTVectorImpl.CY$34, i);
            target.setStringValue(cy);
        }
    }
    
    @Override
    public void addCy(final String cy) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTVectorImpl.CY$34);
            target.setStringValue(cy);
        }
    }
    
    @Override
    public STCy insertNewCy(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCy target = null;
            target = (STCy)this.get_store().insert_element_user(CTVectorImpl.CY$34, i);
            return target;
        }
    }
    
    @Override
    public STCy addNewCy() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCy target = null;
            target = (STCy)this.get_store().add_element_user(CTVectorImpl.CY$34);
            return target;
        }
    }
    
    @Override
    public void removeCy(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTVectorImpl.CY$34, i);
        }
    }
    
    @Override
    public List<String> getErrorList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class ErrorList extends AbstractList<String>
            {
                @Override
                public String get(final int i) {
                    return CTVectorImpl.this.getErrorArray(i);
                }
                
                @Override
                public String set(final int i, final String o) {
                    final String old = CTVectorImpl.this.getErrorArray(i);
                    CTVectorImpl.this.setErrorArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final String o) {
                    CTVectorImpl.this.insertError(i, o);
                }
                
                @Override
                public String remove(final int i) {
                    final String old = CTVectorImpl.this.getErrorArray(i);
                    CTVectorImpl.this.removeError(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTVectorImpl.this.sizeOfErrorArray();
                }
            }
            return new ErrorList();
        }
    }
    
    @Override
    public String[] getErrorArray() {
        return this.getObjectArray(CTVectorImpl.ERROR$36, SimpleValue::getStringValue, String[]::new);
    }
    
    @Override
    public String getErrorArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTVectorImpl.ERROR$36, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public List<STError> xgetErrorList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class ErrorList extends AbstractList<STError>
            {
                @Override
                public STError get(final int i) {
                    return CTVectorImpl.this.xgetErrorArray(i);
                }
                
                @Override
                public STError set(final int i, final STError o) {
                    final STError old = CTVectorImpl.this.xgetErrorArray(i);
                    CTVectorImpl.this.xsetErrorArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final STError o) {
                    CTVectorImpl.this.insertNewError(i).set((XmlObject)o);
                }
                
                @Override
                public STError remove(final int i) {
                    final STError old = CTVectorImpl.this.xgetErrorArray(i);
                    CTVectorImpl.this.removeError(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTVectorImpl.this.sizeOfErrorArray();
                }
            }
            return new ErrorList();
        }
    }
    
    @Override
    public STError[] xgetErrorArray() {
        return this.xgetArray(CTVectorImpl.ERROR$36, STError[]::new);
    }
    
    @Override
    public STError xgetErrorArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STError target = null;
            target = (STError)this.get_store().find_element_user(CTVectorImpl.ERROR$36, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfErrorArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTVectorImpl.ERROR$36);
        }
    }
    
    @Override
    public void setErrorArray(final String[] errorArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(errorArray, CTVectorImpl.ERROR$36);
        }
    }
    
    @Override
    public void setErrorArray(final int i, final String error) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTVectorImpl.ERROR$36, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(error);
        }
    }
    
    @Override
    public void xsetErrorArray(final STError[] errorArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper((XmlObject[])errorArray, CTVectorImpl.ERROR$36);
        }
    }
    
    @Override
    public void xsetErrorArray(final int i, final STError error) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STError target = null;
            target = (STError)this.get_store().find_element_user(CTVectorImpl.ERROR$36, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set((XmlObject)error);
        }
    }
    
    @Override
    public void insertError(final int i, final String error) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTVectorImpl.ERROR$36, i);
            target.setStringValue(error);
        }
    }
    
    @Override
    public void addError(final String error) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTVectorImpl.ERROR$36);
            target.setStringValue(error);
        }
    }
    
    @Override
    public STError insertNewError(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STError target = null;
            target = (STError)this.get_store().insert_element_user(CTVectorImpl.ERROR$36, i);
            return target;
        }
    }
    
    @Override
    public STError addNewError() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STError target = null;
            target = (STError)this.get_store().add_element_user(CTVectorImpl.ERROR$36);
            return target;
        }
    }
    
    @Override
    public void removeError(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTVectorImpl.ERROR$36, i);
        }
    }
    
    @Override
    public List<String> getClsidList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class ClsidList extends AbstractList<String>
            {
                @Override
                public String get(final int i) {
                    return CTVectorImpl.this.getClsidArray(i);
                }
                
                @Override
                public String set(final int i, final String o) {
                    final String old = CTVectorImpl.this.getClsidArray(i);
                    CTVectorImpl.this.setClsidArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final String o) {
                    CTVectorImpl.this.insertClsid(i, o);
                }
                
                @Override
                public String remove(final int i) {
                    final String old = CTVectorImpl.this.getClsidArray(i);
                    CTVectorImpl.this.removeClsid(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTVectorImpl.this.sizeOfClsidArray();
                }
            }
            return new ClsidList();
        }
    }
    
    @Override
    public String[] getClsidArray() {
        return this.getObjectArray(CTVectorImpl.CLSID$38, SimpleValue::getStringValue, String[]::new);
    }
    
    @Override
    public String getClsidArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTVectorImpl.CLSID$38, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public List<STGuid> xgetClsidList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class ClsidList extends AbstractList<STGuid>
            {
                @Override
                public STGuid get(final int i) {
                    return CTVectorImpl.this.xgetClsidArray(i);
                }
                
                @Override
                public STGuid set(final int i, final STGuid o) {
                    final STGuid old = CTVectorImpl.this.xgetClsidArray(i);
                    CTVectorImpl.this.xsetClsidArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final STGuid o) {
                    CTVectorImpl.this.insertNewClsid(i).set(o);
                }
                
                @Override
                public STGuid remove(final int i) {
                    final STGuid old = CTVectorImpl.this.xgetClsidArray(i);
                    CTVectorImpl.this.removeClsid(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTVectorImpl.this.sizeOfClsidArray();
                }
            }
            return new ClsidList();
        }
    }
    
    @Override
    public STGuid[] xgetClsidArray() {
        return this.xgetArray(CTVectorImpl.CLSID$38, STGuid[]::new);
    }
    
    @Override
    public STGuid xgetClsidArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STGuid target = null;
            target = (STGuid)this.get_store().find_element_user(CTVectorImpl.CLSID$38, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfClsidArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTVectorImpl.CLSID$38);
        }
    }
    
    @Override
    public void setClsidArray(final String[] clsidArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(clsidArray, CTVectorImpl.CLSID$38);
        }
    }
    
    @Override
    public void setClsidArray(final int i, final String clsid) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTVectorImpl.CLSID$38, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(clsid);
        }
    }
    
    @Override
    public void xsetClsidArray(final STGuid[] clsidArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(clsidArray, CTVectorImpl.CLSID$38);
        }
    }
    
    @Override
    public void xsetClsidArray(final int i, final STGuid clsid) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STGuid target = null;
            target = (STGuid)this.get_store().find_element_user(CTVectorImpl.CLSID$38, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(clsid);
        }
    }
    
    @Override
    public void insertClsid(final int i, final String clsid) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTVectorImpl.CLSID$38, i);
            target.setStringValue(clsid);
        }
    }
    
    @Override
    public void addClsid(final String clsid) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTVectorImpl.CLSID$38);
            target.setStringValue(clsid);
        }
    }
    
    @Override
    public STGuid insertNewClsid(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STGuid target = null;
            target = (STGuid)this.get_store().insert_element_user(CTVectorImpl.CLSID$38, i);
            return target;
        }
    }
    
    @Override
    public STGuid addNewClsid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STGuid target = null;
            target = (STGuid)this.get_store().add_element_user(CTVectorImpl.CLSID$38);
            return target;
        }
    }
    
    @Override
    public void removeClsid(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTVectorImpl.CLSID$38, i);
        }
    }
    
    @Override
    public STVectorBaseType.Enum getBaseType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTVectorImpl.BASETYPE$40);
            if (target == null) {
                return null;
            }
            return (STVectorBaseType.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STVectorBaseType xgetBaseType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STVectorBaseType target = null;
            target = (STVectorBaseType)this.get_store().find_attribute_user(CTVectorImpl.BASETYPE$40);
            return target;
        }
    }
    
    @Override
    public void setBaseType(final STVectorBaseType.Enum baseType) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTVectorImpl.BASETYPE$40);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTVectorImpl.BASETYPE$40);
            }
            target.setEnumValue((StringEnumAbstractBase)baseType);
        }
    }
    
    @Override
    public void xsetBaseType(final STVectorBaseType baseType) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STVectorBaseType target = null;
            target = (STVectorBaseType)this.get_store().find_attribute_user(CTVectorImpl.BASETYPE$40);
            if (target == null) {
                target = (STVectorBaseType)this.get_store().add_attribute_user(CTVectorImpl.BASETYPE$40);
            }
            target.set((XmlObject)baseType);
        }
    }
    
    @Override
    public long getSize() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTVectorImpl.SIZE$42);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetSize() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTVectorImpl.SIZE$42);
            return target;
        }
    }
    
    @Override
    public void setSize(final long size) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTVectorImpl.SIZE$42);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTVectorImpl.SIZE$42);
            }
            target.setLongValue(size);
        }
    }
    
    @Override
    public void xsetSize(final XmlUnsignedInt size) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTVectorImpl.SIZE$42);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTVectorImpl.SIZE$42);
            }
            target.set(size);
        }
    }
    
    static {
        VARIANT$0 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/docPropsVTypes", "variant");
        I1$2 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/docPropsVTypes", "i1");
        I2$4 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/docPropsVTypes", "i2");
        I4$6 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/docPropsVTypes", "i4");
        I8$8 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/docPropsVTypes", "i8");
        UI1$10 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/docPropsVTypes", "ui1");
        UI2$12 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/docPropsVTypes", "ui2");
        UI4$14 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/docPropsVTypes", "ui4");
        UI8$16 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/docPropsVTypes", "ui8");
        R4$18 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/docPropsVTypes", "r4");
        R8$20 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/docPropsVTypes", "r8");
        LPSTR$22 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/docPropsVTypes", "lpstr");
        LPWSTR$24 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/docPropsVTypes", "lpwstr");
        BSTR$26 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/docPropsVTypes", "bstr");
        DATE$28 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/docPropsVTypes", "date");
        FILETIME$30 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/docPropsVTypes", "filetime");
        BOOL$32 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/docPropsVTypes", "bool");
        CY$34 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/docPropsVTypes", "cy");
        ERROR$36 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/docPropsVTypes", "error");
        CLSID$38 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/docPropsVTypes", "clsid");
        BASETYPE$40 = new QName("", "baseType");
        SIZE$42 = new QName("", "size");
    }
}
