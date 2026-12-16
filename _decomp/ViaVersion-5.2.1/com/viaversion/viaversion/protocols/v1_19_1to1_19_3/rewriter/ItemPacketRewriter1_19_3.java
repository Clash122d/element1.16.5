// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_19_1to1_19_3.rewriter;

import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.api.minecraft.item.Item;
import com.viaversion.viaversion.util.Key;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.rewriter.RecipeRewriter;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.protocols.v1_19_1to1_19_3.Protocol1_19_1To1_19_3;
import com.viaversion.viaversion.protocols.v1_19_1to1_19_3.packet.ServerboundPackets1_19_3;
import com.viaversion.viaversion.protocols.v1_19to1_19_1.packet.ClientboundPackets1_19_1;
import com.viaversion.viaversion.rewriter.ItemRewriter;

public final class ItemPacketRewriter1_19_3 extends ItemRewriter<ClientboundPackets1_19_1, ServerboundPackets1_19_3, Protocol1_19_1To1_19_3>
{
    private static final int MISC_CRAFTING_BOOK_CATEGORY = 0;
    
    public ItemPacketRewriter1_19_3(final Protocol1_19_1To1_19_3 protocol) {
        super(protocol, Types.ITEM1_13_2, Types.ITEM1_13_2_ARRAY);
    }
    
