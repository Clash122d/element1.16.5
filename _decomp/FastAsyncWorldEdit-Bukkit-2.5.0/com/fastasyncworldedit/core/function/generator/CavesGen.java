// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.function.generator;

import java.util.Objects;
import com.sk89q.worldedit.world.block.BlockType;
import com.sk89q.worldedit.world.block.BlockState;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.sk89q.worldedit.world.block.BlockTypes;
import com.fastasyncworldedit.core.util.MathMan;
import com.sk89q.worldedit.WorldEditException;
import java.util.concurrent.ThreadLocalRandom;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.math.BlockVector2;

public class CavesGen extends GenBase
{
    private final boolean evenCaveDistribution = false;
    private int caveFrequency;
    private int caveRarity;
    private int caveMinAltitude;
    private int caveMaxAltitude;
    private int caveSystemFrequency;
    private int individualCaveRarity;
    private int caveSystemPocketChance;
    private int caveSystemPocketMinSize;
    private int caveSystemPocketMaxSize;
    
    public CavesGen(final int caveSize) {
        super(caveSize);
        this.caveFrequency = 40;
        this.caveRarity = 7;
        this.caveMinAltitude = 8;
        this.caveMaxAltitude = 127;
        this.caveSystemFrequency = 1;
        this.individualCaveRarity = 25;
        this.caveSystemPocketChance = 0;
        this.caveSystemPocketMinSize = 0;
        this.caveSystemPocketMaxSize = 3;
    }
    
    public CavesGen(final int caveSize, final int caveFrequency, final int caveRarity, final int caveMinAltitude, final int caveMaxAltitude, final int caveSystemFrequency, final int individualCaveRarity, final int caveSystemPocketChance, final int caveSystemPocketMinSize, final int caveSystemPocketMaxSize) {
        super(caveSize);
        this.caveFrequency = 40;
        this.caveRarity = 7;
        this.caveMinAltitude = 8;
        this.caveMaxAltitude = 127;
        this.caveSystemFrequency = 1;
        this.individualCaveRarity = 25;
        this.caveSystemPocketChance = 0;
        this.caveSystemPocketMinSize = 0;
        this.caveSystemPocketMaxSize = 3;
        this.caveFrequency = caveFrequency;
        this.caveRarity = caveRarity;
        this.caveMinAltitude = caveMinAltitude;
        this.caveMaxAltitude = caveMaxAltitude;
        this.caveSystemFrequency = caveSystemFrequency;
        this.individualCaveRarity = individualCaveRarity;
        this.caveSystemPocketChance = caveSystemPocketChance;
        this.caveSystemPocketMinSize = caveSystemPocketMinSize;
        this.caveSystemPocketMaxSize = caveSystemPocketMaxSize;
    }
    
    protected void generateLargeCaveNode(final long seed, final BlockVector2 pos, final Extent chunk, final double x, final double y, final double z) throws WorldEditException {
        this.generateCaveNode(seed, pos, chunk, x, y, z, 1.0 + ThreadLocalRandom.current().nextDouble() * 6.0, 0.0, 0.0, -1, -1, 0.5);
    }
    
