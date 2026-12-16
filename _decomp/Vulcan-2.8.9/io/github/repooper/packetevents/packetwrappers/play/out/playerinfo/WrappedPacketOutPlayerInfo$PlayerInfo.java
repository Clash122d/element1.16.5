// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.out.playerinfo;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import me.frep.vulcan.spigot.check.AbstractCheck;
import ac.vulcan.anticheat.Vulcan_Qh;
import io.github.repooper.packetevents.utils.player.GameMode;
import io.github.repooper.packetevents.utils.gameprofile.WrappedGameProfile;

public class WrappedPacketOutPlayerInfo$PlayerInfo
{
    private String username;
    private WrappedGameProfile gameProfile;
    private GameMode gameMode;
    private int ping;
    private static int Vulcan_R;
    private static final long a;
    
    public WrappedPacketOutPlayerInfo$PlayerInfo(@Vulcan_Qh final String username, final WrappedGameProfile gameProfile, final GameMode gameMode, final int ping) {
        this.username = username;
        this.gameProfile = gameProfile;
        this.gameMode = gameMode;
        this.ping = ping;
    }
    
    public WrappedPacketOutPlayerInfo$PlayerInfo(@Vulcan_Qh final String username, final WrappedGameProfile gameProfile, final org.bukkit.GameMode gameMode, final int ping) {
        final long n = WrappedPacketOutPlayerInfo$PlayerInfo.a ^ 0x3FEFFF623E5CL;
        this.username = username;
        this.gameProfile = gameProfile;
        this.gameMode = GameMode.valueOf(gameMode.name());
        final int vulcan_v = Vulcan_v();
        this.ping = ping;
        int n2 = vulcan_v;
        try {
            if (AbstractCheck.Vulcan_U() == 0) {
                Vulcan_f(++n2);
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
    }
    
    public WrappedGameProfile Vulcan_c(final Object[] array) {
        return this.gameProfile;
    }
    
    public void Vulcan_m(final Object[] array) {
        this.gameProfile = (WrappedGameProfile)array[0];
    }
    
    public GameMode Vulcan_V(final Object[] array) {
        return this.gameMode;
    }
    
    public void Vulcan_U(final Object[] array) {
        this.gameMode = (GameMode)array[0];
    }
    
    public int Vulcan_f(final Object[] array) {
        return this.ping;
    }
    
    public void Vulcan_Z(final Object[] array) {
        this.ping = (int)array[0];
    }
    
    @Vulcan_Qh
    public String Vulcan_m(final Object[] array) {
        return this.username;
    }
    
    public void Vulcan_U(@Vulcan_Qh final String username) {
        this.username = username;
    }
    
    static String Vulcan_T(final Object[] array) {
        return ((WrappedPacketOutPlayerInfo$PlayerInfo)array[0]).username;
    }
    
    static WrappedGameProfile Vulcan_C(final Object[] array) {
        return ((WrappedPacketOutPlayerInfo$PlayerInfo)array[0]).gameProfile;
    }
    
    static GameMode Vulcan_w(final Object[] array) {
        return ((WrappedPacketOutPlayerInfo$PlayerInfo)array[0]).gameMode;
    }
    
    static int Vulcan_c(final Object[] array) {
        return ((WrappedPacketOutPlayerInfo$PlayerInfo)array[0]).ping;
    }
    
    public static void Vulcan_f(final int vulcan_R) {
        WrappedPacketOutPlayerInfo$PlayerInfo.Vulcan_R = vulcan_R;
    }
    
    public static int Vulcan_o() {
        return WrappedPacketOutPlayerInfo$PlayerInfo.Vulcan_R;
    }
    
    public static int Vulcan_v() {
        final int vulcan_o = Vulcan_o();
        try {
            if (vulcan_o == 0) {
                return 5;
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return 0;
    }
    
    static {
        a = Vulcan_a.a(791526295667415791L, 450083517519654490L, MethodHandles.lookup().lookupClass()).a(117898273441650L);
        if (Vulcan_o() == 0) {
            Vulcan_f(56);
        }
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
