// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.scan.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.spi.InputStreamAccess;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.scan.spi.PackageDescriptor;

public class PackageDescriptorImpl implements PackageDescriptor, Serializable
{
    private final String name;
    private final InputStreamAccess streamAccess;
    
    public PackageDescriptorImpl(final String name, final InputStreamAccess streamAccess) {
        this.name = name;
        this.streamAccess = streamAccess;
    }
    
    @Override
    public String getName() {
        return this.name;
    }
    
    @Override
    public InputStreamAccess getStreamAccess() {
        return this.streamAccess;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final PackageDescriptorImpl that = (PackageDescriptorImpl)o;
        return this.name.equals(that.name);
    }
    
    @Override
    public int hashCode() {
        return this.name.hashCode();
    }
}
