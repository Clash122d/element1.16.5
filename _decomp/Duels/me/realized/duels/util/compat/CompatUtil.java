// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.util.compat;

import org.bukkit.event.block.BlockCanBuildEvent;
import org.bukkit.entity.LivingEntity;
import org.bukkit.plugin.Plugin;
import org.bukkit.entity.Player;
import me.realized.duels.util.reflect.ReflectionUtil;
import org.bukkit.inventory.meta.ItemMeta;
import org.jetbrains.annotations.Contract;

public final class CompatUtil
{
    private static final boolean ATTRIBUTES;
    private static final boolean ITEM_FLAGS;
    private static final boolean SEND_TITLE;
    private static final boolean HIDE_PLAYER;
    private static final boolean SET_COLLIDABLE;
    private static final boolean GET_PLAYER;
    
    private CompatUtil() {
    }
    
    @Contract("-> false")
    public static boolean is1_13() {
        return false;
    }
    
    @Contract("-> true")
    public static boolean isPre1_14() {
        return true;
    }
    
    @Contract("-> true")
    public static boolean isPre1_13() {
        return true;
    }
    
    @Contract("-> false")
    public static boolean isPre1_12() {
        return false;
    }
    
    @Contract("-> false")
    public static boolean isPre1_10() {
        return false;
    }
    
    @Contract("-> false")
    public static boolean isPre1_9() {
        return false;
    }
    
    public static boolean hasAttributes() {
        return CompatUtil.ATTRIBUTES;
    }
    
    public static boolean hasItemFlag() {
        return CompatUtil.ITEM_FLAGS;
    }
    
    public static boolean hasSendTitle() {
        return CompatUtil.SEND_TITLE;
    }
    
    public static boolean hasHidePlayer() {
        return CompatUtil.HIDE_PLAYER;
    }
    
    public static boolean hasSetCollidable() {
        return CompatUtil.SET_COLLIDABLE;
    }
    
    public static boolean hasGetPlayer() {
        return CompatUtil.GET_PLAYER;
    }
    
    static {
        ATTRIBUTES = (ReflectionUtil.getMethodUnsafe(ItemMeta.class, "getAttributeModifiers", (Class<?>[])new Class[0]) != null);
        ITEM_FLAGS = (ReflectionUtil.getClassUnsafe("org.bukkit.inventory.ItemFlag") != null);
        SEND_TITLE = (ReflectionUtil.getMethodUnsafe(Player.class, "sendTitle", String.class, String.class, Integer.TYPE, Integer.TYPE, Integer.TYPE) != null);
        HIDE_PLAYER = (ReflectionUtil.getMethodUnsafe(Player.class, "hidePlayer", Plugin.class, Player.class) != null);
        SET_COLLIDABLE = (ReflectionUtil.getMethodUnsafe(LivingEntity.class, "setCollidable", Boolean.TYPE) != null);
        GET_PLAYER = (ReflectionUtil.getMethodUnsafe(BlockCanBuildEvent.class, "getPlayer", (Class<?>[])new Class[0]) != null);
    }
}
