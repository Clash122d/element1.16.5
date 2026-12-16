// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.openxmlformats.schemas.wordprocessingml.x2006.main.STLongHexNumber;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STAlgType;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STAlgClass;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STCryptProv;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STDecimalNumber;
import java.math.BigInteger;
import org.apache.xmlbeans.XmlBase64Binary;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STString;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STOnOff;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STDocProtect;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTDocProtect;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTDocProtectImpl extends XmlComplexContentImpl implements CTDocProtect
{
    private static final long serialVersionUID = 1L;
    private static final QName EDIT$0;
    private static final QName FORMATTING$2;
    private static final QName ENFORCEMENT$4;
    private static final QName ALGORITHMNAME$6;
    private static final QName HASHVALUE$8;
    private static final QName SALTVALUE$10;
    private static final QName SPINCOUNT$12;
    private static final QName CRYPTPROVIDERTYPE$14;
    private static final QName CRYPTALGORITHMCLASS$16;
    private static final QName CRYPTALGORITHMTYPE$18;
    private static final QName CRYPTALGORITHMSID$20;
    private static final QName CRYPTSPINCOUNT$22;
    private static final QName CRYPTPROVIDER$24;
    private static final QName ALGIDEXT$26;
    private static final QName ALGIDEXTSOURCE$28;
    private static final QName CRYPTPROVIDERTYPEEXT$30;
    private static final QName CRYPTPROVIDERTYPEEXTSOURCE$32;
    private static final QName HASH$34;
    private static final QName SALT$36;
    
    public CTDocProtectImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public STDocProtect.Enum getEdit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDocProtectImpl.EDIT$0);
            if (target == null) {
                return null;
            }
            return (STDocProtect.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STDocProtect xgetEdit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDocProtect target = null;
            target = (STDocProtect)this.get_store().find_attribute_user(CTDocProtectImpl.EDIT$0);
            return target;
        }
    }
    
    @Override
    public boolean isSetEdit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTDocProtectImpl.EDIT$0) != null;
        }
    }
    
    @Override
    public void setEdit(final STDocProtect.Enum edit) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDocProtectImpl.EDIT$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTDocProtectImpl.EDIT$0);
            }
            target.setEnumValue(edit);
        }
    }
    
    @Override
    public void xsetEdit(final STDocProtect edit) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDocProtect target = null;
            target = (STDocProtect)this.get_store().find_attribute_user(CTDocProtectImpl.EDIT$0);
            if (target == null) {
                target = (STDocProtect)this.get_store().add_attribute_user(CTDocProtectImpl.EDIT$0);
            }
            target.set(edit);
        }
    }
    
    @Override
    public void unsetEdit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTDocProtectImpl.EDIT$0);
        }
    }
    
    @Override
    public Object getFormatting() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDocProtectImpl.FORMATTING$2);
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STOnOff xgetFormatting() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STOnOff target = null;
            target = (STOnOff)this.get_store().find_attribute_user(CTDocProtectImpl.FORMATTING$2);
            return target;
        }
    }
    
    @Override
    public boolean isSetFormatting() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTDocProtectImpl.FORMATTING$2) != null;
        }
    }
    
    @Override
    public void setFormatting(final Object formatting) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDocProtectImpl.FORMATTING$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTDocProtectImpl.FORMATTING$2);
            }
            target.setObjectValue(formatting);
        }
    }
    
    @Override
    public void xsetFormatting(final STOnOff formatting) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STOnOff target = null;
            target = (STOnOff)this.get_store().find_attribute_user(CTDocProtectImpl.FORMATTING$2);
            if (target == null) {
                target = (STOnOff)this.get_store().add_attribute_user(CTDocProtectImpl.FORMATTING$2);
            }
            target.set(formatting);
        }
    }
    
    @Override
    public void unsetFormatting() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTDocProtectImpl.FORMATTING$2);
        }
    }
    
    @Override
    public Object getEnforcement() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDocProtectImpl.ENFORCEMENT$4);
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STOnOff xgetEnforcement() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STOnOff target = null;
            target = (STOnOff)this.get_store().find_attribute_user(CTDocProtectImpl.ENFORCEMENT$4);
            return target;
        }
    }
    
    @Override
    public boolean isSetEnforcement() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTDocProtectImpl.ENFORCEMENT$4) != null;
        }
    }
    
    @Override
    public void setEnforcement(final Object enforcement) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDocProtectImpl.ENFORCEMENT$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTDocProtectImpl.ENFORCEMENT$4);
            }
            target.setObjectValue(enforcement);
        }
    }
    
    @Override
    public void xsetEnforcement(final STOnOff enforcement) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STOnOff target = null;
            target = (STOnOff)this.get_store().find_attribute_user(CTDocProtectImpl.ENFORCEMENT$4);
            if (target == null) {
                target = (STOnOff)this.get_store().add_attribute_user(CTDocProtectImpl.ENFORCEMENT$4);
            }
            target.set(enforcement);
        }
    }
    
    @Override
    public void unsetEnforcement() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTDocProtectImpl.ENFORCEMENT$4);
        }
    }
    
    @Override
    public String getAlgorithmName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDocProtectImpl.ALGORITHMNAME$6);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STString xgetAlgorithmName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STString target = null;
            target = (STString)this.get_store().find_attribute_user(CTDocProtectImpl.ALGORITHMNAME$6);
            return target;
        }
    }
    
    @Override
    public boolean isSetAlgorithmName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTDocProtectImpl.ALGORITHMNAME$6) != null;
        }
    }
    
    @Override
    public void setAlgorithmName(final String algorithmName) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDocProtectImpl.ALGORITHMNAME$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTDocProtectImpl.ALGORITHMNAME$6);
            }
            target.setStringValue(algorithmName);
        }
    }
    
    @Override
    public void xsetAlgorithmName(final STString algorithmName) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STString target = null;
            target = (STString)this.get_store().find_attribute_user(CTDocProtectImpl.ALGORITHMNAME$6);
            if (target == null) {
                target = (STString)this.get_store().add_attribute_user(CTDocProtectImpl.ALGORITHMNAME$6);
            }
            target.set(algorithmName);
        }
    }
    
    @Override
    public void unsetAlgorithmName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTDocProtectImpl.ALGORITHMNAME$6);
        }
    }
    
    @Override
    public byte[] getHashValue() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDocProtectImpl.HASHVALUE$8);
            if (target == null) {
                return null;
            }
            return target.getByteArrayValue();
        }
    }
    
    @Override
    public XmlBase64Binary xgetHashValue() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBase64Binary target = null;
            target = (XmlBase64Binary)this.get_store().find_attribute_user(CTDocProtectImpl.HASHVALUE$8);
            return target;
        }
    }
    
    @Override
    public boolean isSetHashValue() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTDocProtectImpl.HASHVALUE$8) != null;
        }
    }
    
    @Override
    public void setHashValue(final byte[] hashValue) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDocProtectImpl.HASHVALUE$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTDocProtectImpl.HASHVALUE$8);
            }
            target.setByteArrayValue(hashValue);
        }
    }
    
    @Override
    public void xsetHashValue(final XmlBase64Binary hashValue) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBase64Binary target = null;
            target = (XmlBase64Binary)this.get_store().find_attribute_user(CTDocProtectImpl.HASHVALUE$8);
            if (target == null) {
                target = (XmlBase64Binary)this.get_store().add_attribute_user(CTDocProtectImpl.HASHVALUE$8);
            }
            target.set(hashValue);
        }
    }
    
    @Override
    public void unsetHashValue() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTDocProtectImpl.HASHVALUE$8);
        }
    }
    
    @Override
    public byte[] getSaltValue() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDocProtectImpl.SALTVALUE$10);
            if (target == null) {
                return null;
            }
            return target.getByteArrayValue();
        }
    }
    
    @Override
    public XmlBase64Binary xgetSaltValue() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBase64Binary target = null;
            target = (XmlBase64Binary)this.get_store().find_attribute_user(CTDocProtectImpl.SALTVALUE$10);
            return target;
        }
    }
    
    @Override
    public boolean isSetSaltValue() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTDocProtectImpl.SALTVALUE$10) != null;
        }
    }
    
    @Override
    public void setSaltValue(final byte[] saltValue) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDocProtectImpl.SALTVALUE$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTDocProtectImpl.SALTVALUE$10);
            }
            target.setByteArrayValue(saltValue);
        }
    }
    
    @Override
    public void xsetSaltValue(final XmlBase64Binary saltValue) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBase64Binary target = null;
            target = (XmlBase64Binary)this.get_store().find_attribute_user(CTDocProtectImpl.SALTVALUE$10);
            if (target == null) {
                target = (XmlBase64Binary)this.get_store().add_attribute_user(CTDocProtectImpl.SALTVALUE$10);
            }
            target.set(saltValue);
        }
    }
    
    @Override
    public void unsetSaltValue() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTDocProtectImpl.SALTVALUE$10);
        }
    }
    
    @Override
    public BigInteger getSpinCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDocProtectImpl.SPINCOUNT$12);
            if (target == null) {
                return null;
            }
            return target.getBigIntegerValue();
        }
    }
    
    @Override
    public STDecimalNumber xgetSpinCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDecimalNumber target = null;
            target = (STDecimalNumber)this.get_store().find_attribute_user(CTDocProtectImpl.SPINCOUNT$12);
            return target;
        }
    }
    
    @Override
    public boolean isSetSpinCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTDocProtectImpl.SPINCOUNT$12) != null;
        }
    }
    
    @Override
    public void setSpinCount(final BigInteger spinCount) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDocProtectImpl.SPINCOUNT$12);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTDocProtectImpl.SPINCOUNT$12);
            }
            target.setBigIntegerValue(spinCount);
        }
    }
    
    @Override
    public void xsetSpinCount(final STDecimalNumber spinCount) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDecimalNumber target = null;
            target = (STDecimalNumber)this.get_store().find_attribute_user(CTDocProtectImpl.SPINCOUNT$12);
            if (target == null) {
                target = (STDecimalNumber)this.get_store().add_attribute_user(CTDocProtectImpl.SPINCOUNT$12);
            }
            target.set(spinCount);
        }
    }
    
    @Override
    public void unsetSpinCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTDocProtectImpl.SPINCOUNT$12);
        }
    }
    
    @Override
    public STCryptProv.Enum getCryptProviderType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDocProtectImpl.CRYPTPROVIDERTYPE$14);
            if (target == null) {
                return null;
            }
            return (STCryptProv.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STCryptProv xgetCryptProviderType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCryptProv target = null;
            target = (STCryptProv)this.get_store().find_attribute_user(CTDocProtectImpl.CRYPTPROVIDERTYPE$14);
            return target;
        }
    }
    
    @Override
    public boolean isSetCryptProviderType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTDocProtectImpl.CRYPTPROVIDERTYPE$14) != null;
        }
    }
    
    @Override
    public void setCryptProviderType(final STCryptProv.Enum cryptProviderType) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDocProtectImpl.CRYPTPROVIDERTYPE$14);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTDocProtectImpl.CRYPTPROVIDERTYPE$14);
            }
            target.setEnumValue(cryptProviderType);
        }
    }
    
    @Override
    public void xsetCryptProviderType(final STCryptProv cryptProviderType) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCryptProv target = null;
            target = (STCryptProv)this.get_store().find_attribute_user(CTDocProtectImpl.CRYPTPROVIDERTYPE$14);
            if (target == null) {
                target = (STCryptProv)this.get_store().add_attribute_user(CTDocProtectImpl.CRYPTPROVIDERTYPE$14);
            }
            target.set(cryptProviderType);
        }
    }
    
    @Override
    public void unsetCryptProviderType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTDocProtectImpl.CRYPTPROVIDERTYPE$14);
        }
    }
    
    @Override
    public STAlgClass.Enum getCryptAlgorithmClass() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDocProtectImpl.CRYPTALGORITHMCLASS$16);
            if (target == null) {
                return null;
            }
            return (STAlgClass.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STAlgClass xgetCryptAlgorithmClass() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STAlgClass target = null;
            target = (STAlgClass)this.get_store().find_attribute_user(CTDocProtectImpl.CRYPTALGORITHMCLASS$16);
            return target;
        }
    }
    
    @Override
    public boolean isSetCryptAlgorithmClass() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTDocProtectImpl.CRYPTALGORITHMCLASS$16) != null;
        }
    }
    
    @Override
    public void setCryptAlgorithmClass(final STAlgClass.Enum cryptAlgorithmClass) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDocProtectImpl.CRYPTALGORITHMCLASS$16);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTDocProtectImpl.CRYPTALGORITHMCLASS$16);
            }
            target.setEnumValue(cryptAlgorithmClass);
        }
    }
    
    @Override
    public void xsetCryptAlgorithmClass(final STAlgClass cryptAlgorithmClass) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STAlgClass target = null;
            target = (STAlgClass)this.get_store().find_attribute_user(CTDocProtectImpl.CRYPTALGORITHMCLASS$16);
            if (target == null) {
                target = (STAlgClass)this.get_store().add_attribute_user(CTDocProtectImpl.CRYPTALGORITHMCLASS$16);
            }
            target.set(cryptAlgorithmClass);
        }
    }
    
    @Override
    public void unsetCryptAlgorithmClass() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTDocProtectImpl.CRYPTALGORITHMCLASS$16);
        }
    }
    
    @Override
    public STAlgType.Enum getCryptAlgorithmType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDocProtectImpl.CRYPTALGORITHMTYPE$18);
            if (target == null) {
                return null;
            }
            return (STAlgType.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STAlgType xgetCryptAlgorithmType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STAlgType target = null;
            target = (STAlgType)this.get_store().find_attribute_user(CTDocProtectImpl.CRYPTALGORITHMTYPE$18);
            return target;
        }
    }
    
    @Override
    public boolean isSetCryptAlgorithmType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTDocProtectImpl.CRYPTALGORITHMTYPE$18) != null;
        }
    }
    
    @Override
    public void setCryptAlgorithmType(final STAlgType.Enum cryptAlgorithmType) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDocProtectImpl.CRYPTALGORITHMTYPE$18);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTDocProtectImpl.CRYPTALGORITHMTYPE$18);
            }
            target.setEnumValue(cryptAlgorithmType);
        }
    }
    
    @Override
    public void xsetCryptAlgorithmType(final STAlgType cryptAlgorithmType) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STAlgType target = null;
            target = (STAlgType)this.get_store().find_attribute_user(CTDocProtectImpl.CRYPTALGORITHMTYPE$18);
            if (target == null) {
                target = (STAlgType)this.get_store().add_attribute_user(CTDocProtectImpl.CRYPTALGORITHMTYPE$18);
            }
            target.set(cryptAlgorithmType);
        }
    }
    
    @Override
    public void unsetCryptAlgorithmType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTDocProtectImpl.CRYPTALGORITHMTYPE$18);
        }
    }
    
    @Override
    public BigInteger getCryptAlgorithmSid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDocProtectImpl.CRYPTALGORITHMSID$20);
            if (target == null) {
                return null;
            }
            return target.getBigIntegerValue();
        }
    }
    
    @Override
    public STDecimalNumber xgetCryptAlgorithmSid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDecimalNumber target = null;
            target = (STDecimalNumber)this.get_store().find_attribute_user(CTDocProtectImpl.CRYPTALGORITHMSID$20);
            return target;
        }
    }
    
    @Override
    public boolean isSetCryptAlgorithmSid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTDocProtectImpl.CRYPTALGORITHMSID$20) != null;
        }
    }
    
    @Override
    public void setCryptAlgorithmSid(final BigInteger cryptAlgorithmSid) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDocProtectImpl.CRYPTALGORITHMSID$20);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTDocProtectImpl.CRYPTALGORITHMSID$20);
            }
            target.setBigIntegerValue(cryptAlgorithmSid);
        }
    }
    
    @Override
    public void xsetCryptAlgorithmSid(final STDecimalNumber cryptAlgorithmSid) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDecimalNumber target = null;
            target = (STDecimalNumber)this.get_store().find_attribute_user(CTDocProtectImpl.CRYPTALGORITHMSID$20);
            if (target == null) {
                target = (STDecimalNumber)this.get_store().add_attribute_user(CTDocProtectImpl.CRYPTALGORITHMSID$20);
            }
            target.set(cryptAlgorithmSid);
        }
    }
    
    @Override
    public void unsetCryptAlgorithmSid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTDocProtectImpl.CRYPTALGORITHMSID$20);
        }
    }
    
    @Override
    public BigInteger getCryptSpinCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDocProtectImpl.CRYPTSPINCOUNT$22);
            if (target == null) {
                return null;
            }
            return target.getBigIntegerValue();
        }
    }
    
    @Override
    public STDecimalNumber xgetCryptSpinCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDecimalNumber target = null;
            target = (STDecimalNumber)this.get_store().find_attribute_user(CTDocProtectImpl.CRYPTSPINCOUNT$22);
            return target;
        }
    }
    
    @Override
    public boolean isSetCryptSpinCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTDocProtectImpl.CRYPTSPINCOUNT$22) != null;
        }
    }
    
    @Override
    public void setCryptSpinCount(final BigInteger cryptSpinCount) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDocProtectImpl.CRYPTSPINCOUNT$22);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTDocProtectImpl.CRYPTSPINCOUNT$22);
            }
            target.setBigIntegerValue(cryptSpinCount);
        }
    }
    
    @Override
    public void xsetCryptSpinCount(final STDecimalNumber cryptSpinCount) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDecimalNumber target = null;
            target = (STDecimalNumber)this.get_store().find_attribute_user(CTDocProtectImpl.CRYPTSPINCOUNT$22);
            if (target == null) {
                target = (STDecimalNumber)this.get_store().add_attribute_user(CTDocProtectImpl.CRYPTSPINCOUNT$22);
            }
            target.set(cryptSpinCount);
        }
    }
    
    @Override
    public void unsetCryptSpinCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTDocProtectImpl.CRYPTSPINCOUNT$22);
        }
    }
    
    @Override
    public String getCryptProvider() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDocProtectImpl.CRYPTPROVIDER$24);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STString xgetCryptProvider() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STString target = null;
            target = (STString)this.get_store().find_attribute_user(CTDocProtectImpl.CRYPTPROVIDER$24);
            return target;
        }
    }
    
    @Override
    public boolean isSetCryptProvider() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTDocProtectImpl.CRYPTPROVIDER$24) != null;
        }
    }
    
    @Override
    public void setCryptProvider(final String cryptProvider) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDocProtectImpl.CRYPTPROVIDER$24);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTDocProtectImpl.CRYPTPROVIDER$24);
            }
            target.setStringValue(cryptProvider);
        }
    }
    
    @Override
    public void xsetCryptProvider(final STString cryptProvider) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STString target = null;
            target = (STString)this.get_store().find_attribute_user(CTDocProtectImpl.CRYPTPROVIDER$24);
            if (target == null) {
                target = (STString)this.get_store().add_attribute_user(CTDocProtectImpl.CRYPTPROVIDER$24);
            }
            target.set(cryptProvider);
        }
    }
    
    @Override
    public void unsetCryptProvider() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTDocProtectImpl.CRYPTPROVIDER$24);
        }
    }
    
    @Override
    public byte[] getAlgIdExt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDocProtectImpl.ALGIDEXT$26);
            if (target == null) {
                return null;
            }
            return target.getByteArrayValue();
        }
    }
    
    @Override
    public STLongHexNumber xgetAlgIdExt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STLongHexNumber target = null;
            target = (STLongHexNumber)this.get_store().find_attribute_user(CTDocProtectImpl.ALGIDEXT$26);
            return target;
        }
    }
    
    @Override
    public boolean isSetAlgIdExt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTDocProtectImpl.ALGIDEXT$26) != null;
        }
    }
    
    @Override
    public void setAlgIdExt(final byte[] algIdExt) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDocProtectImpl.ALGIDEXT$26);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTDocProtectImpl.ALGIDEXT$26);
            }
            target.setByteArrayValue(algIdExt);
        }
    }
    
    @Override
    public void xsetAlgIdExt(final STLongHexNumber algIdExt) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STLongHexNumber target = null;
            target = (STLongHexNumber)this.get_store().find_attribute_user(CTDocProtectImpl.ALGIDEXT$26);
            if (target == null) {
                target = (STLongHexNumber)this.get_store().add_attribute_user(CTDocProtectImpl.ALGIDEXT$26);
            }
            target.set(algIdExt);
        }
    }
    
    @Override
    public void unsetAlgIdExt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTDocProtectImpl.ALGIDEXT$26);
        }
    }
    
    @Override
    public String getAlgIdExtSource() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDocProtectImpl.ALGIDEXTSOURCE$28);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STString xgetAlgIdExtSource() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STString target = null;
            target = (STString)this.get_store().find_attribute_user(CTDocProtectImpl.ALGIDEXTSOURCE$28);
            return target;
        }
    }
    
    @Override
    public boolean isSetAlgIdExtSource() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTDocProtectImpl.ALGIDEXTSOURCE$28) != null;
        }
    }
    
    @Override
    public void setAlgIdExtSource(final String algIdExtSource) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDocProtectImpl.ALGIDEXTSOURCE$28);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTDocProtectImpl.ALGIDEXTSOURCE$28);
            }
            target.setStringValue(algIdExtSource);
        }
    }
    
    @Override
    public void xsetAlgIdExtSource(final STString algIdExtSource) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STString target = null;
            target = (STString)this.get_store().find_attribute_user(CTDocProtectImpl.ALGIDEXTSOURCE$28);
            if (target == null) {
                target = (STString)this.get_store().add_attribute_user(CTDocProtectImpl.ALGIDEXTSOURCE$28);
            }
            target.set(algIdExtSource);
        }
    }
    
    @Override
    public void unsetAlgIdExtSource() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTDocProtectImpl.ALGIDEXTSOURCE$28);
        }
    }
    
    @Override
    public byte[] getCryptProviderTypeExt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDocProtectImpl.CRYPTPROVIDERTYPEEXT$30);
            if (target == null) {
                return null;
            }
            return target.getByteArrayValue();
        }
    }
    
    @Override
    public STLongHexNumber xgetCryptProviderTypeExt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STLongHexNumber target = null;
            target = (STLongHexNumber)this.get_store().find_attribute_user(CTDocProtectImpl.CRYPTPROVIDERTYPEEXT$30);
            return target;
        }
    }
    
    @Override
    public boolean isSetCryptProviderTypeExt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTDocProtectImpl.CRYPTPROVIDERTYPEEXT$30) != null;
        }
    }
    
    @Override
    public void setCryptProviderTypeExt(final byte[] cryptProviderTypeExt) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDocProtectImpl.CRYPTPROVIDERTYPEEXT$30);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTDocProtectImpl.CRYPTPROVIDERTYPEEXT$30);
            }
            target.setByteArrayValue(cryptProviderTypeExt);
        }
    }
    
    @Override
    public void xsetCryptProviderTypeExt(final STLongHexNumber cryptProviderTypeExt) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STLongHexNumber target = null;
            target = (STLongHexNumber)this.get_store().find_attribute_user(CTDocProtectImpl.CRYPTPROVIDERTYPEEXT$30);
            if (target == null) {
                target = (STLongHexNumber)this.get_store().add_attribute_user(CTDocProtectImpl.CRYPTPROVIDERTYPEEXT$30);
            }
            target.set(cryptProviderTypeExt);
        }
    }
    
    @Override
    public void unsetCryptProviderTypeExt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTDocProtectImpl.CRYPTPROVIDERTYPEEXT$30);
        }
    }
    
    @Override
    public String getCryptProviderTypeExtSource() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDocProtectImpl.CRYPTPROVIDERTYPEEXTSOURCE$32);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STString xgetCryptProviderTypeExtSource() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STString target = null;
            target = (STString)this.get_store().find_attribute_user(CTDocProtectImpl.CRYPTPROVIDERTYPEEXTSOURCE$32);
            return target;
        }
    }
    
    @Override
    public boolean isSetCryptProviderTypeExtSource() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTDocProtectImpl.CRYPTPROVIDERTYPEEXTSOURCE$32) != null;
        }
    }
    
    @Override
    public void setCryptProviderTypeExtSource(final String cryptProviderTypeExtSource) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDocProtectImpl.CRYPTPROVIDERTYPEEXTSOURCE$32);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTDocProtectImpl.CRYPTPROVIDERTYPEEXTSOURCE$32);
            }
            target.setStringValue(cryptProviderTypeExtSource);
        }
    }
    
    @Override
    public void xsetCryptProviderTypeExtSource(final STString cryptProviderTypeExtSource) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STString target = null;
            target = (STString)this.get_store().find_attribute_user(CTDocProtectImpl.CRYPTPROVIDERTYPEEXTSOURCE$32);
            if (target == null) {
                target = (STString)this.get_store().add_attribute_user(CTDocProtectImpl.CRYPTPROVIDERTYPEEXTSOURCE$32);
            }
            target.set(cryptProviderTypeExtSource);
        }
    }
    
    @Override
    public void unsetCryptProviderTypeExtSource() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTDocProtectImpl.CRYPTPROVIDERTYPEEXTSOURCE$32);
        }
    }
    
    @Override
    public byte[] getHash() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDocProtectImpl.HASH$34);
            if (target == null) {
                return null;
            }
            return target.getByteArrayValue();
        }
    }
    
    @Override
    public XmlBase64Binary xgetHash() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBase64Binary target = null;
            target = (XmlBase64Binary)this.get_store().find_attribute_user(CTDocProtectImpl.HASH$34);
            return target;
        }
    }
    
    @Override
    public boolean isSetHash() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTDocProtectImpl.HASH$34) != null;
        }
    }
    
    @Override
    public void setHash(final byte[] hash) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDocProtectImpl.HASH$34);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTDocProtectImpl.HASH$34);
            }
            target.setByteArrayValue(hash);
        }
    }
    
    @Override
    public void xsetHash(final XmlBase64Binary hash) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBase64Binary target = null;
            target = (XmlBase64Binary)this.get_store().find_attribute_user(CTDocProtectImpl.HASH$34);
            if (target == null) {
                target = (XmlBase64Binary)this.get_store().add_attribute_user(CTDocProtectImpl.HASH$34);
            }
            target.set(hash);
        }
    }
    
    @Override
    public void unsetHash() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTDocProtectImpl.HASH$34);
        }
    }
    
    @Override
    public byte[] getSalt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDocProtectImpl.SALT$36);
            if (target == null) {
                return null;
            }
            return target.getByteArrayValue();
        }
    }
    
    @Override
    public XmlBase64Binary xgetSalt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBase64Binary target = null;
            target = (XmlBase64Binary)this.get_store().find_attribute_user(CTDocProtectImpl.SALT$36);
            return target;
        }
    }
    
    @Override
    public boolean isSetSalt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTDocProtectImpl.SALT$36) != null;
        }
    }
    
    @Override
    public void setSalt(final byte[] salt) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDocProtectImpl.SALT$36);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTDocProtectImpl.SALT$36);
            }
            target.setByteArrayValue(salt);
        }
    }
    
    @Override
    public void xsetSalt(final XmlBase64Binary salt) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBase64Binary target = null;
            target = (XmlBase64Binary)this.get_store().find_attribute_user(CTDocProtectImpl.SALT$36);
            if (target == null) {
                target = (XmlBase64Binary)this.get_store().add_attribute_user(CTDocProtectImpl.SALT$36);
            }
            target.set(salt);
        }
    }
    
    @Override
    public void unsetSalt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTDocProtectImpl.SALT$36);
        }
    }
    
    static {
        EDIT$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "edit");
        FORMATTING$2 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "formatting");
        ENFORCEMENT$4 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "enforcement");
        ALGORITHMNAME$6 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "algorithmName");
        HASHVALUE$8 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "hashValue");
        SALTVALUE$10 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "saltValue");
        SPINCOUNT$12 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "spinCount");
        CRYPTPROVIDERTYPE$14 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "cryptProviderType");
        CRYPTALGORITHMCLASS$16 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "cryptAlgorithmClass");
        CRYPTALGORITHMTYPE$18 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "cryptAlgorithmType");
        CRYPTALGORITHMSID$20 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "cryptAlgorithmSid");
        CRYPTSPINCOUNT$22 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "cryptSpinCount");
        CRYPTPROVIDER$24 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "cryptProvider");
        ALGIDEXT$26 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "algIdExt");
        ALGIDEXTSOURCE$28 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "algIdExtSource");
        CRYPTPROVIDERTYPEEXT$30 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "cryptProviderTypeExt");
        CRYPTPROVIDERTYPEEXTSOURCE$32 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "cryptProviderTypeExtSource");
        HASH$34 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "hash");
        SALT$36 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "salt");
    }
}
