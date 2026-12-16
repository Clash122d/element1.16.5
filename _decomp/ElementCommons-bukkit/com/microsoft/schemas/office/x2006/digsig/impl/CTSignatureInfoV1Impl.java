// 
// Decompiled by Procyon v0.6.0
// 

package com.microsoft.schemas.office.x2006.digsig.impl;

import org.apache.xmlbeans.XmlAnyURI;
import org.apache.xmlbeans.XmlString;
import com.microsoft.schemas.office.x2006.digsig.STSignatureType;
import org.apache.xmlbeans.XmlInt;
import com.microsoft.schemas.office.x2006.digsig.STSignatureProviderUrl;
import com.microsoft.schemas.office.x2006.digsig.STPositiveInteger;
import com.microsoft.schemas.office.x2006.digsig.STVersion;
import com.microsoft.schemas.office.x2006.digsig.STSignatureComments;
import org.apache.xmlbeans.XmlBase64Binary;
import com.microsoft.schemas.office.x2006.digsig.STSignatureText;
import org.apache.xmlbeans.XmlObject;
import com.microsoft.schemas.office.x2006.digsig.STUniqueIdentifierWithBraces;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import com.microsoft.schemas.office.x2006.digsig.CTSignatureInfoV1;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTSignatureInfoV1Impl extends XmlComplexContentImpl implements CTSignatureInfoV1
{
    private static final long serialVersionUID = 1L;
    private static final QName SETUPID$0;
    private static final QName SIGNATURETEXT$2;
    private static final QName SIGNATUREIMAGE$4;
    private static final QName SIGNATURECOMMENTS$6;
    private static final QName WINDOWSVERSION$8;
    private static final QName OFFICEVERSION$10;
    private static final QName APPLICATIONVERSION$12;
    private static final QName MONITORS$14;
    private static final QName HORIZONTALRESOLUTION$16;
    private static final QName VERTICALRESOLUTION$18;
    private static final QName COLORDEPTH$20;
    private static final QName SIGNATUREPROVIDERID$22;
    private static final QName SIGNATUREPROVIDERURL$24;
    private static final QName SIGNATUREPROVIDERDETAILS$26;
    private static final QName SIGNATURETYPE$28;
    private static final QName DELEGATESUGGESTEDSIGNER$30;
    private static final QName DELEGATESUGGESTEDSIGNER2$32;
    private static final QName DELEGATESUGGESTEDSIGNEREMAIL$34;
    private static final QName MANIFESTHASHALGORITHM$36;
    
    public CTSignatureInfoV1Impl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public String getSetupID() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTSignatureInfoV1Impl.SETUPID$0, 0);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STUniqueIdentifierWithBraces xgetSetupID() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STUniqueIdentifierWithBraces target = null;
            target = (STUniqueIdentifierWithBraces)this.get_store().find_element_user(CTSignatureInfoV1Impl.SETUPID$0, 0);
            return target;
        }
    }
    
    @Override
    public void setSetupID(final String setupID) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTSignatureInfoV1Impl.SETUPID$0, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTSignatureInfoV1Impl.SETUPID$0);
            }
            target.setStringValue(setupID);
        }
    }
    
    @Override
    public void xsetSetupID(final STUniqueIdentifierWithBraces setupID) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STUniqueIdentifierWithBraces target = null;
            target = (STUniqueIdentifierWithBraces)this.get_store().find_element_user(CTSignatureInfoV1Impl.SETUPID$0, 0);
            if (target == null) {
                target = (STUniqueIdentifierWithBraces)this.get_store().add_element_user(CTSignatureInfoV1Impl.SETUPID$0);
            }
            target.set(setupID);
        }
    }
    
    @Override
    public String getSignatureText() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTSignatureInfoV1Impl.SIGNATURETEXT$2, 0);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STSignatureText xgetSignatureText() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STSignatureText target = null;
            target = (STSignatureText)this.get_store().find_element_user(CTSignatureInfoV1Impl.SIGNATURETEXT$2, 0);
            return target;
        }
    }
    
    @Override
    public void setSignatureText(final String signatureText) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTSignatureInfoV1Impl.SIGNATURETEXT$2, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTSignatureInfoV1Impl.SIGNATURETEXT$2);
            }
            target.setStringValue(signatureText);
        }
    }
    
    @Override
    public void xsetSignatureText(final STSignatureText signatureText) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STSignatureText target = null;
            target = (STSignatureText)this.get_store().find_element_user(CTSignatureInfoV1Impl.SIGNATURETEXT$2, 0);
            if (target == null) {
                target = (STSignatureText)this.get_store().add_element_user(CTSignatureInfoV1Impl.SIGNATURETEXT$2);
            }
            target.set((XmlObject)signatureText);
        }
    }
    
    @Override
    public byte[] getSignatureImage() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTSignatureInfoV1Impl.SIGNATUREIMAGE$4, 0);
            if (target == null) {
                return null;
            }
            return target.getByteArrayValue();
        }
    }
    
    @Override
    public XmlBase64Binary xgetSignatureImage() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBase64Binary target = null;
            target = (XmlBase64Binary)this.get_store().find_element_user(CTSignatureInfoV1Impl.SIGNATUREIMAGE$4, 0);
            return target;
        }
    }
    
    @Override
    public void setSignatureImage(final byte[] signatureImage) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTSignatureInfoV1Impl.SIGNATUREIMAGE$4, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTSignatureInfoV1Impl.SIGNATUREIMAGE$4);
            }
            target.setByteArrayValue(signatureImage);
        }
    }
    
    @Override
    public void xsetSignatureImage(final XmlBase64Binary signatureImage) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBase64Binary target = null;
            target = (XmlBase64Binary)this.get_store().find_element_user(CTSignatureInfoV1Impl.SIGNATUREIMAGE$4, 0);
            if (target == null) {
                target = (XmlBase64Binary)this.get_store().add_element_user(CTSignatureInfoV1Impl.SIGNATUREIMAGE$4);
            }
            target.set(signatureImage);
        }
    }
    
    @Override
    public String getSignatureComments() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTSignatureInfoV1Impl.SIGNATURECOMMENTS$6, 0);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STSignatureComments xgetSignatureComments() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STSignatureComments target = null;
            target = (STSignatureComments)this.get_store().find_element_user(CTSignatureInfoV1Impl.SIGNATURECOMMENTS$6, 0);
            return target;
        }
    }
    
    @Override
    public void setSignatureComments(final String signatureComments) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTSignatureInfoV1Impl.SIGNATURECOMMENTS$6, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTSignatureInfoV1Impl.SIGNATURECOMMENTS$6);
            }
            target.setStringValue(signatureComments);
        }
    }
    
    @Override
    public void xsetSignatureComments(final STSignatureComments signatureComments) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STSignatureComments target = null;
            target = (STSignatureComments)this.get_store().find_element_user(CTSignatureInfoV1Impl.SIGNATURECOMMENTS$6, 0);
            if (target == null) {
                target = (STSignatureComments)this.get_store().add_element_user(CTSignatureInfoV1Impl.SIGNATURECOMMENTS$6);
            }
            target.set(signatureComments);
        }
    }
    
    @Override
    public String getWindowsVersion() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTSignatureInfoV1Impl.WINDOWSVERSION$8, 0);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STVersion xgetWindowsVersion() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STVersion target = null;
            target = (STVersion)this.get_store().find_element_user(CTSignatureInfoV1Impl.WINDOWSVERSION$8, 0);
            return target;
        }
    }
    
    @Override
    public void setWindowsVersion(final String windowsVersion) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTSignatureInfoV1Impl.WINDOWSVERSION$8, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTSignatureInfoV1Impl.WINDOWSVERSION$8);
            }
            target.setStringValue(windowsVersion);
        }
    }
    
    @Override
    public void xsetWindowsVersion(final STVersion windowsVersion) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STVersion target = null;
            target = (STVersion)this.get_store().find_element_user(CTSignatureInfoV1Impl.WINDOWSVERSION$8, 0);
            if (target == null) {
                target = (STVersion)this.get_store().add_element_user(CTSignatureInfoV1Impl.WINDOWSVERSION$8);
            }
            target.set((XmlObject)windowsVersion);
        }
    }
    
    @Override
    public String getOfficeVersion() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTSignatureInfoV1Impl.OFFICEVERSION$10, 0);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STVersion xgetOfficeVersion() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STVersion target = null;
            target = (STVersion)this.get_store().find_element_user(CTSignatureInfoV1Impl.OFFICEVERSION$10, 0);
            return target;
        }
    }
    
    @Override
    public void setOfficeVersion(final String officeVersion) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTSignatureInfoV1Impl.OFFICEVERSION$10, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTSignatureInfoV1Impl.OFFICEVERSION$10);
            }
            target.setStringValue(officeVersion);
        }
    }
    
    @Override
    public void xsetOfficeVersion(final STVersion officeVersion) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STVersion target = null;
            target = (STVersion)this.get_store().find_element_user(CTSignatureInfoV1Impl.OFFICEVERSION$10, 0);
            if (target == null) {
                target = (STVersion)this.get_store().add_element_user(CTSignatureInfoV1Impl.OFFICEVERSION$10);
            }
            target.set((XmlObject)officeVersion);
        }
    }
    
    @Override
    public String getApplicationVersion() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTSignatureInfoV1Impl.APPLICATIONVERSION$12, 0);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STVersion xgetApplicationVersion() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STVersion target = null;
            target = (STVersion)this.get_store().find_element_user(CTSignatureInfoV1Impl.APPLICATIONVERSION$12, 0);
            return target;
        }
    }
    
    @Override
    public void setApplicationVersion(final String applicationVersion) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTSignatureInfoV1Impl.APPLICATIONVERSION$12, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTSignatureInfoV1Impl.APPLICATIONVERSION$12);
            }
            target.setStringValue(applicationVersion);
        }
    }
    
    @Override
    public void xsetApplicationVersion(final STVersion applicationVersion) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STVersion target = null;
            target = (STVersion)this.get_store().find_element_user(CTSignatureInfoV1Impl.APPLICATIONVERSION$12, 0);
            if (target == null) {
                target = (STVersion)this.get_store().add_element_user(CTSignatureInfoV1Impl.APPLICATIONVERSION$12);
            }
            target.set((XmlObject)applicationVersion);
        }
    }
    
    @Override
    public int getMonitors() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTSignatureInfoV1Impl.MONITORS$14, 0);
            if (target == null) {
                return 0;
            }
            return target.getIntValue();
        }
    }
    
    @Override
    public STPositiveInteger xgetMonitors() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPositiveInteger target = null;
            target = (STPositiveInteger)this.get_store().find_element_user(CTSignatureInfoV1Impl.MONITORS$14, 0);
            return target;
        }
    }
    
    @Override
    public void setMonitors(final int monitors) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTSignatureInfoV1Impl.MONITORS$14, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTSignatureInfoV1Impl.MONITORS$14);
            }
            target.setIntValue(monitors);
        }
    }
    
    @Override
    public void xsetMonitors(final STPositiveInteger monitors) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPositiveInteger target = null;
            target = (STPositiveInteger)this.get_store().find_element_user(CTSignatureInfoV1Impl.MONITORS$14, 0);
            if (target == null) {
                target = (STPositiveInteger)this.get_store().add_element_user(CTSignatureInfoV1Impl.MONITORS$14);
            }
            target.set((XmlObject)monitors);
        }
    }
    
    @Override
    public int getHorizontalResolution() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTSignatureInfoV1Impl.HORIZONTALRESOLUTION$16, 0);
            if (target == null) {
                return 0;
            }
            return target.getIntValue();
        }
    }
    
    @Override
    public STPositiveInteger xgetHorizontalResolution() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPositiveInteger target = null;
            target = (STPositiveInteger)this.get_store().find_element_user(CTSignatureInfoV1Impl.HORIZONTALRESOLUTION$16, 0);
            return target;
        }
    }
    
    @Override
    public void setHorizontalResolution(final int horizontalResolution) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTSignatureInfoV1Impl.HORIZONTALRESOLUTION$16, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTSignatureInfoV1Impl.HORIZONTALRESOLUTION$16);
            }
            target.setIntValue(horizontalResolution);
        }
    }
    
    @Override
    public void xsetHorizontalResolution(final STPositiveInteger horizontalResolution) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPositiveInteger target = null;
            target = (STPositiveInteger)this.get_store().find_element_user(CTSignatureInfoV1Impl.HORIZONTALRESOLUTION$16, 0);
            if (target == null) {
                target = (STPositiveInteger)this.get_store().add_element_user(CTSignatureInfoV1Impl.HORIZONTALRESOLUTION$16);
            }
            target.set((XmlObject)horizontalResolution);
        }
    }
    
    @Override
    public int getVerticalResolution() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTSignatureInfoV1Impl.VERTICALRESOLUTION$18, 0);
            if (target == null) {
                return 0;
            }
            return target.getIntValue();
        }
    }
    
    @Override
    public STPositiveInteger xgetVerticalResolution() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPositiveInteger target = null;
            target = (STPositiveInteger)this.get_store().find_element_user(CTSignatureInfoV1Impl.VERTICALRESOLUTION$18, 0);
            return target;
        }
    }
    
    @Override
    public void setVerticalResolution(final int verticalResolution) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTSignatureInfoV1Impl.VERTICALRESOLUTION$18, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTSignatureInfoV1Impl.VERTICALRESOLUTION$18);
            }
            target.setIntValue(verticalResolution);
        }
    }
    
    @Override
    public void xsetVerticalResolution(final STPositiveInteger verticalResolution) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPositiveInteger target = null;
            target = (STPositiveInteger)this.get_store().find_element_user(CTSignatureInfoV1Impl.VERTICALRESOLUTION$18, 0);
            if (target == null) {
                target = (STPositiveInteger)this.get_store().add_element_user(CTSignatureInfoV1Impl.VERTICALRESOLUTION$18);
            }
            target.set((XmlObject)verticalResolution);
        }
    }
    
    @Override
    public int getColorDepth() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTSignatureInfoV1Impl.COLORDEPTH$20, 0);
            if (target == null) {
                return 0;
            }
            return target.getIntValue();
        }
    }
    
    @Override
    public STPositiveInteger xgetColorDepth() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPositiveInteger target = null;
            target = (STPositiveInteger)this.get_store().find_element_user(CTSignatureInfoV1Impl.COLORDEPTH$20, 0);
            return target;
        }
    }
    
    @Override
    public void setColorDepth(final int colorDepth) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTSignatureInfoV1Impl.COLORDEPTH$20, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTSignatureInfoV1Impl.COLORDEPTH$20);
            }
            target.setIntValue(colorDepth);
        }
    }
    
    @Override
    public void xsetColorDepth(final STPositiveInteger colorDepth) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPositiveInteger target = null;
            target = (STPositiveInteger)this.get_store().find_element_user(CTSignatureInfoV1Impl.COLORDEPTH$20, 0);
            if (target == null) {
                target = (STPositiveInteger)this.get_store().add_element_user(CTSignatureInfoV1Impl.COLORDEPTH$20);
            }
            target.set((XmlObject)colorDepth);
        }
    }
    
    @Override
    public String getSignatureProviderId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTSignatureInfoV1Impl.SIGNATUREPROVIDERID$22, 0);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STUniqueIdentifierWithBraces xgetSignatureProviderId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STUniqueIdentifierWithBraces target = null;
            target = (STUniqueIdentifierWithBraces)this.get_store().find_element_user(CTSignatureInfoV1Impl.SIGNATUREPROVIDERID$22, 0);
            return target;
        }
    }
    
    @Override
    public void setSignatureProviderId(final String signatureProviderId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTSignatureInfoV1Impl.SIGNATUREPROVIDERID$22, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTSignatureInfoV1Impl.SIGNATUREPROVIDERID$22);
            }
            target.setStringValue(signatureProviderId);
        }
    }
    
    @Override
    public void xsetSignatureProviderId(final STUniqueIdentifierWithBraces signatureProviderId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STUniqueIdentifierWithBraces target = null;
            target = (STUniqueIdentifierWithBraces)this.get_store().find_element_user(CTSignatureInfoV1Impl.SIGNATUREPROVIDERID$22, 0);
            if (target == null) {
                target = (STUniqueIdentifierWithBraces)this.get_store().add_element_user(CTSignatureInfoV1Impl.SIGNATUREPROVIDERID$22);
            }
            target.set(signatureProviderId);
        }
    }
    
    @Override
    public String getSignatureProviderUrl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTSignatureInfoV1Impl.SIGNATUREPROVIDERURL$24, 0);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STSignatureProviderUrl xgetSignatureProviderUrl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STSignatureProviderUrl target = null;
            target = (STSignatureProviderUrl)this.get_store().find_element_user(CTSignatureInfoV1Impl.SIGNATUREPROVIDERURL$24, 0);
            return target;
        }
    }
    
    @Override
    public void setSignatureProviderUrl(final String signatureProviderUrl) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTSignatureInfoV1Impl.SIGNATUREPROVIDERURL$24, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTSignatureInfoV1Impl.SIGNATUREPROVIDERURL$24);
            }
            target.setStringValue(signatureProviderUrl);
        }
    }
    
    @Override
    public void xsetSignatureProviderUrl(final STSignatureProviderUrl signatureProviderUrl) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STSignatureProviderUrl target = null;
            target = (STSignatureProviderUrl)this.get_store().find_element_user(CTSignatureInfoV1Impl.SIGNATUREPROVIDERURL$24, 0);
            if (target == null) {
                target = (STSignatureProviderUrl)this.get_store().add_element_user(CTSignatureInfoV1Impl.SIGNATUREPROVIDERURL$24);
            }
            target.set((XmlObject)signatureProviderUrl);
        }
    }
    
    @Override
    public int getSignatureProviderDetails() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTSignatureInfoV1Impl.SIGNATUREPROVIDERDETAILS$26, 0);
            if (target == null) {
                return 0;
            }
            return target.getIntValue();
        }
    }
    
    @Override
    public XmlInt xgetSignatureProviderDetails() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInt target = null;
            target = (XmlInt)this.get_store().find_element_user(CTSignatureInfoV1Impl.SIGNATUREPROVIDERDETAILS$26, 0);
            return target;
        }
    }
    
    @Override
    public void setSignatureProviderDetails(final int signatureProviderDetails) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTSignatureInfoV1Impl.SIGNATUREPROVIDERDETAILS$26, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTSignatureInfoV1Impl.SIGNATUREPROVIDERDETAILS$26);
            }
            target.setIntValue(signatureProviderDetails);
        }
    }
    
    @Override
    public void xsetSignatureProviderDetails(final XmlInt signatureProviderDetails) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInt target = null;
            target = (XmlInt)this.get_store().find_element_user(CTSignatureInfoV1Impl.SIGNATUREPROVIDERDETAILS$26, 0);
            if (target == null) {
                target = (XmlInt)this.get_store().add_element_user(CTSignatureInfoV1Impl.SIGNATUREPROVIDERDETAILS$26);
            }
            target.set(signatureProviderDetails);
        }
    }
    
    @Override
    public int getSignatureType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTSignatureInfoV1Impl.SIGNATURETYPE$28, 0);
            if (target == null) {
                return 0;
            }
            return target.getIntValue();
        }
    }
    
    @Override
    public STSignatureType xgetSignatureType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STSignatureType target = null;
            target = (STSignatureType)this.get_store().find_element_user(CTSignatureInfoV1Impl.SIGNATURETYPE$28, 0);
            return target;
        }
    }
    
    @Override
    public void setSignatureType(final int signatureType) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTSignatureInfoV1Impl.SIGNATURETYPE$28, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTSignatureInfoV1Impl.SIGNATURETYPE$28);
            }
            target.setIntValue(signatureType);
        }
    }
    
    @Override
    public void xsetSignatureType(final STSignatureType signatureType) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STSignatureType target = null;
            target = (STSignatureType)this.get_store().find_element_user(CTSignatureInfoV1Impl.SIGNATURETYPE$28, 0);
            if (target == null) {
                target = (STSignatureType)this.get_store().add_element_user(CTSignatureInfoV1Impl.SIGNATURETYPE$28);
            }
            target.set(signatureType);
        }
    }
    
    @Override
    public String getDelegateSuggestedSigner() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTSignatureInfoV1Impl.DELEGATESUGGESTEDSIGNER$30, 0);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetDelegateSuggestedSigner() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_element_user(CTSignatureInfoV1Impl.DELEGATESUGGESTEDSIGNER$30, 0);
            return target;
        }
    }
    
    @Override
    public boolean isSetDelegateSuggestedSigner() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSignatureInfoV1Impl.DELEGATESUGGESTEDSIGNER$30) != 0;
        }
    }
    
    @Override
    public void setDelegateSuggestedSigner(final String delegateSuggestedSigner) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTSignatureInfoV1Impl.DELEGATESUGGESTEDSIGNER$30, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTSignatureInfoV1Impl.DELEGATESUGGESTEDSIGNER$30);
            }
            target.setStringValue(delegateSuggestedSigner);
        }
    }
    
    @Override
    public void xsetDelegateSuggestedSigner(final XmlString delegateSuggestedSigner) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_element_user(CTSignatureInfoV1Impl.DELEGATESUGGESTEDSIGNER$30, 0);
            if (target == null) {
                target = (XmlString)this.get_store().add_element_user(CTSignatureInfoV1Impl.DELEGATESUGGESTEDSIGNER$30);
            }
            target.set(delegateSuggestedSigner);
        }
    }
    
    @Override
    public void unsetDelegateSuggestedSigner() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSignatureInfoV1Impl.DELEGATESUGGESTEDSIGNER$30, 0);
        }
    }
    
    @Override
    public String getDelegateSuggestedSigner2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTSignatureInfoV1Impl.DELEGATESUGGESTEDSIGNER2$32, 0);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetDelegateSuggestedSigner2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_element_user(CTSignatureInfoV1Impl.DELEGATESUGGESTEDSIGNER2$32, 0);
            return target;
        }
    }
    
    @Override
    public boolean isSetDelegateSuggestedSigner2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSignatureInfoV1Impl.DELEGATESUGGESTEDSIGNER2$32) != 0;
        }
    }
    
    @Override
    public void setDelegateSuggestedSigner2(final String delegateSuggestedSigner2) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTSignatureInfoV1Impl.DELEGATESUGGESTEDSIGNER2$32, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTSignatureInfoV1Impl.DELEGATESUGGESTEDSIGNER2$32);
            }
            target.setStringValue(delegateSuggestedSigner2);
        }
    }
    
    @Override
    public void xsetDelegateSuggestedSigner2(final XmlString delegateSuggestedSigner2) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_element_user(CTSignatureInfoV1Impl.DELEGATESUGGESTEDSIGNER2$32, 0);
            if (target == null) {
                target = (XmlString)this.get_store().add_element_user(CTSignatureInfoV1Impl.DELEGATESUGGESTEDSIGNER2$32);
            }
            target.set(delegateSuggestedSigner2);
        }
    }
    
    @Override
    public void unsetDelegateSuggestedSigner2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSignatureInfoV1Impl.DELEGATESUGGESTEDSIGNER2$32, 0);
        }
    }
    
    @Override
    public String getDelegateSuggestedSignerEmail() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTSignatureInfoV1Impl.DELEGATESUGGESTEDSIGNEREMAIL$34, 0);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetDelegateSuggestedSignerEmail() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_element_user(CTSignatureInfoV1Impl.DELEGATESUGGESTEDSIGNEREMAIL$34, 0);
            return target;
        }
    }
    
    @Override
    public boolean isSetDelegateSuggestedSignerEmail() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSignatureInfoV1Impl.DELEGATESUGGESTEDSIGNEREMAIL$34) != 0;
        }
    }
    
    @Override
    public void setDelegateSuggestedSignerEmail(final String delegateSuggestedSignerEmail) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTSignatureInfoV1Impl.DELEGATESUGGESTEDSIGNEREMAIL$34, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTSignatureInfoV1Impl.DELEGATESUGGESTEDSIGNEREMAIL$34);
            }
            target.setStringValue(delegateSuggestedSignerEmail);
        }
    }
    
    @Override
    public void xsetDelegateSuggestedSignerEmail(final XmlString delegateSuggestedSignerEmail) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_element_user(CTSignatureInfoV1Impl.DELEGATESUGGESTEDSIGNEREMAIL$34, 0);
            if (target == null) {
                target = (XmlString)this.get_store().add_element_user(CTSignatureInfoV1Impl.DELEGATESUGGESTEDSIGNEREMAIL$34);
            }
            target.set(delegateSuggestedSignerEmail);
        }
    }
    
    @Override
    public void unsetDelegateSuggestedSignerEmail() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSignatureInfoV1Impl.DELEGATESUGGESTEDSIGNEREMAIL$34, 0);
        }
    }
    
    @Override
    public String getManifestHashAlgorithm() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTSignatureInfoV1Impl.MANIFESTHASHALGORITHM$36, 0);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlAnyURI xgetManifestHashAlgorithm() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlAnyURI target = null;
            target = (XmlAnyURI)this.get_store().find_element_user(CTSignatureInfoV1Impl.MANIFESTHASHALGORITHM$36, 0);
            return target;
        }
    }
    
    @Override
    public boolean isSetManifestHashAlgorithm() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSignatureInfoV1Impl.MANIFESTHASHALGORITHM$36) != 0;
        }
    }
    
    @Override
    public void setManifestHashAlgorithm(final String manifestHashAlgorithm) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTSignatureInfoV1Impl.MANIFESTHASHALGORITHM$36, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTSignatureInfoV1Impl.MANIFESTHASHALGORITHM$36);
            }
            target.setStringValue(manifestHashAlgorithm);
        }
    }
    
    @Override
    public void xsetManifestHashAlgorithm(final XmlAnyURI manifestHashAlgorithm) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlAnyURI target = null;
            target = (XmlAnyURI)this.get_store().find_element_user(CTSignatureInfoV1Impl.MANIFESTHASHALGORITHM$36, 0);
            if (target == null) {
                target = (XmlAnyURI)this.get_store().add_element_user(CTSignatureInfoV1Impl.MANIFESTHASHALGORITHM$36);
            }
            target.set(manifestHashAlgorithm);
        }
    }
    
    @Override
    public void unsetManifestHashAlgorithm() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSignatureInfoV1Impl.MANIFESTHASHALGORITHM$36, 0);
        }
    }
    
    static {
        SETUPID$0 = new QName("http://schemas.microsoft.com/office/2006/digsig", "SetupID");
        SIGNATURETEXT$2 = new QName("http://schemas.microsoft.com/office/2006/digsig", "SignatureText");
        SIGNATUREIMAGE$4 = new QName("http://schemas.microsoft.com/office/2006/digsig", "SignatureImage");
        SIGNATURECOMMENTS$6 = new QName("http://schemas.microsoft.com/office/2006/digsig", "SignatureComments");
        WINDOWSVERSION$8 = new QName("http://schemas.microsoft.com/office/2006/digsig", "WindowsVersion");
        OFFICEVERSION$10 = new QName("http://schemas.microsoft.com/office/2006/digsig", "OfficeVersion");
        APPLICATIONVERSION$12 = new QName("http://schemas.microsoft.com/office/2006/digsig", "ApplicationVersion");
        MONITORS$14 = new QName("http://schemas.microsoft.com/office/2006/digsig", "Monitors");
        HORIZONTALRESOLUTION$16 = new QName("http://schemas.microsoft.com/office/2006/digsig", "HorizontalResolution");
        VERTICALRESOLUTION$18 = new QName("http://schemas.microsoft.com/office/2006/digsig", "VerticalResolution");
        COLORDEPTH$20 = new QName("http://schemas.microsoft.com/office/2006/digsig", "ColorDepth");
        SIGNATUREPROVIDERID$22 = new QName("http://schemas.microsoft.com/office/2006/digsig", "SignatureProviderId");
        SIGNATUREPROVIDERURL$24 = new QName("http://schemas.microsoft.com/office/2006/digsig", "SignatureProviderUrl");
        SIGNATUREPROVIDERDETAILS$26 = new QName("http://schemas.microsoft.com/office/2006/digsig", "SignatureProviderDetails");
        SIGNATURETYPE$28 = new QName("http://schemas.microsoft.com/office/2006/digsig", "SignatureType");
        DELEGATESUGGESTEDSIGNER$30 = new QName("http://schemas.microsoft.com/office/2006/digsig", "DelegateSuggestedSigner");
        DELEGATESUGGESTEDSIGNER2$32 = new QName("http://schemas.microsoft.com/office/2006/digsig", "DelegateSuggestedSigner2");
        DELEGATESUGGESTEDSIGNEREMAIL$34 = new QName("http://schemas.microsoft.com/office/2006/digsig", "DelegateSuggestedSignerEmail");
        MANIFESTHASHALGORITHM$36 = new QName("http://schemas.microsoft.com/office/2006/digsig", "ManifestHashAlgorithm");
    }
}
