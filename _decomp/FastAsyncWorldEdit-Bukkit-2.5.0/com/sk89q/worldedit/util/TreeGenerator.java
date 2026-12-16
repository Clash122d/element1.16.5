// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util;

import com.google.common.collect.UnmodifiableIterator;
import java.util.Iterator;
import java.util.EnumSet;
import com.google.common.collect.Sets;
import java.util.HashMap;
import java.util.Locale;
import com.sk89q.worldedit.world.block.BlockType;
import java.util.Collections;
import com.google.common.collect.ImmutableList;
import java.util.Set;
import java.util.Map;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import javax.annotation.Nullable;
import com.sk89q.worldedit.MaxChangedBlocksException;
import com.sk89q.worldedit.world.block.BlockState;
import com.sk89q.worldedit.world.block.BlockTypes;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.EditSession;
import java.util.Random;

public final class TreeGenerator
{
    private static final Random RANDOM;
    
    private TreeGenerator() {
    }
    
    private static void makePineTree(final EditSession editSession, BlockVector3 basePosition) throws MaxChangedBlocksException {
        final int trunkHeight = (int)Math.floor(Math.random() * 2.0) + 3;
        final int height = (int)Math.floor(Math.random() * 5.0) + 8;
        final BlockState logBlock = BlockTypes.OAK_LOG.getDefaultState();
        final BlockState leavesBlock = BlockTypes.OAK_LEAVES.getDefaultState();
        for (int i = 0; i < trunkHeight; ++i) {
            if (!setBlockIfAir(editSession, basePosition.add(0, i, 0), logBlock)) {
                return;
            }
        }
        basePosition = basePosition.add(0, trunkHeight, 0);
        for (int i = 0; i < height; ++i) {
            setBlockIfAir(editSession, basePosition.add(0, i, 0), logBlock);
            final double chance = (i == 0 || i == height - 1) ? 0.6 : 1.0;
            setChanceBlockIfAir(editSession, basePosition.add(-1, i, 0), leavesBlock, chance);
            setChanceBlockIfAir(editSession, basePosition.add(1, i, 0), leavesBlock, chance);
            setChanceBlockIfAir(editSession, basePosition.add(0, i, -1), leavesBlock, chance);
            setChanceBlockIfAir(editSession, basePosition.add(0, i, 1), leavesBlock, chance);
            setChanceBlockIfAir(editSession, basePosition.add(1, i, 1), leavesBlock, chance);
            setChanceBlockIfAir(editSession, basePosition.add(-1, i, 1), leavesBlock, chance);
            setChanceBlockIfAir(editSession, basePosition.add(1, i, -1), leavesBlock, chance);
            setChanceBlockIfAir(editSession, basePosition.add(-1, i, -1), leavesBlock, chance);
            if (i != 0 && i != height - 1) {
                for (int j = -2; j <= 2; ++j) {
                    setChanceBlockIfAir(editSession, basePosition.add(-2, i, j), leavesBlock, 0.6);
                }
                for (int j = -2; j <= 2; ++j) {
                    setChanceBlockIfAir(editSession, basePosition.add(2, i, j), leavesBlock, 0.6);
                }
                for (int j = -2; j <= 2; ++j) {
                    setChanceBlockIfAir(editSession, basePosition.add(j, i, -2), leavesBlock, 0.6);
                }
                for (int j = -2; j <= 2; ++j) {
                    setChanceBlockIfAir(editSession, basePosition.add(j, i, 2), leavesBlock, 0.6);
                }
            }
        }
        setBlockIfAir(editSession, basePosition.add(0, height, 0), leavesBlock);
    }
    
    @Nullable
    public static TreeType lookup(final String type) {
        return TreeType.lookup(type);
    }
    
    private static <B extends BlockStateHolder<B>> boolean setChanceBlockIfAir(final EditSession session, final BlockVector3 position, final B block, final double probability) throws MaxChangedBlocksException {
        return Math.random() <= probability && setBlockIfAir(session, position, block);
    }
    
    private static <B extends BlockStateHolder<B>> boolean setBlockIfAir(final EditSession session, final BlockVector3 position, final B block) throws MaxChangedBlocksException {
        return session.getBlock(position).getBlockType().getMaterial().isAir() && session.setBlock(position, block);
    }
    
    static {
        RANDOM = new Random();
    }
    
