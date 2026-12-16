// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.encryption;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBoolean;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import java.io.IOException;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.common.COSObjectable;

public class PDEncryption implements COSObjectable
{
    public static final int VERSION0_UNDOCUMENTED_UNSUPPORTED = 0;
    public static final int VERSION1_40_BIT_ALGORITHM = 1;
    public static final int VERSION2_VARIABLE_LENGTH_ALGORITHM = 2;
    public static final int VERSION3_UNPUBLISHED_ALGORITHM = 3;
    public static final int VERSION4_SECURITY_HANDLER = 4;
    public static final String DEFAULT_NAME = "Standard";
    public static final int DEFAULT_LENGTH = 40;
    public static final int DEFAULT_VERSION = 0;
    private final COSDictionary dictionary;
    private SecurityHandler securityHandler;
    
    public PDEncryption() {
        this.dictionary = new COSDictionary();
    }
    
    public PDEncryption(final COSDictionary dictionary) {
        this.dictionary = dictionary;
        this.securityHandler = SecurityHandlerFactory.INSTANCE.newSecurityHandlerForFilter(this.getFilter());
    }
    
    public SecurityHandler getSecurityHandler() throws IOException {
        if (this.securityHandler == null) {
            throw new IOException("No security handler for filter " + this.getFilter());
        }
        return this.securityHandler;
    }
    
    public void setSecurityHandler(final SecurityHandler securityHandler) {
        this.securityHandler = securityHandler;
    }
    
    public boolean hasSecurityHandler() {
        return this.securityHandler == null;
    }
    
    @Deprecated
    public COSDictionary getCOSDictionary() {
        return this.dictionary;
    }
    
    @Override
    public COSDictionary getCOSObject() {
        return this.dictionary;
    }
    
    public void setFilter(final String filter) {
        this.dictionary.setItem(COSName.FILTER, COSName.getPDFName(filter));
    }
    
    public final String getFilter() {
        return this.dictionary.getNameAsString(COSName.FILTER);
    }
    
    public String getSubFilter() {
        return this.dictionary.getNameAsString(COSName.SUB_FILTER);
    }
    
    public void setSubFilter(final String subfilter) {
        this.dictionary.setName(COSName.SUB_FILTER, subfilter);
    }
    
    public void setVersion(final int version) {
        this.dictionary.setInt(COSName.V, version);
    }
    
    public int getVersion() {
        return this.dictionary.getInt(COSName.V, 0);
    }
    
    public void setLength(final int length) {
        this.dictionary.setInt(COSName.LENGTH, length);
    }
    
    public int getLength() {
        return this.dictionary.getInt(COSName.LENGTH, 40);
    }
    
    public void setRevision(final int revision) {
        this.dictionary.setInt(COSName.R, revision);
    }
    
    public int getRevision() {
        return this.dictionary.getInt(COSName.R, 0);
    }
    
    public void setOwnerKey(final byte[] o) throws IOException {
        this.dictionary.setItem(COSName.O, new COSString(o));
    }
    
    public byte[] getOwnerKey() throws IOException {
        byte[] o = null;
        final COSString owner = (COSString)this.dictionary.getDictionaryObject(COSName.O);
        if (owner != null) {
            o = owner.getBytes();
        }
        return o;
    }
    
    public void setUserKey(final byte[] u) throws IOException {
        this.dictionary.setItem(COSName.U, new COSString(u));
    }
    
    public byte[] getUserKey() throws IOException {
        byte[] u = null;
        final COSString user = (COSString)this.dictionary.getDictionaryObject(COSName.U);
        if (user != null) {
            u = user.getBytes();
        }
        return u;
    }
    
    public void setOwnerEncryptionKey(final byte[] oe) throws IOException {
        this.dictionary.setItem(COSName.OE, new COSString(oe));
    }
    
    public byte[] getOwnerEncryptionKey() throws IOException {
        byte[] oe = null;
        final COSString ownerEncryptionKey = (COSString)this.dictionary.getDictionaryObject(COSName.OE);
        if (ownerEncryptionKey != null) {
            oe = ownerEncryptionKey.getBytes();
        }
        return oe;
    }
    
    public void setUserEncryptionKey(final byte[] ue) throws IOException {
        this.dictionary.setItem(COSName.UE, new COSString(ue));
    }
    
    public byte[] getUserEncryptionKey() throws IOException {
        byte[] ue = null;
        final COSString userEncryptionKey = (COSString)this.dictionary.getDictionaryObject(COSName.UE);
        if (userEncryptionKey != null) {
            ue = userEncryptionKey.getBytes();
        }
        return ue;
    }
    
