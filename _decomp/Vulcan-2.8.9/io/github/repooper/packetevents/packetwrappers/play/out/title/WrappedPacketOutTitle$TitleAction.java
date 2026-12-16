// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.out.title;

import me.frep.vulcan.spigot.check.AbstractCheck;

public enum WrappedPacketOutTitle$TitleAction
{
    public static final WrappedPacketOutTitle$TitleAction TITLE;
    public static final WrappedPacketOutTitle$TitleAction SUBTITLE;
    public static final WrappedPacketOutTitle$TitleAction TIMES;
    public static final WrappedPacketOutTitle$TitleAction CLEAR;
    public static final WrappedPacketOutTitle$TitleAction RESET;
    private static final WrappedPacketOutTitle$TitleAction[] $VALUES;
    private static AbstractCheck[] Vulcan_c;
    
    private WrappedPacketOutTitle$TitleAction(final String name, final int ordinal) {
    }
    
    static {
        TITLE = new WrappedPacketOutTitle$TitleAction("TITLE", 0);
        SUBTITLE = new WrappedPacketOutTitle$TitleAction("SUBTITLE", 1);
        TIMES = new WrappedPacketOutTitle$TitleAction("TIMES", 2);
        CLEAR = new WrappedPacketOutTitle$TitleAction("CLEAR", 3);
        final AbstractCheck[] array = null;
        RESET = new WrappedPacketOutTitle$TitleAction("RESET", 4);
        Vulcan_z(array);
        $VALUES = new WrappedPacketOutTitle$TitleAction[] { WrappedPacketOutTitle$TitleAction.TITLE, WrappedPacketOutTitle$TitleAction.SUBTITLE, WrappedPacketOutTitle$TitleAction.TIMES, WrappedPacketOutTitle$TitleAction.CLEAR, WrappedPacketOutTitle$TitleAction.RESET };
    }
    
    public static void Vulcan_z(final AbstractCheck[] vulcan_c) {
        WrappedPacketOutTitle$TitleAction.Vulcan_c = vulcan_c;
    }
    
    public static AbstractCheck[] Vulcan_Y() {
        return WrappedPacketOutTitle$TitleAction.Vulcan_c;
    }
}
