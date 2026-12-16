// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.ext;

import java.util.Iterator;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;
import javax.xml.namespace.QName;

public class SecurePart
{
    private QName name;
    private boolean generateXPointer;
    private Modifier modifier;
    private String idToSecure;
    private String externalReference;
    private String[] transforms;
    private String digestMethod;
    private boolean required;
    private boolean secureEntireRequest;
    
    public SecurePart(final Modifier modifier) {
        this(null, false, modifier);
    }
    
    public SecurePart(final QName name, final Modifier modifier) {
        this(name, false, modifier);
    }
    
    public SecurePart(final QName name, final Modifier modifier, final String[] transforms, final String digestMethod) {
        this(name, false, modifier, transforms, digestMethod);
    }
    
    public SecurePart(final QName name, final boolean generateXPointer, final Modifier modifier) {
        this.required = true;
        this.name = name;
        this.generateXPointer = generateXPointer;
        this.modifier = modifier;
    }
    
    public SecurePart(final QName name, final boolean generateXPointer, final Modifier modifier, final String[] transforms, final String digestMethod) {
        this.required = true;
        this.name = name;
        this.generateXPointer = generateXPointer;
        this.modifier = modifier;
        this.transforms = transforms;
        this.digestMethod = digestMethod;
    }
    
    public SecurePart(final String externalReference) {
        this.required = true;
        this.externalReference = externalReference;
    }
    
    public SecurePart(final String externalReference, final Modifier modifier) {
        this.required = true;
        this.externalReference = externalReference;
        this.modifier = modifier;
    }
    
    public SecurePart(final String externalReference, final String[] transforms, final String digestMethod) {
        this.required = true;
        this.externalReference = externalReference;
        this.transforms = transforms;
        this.digestMethod = digestMethod;
    }
    
    public QName getName() {
        return this.name;
    }
    
    public void setName(final QName name) {
        this.name = name;
    }
    
    public Modifier getModifier() {
        return this.modifier;
    }
    
    public void setModifier(final Modifier modifier) {
        this.modifier = modifier;
    }
    
    public String getIdToSecure() {
        return this.idToSecure;
    }
    
    public void setIdToSecure(final String idToSecure) {
        this.idToSecure = idToSecure;
    }
    
    @Deprecated
    public String getIdToSign() {
        return this.getIdToSecure();
    }
    
    @Deprecated
    public void setIdToSign(final String idToSign) {
        this.setIdToSecure(idToSign);
    }
    
    public boolean isGenerateXPointer() {
        return this.generateXPointer;
    }
    
    public void setGenerateXPointer(final boolean generateXPointer) {
        this.generateXPointer = generateXPointer;
    }
    
    public String getExternalReference() {
        return this.externalReference;
    }
    
    public void setExternalReference(final String externalReference) {
        this.externalReference = externalReference;
    }
    
    public String[] getTransforms() {
        return this.transforms;
    }
    
    public void setTransforms(final String[] transforms) {
        this.transforms = transforms;
    }
    
    public String getDigestMethod() {
        return this.digestMethod;
    }
    
    public void setDigestMethod(final String digestMethod) {
        this.digestMethod = digestMethod;
    }
    
    public boolean isRequired() {
        return this.required;
    }
    
    public void setRequired(final boolean required) {
        this.required = required;
    }
    
    public boolean isSecureEntireRequest() {
        return this.secureEntireRequest;
    }
    
    public void setSecureEntireRequest(final boolean secureEntireRequest) {
        this.secureEntireRequest = secureEntireRequest;
    }
    
    public enum Modifier
    {
        Element("http://www.w3.org/2001/04/xmlenc#Element"), 
        Content("http://www.w3.org/2001/04/xmlenc#Content");
        
        private final String modifier;
        private static final Map<String, Modifier> modifierMap;
        
        private Modifier(final String modifier) {
            this.modifier = modifier;
        }
        
        public String getModifier() {
            return this.modifier;
        }
        
        public static Modifier getModifier(final String modifier) {
            return Modifier.modifierMap.get(modifier);
        }
        
        static {
            modifierMap = new HashMap<String, Modifier>();
            for (final Modifier modifier : EnumSet.allOf(Modifier.class)) {
                Modifier.modifierMap.put(modifier.getModifier(), modifier);
            }
        }
    }
}