    protected void generateCaveNode(final long seed, final BlockVector2 chunkPos, final Extent chunk, double x, double y, double z, final double paramdouble1, double paramdouble2, double paramdouble3, int angle, int maxAngle, final double paramDouble4) throws WorldEditException {
        final int bx = chunkPos.getBlockX() << 4;
        final int bz = chunkPos.getBlockZ() << 4;
        final double real_x = bx + 7;
        final double real_z = bz + 7;
        double f1 = 0.0;
        double f2 = 0.0;
        if (maxAngle <= 0) {
            final int checkAreaSize = this.getCheckAreaSize() * 16 - 16;
            maxAngle = checkAreaSize - ThreadLocalRandom.current().nextInt(checkAreaSize / 4);
        }
        boolean isLargeCave = false;
        if (angle == -1) {
            angle = maxAngle / 2;
            isLargeCave = true;
        }
        final int j = ThreadLocalRandom.current().nextInt(maxAngle / 2) + maxAngle / 4;
        final int k = (ThreadLocalRandom.current().nextInt(6) == 0) ? 1 : 0;
        while (angle < maxAngle) {
            final double d3 = 1.5 + MathMan.sinInexact(angle * 3.141592653589793 / maxAngle) * paramdouble1 * 1.0;
            final double d4 = d3 * paramDouble4;
            final double f3 = MathMan.cosInexact(paramdouble3);
            final double f4 = MathMan.sinInexact(paramdouble3);
            x += MathMan.cosInexact(paramdouble2) * f3;
            y += f4;
            z += MathMan.sinInexact(paramdouble2) * f3;
            if (k != 0) {
                paramdouble3 *= 0.9200000166893005;
            }
            else {
                paramdouble3 *= 0.699999988079071;
            }
            paramdouble3 += f2 * 0.10000000149011612;
            paramdouble2 += f1 * 0.10000000149011612;
            f2 *= 0.8999999761581421;
            f1 *= 0.75;
            f2 += (ThreadLocalRandom.current().nextDouble() - ThreadLocalRandom.current().nextDouble()) * ThreadLocalRandom.current().nextDouble() * 2.0;
            f1 += (ThreadLocalRandom.current().nextDouble() - ThreadLocalRandom.current().nextDouble()) * ThreadLocalRandom.current().nextDouble() * 4.0;
            if (!isLargeCave && angle == j && paramdouble1 > 1.0 && maxAngle > 0) {
                this.generateCaveNode(ThreadLocalRandom.current().nextLong(), chunkPos, chunk, x, y, z, ThreadLocalRandom.current().nextDouble() * 0.5 + 0.5, paramdouble2 - 1.5707963267948966, paramdouble3 / 3.0, angle, maxAngle, 1.0);
                this.generateCaveNode(ThreadLocalRandom.current().nextLong(), chunkPos, chunk, x, y, z, ThreadLocalRandom.current().nextDouble() * 0.5 + 0.5, paramdouble2 + 1.5707963267948966, paramdouble3 / 3.0, angle, maxAngle, 1.0);
                return;
            }
            if (isLargeCave || ThreadLocalRandom.current().nextInt(4) != 0) {
                final double d5 = x - real_x;
                final double d6 = z - real_z;
                final double d7 = maxAngle - angle;
                final double d8 = paramdouble1 + 2.0 + 16.0;
                if (d5 * d5 + d6 * d6 - d7 * d7 > d8 * d8) {
                    return;
                }
                if (x >= real_x - 16.0 - d3 * 2.0 && z >= real_z - 16.0 - d3 * 2.0 && x <= real_x + 16.0 + d3 * 2.0) {
                    if (z <= real_z + 16.0 + d3 * 2.0) {
                        int m = (int)(x - d3) - bx - 1;
                        int n = (int)(x + d3) - bx + 1;
                        int i1 = (int)(y - d4) - 1;
                        int i2 = (int)(y + d4) + 1;
                        int i3 = (int)(z - d3) - bz - 1;
                        int i4 = (int)(z + d3) - bz + 1;
                        if (m < 0) {
                            m = 0;
                        }
                        if (n > 16) {
                            n = 16;
                        }
                        if (i1 < chunk.getMinY() + 1) {
                            i1 = chunk.getMinY();
                        }
                        if (i2 >= chunk.getMaxY() - 8) {
                            i2 = chunk.getMaxY() - 8;
                        }
                        if (i3 < 0) {
                            i3 = 0;
                        }
                        if (i4 > 16) {
                            i4 = 16;
                        }
                        boolean waterFound = false;
                        for (int local_x = m; !waterFound && local_x < n; ++local_x) {
                            for (int local_z = i3; !waterFound && local_z < i4; ++local_z) {
                                for (int local_y = i2 + 1; !waterFound && local_y >= i1 - 1; --local_y) {
                                    if (local_y < chunk.getMaxY()) {
                                        final BlockState material = chunk.getBlock(bx + local_x, local_y, bz + local_z);
                                        if (material.getBlockType() == BlockTypes.WATER) {
                                            waterFound = true;
                                        }
                                        if (local_y != i1 - 1 && local_x != m && local_x != n - 1 && local_z != i3 && local_z != i4 - 1) {
                                            local_y = i1;
                                        }
                                    }
                                }
                            }
                        }
                        if (!waterFound) {
                            for (int local_x = m; local_x < n; ++local_x) {
                                final double d9 = (local_x + bx + 0.5 - x) / d3;
                                for (int local_z2 = i3; local_z2 < i4; ++local_z2) {
                                    final double d10 = (local_z2 + bz + 0.5 - z) / d3;
                                    boolean grassFound = false;
                                    if (d9 * d9 + d10 * d10 < 1.0) {
                                        for (int local_y2 = i2; local_y2 > i1; --local_y2) {
                                            final double d11 = (local_y2 - 1 + 0.5 - y) / d4;
                                            if (d11 > -0.7 && d9 * d9 + d11 * d11 + d10 * d10 < 1.0) {
                                                final BlockState material2 = chunk.getBlock(bx + local_x, local_y2, bz + local_z2);
                                                final BlockState materialAbove = chunk.getBlock(bx + local_x, local_y2 + 1, bz + local_z2);
                                                final BlockType blockType = material2.getBlockType();
                                                final String id = blockType.getId();
                                                switch (id) {
                                                    case "minecraft:mycelium":
                                                    case "minecraft:grass_block": {
                                                        grassFound = true;
                                                        break;
                                                    }
                                                }
                                                if (this.isSuitableBlock(material2, materialAbove)) {
                                                    if (local_y2 - 1 < 10) {
                                                        chunk.setBlock(bx + local_x, local_y2, bz + local_z2, BlockTypes.LAVA.getDefaultState());
                                                    }
                                                    else {
                                                        chunk.setBlock(bx + local_x, local_y2, bz + local_z2, BlockTypes.CAVE_AIR.getDefaultState());
                                                        if (grassFound) {
                                                            final BlockState block = chunk.getBlock(bx + local_x, local_y2 - 1, bz + local_z2);
                                                            if (block.getBlockType() == BlockTypes.DIRT) {
                                                                chunk.setBlock(bx + local_x, local_y2 - 1, bz + local_z2, BlockTypes.STONE.getDefaultState());
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            if (isLargeCave) {
                                break;
                            }
                        }
                    }
                }
            }
            ++angle;
        }
    }
    
    protected boolean isSuitableBlock(final BlockStateHolder material, final BlockStateHolder materialAbove) {
        final String id = material.getBlockType().getId();
        return switch (id) {
            case "minecraft:air",  "minecraft:cave_air",  
                 "minecraft:void_air",  "minecraft:water",  
                 "minecraft:lava",  "minecraft:bedrock" -> false;
            default -> true;
        };
    }
    
    @Override
    public void generateChunk(final int chunkX, final int chunkZ, final BlockVector2 originChunk, final Extent chunk) throws WorldEditException {
        int i = ThreadLocalRandom.current().nextInt(ThreadLocalRandom.current().nextInt(ThreadLocalRandom.current().nextInt(this.caveFrequency) + 1) + 1);
        Objects.requireNonNull(this);
        if (ThreadLocalRandom.current().nextInt(100) >= this.caveRarity) {
            i = 0;
        }
        for (int j = 0; j < i; ++j) {
            final double x = (chunkX << 4) + ThreadLocalRandom.current().nextInt(16);
            Objects.requireNonNull(this);
            final double y = ThreadLocalRandom.current().nextInt(ThreadLocalRandom.current().nextInt(this.caveMaxAltitude - this.caveMinAltitude + 1) + 1) + this.caveMinAltitude;
            final double z = (chunkZ << 4) + ThreadLocalRandom.current().nextInt(16);
            int count = this.caveSystemFrequency;
            boolean largeCaveSpawned = false;
            if (ThreadLocalRandom.current().nextInt(100) <= this.individualCaveRarity) {
                this.generateLargeCaveNode(ThreadLocalRandom.current().nextLong(), originChunk, chunk, x, y, z);
                largeCaveSpawned = true;
            }
            if (largeCaveSpawned || ThreadLocalRandom.current().nextInt(100) <= this.caveSystemPocketChance - 1) {
                count += ThreadLocalRandom.current().nextInt(this.caveSystemPocketMinSize, this.caveSystemPocketMaxSize);
            }
            while (count > 0) {
                --count;
                final double f1 = ThreadLocalRandom.current().nextDouble() * 3.141592653589793 * 2.0;
                final double f2 = (ThreadLocalRandom.current().nextDouble() - 0.5) * 2.0 / 8.0;
                final double f3 = ThreadLocalRandom.current().nextDouble() * 2.0 + ThreadLocalRandom.current().nextDouble();
                this.generateCaveNode(ThreadLocalRandom.current().nextLong(), originChunk, chunk, x, y, z, f3, f1, f2, 0, 0, 1.0);
            }
        }
    }
}
