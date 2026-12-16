// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.spi;

import com.twelvemonkeys.lang.Validate;

public class ProviderInfo
{
    private final String title;
    private final String vendorName;
    private final String version;
    
    public ProviderInfo(final Package package1) {
        Validate.notNull(package1, "package");
        final String implementationTitle = package1.getImplementationTitle();
        this.title = ((implementationTitle != null) ? implementationTitle : package1.getName());
        final String implementationVendor = package1.getImplementationVendor();
        this.vendorName = ((implementationVendor != null) ? implementationVendor : fakeVendor(package1));
        final String implementationVersion = package1.getImplementationVersion();
        this.version = ((implementationVersion != null) ? implementationVersion : this.fakeVersion(package1));
    }
    
    private static String fakeVendor(final Package package1) {
        final String name = package1.getName();
        return name.startsWith("com.twelvemonkeys") ? "TwelveMonkeys" : name;
    }
    
    private String fakeVersion(final Package package1) {
        return package1.getName().startsWith("com.twelvemonkeys") ? "DEV" : "Unspecified";
    }
    
    final String getImplementationTitle() {
        return this.title;
    }
    
    public final String getVendorName() {
        return this.vendorName;
    }
    
    public final String getVersion() {
        return this.version;
    }
    
    @Override
    public String toString() {
        return this.title + ", " + this.version + " by " + this.vendorName;
    }
}
