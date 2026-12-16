// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.utils.boundingbox;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import java.util.Objects;
import ac.vulcan.anticheat.Vulcan__W;
import ac.vulcan.anticheat.Vulcan_Qh;
import ac.vulcan.anticheat.Vulcan_sl;
import org.bukkit.entity.Entity;
import org.bukkit.block.BlockFace;
import org.bukkit.block.Block;
import org.bukkit.util.Vector;

public class RayTraceResult
{
    private final Vector hitPosition;
    private final Block hitBlock;
    private final BlockFace hitBlockFace;
    private final Entity hitEntity;
    private static String[] Vulcan_C;
    private static final long a;
    
    private RayTraceResult(@Vulcan_sl final Vector vector, @Vulcan_Qh final Block hitBlock, @Vulcan_Qh final BlockFace hitBlockFace, @Vulcan_Qh final Entity hitEntity) {
        final long l = RayTraceResult.a ^ 0x2DCFCCF3A119L ^ 0x2838826E784BL;
        Vulcan__W.Vulcan_O(new Object[] { l, vector, "Hit position is null!" });
        this.hitPosition = vector.clone();
        this.hitBlock = hitBlock;
        this.hitBlockFace = hitBlockFace;
        this.hitEntity = hitEntity;
    }
    
    public RayTraceResult(@Vulcan_sl final Vector vector) {
        this(vector, null, null, null);
    }
    
    public RayTraceResult(@Vulcan_sl final Vector vector, @Vulcan_Qh final BlockFace blockFace) {
        this(vector, null, blockFace, null);
    }
    
    public RayTraceResult(@Vulcan_sl final Vector vector, @Vulcan_Qh final Block block, @Vulcan_Qh final BlockFace blockFace) {
        this(vector, block, blockFace, null);
    }
    
    public RayTraceResult(@Vulcan_sl final Vector vector, @Vulcan_Qh final Entity entity) {
        this(vector, null, null, entity);
    }
    
    public RayTraceResult(@Vulcan_sl final Vector vector, @Vulcan_Qh final Entity entity, @Vulcan_Qh final BlockFace blockFace) {
        this(vector, null, blockFace, entity);
    }
    
    @Vulcan_sl
    public Vector Vulcan_u(final Object[] array) {
        return this.hitPosition.clone();
    }
    
    @Vulcan_Qh
    public Block Vulcan_Q(final Object[] array) {
        return this.hitBlock;
    }
    
    @Vulcan_Qh
    public BlockFace Vulcan_g(final Object[] array) {
        return this.hitBlockFace;
    }
    
    @Vulcan_Qh
    public Entity Vulcan__(final Object[] array) {
        return this.hitEntity;
    }
    
    @Override
    public int hashCode() {
        final long n = RayTraceResult.a ^ 0x4DCEDF3410F0L;
        final String[] vulcan_l = Vulcan_l();
        final int n2 = 31 + this.hitPosition.hashCode();
        final String[] array = vulcan_l;
        int n3 = 0;
        int hashCode = 0;
        Label_0062: {
            Block block2 = null;
            Label_0059: {
                Label_0047: {
                    Block block;
                    try {
                        n3 = 31 * n2;
                        block = (block2 = this.hitBlock);
                        if (array != null) {
                            break Label_0059;
                        }
                        if (block == null) {
                            break Label_0047;
                        }
                        break Label_0047;
                    }
                    catch (final RuntimeException ex) {
                        throw a(ex);
                    }
                    try {
                        if (block == null) {
                            hashCode = 0;
                            break Label_0062;
                        }
                    }
                    catch (final RuntimeException ex2) {
                        throw a(ex2);
                    }
                }
                block2 = this.hitBlock;
            }
            hashCode = block2.hashCode();
        }
        final int n4 = n3 + hashCode;
        int n5 = 0;
        int hashCode2 = 0;
        Label_0103: {
            BlockFace blockFace2 = null;
            Label_0100: {
                Label_0088: {
                    BlockFace blockFace;
                    try {
                        n5 = 31 * n4;
                        blockFace = (blockFace2 = this.hitBlockFace);
                        if (array != null) {
                            break Label_0100;
                        }
                        if (blockFace == null) {
                            break Label_0088;
                        }
                        break Label_0088;
                    }
                    catch (final RuntimeException ex3) {
                        throw a(ex3);
                    }
                    try {
                        if (blockFace == null) {
                            hashCode2 = 0;
                            break Label_0103;
                        }
                    }
                    catch (final RuntimeException ex4) {
                        throw a(ex4);
                    }
                }
                blockFace2 = this.hitBlockFace;
            }
            hashCode2 = blockFace2.hashCode();
        }
        final int n6 = n5 + hashCode2;
        int n7 = 0;
        Entity entity2 = null;
        Label_0141: {
            Label_0129: {
                Entity entity;
                try {
                    n7 = 31 * n6;
                    entity = (entity2 = this.hitEntity);
                    if (array != null) {
                        break Label_0141;
                    }
                    if (entity == null) {
                        break Label_0129;
                    }
                    break Label_0129;
                }
                catch (final RuntimeException ex5) {
                    throw a(ex5);
                }
                try {
                    if (entity == null) {
                        final int hashCode3 = 0;
                        return n7 + hashCode3;
                    }
                }
                catch (final RuntimeException ex6) {
                    throw a(ex6);
                }
            }
            entity2 = this.hitEntity;
        }
        final int hashCode3 = entity2.hashCode();
        return n7 + hashCode3;
    }
    
