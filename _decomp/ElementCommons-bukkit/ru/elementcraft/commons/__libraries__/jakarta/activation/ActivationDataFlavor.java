// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.activation;

public class ActivationDataFlavor
{
    private String mimeType;
    private MimeType mimeObject;
    private String humanPresentableName;
    private Class<?> representationClass;
    
    public ActivationDataFlavor(final Class<?> representationClass, final String mimeType, final String humanPresentableName) {
        this.mimeType = null;
        this.mimeObject = null;
        this.humanPresentableName = null;
        this.representationClass = null;
        this.mimeType = mimeType;
        this.humanPresentableName = humanPresentableName;
        this.representationClass = representationClass;
    }
    
    public ActivationDataFlavor(final Class<?> representationClass, final String humanPresentableName) {
        this.mimeType = null;
        this.mimeObject = null;
        this.humanPresentableName = null;
        this.representationClass = null;
        this.mimeType = "application/x-java-serialized-object";
        this.representationClass = representationClass;
        this.humanPresentableName = humanPresentableName;
    }
    
    public ActivationDataFlavor(final String mimeType, final String humanPresentableName) {
        this.mimeType = null;
        this.mimeObject = null;
        this.humanPresentableName = null;
        this.representationClass = null;
        this.mimeType = mimeType;
        try {
            this.representationClass = Class.forName("java.io.InputStream");
        }
        catch (final ClassNotFoundException ex) {}
        this.humanPresentableName = humanPresentableName;
    }
    
    public String getMimeType() {
        return this.mimeType;
    }
    
    public Class<?> getRepresentationClass() {
        return this.representationClass;
    }
    
    public String getHumanPresentableName() {
        return this.humanPresentableName;
    }
    
    public void setHumanPresentableName(final String humanPresentableName) {
        this.humanPresentableName = humanPresentableName;
    }
    
    public boolean equals(final ActivationDataFlavor dataFlavor) {
        return this.isMimeTypeEqual(dataFlavor.mimeType) && dataFlavor.getRepresentationClass() == this.representationClass;
    }
    
    @Override
    public boolean equals(final Object o) {
        return o instanceof ActivationDataFlavor && this.equals((ActivationDataFlavor)o);
    }
    
    @Deprecated
    public boolean equals(final String s) {
        return s != null && this.mimeType != null && this.isMimeTypeEqual(s);
    }
    
    @Override
    public int hashCode() {
        int total = 0;
        if (this.representationClass != null) {
            total += this.representationClass.hashCode();
        }
        return total;
    }
    
    public boolean isMimeTypeEqual(final String mimeType) {
        MimeType mt = null;
        try {
            if (this.mimeObject == null) {
                this.mimeObject = new MimeType(this.mimeType);
            }
            mt = new MimeType(mimeType);
        }
        catch (final MimeTypeParseException e) {
            return this.mimeType.equalsIgnoreCase(mimeType);
        }
        return this.mimeObject.match(mt);
    }
    
    @Deprecated
    protected String normalizeMimeTypeParameter(final String parameterName, final String parameterValue) {
        return parameterValue;
    }
    
    @Deprecated
    protected String normalizeMimeType(final String mimeType) {
        return mimeType;
    }
}
