// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.compat;

public class ParticleCompat
{
    public static Compat<String> VILLAGER_HAPPY;
    public static Compat<String> VILLAGER_ANGRY;
    public static Compat<String> BARRIER;
    public static Compat<String> ITEM_CRACK;
    public static Compat<String> BLOCK_CRACK;
    public static Compat<String> SPELL_WITCH;
    public static Compat<String> SPELL_INSTANT;
    public static Compat<String> CRIT_MAGIC;
    public static Compat<String> CRIT;
    public static Compat<String> HEART;
    public static Compat<String> WATER_SPLASH;
    public static Compat<String> SMOKE_LARGE;
    public static Compat<Object> RED_WOOL_DATA;
    public static Compat<Object> LIME_GREEN_WOOL_DATA;
    public static Compat<Object> REDSTONE_BLOCK_DATA;
    public static Compat<Object> BARRIER_BLOCK_DATA;
    
    static {
        ParticleCompat.VILLAGER_HAPPY = new Compat<String>().d("happyVillager").v("1.8", "VILLAGER_HAPPY").v("1.13", "happy_villager").search();
        ParticleCompat.VILLAGER_ANGRY = new Compat<String>().d("angryVillager").v("1.8", "VILLAGER_ANGRY").v("1.13", "angry_villager").search();
        ParticleCompat.BARRIER = new Compat<String>().d("spell").v("1.8", "BARRIER").v("1.13", "barrier").v("1.18", "block_marker").search();
        ParticleCompat.ITEM_CRACK = new Compat<String>().d("iconcrack_").v("1.8", "ITEM_CRACK").v("1.13", "item").search();
        ParticleCompat.BLOCK_CRACK = new Compat<String>().d("blockcrack").v("1.8", "BLOCK_CRACK").v("1.13", "block").search();
        ParticleCompat.SPELL_WITCH = new Compat<String>().d("spell").v("1.8", "SPELL_WITCH").v("1.13", "witch").search();
        ParticleCompat.SPELL_INSTANT = new Compat<String>().d("instantSpell").v("1.8", "SPELL_INSTANT").v("1.13", "instant_effect").search();
        ParticleCompat.CRIT_MAGIC = new Compat<String>().d("magicCrit").v("1.8", "CRIT_MAGIC").v("1.13", "enchanted_hit").search();
        ParticleCompat.CRIT = new Compat<String>().d("crit").v("1.8", "CRIT").v("1.13", "crit").search();
        ParticleCompat.HEART = new Compat<String>().d("heart").v("1.8", "HEART").v("1.13", "heart").search();
        ParticleCompat.WATER_SPLASH = new Compat<String>().d("splash").v("1.8", "WATER_SPLASH").v("1.13", "splash").search();
        ParticleCompat.SMOKE_LARGE = new Compat<String>().d("largesmoke").v("1.8", "SMOKE_LARGE").v("1.13", "large_smoke").search();
        ParticleCompat.RED_WOOL_DATA = (Compat<Object>)new Compat<Integer>().d(4447).v("1.8", (Integer)(Object)new int[] { 351, 1 }).v("1.13", (Integer)"rose_red").v("1.14", (Integer)"red_dye").search();
        ParticleCompat.LIME_GREEN_WOOL_DATA = (Compat<Object>)new Compat<Integer>().d(41311).v("1.8", (Integer)(Object)new int[] { 351, 10 }).v("1.13", (Integer)"lime_dye").search();
        ParticleCompat.REDSTONE_BLOCK_DATA = (Compat<Object>)new Compat<Integer>().d(152).v("1.8", (Integer)(Object)new int[] { 152 }).v("1.13", (Integer)"redstone_block").search();
        ParticleCompat.BARRIER_BLOCK_DATA = (Compat<Object>)new Compat<Integer>().d(166).v("1.8", (Integer)(Object)new int[] { 166 }).v("1.13", (Integer)"barrier").search();
    }
}
