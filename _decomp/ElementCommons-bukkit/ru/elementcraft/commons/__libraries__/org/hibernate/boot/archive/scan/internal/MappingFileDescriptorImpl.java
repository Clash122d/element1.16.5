// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.scan.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.spi.InputStreamAccess;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.scan.spi.MappingFileDescriptor;

public class MappingFileDescriptorImpl implements MappingFileDescriptor, Serializable
{
    private final String name;
    private final InputStreamAccess streamAccess;
    
    public MappingFileDescriptorImpl(final String name, final InputStreamAccess streamAccess) {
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
}