    public enum TreeType permits TreeGenerator$TreeType$1, TreeGenerator$TreeType$2, TreeGenerator$TreeType$3, TreeGenerator$TreeType$4, TreeGenerator$TreeType$5, TreeGenerator$TreeType$6, TreeGenerator$TreeType$7, TreeGenerator$TreeType$8, TreeGenerator$TreeType$9, TreeGenerator$TreeType$10, TreeGenerator$TreeType$11, TreeGenerator$TreeType$12
    {
        TREE("Oak tree", new String[] { "oak", "tree", "regular" }), 
        BIG_TREE("Large oak tree", new String[] { "largeoak", "bigoak", "big", "bigtree" }), 
        REDWOOD("Spruce tree", new String[] { "spruce", "redwood", "sequoia", "sequoioideae" }), 
        TALL_REDWOOD("Tall spruce tree", new String[] { "tallspruce", "bigspruce", "tallredwood", "tallsequoia", "tallsequoioideae" }), 
        MEGA_REDWOOD("Large spruce tree", new String[] { "largespruce", "megaredwood" }), 
        RANDOM_REDWOOD("Random spruce tree", new String[] { "randspruce", "randredwood", "randomredwood", "anyredwood" }) {
            @Override
            public boolean generate(final EditSession editSession, final BlockVector3 pos) throws MaxChangedBlocksException {
                final TreeType[] choices = { TreeGenerator$TreeType$1.REDWOOD, TreeGenerator$TreeType$1.TALL_REDWOOD, TreeGenerator$TreeType$1.MEGA_REDWOOD };
                return choices[TreeGenerator.RANDOM.nextInt(choices.length)].generate(editSession, pos);
            }
        }, 
        BIRCH("Birch tree", new String[] { "birch", "white", "whitebark" }), 
        TALL_BIRCH("Tall birch tree", new String[] { "tallbirch" }), 
        RANDOM_BIRCH("Random birch tree", new String[] { "randbirch", "randombirch" }) {
            @Override
            public boolean generate(final EditSession editSession, final BlockVector3 pos) throws MaxChangedBlocksException {
                final TreeType[] choices = { TreeGenerator$TreeType$2.BIRCH, TreeGenerator$TreeType$2.TALL_BIRCH };
                return choices[TreeGenerator.RANDOM.nextInt(choices.length)].generate(editSession, pos);
            }
        }, 
        JUNGLE("Jungle tree", new String[] { "jungle" }), 
        SMALL_JUNGLE("Small jungle tree", new String[] { "smalljungle" }), 
        SHORT_JUNGLE("Short jungle tree", new String[] { "shortjungle" }) {
            @Override
            public boolean generate(final EditSession editSession, final BlockVector3 pos) throws MaxChangedBlocksException {
                return TreeGenerator$TreeType$3.SMALL_JUNGLE.generate(editSession, pos);
            }
        }, 
        RANDOM_JUNGLE("Random jungle tree", new String[] { "randjungle", "randomjungle" }) {
            @Override
            public boolean generate(final EditSession editSession, final BlockVector3 pos) throws MaxChangedBlocksException {
                final TreeType[] choices = { TreeGenerator$TreeType$4.JUNGLE, TreeGenerator$TreeType$4.SMALL_JUNGLE };
                return choices[TreeGenerator.RANDOM.nextInt(choices.length)].generate(editSession, pos);
            }
        }, 
        JUNGLE_BUSH("Jungle bush", new String[] { "junglebush", "jungleshrub" }), 
        RED_MUSHROOM("Red mushroom", new String[] { "redmushroom", "redgiantmushroom" }) {
            @Override
            public boolean canGenerateOn(final BlockType type) {
                return type == BlockTypes.MYCELIUM || type == BlockTypes.WARPED_NYLIUM || type == BlockTypes.CRIMSON_NYLIUM || super.canGenerateOn(type);
            }
        }, 
        BROWN_MUSHROOM("Brown mushroom", new String[] { "brownmushroom", "browngiantmushroom" }) {
            @Override
            public boolean canGenerateOn(final BlockType type) {
                return type == BlockTypes.MYCELIUM || type == BlockTypes.WARPED_NYLIUM || type == BlockTypes.CRIMSON_NYLIUM || super.canGenerateOn(type);
            }
        }, 
        CRIMSON_FUNGUS("Crimson fungus", new String[] { "crimsonfungus", "rednethermushroom" }) {
            @Override
            public boolean canGenerateOn(final BlockType type) {
                return type == BlockTypes.MYCELIUM || type == BlockTypes.WARPED_NYLIUM || type == BlockTypes.CRIMSON_NYLIUM || super.canGenerateOn(type);
            }
        }, 
        WARPED_FUNGUS("Warped fungus", new String[] { "warpedfungus", "greennethermushroom" }) {
            @Override
            public boolean canGenerateOn(final BlockType type) {
                return type == BlockTypes.MYCELIUM || type == BlockTypes.WARPED_NYLIUM || type == BlockTypes.CRIMSON_NYLIUM || super.canGenerateOn(type);
            }
        }, 
        RANDOM_MUSHROOM("Random mushroom", new String[] { "randmushroom", "randommushroom" }) {
            @Override
            public boolean generate(final EditSession editSession, final BlockVector3 pos) throws MaxChangedBlocksException {
                final TreeType[] choices = { TreeGenerator$TreeType$9.RED_MUSHROOM, TreeGenerator$TreeType$9.BROWN_MUSHROOM, TreeGenerator$TreeType$9.CRIMSON_FUNGUS, TreeGenerator$TreeType$9.WARPED_FUNGUS };
                return choices[TreeGenerator.RANDOM.nextInt(choices.length)].generate(editSession, pos);
            }
        }, 
        SWAMP("Swamp tree", new String[] { "swamp", "swamptree" }), 
        ACACIA("Acacia tree", new String[] { "acacia" }), 
        AZALEA("Azalea tree", new String[] { "azalea" }), 
        DARK_OAK("Dark oak tree", new String[] { "darkoak" }), 
        PINE("Pine tree", new String[] { "pine" }) {
            @Override
            public boolean generate(final EditSession editSession, final BlockVector3 pos) throws MaxChangedBlocksException {
                if (editSession.getBlockType(pos.getX(), pos.getY(), pos.getZ()).getMaterial().isAir() && this.canGenerateOn(editSession.getBlockType(pos.getX(), pos.getY() - 1, pos.getZ()))) {
                    TreeGenerator.makePineTree(editSession, pos);
                    return true;
                }
                return false;
            }
        }, 
        CHORUS_PLANT("Chorus plant", new String[] { "chorusplant" }) {
            @Override
            public boolean generate(final EditSession editSession, final BlockVector3 pos) throws MaxChangedBlocksException {
                final BlockVector3 down = pos.subtract(0, 1, 0);
                return this.canGenerateOn(editSession.getBlockType(down.getX(), down.getY(), down.getZ())) && editSession.getWorld().generateTree(this, editSession, down);
            }
            
            @Override
            public boolean canGenerateOn(final BlockType type) {
                return type == BlockTypes.END_STONE;
            }
        }, 
        RANDOM("Random tree", new String[] { "rand", "random" }) {
            @Override
            public boolean generate(final EditSession editSession, final BlockVector3 pos) throws MaxChangedBlocksException {
                final TreeType[] choices = TreeType.values();
                return choices[TreeGenerator.RANDOM.nextInt(choices.length)].generate(editSession, pos);
            }
        };
        
