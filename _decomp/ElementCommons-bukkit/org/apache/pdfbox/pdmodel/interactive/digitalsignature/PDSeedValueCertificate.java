// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.digitalsignature;

import org.apache.pdfbox.pdmodel.common.COSArrayList;
import java.util.Iterator;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.cos.COSArray;
import java.util.List;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.common.COSObjectable;

public class PDSeedValueCertificate implements COSObjectable
{
    public static final int FLAG_SUBJECT = 1;
    public static final int FLAG_ISSUER = 2;
    public static final int FLAG_OID = 4;
    public static final int FLAG_SUBJECT_DN = 8;
    public static final int FLAG_KEY_USAGE = 32;
    public static final int FLAG_URL = 64;
    private final COSDictionary dictionary;
    
    public PDSeedValueCertificate() {
        (this.dictionary = new COSDictionary()).setItem(COSName.TYPE, COSName.SV_CERT);
        this.dictionary.setDirect(true);
    }
    
    public PDSeedValueCertificate(final COSDictionary dict) {
        (this.dictionary = dict).setDirect(true);
    }
    
    @Override
    public COSDictionary getCOSObject() {
        return this.dictionary;
    }
    
    public boolean isSubjectRequired() {
        return this.dictionary.getFlag(COSName.FF, 1);
    }
    
    public void setSubjectRequired(final boolean flag) {
        this.dictionary.setFlag(COSName.FF, 1, flag);
    }
    
    public boolean isIssuerRequired() {
        return this.dictionary.getFlag(COSName.FF, 2);
    }
    
    public void setIssuerRequired(final boolean flag) {
        this.dictionary.setFlag(COSName.FF, 2, flag);
    }
    
    public boolean isOIDRequired() {
        return this.dictionary.getFlag(COSName.FF, 4);
    }
    
    public void setOIDRequired(final boolean flag) {
        this.dictionary.setFlag(COSName.FF, 4, flag);
    }
    
    public boolean isSubjectDNRequired() {
        return this.dictionary.getFlag(COSName.FF, 8);
    }
    
    public void setSubjectDNRequired(final boolean flag) {
        this.dictionary.setFlag(COSName.FF, 8, flag);
    }
    
    public boolean isKeyUsageRequired() {
        return this.dictionary.getFlag(COSName.FF, 32);
    }
    
    public void setKeyUsageRequired(final boolean flag) {
        this.dictionary.setFlag(COSName.FF, 32, flag);
    }
    
    public boolean isURLRequired() {
        return this.dictionary.getFlag(COSName.FF, 64);
    }
    
    public void setURLRequired(final boolean flag) {
        this.dictionary.setFlag(COSName.FF, 64, flag);
    }
    
    public List<byte[]> getSubject() {
        final COSArray array = this.dictionary.getCOSArray(COSName.SUBJECT);
        return (array != null) ? getListOfByteArraysFromCOSArray(array) : null;
    }
    
    public void setSubject(final List<byte[]> subjects) {
        this.dictionary.setItem(COSName.SUBJECT, convertListOfByteArraysToCOSArray(subjects));
    }
    
    public void addSubject(final byte[] subject) {
        COSArray array = this.dictionary.getCOSArray(COSName.SUBJECT);
        if (array == null) {
            array = new COSArray();
        }
        array.add(new COSString(subject));
        this.dictionary.setItem(COSName.SUBJECT, array);
    }
    
    public void removeSubject(final byte[] subject) {
        final COSArray array = this.dictionary.getCOSArray(COSName.SUBJECT);
        if (array != null) {
            array.remove(new COSString(subject));
        }
    }
    
    public List<Map<String, String>> getSubjectDN() {
        final COSArray cosArray = this.dictionary.getCOSArray(COSName.SUBJECT_DN);
        if (cosArray != null) {
            final List<? extends COSBase> subjectDNList = cosArray.toList();
            final List<Map<String, String>> result = new LinkedList<Map<String, String>>();
            for (final COSBase subjectDNItem : subjectDNList) {
                if (subjectDNItem instanceof COSDictionary) {
                    final COSDictionary subjectDNItemDict = (COSDictionary)subjectDNItem;
                    final Map<String, String> subjectDNMap = new HashMap<String, String>();
                    for (final COSName key : subjectDNItemDict.keySet()) {
                        subjectDNMap.put(key.getName(), subjectDNItemDict.getString(key));
                    }
                    result.add(subjectDNMap);
                }
            }
            return result;
        }
        return null;
    }
    
    public void setSubjectDN(final List<Map<String, String>> subjectDN) {
        final List<COSDictionary> subjectDNDict = new LinkedList<COSDictionary>();
        for (final Map<String, String> subjectDNItem : subjectDN) {
            final COSDictionary dict = new COSDictionary();
            for (final Map.Entry<String, String> entry : subjectDNItem.entrySet()) {
                dict.setItem(entry.getKey(), new COSString(entry.getValue()));
            }
            subjectDNDict.add(dict);
        }
        this.dictionary.setItem(COSName.SUBJECT_DN, COSArrayList.converterToCOSArray(subjectDNDict));
    }
    
