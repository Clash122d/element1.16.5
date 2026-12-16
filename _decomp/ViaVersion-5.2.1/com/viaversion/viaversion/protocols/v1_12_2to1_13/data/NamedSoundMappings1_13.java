// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_12_2to1_13.data;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class NamedSoundMappings1_13
{
    private static final Map<String, String> oldToNew;
    
    public static String getNewId(final String old) {
        final String newId = NamedSoundMappings1_13.oldToNew.get(old);
        return (newId != null) ? newId : old.toLowerCase(Locale.ROOT);
    }
    
    static {
        (oldToNew = new HashMap<String, String>()).put("block.cloth.break", "block.wool.break");
        NamedSoundMappings1_13.oldToNew.put("block.cloth.fall", "block.wool.fall");
        NamedSoundMappings1_13.oldToNew.put("block.cloth.hit", "block.wool.hit");
        NamedSoundMappings1_13.oldToNew.put("block.cloth.place", "block.wool.place");
        NamedSoundMappings1_13.oldToNew.put("block.cloth.step", "block.wool.step");
        NamedSoundMappings1_13.oldToNew.put("block.enderchest.close", "block.ender_chest.close");
        NamedSoundMappings1_13.oldToNew.put("block.enderchest.open", "block.ender_chest.open");
        NamedSoundMappings1_13.oldToNew.put("block.metal_pressureplate.click_off", "block.metal_pressure_plate.click_off");
        NamedSoundMappings1_13.oldToNew.put("block.metal_pressureplate.click_on", "block.metal_pressure_plate.click_on");
        NamedSoundMappings1_13.oldToNew.put("block.note.basedrum", "block.note_block.basedrum");
        NamedSoundMappings1_13.oldToNew.put("block.note.bass", "block.note_block.bass");
        NamedSoundMappings1_13.oldToNew.put("block.note.bell", "block.note_block.bell");
        NamedSoundMappings1_13.oldToNew.put("block.note.chime", "block.note_block.chime");
        NamedSoundMappings1_13.oldToNew.put("block.note.flute", "block.note_block.flute");
        NamedSoundMappings1_13.oldToNew.put("block.note.guitar", "block.note_block.guitar");
        NamedSoundMappings1_13.oldToNew.put("block.note.harp", "block.note_block.harp");
        NamedSoundMappings1_13.oldToNew.put("block.note.hat", "block.note_block.hat");
        NamedSoundMappings1_13.oldToNew.put("block.note.pling", "block.note_block.pling");
        NamedSoundMappings1_13.oldToNew.put("block.note.snare", "block.note_block.snare");
        NamedSoundMappings1_13.oldToNew.put("block.note.xylophone", "block.note_block.xylophone");
        NamedSoundMappings1_13.oldToNew.put("block.slime.break", "block.slime_block.break");
        NamedSoundMappings1_13.oldToNew.put("block.slime.fall", "block.slime_block.fall");
        NamedSoundMappings1_13.oldToNew.put("block.slime.hit", "block.slime_block.hit");
        NamedSoundMappings1_13.oldToNew.put("block.slime.place", "block.slime_block.place");
        NamedSoundMappings1_13.oldToNew.put("block.slime.step", "block.slime_block.step");
        NamedSoundMappings1_13.oldToNew.put("block.stone_pressureplate.click_off", "block.stone_pressure_plate.click_off");
        NamedSoundMappings1_13.oldToNew.put("block.stone_pressureplate.click_on", "block.stone_pressure_plate.click_on");
        NamedSoundMappings1_13.oldToNew.put("block.waterlily.place", "block.lily_pad.place");
        NamedSoundMappings1_13.oldToNew.put("block.wood_pressureplate.click_off", "block.wooden_pressure_plate.click_off");
        NamedSoundMappings1_13.oldToNew.put("block.wood_button.click_on", "block.wooden_button.click_on");
        NamedSoundMappings1_13.oldToNew.put("block.wood_button.click_off", "block.wooden_button.click_off");
        NamedSoundMappings1_13.oldToNew.put("block.wood_pressureplate.click_on", "block.wooden_pressure_plate.click_on");
        NamedSoundMappings1_13.oldToNew.put("entity.armorstand.break", "entity.armor_stand.break");
        NamedSoundMappings1_13.oldToNew.put("entity.armorstand.fall", "entity.armor_stand.fall");
        NamedSoundMappings1_13.oldToNew.put("entity.armorstand.hit", "entity.armor_stand.hit");
        NamedSoundMappings1_13.oldToNew.put("entity.armorstand.place", "entity.armor_stand.place");
        NamedSoundMappings1_13.oldToNew.put("entity.bobber.retrieve", "entity.fishing_bobber.retrieve");
        NamedSoundMappings1_13.oldToNew.put("entity.bobber.splash", "entity.fishing_bobber.splash");
        NamedSoundMappings1_13.oldToNew.put("entity.bobber.throw", "entity.fishing_bobber.throw");
        NamedSoundMappings1_13.oldToNew.put("entity.enderdragon.ambient", "entity.ender_dragon.ambient");
        NamedSoundMappings1_13.oldToNew.put("entity.enderdragon.death", "entity.ender_dragon.death");
        NamedSoundMappings1_13.oldToNew.put("entity.enderdragon.flap", "entity.ender_dragon.flap");
        NamedSoundMappings1_13.oldToNew.put("entity.enderdragon.growl", "entity.ender_dragon.growl");
        NamedSoundMappings1_13.oldToNew.put("entity.enderdragon.hurt", "entity.ender_dragon.hurt");
        NamedSoundMappings1_13.oldToNew.put("entity.enderdragon.shoot", "entity.ender_dragon.shoot");
        NamedSoundMappings1_13.oldToNew.put("entity.enderdragon_fireball.explode", "entity.dragon_fireball.explode");
        NamedSoundMappings1_13.oldToNew.put("entity.endereye.death", "entity.ender_eye.death");
        NamedSoundMappings1_13.oldToNew.put("entity.endereye.launch", "entity.ender_eye.launch");
        NamedSoundMappings1_13.oldToNew.put("entity.endermen.ambient", "entity.enderman.ambient");
        NamedSoundMappings1_13.oldToNew.put("entity.endermen.death", "entity.enderman.death");
        NamedSoundMappings1_13.oldToNew.put("entity.endermen.hurt", "entity.enderman.hurt");
        NamedSoundMappings1_13.oldToNew.put("entity.endermen.scream", "entity.enderman.scream");
        NamedSoundMappings1_13.oldToNew.put("entity.endermen.stare", "entity.enderman.stare");
        NamedSoundMappings1_13.oldToNew.put("entity.endermen.teleport", "entity.enderman.teleport");
        NamedSoundMappings1_13.oldToNew.put("entity.enderpearl.throw", "entity.ender_pearl.throw");
        NamedSoundMappings1_13.oldToNew.put("entity.evocation_illager.ambient", "entity.evoker.ambient");
        NamedSoundMappings1_13.oldToNew.put("entity.evocation_illager.cast_spell", "entity.evoker.cast_spell");
        NamedSoundMappings1_13.oldToNew.put("entity.evocation_illager.death", "entity.evoker.death");
        NamedSoundMappings1_13.oldToNew.put("entity.evocation_illager.hurt", "entity.evoker.hurt");
        NamedSoundMappings1_13.oldToNew.put("entity.evocation_illager.prepare_attack", "entity.evoker.prepare_attack");
        NamedSoundMappings1_13.oldToNew.put("entity.evocation_illager.prepare_summon", "entity.evoker.prepare_summon");
        NamedSoundMappings1_13.oldToNew.put("entity.evocation_illager.prepare_wololo", "entity.evoker.prepare_wololo");
        NamedSoundMappings1_13.oldToNew.put("entity.firework.blast", "entity.firework_rocket.blast");
        NamedSoundMappings1_13.oldToNew.put("entity.firework.blast_far", "entity.firework_rocket.blast_far");
        NamedSoundMappings1_13.oldToNew.put("entity.firework.large_blast", "entity.firework_rocket.large_blast");
        NamedSoundMappings1_13.oldToNew.put("entity.firework.large_blast_far", "entity.firework_rocket.large_blast_far");
        NamedSoundMappings1_13.oldToNew.put("entity.firework.launch", "entity.firework_rocket.launch");
        NamedSoundMappings1_13.oldToNew.put("entity.firework.shoot", "entity.firework_rocket.shoot");
        NamedSoundMappings1_13.oldToNew.put("entity.firework.twinkle", "entity.firework_rocket.twinkle");
        NamedSoundMappings1_13.oldToNew.put("entity.firework.twinkle_far", "entity.firework_rocket.twinkle_far");
        NamedSoundMappings1_13.oldToNew.put("entity.illusion_illager.ambient", "entity.illusioner.ambient");
        NamedSoundMappings1_13.oldToNew.put("entity.illusion_illager.cast_spell", "entity.illusioner.cast_spell");
        NamedSoundMappings1_13.oldToNew.put("entity.illusion_illager.death", "entity.illusioner.death");
        NamedSoundMappings1_13.oldToNew.put("entity.illusion_illager.hurt", "entity.illusioner.hurt");
        NamedSoundMappings1_13.oldToNew.put("entity.illusion_illager.mirror_move", "entity.illusioner.mirror_move");
        NamedSoundMappings1_13.oldToNew.put("entity.illusion_illager.prepare_blindness", "entity.illusioner.prepare_blindness");
        NamedSoundMappings1_13.oldToNew.put("entity.illusion_illager.prepare_mirror", "entity.illusioner.prepare_mirror");
        NamedSoundMappings1_13.oldToNew.put("entity.irongolem.attack", "entity.iron_golem.attack");
        NamedSoundMappings1_13.oldToNew.put("entity.irongolem.death", "entity.iron_golem.death");
        NamedSoundMappings1_13.oldToNew.put("entity.irongolem.hurt", "entity.iron_golem.hurt");
        NamedSoundMappings1_13.oldToNew.put("entity.irongolem.step", "entity.iron_golem.step");
        NamedSoundMappings1_13.oldToNew.put("entity.itemframe.add_item", "entity.item_frame.add_item");
        NamedSoundMappings1_13.oldToNew.put("entity.itemframe.break", "entity.item_frame.break");
        NamedSoundMappings1_13.oldToNew.put("entity.itemframe.place", "entity.item_frame.place");
        NamedSoundMappings1_13.oldToNew.put("entity.itemframe.remove_item", "entity.item_frame.remove_item");
        NamedSoundMappings1_13.oldToNew.put("entity.itemframe.rotate_item", "entity.item_frame.rotate_item");
        NamedSoundMappings1_13.oldToNew.put("entity.leashknot.break", "entity.leash_knot.break");
        NamedSoundMappings1_13.oldToNew.put("entity.leashknot.place", "entity.leash_knot.place");
        NamedSoundMappings1_13.oldToNew.put("entity.lightning.impact", "entity.lightning_bolt.impact");
        NamedSoundMappings1_13.oldToNew.put("entity.lightning.thunder", "entity.lightning_bolt.thunder");
        NamedSoundMappings1_13.oldToNew.put("entity.lingeringpotion.throw", "entity.lingering_potion.throw");
        NamedSoundMappings1_13.oldToNew.put("entity.magmacube.death", "entity.magma_cube.death");
        NamedSoundMappings1_13.oldToNew.put("entity.magmacube.hurt", "entity.magma_cube.hurt");
        NamedSoundMappings1_13.oldToNew.put("entity.magmacube.jump", "entity.magma_cube.jump");
        NamedSoundMappings1_13.oldToNew.put("entity.magmacube.squish", "entity.magma_cube.squish");
        NamedSoundMappings1_13.oldToNew.put("entity.parrot.imitate.enderdragon", "entity.parrot.imitate.ender_dragon");
        NamedSoundMappings1_13.oldToNew.put("entity.parrot.imitate.evocation_illager", "entity.parrot.imitate.evoker");
        NamedSoundMappings1_13.oldToNew.put("entity.parrot.imitate.illusion_illager", "entity.parrot.imitate.illusioner");
        NamedSoundMappings1_13.oldToNew.put("entity.parrot.imitate.magmacube", "entity.parrot.imitate.magma_cube");
        NamedSoundMappings1_13.oldToNew.put("entity.parrot.imitate.vindication_illager", "entity.parrot.imitate.vindicator");
        NamedSoundMappings1_13.oldToNew.put("entity.player.splash.highspeed", "entity.player.splash.high_speed");
        NamedSoundMappings1_13.oldToNew.put("entity.polar_bear.baby_ambient", "entity.polar_bear.ambient_baby");
        NamedSoundMappings1_13.oldToNew.put("entity.small_magmacube.death", "entity.magma_cube.death_small");
        NamedSoundMappings1_13.oldToNew.put("entity.small_magmacube.hurt", "entity.magma_cube.hurt_small");
        NamedSoundMappings1_13.oldToNew.put("entity.small_magmacube.squish", "entity.magma_cube.squish_small");
        NamedSoundMappings1_13.oldToNew.put("entity.small_slime.death", "entity.slime.death_small");
        NamedSoundMappings1_13.oldToNew.put("entity.small_slime.hurt", "entity.slime.hurt_small");
        NamedSoundMappings1_13.oldToNew.put("entity.small_slime.jump", "entity.slime.jump_small");
        NamedSoundMappings1_13.oldToNew.put("entity.small_slime.squish", "entity.slime.squish_small");
        NamedSoundMappings1_13.oldToNew.put("entity.snowman.ambient", "entity.snow_golem.ambient");
        NamedSoundMappings1_13.oldToNew.put("entity.snowman.death", "entity.snow_golem.death");
        NamedSoundMappings1_13.oldToNew.put("entity.snowman.hurt", "entity.snow_golem.hurt");
        NamedSoundMappings1_13.oldToNew.put("entity.snowman.shoot", "entity.snow_golem.shoot");
        NamedSoundMappings1_13.oldToNew.put("entity.villager.trading", "entity.villager.trade");
        NamedSoundMappings1_13.oldToNew.put("entity.vindication_illager.ambient", "entity.vindicator.ambient");
        NamedSoundMappings1_13.oldToNew.put("entity.vindication_illager.death", "entity.vindicator.death");
        NamedSoundMappings1_13.oldToNew.put("entity.vindication_illager.hurt", "entity.vindicator.hurt");
        NamedSoundMappings1_13.oldToNew.put("entity.zombie.attack_door_wood", "entity.zombie.attack_wooden_door");
        NamedSoundMappings1_13.oldToNew.put("entity.zombie.break_door_wood", "entity.zombie.break_wooden_door");
        NamedSoundMappings1_13.oldToNew.put("entity.zombie_pig.ambient", "entity.zombie_pigman.ambient");
        NamedSoundMappings1_13.oldToNew.put("entity.zombie_pig.angry", "entity.zombie_pigman.angry");
        NamedSoundMappings1_13.oldToNew.put("entity.zombie_pig.death", "entity.zombie_pigman.death");
        NamedSoundMappings1_13.oldToNew.put("entity.zombie_pig.hurt", "entity.zombie_pigman.hurt");
        NamedSoundMappings1_13.oldToNew.put("record.11", "music_disc.11");
        NamedSoundMappings1_13.oldToNew.put("record.13", "music_disc.13");
        NamedSoundMappings1_13.oldToNew.put("record.blocks", "music_disc.blocks");
        NamedSoundMappings1_13.oldToNew.put("record.cat", "music_disc.cat");
        NamedSoundMappings1_13.oldToNew.put("record.chirp", "music_disc.chirp");
        NamedSoundMappings1_13.oldToNew.put("record.far", "music_disc.far");
        NamedSoundMappings1_13.oldToNew.put("record.mall", "music_disc.mall");
        NamedSoundMappings1_13.oldToNew.put("record.mellohi", "music_disc.mellohi");
        NamedSoundMappings1_13.oldToNew.put("record.stal", "music_disc.stal");
        NamedSoundMappings1_13.oldToNew.put("record.strad", "music_disc.strad");
        NamedSoundMappings1_13.oldToNew.put("record.wait", "music_disc.wait");
        NamedSoundMappings1_13.oldToNew.put("record.ward", "music_disc.ward");
    }
}
