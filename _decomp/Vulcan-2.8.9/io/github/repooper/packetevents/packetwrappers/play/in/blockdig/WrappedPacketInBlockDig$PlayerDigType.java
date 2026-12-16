// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.in.blockdig;

public enum WrappedPacketInBlockDig$PlayerDigType
{
    public static final WrappedPacketInBlockDig$PlayerDigType START_DESTROY_BLOCK;
    public static final WrappedPacketInBlockDig$PlayerDigType ABORT_DESTROY_BLOCK;
    public static final WrappedPacketInBlockDig$PlayerDigType STOP_DESTROY_BLOCK;
    public static final WrappedPacketInBlockDig$PlayerDigType DROP_ALL_ITEMS;
    public static final WrappedPacketInBlockDig$PlayerDigType DROP_ITEM;
    public static final WrappedPacketInBlockDig$PlayerDigType RELEASE_USE_ITEM;
    public static final WrappedPacketInBlockDig$PlayerDigType SWAP_ITEM_WITH_OFFHAND;
    private static final WrappedPacketInBlockDig$PlayerDigType[] $VALUES;
    
    private WrappedPacketInBlockDig$PlayerDigType(final String name, final int ordinal) {
    }
    
    static {
        START_DESTROY_BLOCK = new WrappedPacketInBlockDig$PlayerDigType("START_DESTROY_BLOCK", 0);
        ABORT_DESTROY_BLOCK = new WrappedPacketInBlockDig$PlayerDigType("ABORT_DESTROY_BLOCK", 1);
        STOP_DESTROY_BLOCK = new WrappedPacketInBlockDig$PlayerDigType("STOP_DESTROY_BLOCK", 2);
        DROP_ALL_ITEMS = new WrappedPacketInBlockDig$PlayerDigType("DROP_ALL_ITEMS", 3);
        DROP_ITEM = new WrappedPacketInBlockDig$PlayerDigType("DROP_ITEM", 4);
        RELEASE_USE_ITEM = new WrappedPacketInBlockDig$PlayerDigType("RELEASE_USE_ITEM", 5);
        SWAP_ITEM_WITH_OFFHAND = new WrappedPacketInBlockDig$PlayerDigType("SWAP_ITEM_WITH_OFFHAND", 6);
        $VALUES = new WrappedPacketInBlockDig$PlayerDigType[] { WrappedPacketInBlockDig$PlayerDigType.START_DESTROY_BLOCK, WrappedPacketInBlockDig$PlayerDigType.ABORT_DESTROY_BLOCK, WrappedPacketInBlockDig$PlayerDigType.STOP_DESTROY_BLOCK, WrappedPacketInBlockDig$PlayerDigType.DROP_ALL_ITEMS, WrappedPacketInBlockDig$PlayerDigType.DROP_ITEM, WrappedPacketInBlockDig$PlayerDigType.RELEASE_USE_ITEM, WrappedPacketInBlockDig$PlayerDigType.SWAP_ITEM_WITH_OFFHAND };
    }
}
