// 
// Decompiled by Procyon v0.6.0
// 

package com.froobworld.saml.utils;

import org.bukkit.entity.Raider;
import org.bukkit.entity.Fish;
import org.bukkit.persistence.PersistentDataHolder;
import org.bukkit.entity.Mob;
import java.util.function.Consumer;
import org.bukkit.World;
import org.bukkit.entity.Animals;

public class CompatibilityUtils
{
    public static final boolean ANIMAL_LOVE_MODE;
    public static final boolean USE_PAPER_GET_CHUNK_ASYNC;
    public static final boolean MOB_TARGET;
    public static final boolean PERSISTENT_DATA;
    public static final boolean FISH_EXIST;
    public static final boolean RAIDERS_EXIST;
    
    static {
        boolean loveModeMethodExists;
        try {
            Animals.class.getMethod("isLoveMode", (Class<?>[])new Class[0]);
            loveModeMethodExists = true;
        }
        catch (final NoSuchMethodException e) {
            loveModeMethodExists = false;
        }
        ANIMAL_LOVE_MODE = loveModeMethodExists;
        boolean asyncChunkGetMethodExists;
        try {
            World.class.getMethod("getChunkAtAsync", Integer.TYPE, Integer.TYPE, Consumer.class);
            asyncChunkGetMethodExists = true;
        }
        catch (final NoSuchMethodException e2) {
            asyncChunkGetMethodExists = false;
        }
        USE_PAPER_GET_CHUNK_ASYNC = asyncChunkGetMethodExists;
        boolean mobClassExists;
        try {
            Mob.class.getClass();
            mobClassExists = true;
        }
        catch (final NoClassDefFoundError e3) {
            mobClassExists = false;
        }
        MOB_TARGET = mobClassExists;
        boolean persistentDataHolderClassExists;
        try {
            PersistentDataHolder.class.getClass();
            persistentDataHolderClassExists = true;
        }
        catch (final NoClassDefFoundError e4) {
            persistentDataHolderClassExists = false;
        }
        PERSISTENT_DATA = persistentDataHolderClassExists;
        boolean fishExist;
        try {
            Fish.class.getClass();
            fishExist = true;
        }
        catch (final NoClassDefFoundError e5) {
            fishExist = false;
        }
        FISH_EXIST = fishExist;
        boolean raidersExist;
        try {
            Raider.class.getClass();
            raidersExist = true;
        }
        catch (final NoClassDefFoundError e6) {
            raidersExist = false;
        }
        RAIDERS_EXIST = raidersExist;
    }
}
