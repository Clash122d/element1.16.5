// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.encryption;

import java.util.Iterator;
import java.util.ArrayList;
import java.security.cert.X509Certificate;
import java.util.List;

public final class PublicKeyProtectionPolicy extends ProtectionPolicy
{
    private final List<PublicKeyRecipient> recipients;
    private X509Certificate decryptionCertificate;
    
    public PublicKeyProtectionPolicy() {
        this.recipients = new ArrayList<PublicKeyRecipient>();
    }
    
    public void addRecipient(final PublicKeyRecipient recipient) {
        this.recipients.add(recipient);
    }
    
    public boolean removeRecipient(final PublicKeyRecipient recipient) {
        return this.recipients.remove(recipient);
    }
    
    public Iterator<PublicKeyRecipient> getRecipientsIterator() {
        return this.recipients.iterator();
    }
    
    public X509Certificate getDecryptionCertificate() {
        return this.decryptionCertificate;
    }
    
    public void setDecryptionCertificate(final X509Certificate decryptionCertificate) {
        this.decryptionCertificate = decryptionCertificate;
    }
    
    public int getNumberOfRecipients() {
        return this.recipients.size();
    }
}
