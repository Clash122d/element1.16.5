// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.mariadb.client.socket;

import net.skinsrestorer.shadow.mariadb.HostAddress;
import net.skinsrestorer.shadow.mariadb.client.util.MutableByte;
import java.io.IOException;
import net.skinsrestorer.shadow.mariadb.client.ReadableByteBuf;

public interface Reader
{
    ReadableByteBuf readReusablePacket(final boolean p0) throws IOException;
    
    ReadableByteBuf readReusablePacket() throws IOException;
    
    byte[] readPacket(final boolean p0) throws IOException;
    
    ReadableByteBuf readableBufFromArray(final byte[] p0);
    
    void skipPacket() throws IOException;
    
    MutableByte getSequence();
    
    void close() throws IOException;
    
    void setServerThreadId(final Long p0, final HostAddress p1);
}
