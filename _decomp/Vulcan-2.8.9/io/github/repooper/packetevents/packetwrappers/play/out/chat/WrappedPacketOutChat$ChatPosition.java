// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.out.chat;

import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.Arrays;
import java.util.HashMap;
import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import ac.vulcan.anticheat.Vulcan_Qh;
import io.github.repooper.packetevents.utils.server.ServerVersion;
import java.util.Map;

public enum WrappedPacketOutChat$ChatPosition
{
    public static final WrappedPacketOutChat$ChatPosition CHAT;
    @Deprecated
    public static final WrappedPacketOutChat$ChatPosition SYSTEM;
    @Deprecated
    public static final WrappedPacketOutChat$ChatPosition GAME_INFO;
    public static final WrappedPacketOutChat$ChatPosition SAY_COMMAND;
    @Deprecated
    public static final WrappedPacketOutChat$ChatPosition MSG_COMMAND;
    public static final WrappedPacketOutChat$ChatPosition MSG_COMMAND_INCOMING;
    public static final WrappedPacketOutChat$ChatPosition MSG_COMMAND_OUTGOING;
    @Deprecated
    public static final WrappedPacketOutChat$ChatPosition TEAM_MSG_COMMAND;
    public static final WrappedPacketOutChat$ChatPosition TEAM_MSG_COMMAND_INCOMING;
    public static final WrappedPacketOutChat$ChatPosition TEAM_MSG_COMMAND_OUTGOING;
    public static final WrappedPacketOutChat$ChatPosition EMOTE_COMMAND;
    @Deprecated
    public static final WrappedPacketOutChat$ChatPosition TELLRAW_COMMAND;
    private final byte modernId;
    private static final WrappedPacketOutChat$ChatPosition[] VALUES;
    private static final Map MODERN_CHAT_TYPE_MAP;
    private static final WrappedPacketOutChat$ChatPosition[] $VALUES;
    private static int[] Vulcan_K;
    private static final long a;
    
    private WrappedPacketOutChat$ChatPosition(final String name, final int ordinal, final int n) {
        this.modernId = (byte)n;
    }
    