        private static final Map<String, TreeType> lookup;
        private static final Set<String> primaryAliases;
        private final String name;
        public final ImmutableList<String> lookupKeys;
        
        private TreeType(final String name, final String[] lookupKeys) {
            this.name = name;
            this.lookupKeys = (ImmutableList<String>)ImmutableList.copyOf((Object[])lookupKeys);
        }
        
        public static Set<String> getAliases() {
            return Collections.unmodifiableSet((Set<? extends String>)TreeType.lookup.keySet());
        }
        
        public static Set<String> getPrimaryAliases() {
            return Collections.unmodifiableSet((Set<? extends String>)TreeType.primaryAliases);
        }
        
        public boolean generate(final EditSession editSession, final BlockVector3 pos) throws MaxChangedBlocksException {
            return editSession.getBlockType(pos.getX(), pos.getY(), pos.getZ()).getMaterial().isAir() && this.canGenerateOn(editSession.getBlockType(pos.getX(), pos.getY() - 1, pos.getZ())) && editSession.getWorld().generateTree(this, editSession, pos);
        }
        
        public boolean canGenerateOn(final BlockType type) {
            return type == BlockTypes.DIRT || type == BlockTypes.GRASS_BLOCK || type == BlockTypes.PODZOL || type == BlockTypes.COARSE_DIRT || type == BlockTypes.MOSS_BLOCK || type == BlockTypes.ROOTED_DIRT || type == BlockTypes.MUD;
        }
        
        public String getName() {
            return this.name;
        }
        
        @Nullable
        public static TreeType lookup(final String name) {
            return TreeType.lookup.get(name.toLowerCase(Locale.ROOT));
        }
        
        static {
            lookup = new HashMap<String, TreeType>();
            primaryAliases = Sets.newHashSet();
            for (final TreeType type : EnumSet.allOf(TreeType.class)) {
                for (final String key : type.lookupKeys) {
                    TreeType.lookup.put(key, type);
                }
                if (type.lookupKeys.size() > 0) {
                    TreeType.primaryAliases.add((String)type.lookupKeys.get(0));
                }
            }
        }
    }
}