    public List<String> getKeyUsage() {
        final COSArray array = this.dictionary.getCOSArray(COSName.KEY_USAGE);
        if (array != null) {
            final List<String> keyUsageExtensions = new LinkedList<String>();
            for (final COSBase item : array) {
                if (item instanceof COSString) {
                    keyUsageExtensions.add(((COSString)item).getString());
                }
            }
            return keyUsageExtensions;
        }
        return null;
    }
    
    public void setKeyUsage(final List<String> keyUsageExtensions) {
        this.dictionary.setItem(COSName.KEY_USAGE, COSArrayList.converterToCOSArray(keyUsageExtensions));
    }
    
    public void addKeyUsage(final String keyUsageExtension) {
        final String allowedChars = "01X";
        for (int c = 0; c < keyUsageExtension.length(); ++c) {
            if (allowedChars.indexOf(keyUsageExtension.charAt(c)) == -1) {
                throw new IllegalArgumentException("characters can only be 0, 1, X");
            }
        }
        COSArray array = this.dictionary.getCOSArray(COSName.KEY_USAGE);
        if (array == null) {
            array = new COSArray();
        }
        array.add(new COSString(keyUsageExtension));
        this.dictionary.setItem(COSName.KEY_USAGE, array);
    }
    
    public void addKeyUsage(final char digitalSignature, final char nonRepudiation, final char keyEncipherment, final char dataEncipherment, final char keyAgreement, final char keyCertSign, final char cRLSign, final char encipherOnly, final char decipherOnly) {
        final String string = "" + digitalSignature + nonRepudiation + keyEncipherment + dataEncipherment + keyAgreement + keyCertSign + cRLSign + encipherOnly + decipherOnly;
        this.addKeyUsage(string);
    }
    
    public void removeKeyUsage(final String keyUsageExtension) {
        final COSArray array = this.dictionary.getCOSArray(COSName.KEY_USAGE);
        if (array != null) {
            array.remove(new COSString(keyUsageExtension));
        }
    }
    
    public List<byte[]> getIssuer() {
        final COSArray array = this.dictionary.getCOSArray(COSName.ISSUER);
        return (array != null) ? getListOfByteArraysFromCOSArray(array) : null;
    }
    
    public void setIssuer(final List<byte[]> issuers) {
        this.dictionary.setItem(COSName.ISSUER, convertListOfByteArraysToCOSArray(issuers));
    }
    
    public void addIssuer(final byte[] issuer) {
        COSArray array = this.dictionary.getCOSArray(COSName.ISSUER);
        if (array == null) {
            array = new COSArray();
        }
        array.add(new COSString(issuer));
        this.dictionary.setItem(COSName.ISSUER, array);
    }
    
    public void removeIssuer(final byte[] issuer) {
        final COSArray array = this.dictionary.getCOSArray(COSName.ISSUER);
        if (array != null) {
            array.remove(new COSString(issuer));
        }
    }
    
    public List<byte[]> getOID() {
        final COSArray array = this.dictionary.getCOSArray(COSName.OID);
        return (array != null) ? getListOfByteArraysFromCOSArray(array) : null;
    }
    
    public void setOID(final List<byte[]> oidByteStrings) {
        this.dictionary.setItem(COSName.OID, convertListOfByteArraysToCOSArray(oidByteStrings));
    }
    
    public void addOID(final byte[] oid) {
        COSArray array = this.dictionary.getCOSArray(COSName.OID);
        if (array == null) {
            array = new COSArray();
        }
        array.add(new COSString(oid));
        this.dictionary.setItem(COSName.OID, array);
    }
    
    public void removeOID(final byte[] oid) {
        final COSArray array = this.dictionary.getCOSArray(COSName.OID);
        if (array != null) {
            array.remove(new COSString(oid));
        }
    }
    
    public String getURL() {
        return this.dictionary.getString(COSName.URL);
    }
    
    public void setURL(final String url) {
        this.dictionary.setString(COSName.URL, url);
    }
    
    public String getURLType() {
        return this.dictionary.getNameAsString(COSName.URL_TYPE);
    }
    
    public void setURLType(final String urlType) {
        this.dictionary.setName(COSName.URL_TYPE, urlType);
    }
    
    private static List<byte[]> getListOfByteArraysFromCOSArray(final COSArray array) {
        final List<byte[]> result = new LinkedList<byte[]>();
        for (final COSBase item : array) {
            if (item instanceof COSString) {
                result.add(((COSString)item).getBytes());
            }
        }
        return result;
    }
    
    private static COSArray convertListOfByteArraysToCOSArray(final List<byte[]> strings) {
        final COSArray array = new COSArray();
        for (final byte[] string : strings) {
            array.add(new COSString(string));
        }
        return array;
    }
}