    public void registerPackets() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        com/viaversion/viaversion/protocols/v1_19_1to1_19_3/rewriter/ItemPacketRewriter1_19_3.protocol:Lcom/viaversion/viaversion/api/protocol/Protocol;
        //     4: invokestatic    com/viaversion/viaversion/rewriter/BlockRewriter.for1_14:(Lcom/viaversion/viaversion/api/protocol/Protocol;)Lcom/viaversion/viaversion/rewriter/BlockRewriter;
        //     7: astore_1        /* blockRewriter */
        //     8: aload_1         /* blockRewriter */
        //     9: getstatic       com/viaversion/viaversion/protocols/v1_19to1_19_1/packet/ClientboundPackets1_19_1.BLOCK_EVENT:Lcom/viaversion/viaversion/protocols/v1_19to1_19_1/packet/ClientboundPackets1_19_1;
        //    12: invokevirtual   com/viaversion/viaversion/rewriter/BlockRewriter.registerBlockEvent:(Lcom/viaversion/viaversion/api/protocol/packet/ClientboundPacketType;)V
        //    15: aload_1         /* blockRewriter */
        //    16: getstatic       com/viaversion/viaversion/protocols/v1_19to1_19_1/packet/ClientboundPackets1_19_1.BLOCK_UPDATE:Lcom/viaversion/viaversion/protocols/v1_19to1_19_1/packet/ClientboundPackets1_19_1;
        //    19: invokevirtual   com/viaversion/viaversion/rewriter/BlockRewriter.registerBlockUpdate:(Lcom/viaversion/viaversion/api/protocol/packet/ClientboundPacketType;)V
        //    22: aload_1         /* blockRewriter */
        //    23: getstatic       com/viaversion/viaversion/protocols/v1_19to1_19_1/packet/ClientboundPackets1_19_1.SECTION_BLOCKS_UPDATE:Lcom/viaversion/viaversion/protocols/v1_19to1_19_1/packet/ClientboundPackets1_19_1;
        //    26: invokevirtual   com/viaversion/viaversion/rewriter/BlockRewriter.registerSectionBlocksUpdate:(Lcom/viaversion/viaversion/api/protocol/packet/ClientboundPacketType;)V
        //    29: aload_1         /* blockRewriter */
        //    30: getstatic       com/viaversion/viaversion/protocols/v1_19to1_19_1/packet/ClientboundPackets1_19_1.LEVEL_EVENT:Lcom/viaversion/viaversion/protocols/v1_19to1_19_1/packet/ClientboundPackets1_19_1;
        //    33: sipush          1010
        //    36: sipush          2001
        //    39: invokevirtual   com/viaversion/viaversion/rewriter/BlockRewriter.registerLevelEvent:(Lcom/viaversion/viaversion/api/protocol/packet/ClientboundPacketType;II)V
        //    42: aload_1         /* blockRewriter */
        //    43: getstatic       com/viaversion/viaversion/protocols/v1_19to1_19_1/packet/ClientboundPackets1_19_1.LEVEL_CHUNK_WITH_LIGHT:Lcom/viaversion/viaversion/protocols/v1_19to1_19_1/packet/ClientboundPackets1_19_1;
        //    46: invokedynamic   BootstrapMethod #0, supply:()Lcom/viaversion/viaversion/rewriter/BlockRewriter$ChunkTypeSupplier;
        //    51: invokevirtual   com/viaversion/viaversion/rewriter/BlockRewriter.registerLevelChunk1_19:(Lcom/viaversion/viaversion/api/protocol/packet/ClientboundPacketType;Lcom/viaversion/viaversion/rewriter/BlockRewriter$ChunkTypeSupplier;)V
        //    54: aload_1         /* blockRewriter */
        //    55: getstatic       com/viaversion/viaversion/protocols/v1_19to1_19_1/packet/ClientboundPackets1_19_1.BLOCK_ENTITY_DATA:Lcom/viaversion/viaversion/protocols/v1_19to1_19_1/packet/ClientboundPackets1_19_1;
        //    58: invokevirtual   com/viaversion/viaversion/rewriter/BlockRewriter.registerBlockEntityData:(Lcom/viaversion/viaversion/api/protocol/packet/ClientboundPacketType;)V
        //    61: aload_0         /* this */
        //    62: getstatic       com/viaversion/viaversion/protocols/v1_19to1_19_1/packet/ClientboundPackets1_19_1.COOLDOWN:Lcom/viaversion/viaversion/protocols/v1_19to1_19_1/packet/ClientboundPackets1_19_1;
        //    65: invokevirtual   com/viaversion/viaversion/protocols/v1_19_1to1_19_3/rewriter/ItemPacketRewriter1_19_3.registerCooldown:(Lcom/viaversion/viaversion/api/protocol/packet/ClientboundPacketType;)V
        //    68: aload_0         /* this */
        //    69: getstatic       com/viaversion/viaversion/protocols/v1_19to1_19_1/packet/ClientboundPackets1_19_1.CONTAINER_SET_CONTENT:Lcom/viaversion/viaversion/protocols/v1_19to1_19_1/packet/ClientboundPackets1_19_1;
        //    72: invokevirtual   com/viaversion/viaversion/protocols/v1_19_1to1_19_3/rewriter/ItemPacketRewriter1_19_3.registerSetContent1_17_1:(Lcom/viaversion/viaversion/api/protocol/packet/ClientboundPacketType;)V
        //    75: aload_0         /* this */
        //    76: getstatic       com/viaversion/viaversion/protocols/v1_19to1_19_1/packet/ClientboundPackets1_19_1.CONTAINER_SET_SLOT:Lcom/viaversion/viaversion/protocols/v1_19to1_19_1/packet/ClientboundPackets1_19_1;
        //    79: invokevirtual   com/viaversion/viaversion/protocols/v1_19_1to1_19_3/rewriter/ItemPacketRewriter1_19_3.registerSetSlot1_17_1:(Lcom/viaversion/viaversion/api/protocol/packet/ClientboundPacketType;)V
        //    82: aload_0         /* this */
        //    83: getstatic       com/viaversion/viaversion/protocols/v1_19to1_19_1/packet/ClientboundPackets1_19_1.UPDATE_ADVANCEMENTS:Lcom/viaversion/viaversion/protocols/v1_19to1_19_1/packet/ClientboundPackets1_19_1;
        //    86: invokevirtual   com/viaversion/viaversion/protocols/v1_19_1to1_19_3/rewriter/ItemPacketRewriter1_19_3.registerAdvancements:(Lcom/viaversion/viaversion/api/protocol/packet/ClientboundPacketType;)V
        //    89: aload_0         /* this */
        //    90: getstatic       com/viaversion/viaversion/protocols/v1_19to1_19_1/packet/ClientboundPackets1_19_1.SET_EQUIPMENT:Lcom/viaversion/viaversion/protocols/v1_19to1_19_1/packet/ClientboundPackets1_19_1;
        //    93: invokevirtual   com/viaversion/viaversion/protocols/v1_19_1to1_19_3/rewriter/ItemPacketRewriter1_19_3.registerSetEquipment:(Lcom/viaversion/viaversion/api/protocol/packet/ClientboundPacketType;)V
        //    96: aload_0         /* this */
        //    97: getstatic       com/viaversion/viaversion/protocols/v1_19_1to1_19_3/packet/ServerboundPackets1_19_3.CONTAINER_CLICK:Lcom/viaversion/viaversion/protocols/v1_19_1to1_19_3/packet/ServerboundPackets1_19_3;
        //   100: invokevirtual   com/viaversion/viaversion/protocols/v1_19_1to1_19_3/rewriter/ItemPacketRewriter1_19_3.registerContainerClick1_17_1:(Lcom/viaversion/viaversion/api/protocol/packet/ServerboundPacketType;)V
        //   103: aload_0         /* this */
        //   104: getstatic       com/viaversion/viaversion/protocols/v1_19to1_19_1/packet/ClientboundPackets1_19_1.MERCHANT_OFFERS:Lcom/viaversion/viaversion/protocols/v1_19to1_19_1/packet/ClientboundPackets1_19_1;
        //   107: invokevirtual   com/viaversion/viaversion/protocols/v1_19_1to1_19_3/rewriter/ItemPacketRewriter1_19_3.registerMerchantOffers1_19:(Lcom/viaversion/viaversion/api/protocol/packet/ClientboundPacketType;)V
        //   110: aload_0         /* this */
        //   111: getstatic       com/viaversion/viaversion/protocols/v1_19_1to1_19_3/packet/ServerboundPackets1_19_3.SET_CREATIVE_MODE_SLOT:Lcom/viaversion/viaversion/protocols/v1_19_1to1_19_3/packet/ServerboundPackets1_19_3;
        //   114: invokevirtual   com/viaversion/viaversion/protocols/v1_19_1to1_19_3/rewriter/ItemPacketRewriter1_19_3.registerSetCreativeModeSlot:(Lcom/viaversion/viaversion/api/protocol/packet/ServerboundPacketType;)V
        //   117: aload_0         /* this */
        //   118: getstatic       com/viaversion/viaversion/protocols/v1_19to1_19_1/packet/ClientboundPackets1_19_1.CONTAINER_SET_DATA:Lcom/viaversion/viaversion/protocols/v1_19to1_19_1/packet/ClientboundPackets1_19_1;
        //   121: invokevirtual   com/viaversion/viaversion/protocols/v1_19_1to1_19_3/rewriter/ItemPacketRewriter1_19_3.registerContainerSetData:(Lcom/viaversion/viaversion/api/protocol/packet/ClientboundPacketType;)V
        //   124: new             Lcom/viaversion/viaversion/rewriter/RecipeRewriter;
        //   127: dup            
        //   128: aload_0         /* this */
        //   129: getfield        com/viaversion/viaversion/protocols/v1_19_1to1_19_3/rewriter/ItemPacketRewriter1_19_3.protocol:Lcom/viaversion/viaversion/api/protocol/Protocol;
        //   132: invokespecial   com/viaversion/viaversion/rewriter/RecipeRewriter.<init>:(Lcom/viaversion/viaversion/api/protocol/Protocol;)V
        //   135: astore_2        /* recipeRewriter */
        //   136: aload_0         /* this */
        //   137: getfield        com/viaversion/viaversion/protocols/v1_19_1to1_19_3/rewriter/ItemPacketRewriter1_19_3.protocol:Lcom/viaversion/viaversion/api/protocol/Protocol;
        //   140: checkcast       Lcom/viaversion/viaversion/protocols/v1_19_1to1_19_3/Protocol1_19_1To1_19_3;
        //   143: getstatic       com/viaversion/viaversion/protocols/v1_19to1_19_1/packet/ClientboundPackets1_19_1.UPDATE_RECIPES:Lcom/viaversion/viaversion/protocols/v1_19to1_19_1/packet/ClientboundPackets1_19_1;
        //   146: aload_0         /* this */
        //   147: aload_2         /* recipeRewriter */
        //   148: invokedynamic   BootstrapMethod #1, handle:(Lcom/viaversion/viaversion/protocols/v1_19_1to1_19_3/rewriter/ItemPacketRewriter1_19_3;Lcom/viaversion/viaversion/rewriter/RecipeRewriter;)Lcom/viaversion/viaversion/api/protocol/remapper/PacketHandler;
        //   153: invokevirtual   com/viaversion/viaversion/protocols/v1_19_1to1_19_3/Protocol1_19_1To1_19_3.registerClientbound:(Lcom/viaversion/viaversion/api/protocol/packet/ClientboundPacketType;Lcom/viaversion/viaversion/api/protocol/remapper/PacketHandler;)V
        //   156: aload_0         /* this */
        //   157: getfield        com/viaversion/viaversion/protocols/v1_19_1to1_19_3/rewriter/ItemPacketRewriter1_19_3.protocol:Lcom/viaversion/viaversion/api/protocol/Protocol;
        //   160: checkcast       Lcom/viaversion/viaversion/protocols/v1_19_1to1_19_3/Protocol1_19_1To1_19_3;
        //   163: getstatic       com/viaversion/viaversion/protocols/v1_19to1_19_1/packet/ClientboundPackets1_19_1.EXPLODE:Lcom/viaversion/viaversion/protocols/v1_19to1_19_1/packet/ClientboundPackets1_19_1;
        //   166: new             Lcom/viaversion/viaversion/protocols/v1_19_1to1_19_3/rewriter/ItemPacketRewriter1_19_3$1;
        //   169: dup            
        //   170: aload_0         /* this */
        //   171: invokespecial   com/viaversion/viaversion/protocols/v1_19_1to1_19_3/rewriter/ItemPacketRewriter1_19_3$1.<init>:(Lcom/viaversion/viaversion/protocols/v1_19_1to1_19_3/rewriter/ItemPacketRewriter1_19_3;)V
        //   174: invokevirtual   com/viaversion/viaversion/protocols/v1_19_1to1_19_3/Protocol1_19_1To1_19_3.registerClientbound:(Lcom/viaversion/viaversion/api/protocol/packet/ClientboundPacketType;Lcom/viaversion/viaversion/api/protocol/remapper/PacketHandler;)V
        //   177: return         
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
}
