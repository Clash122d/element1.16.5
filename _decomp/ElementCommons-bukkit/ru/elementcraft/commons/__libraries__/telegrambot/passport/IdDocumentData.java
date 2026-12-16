// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.passport;

import java.io.Serializable;

public class IdDocumentData extends DecryptedData implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String document_no;
    private String expiry_date;
    
    public String documentNo() {
        return this.document_no;
    }
    
    public String expiryDate() {
        return this.expiry_date;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final IdDocumentData that = (IdDocumentData)o;
        if (this.document_no != null) {
            if (this.document_no.equals(that.document_no)) {
                return (this.expiry_date != null) ? this.expiry_date.equals(that.expiry_date) : (that.expiry_date == null);
            }
        }
        else if (that.document_no == null) {
            return (this.expiry_date != null) ? this.expiry_date.equals(that.expiry_date) : (that.expiry_date == null);
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        int result = (this.document_no != null) ? this.document_no.hashCode() : 0;
        result = 31 * result + ((this.expiry_date != null) ? this.expiry_date.hashCode() : 0);
        return result;
    }
    
    @Override
    public String toString() {
        return "IdDocumentData{document_no='" + this.document_no + '\'' + ", expiry_date='" + this.expiry_date + '\'' + '}';
    }
}
