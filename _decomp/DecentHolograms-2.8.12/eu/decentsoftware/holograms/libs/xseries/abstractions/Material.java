// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.libs.xseries.abstractions;

interface Material
{
    String name();
    
    boolean isSupported();
    
    default Material or(final Material other) {
        return this.isSupported() ? this : other;
    }
    
    boolean equals(final Object p0);
    
    int hashCode();
}