    public int Vulcan_U(final ServerVersion serverVersion) {
        final long n = WrappedPacketOutChat$ChatPosition.a ^ 0x313DB6C3CE7BL;
        final int[] vulcan_j = Vulcan_j();
        Label_0035: {
            boolean b;
            try {
                final int n2;
                b = ((n2 = (serverVersion.Vulcan_i(ServerVersion.v_1_19_1) ? 1 : 0)) != 0);
                if (vulcan_j != null) {
                    return n2;
                }
                if (b) {
                    break Label_0035;
                }
                return this.ordinal();
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                if (b) {
                    return this.modernId;
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        return this.ordinal();
    }
    
    @Vulcan_Qh
    public static WrappedPacketOutChat$ChatPosition Vulcan_M(final ServerVersion serverVersion, final int n) {
        final long n2 = WrappedPacketOutChat$ChatPosition.a ^ 0x6F9E7B1E6973L;
        final int[] vulcan_j = Vulcan_j();
        Enum value = null;
        Label_0035: {
            try {
                value = serverVersion;
                if (vulcan_j != null) {
                    return (WrappedPacketOutChat$ChatPosition)value;
                }
                final ServerVersion serverVersion2 = ServerVersion.v_1_19_1;
                final boolean b = serverVersion.Vulcan_i(serverVersion2);
                if (b) {
                    break Label_0035;
                }
                return WrappedPacketOutChat$ChatPosition.VALUES[n];
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                final ServerVersion serverVersion2 = ServerVersion.v_1_19_1;
                final boolean b = serverVersion.Vulcan_i(serverVersion2);
                if (!b) {
                    return WrappedPacketOutChat$ChatPosition.VALUES[n];
                }
                value = WrappedPacketOutChat$ChatPosition.MODERN_CHAT_TYPE_MAP.get((byte)n);
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        return (WrappedPacketOutChat$ChatPosition)value;
    }
    
    private static void lambda$static$1(final WrappedPacketOutChat$ChatPosition wrappedPacketOutChat$ChatPosition) {
        final WrappedPacketOutChat$ChatPosition wrappedPacketOutChat$ChatPosition2 = WrappedPacketOutChat$ChatPosition.MODERN_CHAT_TYPE_MAP.put(wrappedPacketOutChat$ChatPosition.modernId, wrappedPacketOutChat$ChatPosition);
    }
    
    private static boolean lambda$static$0(final WrappedPacketOutChat$ChatPosition wrappedPacketOutChat$ChatPosition) {
        final long n = WrappedPacketOutChat$ChatPosition.a ^ 0x15D082B6DEF1L;
        final int[] vulcan_j = Vulcan_j();
        byte modernId = 0;
        Label_0031: {
            byte b;
            try {
                b = (modernId = wrappedPacketOutChat$ChatPosition.modernId);
                if (vulcan_j != null) {
                    return modernId != 0;
                }
                final byte b2 = -1;
                if (b != b2) {
                    break Label_0031;
                }
                return false;
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                final byte b2 = -1;
                if (b == b2) {
                    return false;
                }
                modernId = 1;
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        return modernId != 0;
        modernId = 0;
        return modernId != 0;
    }
    
    static {
        a = Vulcan_a.a(3635413704380246667L, 3348737036328388356L, MethodHandles.lookup().lookupClass()).a(155216680932183L);
        final int[] array = null;
        CHAT = new WrappedPacketOutChat$ChatPosition("CHAT", 0, 0);
        SYSTEM = new WrappedPacketOutChat$ChatPosition("SYSTEM", 1, -1);
        GAME_INFO = new WrappedPacketOutChat$ChatPosition("GAME_INFO", 2, -1);
        Vulcan_f(array);
        SAY_COMMAND = new WrappedPacketOutChat$ChatPosition("SAY_COMMAND", 3, 1);
        MSG_COMMAND = new WrappedPacketOutChat$ChatPosition("MSG_COMMAND", 4, -1);
        MSG_COMMAND_INCOMING = new WrappedPacketOutChat$ChatPosition("MSG_COMMAND_INCOMING", 5, 2);
        MSG_COMMAND_OUTGOING = new WrappedPacketOutChat$ChatPosition("MSG_COMMAND_OUTGOING", 6, 3);
        TEAM_MSG_COMMAND = new WrappedPacketOutChat$ChatPosition("TEAM_MSG_COMMAND", 7, -1);
        TEAM_MSG_COMMAND_INCOMING = new WrappedPacketOutChat$ChatPosition("TEAM_MSG_COMMAND_INCOMING", 8, 4);
        TEAM_MSG_COMMAND_OUTGOING = new WrappedPacketOutChat$ChatPosition("TEAM_MSG_COMMAND_OUTGOING", 9, 5);
        EMOTE_COMMAND = new WrappedPacketOutChat$ChatPosition("EMOTE_COMMAND", 10, 6);
        TELLRAW_COMMAND = new WrappedPacketOutChat$ChatPosition("TELLRAW_COMMAND", 11, -1);
        $VALUES = new WrappedPacketOutChat$ChatPosition[] { WrappedPacketOutChat$ChatPosition.CHAT, WrappedPacketOutChat$ChatPosition.SYSTEM, WrappedPacketOutChat$ChatPosition.GAME_INFO, WrappedPacketOutChat$ChatPosition.SAY_COMMAND, WrappedPacketOutChat$ChatPosition.MSG_COMMAND, WrappedPacketOutChat$ChatPosition.MSG_COMMAND_INCOMING, WrappedPacketOutChat$ChatPosition.MSG_COMMAND_OUTGOING, WrappedPacketOutChat$ChatPosition.TEAM_MSG_COMMAND, WrappedPacketOutChat$ChatPosition.TEAM_MSG_COMMAND_INCOMING, WrappedPacketOutChat$ChatPosition.TEAM_MSG_COMMAND_OUTGOING, WrappedPacketOutChat$ChatPosition.EMOTE_COMMAND, WrappedPacketOutChat$ChatPosition.TELLRAW_COMMAND };
        VALUES = values();
        MODERN_CHAT_TYPE_MAP = new HashMap();
        Arrays.stream(WrappedPacketOutChat$ChatPosition.VALUES).filter(WrappedPacketOutChat$ChatPosition::lambda$static$0).forEach(WrappedPacketOutChat$ChatPosition::lambda$static$1);
    }
    
    public static void Vulcan_f(final int[] vulcan_K) {
        WrappedPacketOutChat$ChatPosition.Vulcan_K = vulcan_K;
    }
    
    public static int[] Vulcan_j() {
        return WrappedPacketOutChat$ChatPosition.Vulcan_K;
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
