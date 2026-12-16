// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.out.playerinfo;

public enum WrappedPacketOutPlayerInfo$PlayerInfoAction
{
    public static final WrappedPacketOutPlayerInfo$PlayerInfoAction ADD_PLAYER;
    public static final WrappedPacketOutPlayerInfo$PlayerInfoAction UPDATE_GAME_MODE;
    public static final WrappedPacketOutPlayerInfo$PlayerInfoAction UPDATE_LATENCY;
    public static final WrappedPacketOutPlayerInfo$PlayerInfoAction UPDATE_DISPLAY_NAME;
    public static final WrappedPacketOutPlayerInfo$PlayerInfoAction REMOVE_PLAYER;
    private static final WrappedPacketOutPlayerInfo$PlayerInfoAction[] $VALUES;
    
    private WrappedPacketOutPlayerInfo$PlayerInfoAction(final String name, final int ordinal) {
    }
    
    static {
        ADD_PLAYER = new WrappedPacketOutPlayerInfo$PlayerInfoAction("ADD_PLAYER", 0);
        UPDATE_GAME_MODE = new WrappedPacketOutPlayerInfo$PlayerInfoAction("UPDATE_GAME_MODE", 1);
        UPDATE_LATENCY = new WrappedPacketOutPlayerInfo$PlayerInfoAction("UPDATE_LATENCY", 2);
        UPDATE_DISPLAY_NAME = new WrappedPacketOutPlayerInfo$PlayerInfoAction("UPDATE_DISPLAY_NAME", 3);
        REMOVE_PLAYER = new WrappedPacketOutPlayerInfo$PlayerInfoAction("REMOVE_PLAYER", 4);
        $VALUES = new WrappedPacketOutPlayerInfo$PlayerInfoAction[] { WrappedPacketOutPlayerInfo$PlayerInfoAction.ADD_PLAYER, WrappedPacketOutPlayerInfo$PlayerInfoAction.UPDATE_GAME_MODE, WrappedPacketOutPlayerInfo$PlayerInfoAction.UPDATE_LATENCY, WrappedPacketOutPlayerInfo$PlayerInfoAction.UPDATE_DISPLAY_NAME, WrappedPacketOutPlayerInfo$PlayerInfoAction.REMOVE_PLAYER };
    }
}
