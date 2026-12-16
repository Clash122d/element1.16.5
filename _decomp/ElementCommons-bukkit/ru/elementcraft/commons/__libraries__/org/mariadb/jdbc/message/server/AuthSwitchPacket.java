// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.message.server;

import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ReadableByteBuf;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.message.ServerMessage;

public class AuthSwitchPacket implements ServerMessage
{
    private final String plugin;
    private final byte[] seed;
    
    public AuthSwitchPacket(final String plugin, final byte[] seed) {
        this.plugin = plugin;
        this.seed = seed;
    }
    
    public static AuthSwitchPacket decode(final ReadableByteBuf buf) {
        buf.skip(1);
        final String plugin = buf.readStringNullEnd();
        final byte[] seed = new byte[buf.readableBytes()];
        buf.readBytes(seed);
        return new AuthSwitchPacket(plugin, seed);
    }
    
    public static byte[] getTruncatedSeed(final byte[] seed) {
        return (seed.length > 0) ? Arrays.copyOfRange(seed, 0, seed.length - 1) : new byte[0];
    }
    
    public String getPlugin() {
        return this.plugin;
    }
    
    public byte[] getSeed() {
        return this.seed;
    }
}
