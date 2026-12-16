// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.digitalsignature;

import java.util.Iterator;
import org.apache.pdfbox.pdmodel.common.COSArrayList;
import java.util.ArrayList;
import org.apache.pdfbox.cos.COSArray;
import java.util.List;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.common.COSObjectable;

public class PDSeedValue implements COSObjectable
{
    public static final int FLAG_FILTER = 1;
    public static final int FLAG_SUBFILTER = 2;
    public static final int FLAG_V = 4;
    public static final int FLAG_REASON = 8;
    public static final int FLAG_LEGAL_ATTESTATION = 16;
    public static final int FLAG_ADD_REV_INFO = 32;
    public static final int FLAG_DIGEST_METHOD = 64;
    private final COSDictionary dictionary;
    
    public PDSeedValue() {
        (this.dictionary = new COSDictionary()).setItem(COSName.TYPE, COSName.SV);
        this.dictionary.setDirect(true);
    }
    
    public PDSeedValue(final COSDictionary dict) {
        (this.dictionary = dict).setDirect(true);
    }
    
    @Override
    public COSDictionary getCOSObject() {
        return this.dictionary;
    }
    
    public boolean isFilterRequired() {
        return this.getCOSObject().getFlag(COSName.FF, 1);
    }
    
    public void setFilterRequired(final boolean flag) {
        this.getCOSObject().setFlag(COSName.FF, 1, flag);
    }
    
    public boolean isSubFilterRequired() {
        return this.getCOSObject().getFlag(COSName.FF, 2);
    }
    
    public void setSubFilterRequired(final boolean flag) {
        this.getCOSObject().setFlag(COSName.FF, 2, flag);
    }
    
    public boolean isDigestMethodRequired() {
        return this.getCOSObject().getFlag(COSName.FF, 64);
    }
    
    public void setDigestMethodRequired(final boolean flag) {
        this.getCOSObject().setFlag(COSName.FF, 64, flag);
    }
    
    public boolean isVRequired() {
        return this.getCOSObject().getFlag(COSName.FF, 4);
    }
    
    public void setVRequired(final boolean flag) {
        this.getCOSObject().setFlag(COSName.FF, 4, flag);
    }
    
    public boolean isReasonRequired() {
        return this.getCOSObject().getFlag(COSName.FF, 8);
    }
    
    public void setReasonRequired(final boolean flag) {
        this.getCOSObject().setFlag(COSName.FF, 8, flag);
    }
    
    public boolean isLegalAttestationRequired() {
        return this.getCOSObject().getFlag(COSName.FF, 16);
    }
    
    public void setLegalAttestationRequired(final boolean flag) {
        this.getCOSObject().setFlag(COSName.FF, 16, flag);
    }
    
    public boolean isAddRevInfoRequired() {
        return this.getCOSObject().getFlag(COSName.FF, 32);
    }
    
    public void setAddRevInfoRequired(final boolean flag) {
        this.getCOSObject().setFlag(COSName.FF, 32, flag);
    }
    
    public String getFilter() {
        return this.dictionary.getNameAsString(COSName.FILTER);
    }
    
    public void setFilter(final COSName filter) {
        this.dictionary.setItem(COSName.FILTER, filter);
    }
    
    public List<String> getSubFilter() {
        List<String> retval = null;
        final COSArray fields = (COSArray)this.dictionary.getDictionaryObject(COSName.SUB_FILTER);
        if (fields != null) {
            final List<String> actuals = new ArrayList<String>();
            for (int i = 0; i < fields.size(); ++i) {
                final String element = fields.getName(i);
                if (element != null) {
                    actuals.add(element);
                }
            }
            retval = new COSArrayList<String>(actuals, fields);
        }
        return retval;
    }
    
    public void setSubFilter(final List<COSName> subfilter) {
        this.dictionary.setItem(COSName.SUB_FILTER, COSArrayList.converterToCOSArray(subfilter));
    }
    
    public List<String> getDigestMethod() {
        List<String> retval = null;
        final COSArray fields = (COSArray)this.dictionary.getDictionaryObject(COSName.DIGEST_METHOD);
        if (fields != null) {
            final List<String> actuals = new ArrayList<String>();
            for (int i = 0; i < fields.size(); ++i) {
                final String element = fields.getName(i);
                if (element != null) {
                    actuals.add(element);
                }
            }
            retval = new COSArrayList<String>(actuals, fields);
        }
        return retval;
    }
    
