// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.message.server;

import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ReadableByteBuf;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.message.server.util.ServerVersionUtility;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ServerVersion;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.message.ServerMessage;

public final class InitialHandshakePacket implements ServerMessage
{
    private static final String MARIADB_RPL_HACK_PREFIX = "5.5.5-";
    private final long threadId;
    private final byte[] seed;
    private final long capabilities;
    private final short defaultCollation;
    private final short serverStatus;
    private final String authenticationPluginType;
    private final ServerVersion version;
    
    private InitialHandshakePacket(final String serverVersion, final long threadId, final byte[] seed, final long capabilities, final short defaultCollation, final short serverStatus, final boolean mariaDBServer, final String authenticationPluginType) {
        this.threadId = threadId;
        this.seed = seed;
        this.capabilities = capabilities;
        this.defaultCollation = defaultCollation;
        this.serverStatus = serverStatus;
        this.authenticationPluginType = authenticationPluginType;
        this.version = new ServerVersionUtility(serverVersion, mariaDBServer);
    }
    
    public static InitialHandshakePacket decode(final ReadableByteBuf reader) {
        final byte protocolVersion = reader.readByte();
        if (protocolVersion != 10) {
            throw new IllegalArgumentException(String.format("Unexpected initial handshake protocol value [%s]", protocolVersion));
        }
        String serverVersion = reader.readStringNullEnd();
        final long threadId = reader.readInt();
        final byte[] seed1 = new byte[8];
        reader.readBytes(seed1);
        reader.skip();
        final int serverCapabilities2FirstBytes = reader.readUnsignedShort();
        final short defaultCollation = reader.readUnsignedByte();
        final short serverStatus = reader.readShort();
        final int serverCapabilities4FirstBytes = serverCapabilities2FirstBytes + (reader.readShort() << 16);
        int saltLength = 0;
        if ((serverCapabilities4FirstBytes & 0x80000) != 0x0) {
            saltLength = Math.max(12, reader.readByte() - 9);
        }
        else {
            reader.skip();
        }
        reader.skip(6);
        final long mariaDbAdditionalCapacities = reader.readInt();
        byte[] seed3;
        if ((serverCapabilities4FirstBytes & 0x8000) != 0x0) {
            byte[] seed2;
            if (saltLength > 0) {
                seed2 = new byte[saltLength];
                reader.readBytes(seed2);
            }
            else {
                seed2 = reader.readBytesNullEnd();
            }
            seed3 = new byte[seed1.length + seed2.length];
            System.arraycopy(seed1, 0, seed3, 0, seed1.length);
            System.arraycopy(seed2, 0, seed3, seed1.length, seed2.length);
        }
        else {
            seed3 = seed1;
        }
        reader.skip();
        boolean serverMariaDb;
        if (serverVersion.startsWith("5.5.5-")) {
            serverMariaDb = true;
            serverVersion = serverVersion.substring("5.5.5-".length());
        }
        else {
            serverMariaDb = serverVersion.contains("MariaDB");
        }
        long serverCapabilities;
        if ((serverCapabilities4FirstBytes & 0x1) == 0x0) {
            serverCapabilities = ((long)serverCapabilities4FirstBytes & 0xFFFFFFFFL) + (mariaDbAdditionalCapacities << 32);
            serverMariaDb = true;
        }
        else {
            serverCapabilities = ((long)serverCapabilities4FirstBytes & 0xFFFFFFFFL);
        }
        String authenticationPluginType = null;
        if ((serverCapabilities4FirstBytes & 0x80000) != 0x0) {
            authenticationPluginType = reader.readStringNullEnd();
        }
        return new InitialHandshakePacket(serverVersion, threadId, seed3, serverCapabilities, defaultCollation, serverStatus, serverMariaDb, authenticationPluginType);
    }
    
    public ServerVersion getVersion() {
        return this.version;
    }
    
    public long getThreadId() {
        return this.threadId;
    }
    
    public byte[] getSeed() {
        return this.seed;
    }
    
    public long getCapabilities() {
        return this.capabilities;
    }
    
    public short getDefaultCollation() {
        return this.defaultCollation;
    }
    
    public short getServerStatus() {
        return this.serverStatus;
    }
    
    public String getAuthenticationPluginType() {
        return this.authenticationPluginType;
    }
}
