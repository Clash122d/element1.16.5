// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.compat;

public class SoundCompat
{
    public static Compat<String> ENDERMAN_TELEPORT;
    public static Compat<String> ITEM_PICKUP;
    public static Compat<String> THORNS_HIT;
    public static Compat<String> LEVEL_UP;
    public static Compat<String> FALL_BIG;
    public static Compat<String> LEVEL_DOWN;
    
    static {
        SoundCompat.ENDERMAN_TELEPORT = new Compat<String>().d("mob.endermen.portal").v("1.9", "entity.endermen.teleport").v("1.13", "entity.enderman.teleport").search();
        SoundCompat.ITEM_PICKUP = new Compat<String>().d("random.pop").v("1.9", "entity.item.pickup").search();
        SoundCompat.THORNS_HIT = new Compat<String>().d("damage.thorns").v("1.9", "enchant.thorns.hit").search();
        SoundCompat.LEVEL_UP = new Compat<String>().d("LEVEL_UP").v("1.9", "ENTITY_PLAYER_LEVELUP").search();
        SoundCompat.FALL_BIG = new Compat<String>().d("FALL_BIG").v("1.9", "ENTITY_HOSTILE_BIG_FALL").search();
        SoundCompat.LEVEL_DOWN = new Compat<String>().d("ANVIL_BREAK").v("1.9", "ENTITY_WITHER_BREAK_BLOCK").search();
    }
}
