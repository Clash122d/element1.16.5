// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.impl_1_19_4_R3;

import org.bukkit.World;
import org.bukkit.Material;
import org.bukkit.Bukkit;
import com.janboerman.invsee.spigot.api.placeholder.PlaceholderGroup;
import com.janboerman.invsee.spigot.api.template.PlayerInventorySlot;
import org.bukkit.inventory.ItemStack;
import com.janboerman.invsee.spigot.internal.placeholder.SimplePlaceholderPalette;

class PlaceholderPalette extends SimplePlaceholderPalette
{
    public PlaceholderPalette(final String name, final ItemStack inaccessible, final ItemStack armourHelmet, final ItemStack armourChestplate, final ItemStack armourLeggings, final ItemStack armourBoots, final ItemStack offHand, final ItemStack cursor, final ItemStack crafting, final ItemStack anvil, final ItemStack merchant, final ItemStack cartography, final ItemStack enchantingItem, final ItemStack enchantingFuel, final ItemStack grindstone, final ItemStack loom, final ItemStack smithingBase, final ItemStack smithingTemplate, final ItemStack smithingAddition, final ItemStack stonecutter, final ItemStack generic) {
        super(name, inaccessible, armourHelmet, armourChestplate, armourLeggings, armourBoots, offHand, cursor, crafting, anvil, merchant, cartography, enchantingItem, enchantingFuel, grindstone, loom, smithingBase, smithingTemplate, smithingAddition, stonecutter, generic);
    }
    
    @Override
    public ItemStack getPersonalSlotPlaceholder(final PlayerInventorySlot slot, final PlaceholderGroup group) {
        assert group != null && group.isPersonal();
        assert slot != null && slot.isPersonal();
        switch (group) {
            case INACCESSIBLE: {
                return this.inaccessible();
            }
            case ARMOUR: {
                switch (slot) {
                    case ARMOUR_BOOTS: {
                        return this.armourBoots();
                    }
                    case ARMOUR_LEGGINGS: {
                        return this.armourLeggings();
                    }
                    case ARMOUR_CHESTPLATE: {
                        return this.armourChestplate();
                    }
                    case ARMOUR_HELMET: {
                        return this.armourHelmet();
                    }
                    default: {
                        return this.offHand();
                    }
                }
                break;
            }
            case OFFHAND: {
                return this.offHand();
            }
            case CURSOR: {
                return this.cursor();
            }
            case CRAFTING: {
                return this.crafting();
            }
            case ANVIL: {
                return this.anvil();
            }
            case MERCHANT: {
                return this.merchant();
            }
            case CARTOGRAPHY: {
                return this.cartography();
            }
            case ENCHANTING: {
                switch (slot) {
                    case PERSONAL_00: {
                        return this.enchantingItem();
                    }
                    case PERSONAL_01: {
                        return this.enchantingFuel();
                    }
                    default: {
                        return this.grindstone();
                    }
                }
                break;
            }
            case GRINDSTONE: {
                return this.grindstone();
            }
            case LOOM: {
                return this.loom();
            }
            case SMITHING: {
                if (Bukkit.getDataPackManager().isEnabledByFeature(Material.NETHERITE_UPGRADE_SMITHING_TEMPLATE, (World)Bukkit.getWorlds().get(0))) {
                    switch (slot) {
                        case PERSONAL_00: {
                            return this.smithingTemplate();
                        }
                        case PERSONAL_01: {
                            return this.smithingBase();
                        }
                        case PERSONAL_02: {
                            return this.smithingAddition();
                        }
                        default: {
                            return this.stonecutter();
                        }
                    }
                }
                else {
                    switch (slot) {
                        case PERSONAL_00: {
                            return this.smithingBase();
                        }
                        case PERSONAL_01: {
                            return this.smithingAddition();
                        }
                        default: {
                            return this.stonecutter();
                        }
                    }
                }
                break;
            }
            case STONECUTTER: {
                return this.stonecutter();
            }
            default: {
                return this.inaccessible();
            }
        }
    }
}
