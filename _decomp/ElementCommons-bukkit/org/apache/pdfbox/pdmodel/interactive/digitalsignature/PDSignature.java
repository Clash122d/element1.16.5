// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.digitalsignature;

import java.io.ByteArrayOutputStream;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSArray;
import java.util.Calendar;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.common.COSObjectable;

public class PDSignature implements COSObjectable
{
    private final COSDictionary dictionary;
    public static final COSName FILTER_ADOBE_PPKLITE;
    public static final COSName FILTER_ENTRUST_PPKEF;
    public static final COSName FILTER_CICI_SIGNIT;
    public static final COSName FILTER_VERISIGN_PPKVS;
    public static final COSName SUBFILTER_ADBE_X509_RSA_SHA1;
    public static final COSName SUBFILTER_ADBE_PKCS7_DETACHED;
    public static final COSName SUBFILTER_ETSI_CADES_DETACHED;
    public static final COSName SUBFILTER_ADBE_PKCS7_SHA1;
    
    public PDSignature() {
        (this.dictionary = new COSDictionary()).setItem(COSName.TYPE, COSName.SIG);
    }
    
    public PDSignature(final COSDictionary dict) {
        this.dictionary = dict;
    }
    
    @Override
    public COSDictionary getCOSObject() {
        return this.dictionary;
    }
    
    public void setType(final COSName type) {
        this.dictionary.setItem(COSName.TYPE, type);
    }
    
    public void setFilter(final COSName filter) {
        this.dictionary.setItem(COSName.FILTER, filter);
    }
    
    public void setSubFilter(final COSName subfilter) {
        this.dictionary.setItem(COSName.SUB_FILTER, subfilter);
    }
    
    public void setName(final String name) {
        this.dictionary.setString(COSName.NAME, name);
    }
    
    public void setLocation(final String location) {
        this.dictionary.setString(COSName.LOCATION, location);
    }
    
    public void setReason(final String reason) {
        this.dictionary.setString(COSName.REASON, reason);
    }
    
    public void setContactInfo(final String contactInfo) {
        this.dictionary.setString(COSName.CONTACT_INFO, contactInfo);
    }
    
    public void setSignDate(final Calendar cal) {
        this.dictionary.setDate(COSName.M, cal);
    }
    
    public String getFilter() {
        return this.dictionary.getNameAsString(COSName.FILTER);
    }
    
    public String getSubFilter() {
        return this.dictionary.getNameAsString(COSName.SUB_FILTER);
    }
    
    public String getName() {
        return this.dictionary.getString(COSName.NAME);
    }
    
    public String getLocation() {
        return this.dictionary.getString(COSName.LOCATION);
    }
    
    public String getReason() {
        return this.dictionary.getString(COSName.REASON);
    }
    
    public String getContactInfo() {
        return this.dictionary.getString(COSName.CONTACT_INFO);
    }
    
    public Calendar getSignDate() {
        return this.dictionary.getDate(COSName.M);
    }
    
    public void setByteRange(final int[] range) {
        if (range.length != 4) {
            return;
        }
        final COSArray ary = new COSArray();
        for (final int i : range) {
            ary.add(COSInteger.get(i));
        }
        this.dictionary.setItem(COSName.BYTERANGE, ary);
        ary.setDirect(true);
    }
    
    public int[] getByteRange() {
        final COSArray byteRange = (COSArray)this.dictionary.getDictionaryObject(COSName.BYTERANGE);
        final int[] ary = new int[byteRange.size()];
        for (int i = 0; i < ary.length; ++i) {
            ary[i] = byteRange.getInt(i);
        }
        return ary;
    }
    
    public byte[] getContents() {
        final COSBase base = this.dictionary.getDictionaryObject(COSName.CONTENTS);
        if (base instanceof COSString) {
            return ((COSString)base).getBytes();
        }
        return new byte[0];
    }
    
    public byte[] getContents(final InputStream pdfFile) throws IOException {
        final int[] byteRange = this.getByteRange();
        final int begin = byteRange[0] + byteRange[1] + 1;
        final int len = byteRange[2] - begin;
        return this.getConvertedContents(new COSFilterInputStream(pdfFile, new int[] { begin, len }));
    }
    
    public byte[] getContents(final byte[] pdfFile) throws IOException {
        final int[] byteRange = this.getByteRange();
        final int begin = byteRange[0] + byteRange[1] + 1;
        final int len = byteRange[2] - begin;
        return this.getConvertedContents(new ByteArrayInputStream(pdfFile, begin, len));
    }
    
    private byte[] getConvertedContents(final InputStream is) throws IOException {
        final ByteArrayOutputStream baos = new ByteArrayOutputStream(1024);
        final byte[] buffer = new byte[1024];
        int readLen;
        while ((readLen = is.read(buffer)) != -1) {
            int writeLen = readLen;
            int start = 0;
            if (buffer[0] == 60 || buffer[0] == 40) {
                ++start;
                --writeLen;
            }
            if (buffer[readLen - 1] == 62 || buffer[readLen - 1] == 41) {
                --writeLen;
            }
            baos.write(buffer, start, writeLen);
        }
        is.close();
        return COSString.parseHex(baos.toString("ISO-8859-1")).getBytes();
    }
    
    public void setContents(final byte[] bytes) {
        final COSString string = new COSString(bytes);
        string.setForceHexForm(true);
        this.dictionary.setItem(COSName.CONTENTS, string);
    }
    
    public byte[] getSignedContent(final InputStream pdfFile) throws IOException {
        COSFilterInputStream fis = null;
        try {
            fis = new COSFilterInputStream(pdfFile, this.getByteRange());
            return fis.toByteArray();
        }
        finally {
            if (fis != null) {
                fis.close();
            }
        }
    }
    
    public byte[] getSignedContent(final byte[] pdfFile) throws IOException {
        COSFilterInputStream fis = null;
        try {
            fis = new COSFilterInputStream(pdfFile, this.getByteRange());
            return fis.toByteArray();
        }
        finally {
            if (fis != null) {
                fis.close();
            }
        }
    }
    
    public PDPropBuild getPropBuild() {
        PDPropBuild propBuild = null;
        final COSDictionary propBuildDic = this.dictionary.getCOSDictionary(COSName.PROP_BUILD);
        if (propBuildDic != null) {
            propBuild = new PDPropBuild(propBuildDic);
        }
        return propBuild;
    }
    
    public void setPropBuild(final PDPropBuild propBuild) {
        this.dictionary.setItem(COSName.PROP_BUILD, propBuild);
    }
    
    static {
        FILTER_ADOBE_PPKLITE = COSName.ADOBE_PPKLITE;
        FILTER_ENTRUST_PPKEF = COSName.ENTRUST_PPKEF;
        FILTER_CICI_SIGNIT = COSName.CICI_SIGNIT;
        FILTER_VERISIGN_PPKVS = COSName.VERISIGN_PPKVS;
        SUBFILTER_ADBE_X509_RSA_SHA1 = COSName.ADBE_X509_RSA_SHA1;
        SUBFILTER_ADBE_PKCS7_DETACHED = COSName.ADBE_PKCS7_DETACHED;
        SUBFILTER_ETSI_CADES_DETACHED = COSName.getPDFName("ETSI.CAdES.detached");
        SUBFILTER_ADBE_PKCS7_SHA1 = COSName.ADBE_PKCS7_SHA1;
    }
}
