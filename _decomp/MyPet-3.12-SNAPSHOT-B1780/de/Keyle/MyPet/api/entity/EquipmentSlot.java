// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.entity;

public enum EquipmentSlot
{
    MainHand(0, 0), 
    OffHand(5, 1), 
    Boots(1, 2), 
    Leggins(2, 3), 
    Chestplate(3, 4), 
    Helmet(4, 5);
    
    int slot;
    int slot_19;
    
    private EquipmentSlot(final int slot, final int slot_19) {
        this.slot = slot;
        this.slot_19 = slot_19;
    }
    
    public static EquipmentSlot getSlotById(final int id) {
        for (final EquipmentSlot slot : values()) {
            if (slot.slot == id) {
                return slot;
            }
        }
        return EquipmentSlot.MainHand;
    }
    
    public int get19Slot() {
        return this.slot_19;
    }
    
    public int getSlotId() {
        return this.slot;
    }
}
