// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.api.template;

class DefaultMirrors
{
    static final Mirror<PlayerInventorySlot> DEFAULT_PLAYERINVENTORY_MIRROR;
    static final Mirror<EnderChestSlot> DEFAULT_ENDERCHEST_MIRROR;
    
    private DefaultMirrors() {
    }
    
    static {
        DEFAULT_PLAYERINVENTORY_MIRROR = new Mirror<PlayerInventorySlot>() {
            @Override
            public Integer getIndex(final PlayerInventorySlot playerInventorySlot) {
                if (playerInventorySlot == null) {
                    return null;
                }
                return playerInventorySlot.defaultIndex();
            }
            
            @Override
            public PlayerInventorySlot getSlot(final int index) {
                return PlayerInventorySlot.byDefaultIndex(index);
            }
        };
        DEFAULT_ENDERCHEST_MIRROR = new Mirror<EnderChestSlot>() {
            @Override
            public Integer getIndex(final EnderChestSlot enderChestSlot) {
                if (enderChestSlot == null) {
                    return null;
                }
                return enderChestSlot.defaultIndex();
            }
            
            @Override
            public EnderChestSlot getSlot(final int index) {
                return EnderChestSlot.byDefaultIndex(index);
            }
        };
    }
}
