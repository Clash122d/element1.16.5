// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.ps;

public class PSResource implements Comparable
{
    public static final String TYPE_FILE = "file";
    public static final String TYPE_FONT = "font";
    public static final String TYPE_PROCSET = "procset";
    public static final String TYPE_PATTERN = "pattern";
    public static final String TYPE_FORM = "form";
    public static final String TYPE_ENCODING = "encoding";
    public static final String TYPE_CMAP = "cmap";
    public static final String TYPE_CIDFONT = "cidfont";
    private String type;
    private String name;
    
    public PSResource(final String type, final String name) {
        this.type = type;
        this.name = name;
    }
    
    public String getType() {
        return this.type;
    }
    
    public String getName() {
        return this.name;
    }
    
    public String getResourceSpecification() {
        final StringBuffer sb = new StringBuffer();
        sb.append(this.getType()).append(" ").append(PSGenerator.convertStringToDSC(this.getName()));
        return sb.toString();
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof PSResource) {
            final PSResource other = (PSResource)obj;
            return other.toString().equals(this.toString());
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        return this.toString().hashCode();
    }
    
    @Override
    public int compareTo(final Object o) {
        final PSResource other = (PSResource)o;
        if (this == other) {
            return 0;
        }
        int result = this.getType().compareTo(other.getType());
        if (result == 0) {
            result = this.getName().compareTo(other.getName());
        }
        return result;
    }
    
    @Override
    public String toString() {
        return this.getResourceSpecification();
    }
}