    public void setPermissions(final int permissions) {
        this.dictionary.setInt(COSName.P, permissions);
    }
    
    public int getPermissions() {
        return this.dictionary.getInt(COSName.P, 0);
    }
    
    public boolean isEncryptMetaData() {
        boolean encryptMetaData = true;
        final COSBase value = this.dictionary.getDictionaryObject(COSName.ENCRYPT_META_DATA);
        if (value instanceof COSBoolean) {
            encryptMetaData = ((COSBoolean)value).getValue();
        }
        return encryptMetaData;
    }
    
    public void setRecipients(final byte[][] recipients) throws IOException {
        final COSArray array = new COSArray();
        for (final byte[] recipient : recipients) {
            final COSString recip = new COSString(recipient);
            array.add(recip);
        }
        this.dictionary.setItem(COSName.RECIPIENTS, array);
        array.setDirect(true);
    }
    
    public int getRecipientsLength() {
        final COSArray array = (COSArray)this.dictionary.getItem(COSName.RECIPIENTS);
        return array.size();
    }
    
    public COSString getRecipientStringAt(final int i) {
        final COSArray array = (COSArray)this.dictionary.getItem(COSName.RECIPIENTS);
        return (COSString)array.get(i);
    }
    
    public PDCryptFilterDictionary getStdCryptFilterDictionary() {
        return this.getCryptFilterDictionary(COSName.STD_CF);
    }
    
    public PDCryptFilterDictionary getDefaultCryptFilterDictionary() {
        return this.getCryptFilterDictionary(COSName.DEFAULT_CRYPT_FILTER);
    }
    
    public PDCryptFilterDictionary getCryptFilterDictionary(final COSName cryptFilterName) {
        final COSBase base = this.dictionary.getDictionaryObject(COSName.CF);
        if (base instanceof COSDictionary) {
            final COSBase base2 = ((COSDictionary)base).getDictionaryObject(cryptFilterName);
            if (base2 instanceof COSDictionary) {
                return new PDCryptFilterDictionary((COSDictionary)base2);
            }
        }
        return null;
    }
    
    public void setCryptFilterDictionary(final COSName cryptFilterName, final PDCryptFilterDictionary cryptFilterDictionary) {
        COSDictionary cfDictionary = this.dictionary.getCOSDictionary(COSName.CF);
        if (cfDictionary == null) {
            cfDictionary = new COSDictionary();
            this.dictionary.setItem(COSName.CF, cfDictionary);
        }
        cfDictionary.setDirect(true);
        cfDictionary.setItem(cryptFilterName, cryptFilterDictionary.getCOSObject());
    }
    
    public void setStdCryptFilterDictionary(final PDCryptFilterDictionary cryptFilterDictionary) {
        cryptFilterDictionary.getCOSObject().setDirect(true);
        this.setCryptFilterDictionary(COSName.STD_CF, cryptFilterDictionary);
    }
    
    public void setDefaultCryptFilterDictionary(final PDCryptFilterDictionary defaultFilterDictionary) {
        defaultFilterDictionary.getCOSObject().setDirect(true);
        this.setCryptFilterDictionary(COSName.DEFAULT_CRYPT_FILTER, defaultFilterDictionary);
    }
    
    public COSName getStreamFilterName() {
        COSName stmF = (COSName)this.dictionary.getDictionaryObject(COSName.STM_F);
        if (stmF == null) {
            stmF = COSName.IDENTITY;
        }
        return stmF;
    }
    
    public void setStreamFilterName(final COSName streamFilterName) {
        this.dictionary.setItem(COSName.STM_F, streamFilterName);
    }
    
    public COSName getStringFilterName() {
        COSName strF = (COSName)this.dictionary.getDictionaryObject(COSName.STR_F);
        if (strF == null) {
            strF = COSName.IDENTITY;
        }
        return strF;
    }
    
    public void setStringFilterName(final COSName stringFilterName) {
        this.dictionary.setItem(COSName.STR_F, stringFilterName);
    }
    
    public void setPerms(final byte[] perms) throws IOException {
        this.dictionary.setItem(COSName.PERMS, new COSString(perms));
    }
    
    public byte[] getPerms() throws IOException {
        byte[] perms = null;
        final COSString permsCosString = (COSString)this.dictionary.getDictionaryObject(COSName.PERMS);
        if (permsCosString != null) {
            perms = permsCosString.getBytes();
        }
        return perms;
    }
    
    public void removeV45filters() {
        this.dictionary.setItem(COSName.CF, null);
        this.dictionary.setItem(COSName.STM_F, null);
        this.dictionary.setItem(COSName.STR_F, null);
    }
}