    @Override
    public boolean equals(final Object o) {
        final long n = RayTraceResult.a ^ 0x1F42ABC3CB53L;
        final String[] vulcan_l = Vulcan_l();
        Object o2 = null;
        Label_0062: {
            Label_0061: {
                Object o3 = null;
                Label_0037: {
                    Label_0036: {
                        try {
                            o2 = this;
                            o3 = this;
                            if (vulcan_l != null) {
                                break Label_0037;
                            }
                            final Object o4 = o;
                            if (this == o4) {
                                return true;
                            }
                            break Label_0036;
                        }
                        catch (final RuntimeException ex) {
                            throw a(ex);
                        }
                        try {
                            final Object o4 = o;
                            if (this == o4) {
                                return true;
                            }
                        }
                        catch (final RuntimeException ex2) {
                            throw a(ex2);
                        }
                    }
                    o2 = o;
                    o3 = o;
                    try {
                        if (vulcan_l != null) {
                            break Label_0062;
                        }
                        final boolean b = o3 instanceof RayTraceResult;
                        if (!b) {
                            return false;
                        }
                        break Label_0061;
                    }
                    catch (final RuntimeException ex3) {
                        throw a(ex3);
                    }
                }
                try {
                    final boolean b = o3 instanceof RayTraceResult;
                    if (!b) {
                        return false;
                    }
                }
                catch (final RuntimeException ex4) {
                    throw a(ex4);
                }
            }
            o2 = o;
        }
        final RayTraceResult rayTraceResult = (RayTraceResult)o2;
        boolean equals = false;
        Label_0145: {
            Label_0133: {
                boolean b3 = false;
                Label_0112: {
                    Label_0100: {
                        boolean b2;
                        try {
                            final boolean b4;
                            b2 = (b3 = (equals = (b4 = this.hitPosition.equals((Object)rayTraceResult.hitPosition))));
                            if (vulcan_l != null) {
                                break Label_0112;
                            }
                            if (!b2) {
                                return false;
                            }
                            break Label_0100;
                        }
                        catch (final RuntimeException ex5) {
                            throw a(ex5);
                        }
                        try {
                            if (!b2) {
                                return false;
                            }
                        }
                        catch (final RuntimeException ex6) {
                            throw a(ex6);
                        }
                    }
                    boolean b4;
                    equals = (b3 = (b4 = Objects.equals(this.hitBlock, rayTraceResult.hitBlock)));
                    try {
                        if (vulcan_l != null) {
                            break Label_0145;
                        }
                        if (!b3) {
                            return false;
                        }
                        break Label_0133;
                    }
                    catch (final RuntimeException ex7) {
                        throw a(ex7);
                    }
                }
                try {
                    if (!b3) {
                        return false;
                    }
                }
                catch (final RuntimeException ex8) {
                    throw a(ex8);
                }
            }
            boolean b4 = equals = Objects.equals(this.hitBlockFace, rayTraceResult.hitBlockFace);
            try {
                if (vulcan_l != null) {
                    return b4;
                }
                if (!equals) {
                    return false;
                }
                return Objects.equals(this.hitEntity, rayTraceResult.hitEntity);
            }
            catch (final RuntimeException ex9) {
                throw a(ex9);
            }
        }
        try {
            if (!equals) {
                return false;
            }
        }
        catch (final RuntimeException ex10) {
            throw a(ex10);
        }
        return Objects.equals(this.hitEntity, rayTraceResult.hitEntity);
    }
    
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder();
        sb.append("RayTraceResult [hitPosition=");
        sb.append(this.hitPosition);
        sb.append(", hitBlock=");
        sb.append(this.hitBlock);
        sb.append(", hitBlockFace=");
        sb.append(this.hitBlockFace);
        sb.append(", hitEntity=");
        sb.append(this.hitEntity);
        sb.append("]");
        return sb.toString();
    }
    
    public static void Vulcan_M(final String[] vulcan_C) {
        RayTraceResult.Vulcan_C = vulcan_C;
    }
    
    public static String[] Vulcan_l() {
        return RayTraceResult.Vulcan_C;
    }
    
    static {
        a = Vulcan_a.a(-4729148619013685886L, 6904450398110181573L, MethodHandles.lookup().lookupClass()).a(40774100193888L);
        if (Vulcan_l() != null) {
            Vulcan_M(new String[4]);
        }
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
