// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.securityEvent;

import org.apache.xml.security.stax.ext.ComparableType;

public class SecurityEventConstants
{
    public static final Event SignatureValue;
    public static final Event SignedElement;
    public static final Event KeyValueToken;
    public static final Event KeyNameToken;
    public static final Event X509Token;
    public static final Event AlgorithmSuite;
    public static final Event DefaultToken;
    public static final Event ContentEncrypted;
    public static final Event EncryptedElement;
    public static final Event EncryptedKeyToken;
    
    static {
        SignatureValue = new Event("SignatureValue");
        SignedElement = new Event("SignedElement");
        KeyValueToken = new Event("KeyValueToken");
        KeyNameToken = new Event("KeyNameToken");
        X509Token = new Event("X509Token");
        AlgorithmSuite = new Event("AlgorithmSuite");
        DefaultToken = new Event("DefaultToken");
        ContentEncrypted = new Event("ContentEncrypted");
        EncryptedElement = new Event("EncryptedElement");
        EncryptedKeyToken = new Event("EncryptedKeyToken");
    }
    
    public static class Event extends ComparableType<Event>
    {
        public Event(final String name) {
            super(name);
        }
    }
}
