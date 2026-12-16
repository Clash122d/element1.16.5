// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_12_2to1_13.blockconnections;

import java.util.HashMap;
import com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap;
import java.util.Locale;
import java.util.List;
import com.viaversion.viaversion.api.minecraft.BlockFace;
import com.viaversion.viaversion.api.minecraft.BlockPosition;
import com.viaversion.viaversion.api.connection.UserConnection;
import java.util.Map;
import com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap;

public class StairConnectionHandler implements ConnectionHandler
{
    private static final Int2ObjectMap<StairData> STAIR_DATA_MAP;
    private static final Map<Short, Integer> CONNECTED_BLOCKS;
    
    static ConnectionData.ConnectorInitAction init() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: dup            
        //     4: invokespecial   java/util/LinkedList.<init>:()V
        //     7: astore_0        /* baseStairs */
        //     8: aload_0         /* baseStairs */
        //     9: ldc             "minecraft:oak_stairs"
        //    11: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //    16: pop            
        //    17: aload_0         /* baseStairs */
        //    18: ldc             "minecraft:cobblestone_stairs"
        //    20: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //    25: pop            
        //    26: aload_0         /* baseStairs */
        //    27: ldc             "minecraft:brick_stairs"
        //    29: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //    34: pop            
        //    35: aload_0         /* baseStairs */
        //    36: ldc             "minecraft:stone_brick_stairs"
        //    38: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //    43: pop            
        //    44: aload_0         /* baseStairs */
        //    45: ldc             "minecraft:nether_brick_stairs"
        //    47: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //    52: pop            
        //    53: aload_0         /* baseStairs */
        //    54: ldc             "minecraft:sandstone_stairs"
        //    56: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //    61: pop            
        //    62: aload_0         /* baseStairs */
        //    63: ldc             "minecraft:spruce_stairs"
        //    65: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //    70: pop            
        //    71: aload_0         /* baseStairs */
        //    72: ldc             "minecraft:birch_stairs"
        //    74: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //    79: pop            
        //    80: aload_0         /* baseStairs */
        //    81: ldc             "minecraft:jungle_stairs"
        //    83: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //    88: pop            
        //    89: aload_0         /* baseStairs */
        //    90: ldc             "minecraft:quartz_stairs"
        //    92: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //    97: pop            
        //    98: aload_0         /* baseStairs */
        //    99: ldc             "minecraft:acacia_stairs"
        //   101: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   106: pop            
        //   107: aload_0         /* baseStairs */
        //   108: ldc             "minecraft:dark_oak_stairs"
        //   110: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   115: pop            
        //   116: aload_0         /* baseStairs */
        //   117: ldc             "minecraft:red_sandstone_stairs"
        //   119: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   124: pop            
        //   125: aload_0         /* baseStairs */
        //   126: ldc             "minecraft:purpur_stairs"
        //   128: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   133: pop            
        //   134: aload_0         /* baseStairs */
        //   135: ldc             "minecraft:prismarine_stairs"
        //   137: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   142: pop            
        //   143: aload_0         /* baseStairs */
        //   144: ldc             "minecraft:prismarine_brick_stairs"
        //   146: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   151: pop            
        //   152: aload_0         /* baseStairs */
        //   153: ldc             "minecraft:dark_prismarine_stairs"
        //   155: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   160: pop            
        //   161: new             Lcom/viaversion/viaversion/protocols/v1_12_2to1_13/blockconnections/StairConnectionHandler;
        //   164: dup            
        //   165: invokespecial   com/viaversion/viaversion/protocols/v1_12_2to1_13/blockconnections/StairConnectionHandler.<init>:()V
        //   168: astore_1        /* connectionHandler */
        //   169: aload_0         /* baseStairs */
        //   170: aload_1         /* connectionHandler */
        //   171: invokedynamic   BootstrapMethod #0, check:(Ljava/util/List;Lcom/viaversion/viaversion/protocols/v1_12_2to1_13/blockconnections/StairConnectionHandler;)Lcom/viaversion/viaversion/protocols/v1_12_2to1_13/blockconnections/ConnectionData$ConnectorInitAction;
        //   176: areturn        
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException: Cannot invoke "com.strobel.assembler.metadata.TypeReference.getSimpleType()" because the return value of "com.strobel.decompiler.ast.Variable.getType()" is null
        //     at com.strobel.decompiler.languages.java.ast.NameVariables.generateNameForVariable(NameVariables.java:252)
        //     at com.strobel.decompiler.languages.java.ast.NameVariables.assignNamesToVariables(NameVariables.java:185)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.nameVariables(AstMethodBodyBuilder.java:1482)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.populateVariables(AstMethodBodyBuilder.java:1411)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:210)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private static short getStates(final StairData stairData) {
        short s = 0;
        if (stairData.bottom()) {
            s |= 0x1;
        }
        s |= (short)(stairData.shape() << 1);
        s |= (short)(stairData.type() << 4);
        s |= (short)(stairData.facing().ordinal() << 9);
        return s;
    }
    
    @Override
    public int connect(final UserConnection user, final BlockPosition position, final int blockState) {
        final StairData stairData = StairConnectionHandler.STAIR_DATA_MAP.get(blockState);
        if (stairData == null) {
            return blockState;
        }
        short s = 0;
        if (stairData.bottom()) {
            s |= 0x1;
        }
        s |= (short)(this.getShape(user, position, stairData) << 1);
        s |= (short)(stairData.type() << 4);
        s |= (short)(stairData.facing().ordinal() << 9);
        final Integer newBlockState = StairConnectionHandler.CONNECTED_BLOCKS.get(s);
        return (newBlockState == null) ? blockState : newBlockState;
    }
    
    private int getShape(final UserConnection user, final BlockPosition position, final StairData stair) {
        final BlockFace facing = stair.facing();
        StairData relativeStair = StairConnectionHandler.STAIR_DATA_MAP.get(this.getBlockData(user, position.getRelative(facing)));
        if (relativeStair != null && relativeStair.bottom() == stair.bottom()) {
            final BlockFace facing2 = relativeStair.facing();
            if (facing.axis() != facing2.axis() && this.checkOpposite(user, stair, position, facing2.opposite())) {
                return (facing2 == this.rotateAntiClockwise(facing)) ? 3 : 4;
            }
        }
        relativeStair = StairConnectionHandler.STAIR_DATA_MAP.get(this.getBlockData(user, position.getRelative(facing.opposite())));
        if (relativeStair != null && relativeStair.bottom() == stair.bottom()) {
            final BlockFace facing2 = relativeStair.facing();
            if (facing.axis() != facing2.axis() && this.checkOpposite(user, stair, position, facing2)) {
                return (facing2 == this.rotateAntiClockwise(facing)) ? 1 : 2;
            }
        }
        return 0;
    }
    
    private boolean checkOpposite(final UserConnection user, final StairData stair, final BlockPosition position, final BlockFace face) {
        final StairData relativeStair = StairConnectionHandler.STAIR_DATA_MAP.get(this.getBlockData(user, position.getRelative(face)));
        return relativeStair == null || relativeStair.facing() != stair.facing() || relativeStair.bottom() != stair.bottom();
    }
    
    private BlockFace rotateAntiClockwise(final BlockFace face) {
        return switch (face) {
            case NORTH -> BlockFace.WEST;
            case SOUTH -> BlockFace.EAST;
            case EAST -> BlockFace.NORTH;
            case WEST -> BlockFace.SOUTH;
            default -> face;
        };
    }
    
    static {
        STAIR_DATA_MAP = new Int2ObjectOpenHashMap<StairData>();
        CONNECTED_BLOCKS = new HashMap<Short, Integer>();
    }
    
    record StairData(boolean bottom, byte shape, byte type, BlockFace facing) {}
}