    public void setDigestMethod(final List<COSName> digestMethod) {
        for (final COSName cosName : digestMethod) {
            if (!cosName.equals(COSName.DIGEST_SHA1) && !cosName.equals(COSName.DIGEST_SHA256) && !cosName.equals(COSName.DIGEST_SHA384) && !cosName.equals(COSName.DIGEST_SHA512) && !cosName.equals(COSName.DIGEST_RIPEMD160)) {
                throw new IllegalArgumentException("Specified digest " + cosName.getName() + " isn't allowed.");
            }
        }
        this.dictionary.setItem(COSName.DIGEST_METHOD, COSArrayList.converterToCOSArray(digestMethod));
    }
    
    public float getV() {
        return this.dictionary.getFloat(COSName.V);
    }
    
    public void setV(final float minimumRequiredCapability) {
        this.dictionary.setFloat(COSName.V, minimumRequiredCapability);
    }
    
    public List<String> getReasons() {
        List<String> retval = null;
        final COSArray fields = (COSArray)this.dictionary.getDictionaryObject(COSName.REASONS);
        if (fields != null) {
            final List<String> actuals = new ArrayList<String>();
            for (int i = 0; i < fields.size(); ++i) {
                final String element = fields.getString(i);
                if (element != null) {
                    actuals.add(element);
                }
            }
            retval = new COSArrayList<String>(actuals, fields);
        }
        return retval;
    }
    
    @Deprecated
    public void setReasonsd(final List<String> reasons) {
        this.setReasons(reasons);
    }
    
    public void setReasons(final List<String> reasons) {
        this.dictionary.setItem(COSName.REASONS, COSArrayList.converterToCOSArray(reasons));
    }
    
    public PDSeedValueMDP getMDP() {
        final COSDictionary dict = this.dictionary.getCOSDictionary(COSName.MDP);
        PDSeedValueMDP mdp = null;
        if (dict != null) {
            mdp = new PDSeedValueMDP(dict);
        }
        return mdp;
    }
    
    public void setMPD(final PDSeedValueMDP mdp) {
        if (mdp != null) {
            this.dictionary.setItem(COSName.MDP, mdp.getCOSObject());
        }
    }
    
    public PDSeedValueCertificate getSeedValueCertificate() {
        final COSBase base = this.dictionary.getDictionaryObject(COSName.CERT);
        PDSeedValueCertificate certificate = null;
        if (base instanceof COSDictionary) {
            final COSDictionary dict = (COSDictionary)base;
            certificate = new PDSeedValueCertificate(dict);
        }
        return certificate;
    }
    
    public void setSeedValueCertificate(final PDSeedValueCertificate certificate) {
        this.dictionary.setItem(COSName.CERT, certificate);
    }
    
    public PDSeedValueTimeStamp getTimeStamp() {
        final COSDictionary dict = this.dictionary.getCOSDictionary(COSName.TIME_STAMP);
        PDSeedValueTimeStamp timestamp = null;
        if (dict != null) {
            timestamp = new PDSeedValueTimeStamp(dict);
        }
        return timestamp;
    }
    
    public void setTimeStamp(final PDSeedValueTimeStamp timestamp) {
        if (timestamp != null) {
            this.dictionary.setItem(COSName.TIME_STAMP, timestamp.getCOSObject());
        }
    }
    
    public List<String> getLegalAttestation() {
        List<String> retval = null;
        final COSArray fields = (COSArray)this.dictionary.getDictionaryObject(COSName.LEGAL_ATTESTATION);
        if (fields != null) {
            final List<String> actuals = new ArrayList<String>();
            for (int i = 0; i < fields.size(); ++i) {
                final String element = fields.getString(i);
                if (element != null) {
                    actuals.add(element);
                }
            }
            retval = new COSArrayList<String>(actuals, fields);
        }
        return retval;
    }
    
    public void setLegalAttestation(final List<String> legalAttestation) {
        this.dictionary.setItem(COSName.LEGAL_ATTESTATION, COSArrayList.converterToCOSArray(legalAttestation));
    }
}
