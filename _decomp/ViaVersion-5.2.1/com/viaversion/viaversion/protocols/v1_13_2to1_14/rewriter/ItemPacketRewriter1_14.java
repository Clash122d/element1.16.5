// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_13_2to1_14.rewriter;

import com.viaversion.viaversion.libs.gson.JsonObject;
import com.google.common.collect.Sets;
import com.viaversion.viaversion.protocols.v1_13_2to1_14.packet.ClientboundPackets1_14;
import com.viaversion.viaversion.libs.gson.JsonElement;
import com.viaversion.viaversion.rewriter.RecipeRewriter;
import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.api.minecraft.item.DataItem;
import com.viaversion.nbt.tag.DoubleTag;
import java.util.concurrent.ThreadLocalRandom;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.protocols.v1_13_2to1_14.storage.EntityTracker1_14;
import com.viaversion.viaversion.api.protocol.packet.PacketType;
import com.viaversion.viaversion.protocols.v1_12_2to1_13.packet.ServerboundPackets1_13;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import java.util.Iterator;
import com.viaversion.nbt.tag.ListTag;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.viaversion.util.ComponentUtil;
import com.viaversion.nbt.tag.Tag;
import com.viaversion.nbt.tag.StringTag;
import com.viaversion.viaversion.api.minecraft.item.Item;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.rewriter.ComponentRewriter;
import java.util.Set;
import com.viaversion.viaversion.protocols.v1_13_2to1_14.Protocol1_13_2To1_14;
import com.viaversion.viaversion.protocols.v1_13_2to1_14.packet.ServerboundPackets1_14;
import com.viaversion.viaversion.protocols.v1_12_2to1_13.packet.ClientboundPackets1_13;
import com.viaversion.viaversion.rewriter.ItemRewriter;

public class ItemPacketRewriter1_14 extends ItemRewriter<ClientboundPackets1_13, ServerboundPackets1_14, Protocol1_13_2To1_14>
{
    private static final Set<String> REMOVED_RECIPE_TYPES;
    private static final ComponentRewriter<ClientboundPackets1_13> COMPONENT_REWRITER;
    
    public ItemPacketRewriter1_14(final Protocol1_13_2To1_14 protocol) {
        super(protocol, Types.ITEM1_13_2, Types.ITEM1_13_2_SHORT_ARRAY);
    }
    
    public void registerPackets() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getstatic       com/viaversion/viaversion/protocols/v1_12_2to1_13/packet/ClientboundPackets1_13.COOLDOWN:Lcom/viaversion/viaversion/protocols/v1_12_2to1_13/packet/ClientboundPackets1_13;
        //     4: invokevirtual   com/viaversion/viaversion/protocols/v1_13_2to1_14/rewriter/ItemPacketRewriter1_14.registerCooldown:(Lcom/viaversion/viaversion/api/protocol/packet/ClientboundPacketType;)V
        //     7: aload_0         /* this */
        //     8: getstatic       com/viaversion/viaversion/protocols/v1_12_2to1_13/packet/ClientboundPackets1_13.UPDATE_ADVANCEMENTS:Lcom/viaversion/viaversion/protocols/v1_12_2to1_13/packet/ClientboundPackets1_13;
        //    11: invokevirtual   com/viaversion/viaversion/protocols/v1_13_2to1_14/rewriter/ItemPacketRewriter1_14.registerAdvancements:(Lcom/viaversion/viaversion/api/protocol/packet/ClientboundPacketType;)V
        //    14: aload_0         /* this */
        //    15: getfield        com/viaversion/viaversion/protocols/v1_13_2to1_14/rewriter/ItemPacketRewriter1_14.protocol:Lcom/viaversion/viaversion/api/protocol/Protocol;
        //    18: checkcast       Lcom/viaversion/viaversion/protocols/v1_13_2to1_14/Protocol1_13_2To1_14;
        //    21: getstatic       com/viaversion/viaversion/protocols/v1_12_2to1_13/packet/ClientboundPackets1_13.OPEN_SCREEN:Lcom/viaversion/viaversion/protocols/v1_12_2to1_13/packet/ClientboundPackets1_13;
        //    24: aconst_null    
        //    25: aload_0         /* this */
        //    26: invokedynamic   BootstrapMethod #0, handle:(Lcom/viaversion/viaversion/protocols/v1_13_2to1_14/rewriter/ItemPacketRewriter1_14;)Lcom/viaversion/viaversion/api/protocol/remapper/PacketHandler;
        //    31: invokevirtual   com/viaversion/viaversion/protocols/v1_13_2to1_14/Protocol1_13_2To1_14.registerClientbound:(Lcom/viaversion/viaversion/api/protocol/packet/ClientboundPacketType;Lcom/viaversion/viaversion/api/protocol/packet/ClientboundPacketType;Lcom/viaversion/viaversion/api/protocol/remapper/PacketHandler;)V
        //    34: aload_0         /* this */
        //    35: getstatic       com/viaversion/viaversion/protocols/v1_12_2to1_13/packet/ClientboundPackets1_13.CONTAINER_SET_CONTENT:Lcom/viaversion/viaversion/protocols/v1_12_2to1_13/packet/ClientboundPackets1_13;
        //    38: invokevirtual   com/viaversion/viaversion/protocols/v1_13_2to1_14/rewriter/ItemPacketRewriter1_14.registerSetContent:(Lcom/viaversion/viaversion/api/protocol/packet/ClientboundPacketType;)V
        //    41: aload_0         /* this */
        //    42: getstatic       com/viaversion/viaversion/protocols/v1_12_2to1_13/packet/ClientboundPackets1_13.CONTAINER_SET_SLOT:Lcom/viaversion/viaversion/protocols/v1_12_2to1_13/packet/ClientboundPackets1_13;
        //    45: invokevirtual   com/viaversion/viaversion/protocols/v1_13_2to1_14/rewriter/ItemPacketRewriter1_14.registerSetSlot:(Lcom/viaversion/viaversion/api/protocol/packet/ClientboundPacketType;)V
        //    48: aload_0         /* this */
        //    49: getfield        com/viaversion/viaversion/protocols/v1_13_2to1_14/rewriter/ItemPacketRewriter1_14.protocol:Lcom/viaversion/viaversion/api/protocol/Protocol;
        //    52: checkcast       Lcom/viaversion/viaversion/protocols/v1_13_2to1_14/Protocol1_13_2To1_14;
        //    55: getstatic       com/viaversion/viaversion/protocols/v1_12_2to1_13/packet/ClientboundPackets1_13.CUSTOM_PAYLOAD:Lcom/viaversion/viaversion/protocols/v1_12_2to1_13/packet/ClientboundPackets1_13;
        //    58: new             Lcom/viaversion/viaversion/protocols/v1_13_2to1_14/rewriter/ItemPacketRewriter1_14$2;
        //    61: dup            
        //    62: aload_0         /* this */
        //    63: invokespecial   com/viaversion/viaversion/protocols/v1_13_2to1_14/rewriter/ItemPacketRewriter1_14$2.<init>:(Lcom/viaversion/viaversion/protocols/v1_13_2to1_14/rewriter/ItemPacketRewriter1_14;)V
        //    66: invokevirtual   com/viaversion/viaversion/protocols/v1_13_2to1_14/Protocol1_13_2To1_14.registerClientbound:(Lcom/viaversion/viaversion/api/protocol/packet/ClientboundPacketType;Lcom/viaversion/viaversion/api/protocol/remapper/PacketHandler;)V
        //    69: aload_0         /* this */
        //    70: getstatic       com/viaversion/viaversion/protocols/v1_12_2to1_13/packet/ClientboundPackets1_13.SET_EQUIPPED_ITEM:Lcom/viaversion/viaversion/protocols/v1_12_2to1_13/packet/ClientboundPackets1_13;
        //    73: invokevirtual   com/viaversion/viaversion/protocols/v1_13_2to1_14/rewriter/ItemPacketRewriter1_14.registerSetEquippedItem:(Lcom/viaversion/viaversion/api/protocol/packet/ClientboundPacketType;)V
        //    76: new             Lcom/viaversion/viaversion/rewriter/RecipeRewriter;
        //    79: dup            
        //    80: aload_0         /* this */
        //    81: getfield        com/viaversion/viaversion/protocols/v1_13_2to1_14/rewriter/ItemPacketRewriter1_14.protocol:Lcom/viaversion/viaversion/api/protocol/Protocol;
        //    84: invokespecial   com/viaversion/viaversion/rewriter/RecipeRewriter.<init>:(Lcom/viaversion/viaversion/api/protocol/Protocol;)V
        //    87: astore_1        /* recipeRewriter */
        //    88: aload_0         /* this */
        //    89: getfield        com/viaversion/viaversion/protocols/v1_13_2to1_14/rewriter/ItemPacketRewriter1_14.protocol:Lcom/viaversion/viaversion/api/protocol/Protocol;
        //    92: checkcast       Lcom/viaversion/viaversion/protocols/v1_13_2to1_14/Protocol1_13_2To1_14;
        //    95: getstatic       com/viaversion/viaversion/protocols/v1_12_2to1_13/packet/ClientboundPackets1_13.UPDATE_RECIPES:Lcom/viaversion/viaversion/protocols/v1_12_2to1_13/packet/ClientboundPackets1_13;
        //    98: aload_1         /* recipeRewriter */
        //    99: invokedynamic   BootstrapMethod #1, handle:(Lcom/viaversion/viaversion/rewriter/RecipeRewriter;)Lcom/viaversion/viaversion/api/protocol/remapper/PacketHandler;
        //   104: invokevirtual   com/viaversion/viaversion/protocols/v1_13_2to1_14/Protocol1_13_2To1_14.registerClientbound:(Lcom/viaversion/viaversion/api/protocol/packet/ClientboundPacketType;Lcom/viaversion/viaversion/api/protocol/remapper/PacketHandler;)V
        //   107: aload_0         /* this */
        //   108: getstatic       com/viaversion/viaversion/protocols/v1_13_2to1_14/packet/ServerboundPackets1_14.CONTAINER_CLICK:Lcom/viaversion/viaversion/protocols/v1_13_2to1_14/packet/ServerboundPackets1_14;
        //   111: invokevirtual   com/viaversion/viaversion/protocols/v1_13_2to1_14/rewriter/ItemPacketRewriter1_14.registerContainerClick:(Lcom/viaversion/viaversion/api/protocol/packet/ServerboundPacketType;)V
        //   114: aload_0         /* this */
        //   115: getfield        com/viaversion/viaversion/protocols/v1_13_2to1_14/rewriter/ItemPacketRewriter1_14.protocol:Lcom/viaversion/viaversion/api/protocol/Protocol;
        //   118: checkcast       Lcom/viaversion/viaversion/protocols/v1_13_2to1_14/Protocol1_13_2To1_14;
        //   121: getstatic       com/viaversion/viaversion/protocols/v1_13_2to1_14/packet/ServerboundPackets1_14.SELECT_TRADE:Lcom/viaversion/viaversion/protocols/v1_13_2to1_14/packet/ServerboundPackets1_14;
        //   124: invokedynamic   BootstrapMethod #2, handle:()Lcom/viaversion/viaversion/api/protocol/remapper/PacketHandler;
        //   129: invokevirtual   com/viaversion/viaversion/protocols/v1_13_2to1_14/Protocol1_13_2To1_14.registerServerbound:(Lcom/viaversion/viaversion/api/protocol/packet/ServerboundPacketType;Lcom/viaversion/viaversion/api/protocol/remapper/PacketHandler;)V
        //   132: aload_0         /* this */
        //   133: getstatic       com/viaversion/viaversion/protocols/v1_13_2to1_14/packet/ServerboundPackets1_14.SET_CREATIVE_MODE_SLOT:Lcom/viaversion/viaversion/protocols/v1_13_2to1_14/packet/ServerboundPackets1_14;
        //   136: invokevirtual   com/viaversion/viaversion/protocols/v1_13_2to1_14/rewriter/ItemPacketRewriter1_14.registerSetCreativeModeSlot:(Lcom/viaversion/viaversion/api/protocol/packet/ServerboundPacketType;)V
        //   139: return         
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
    
    @Override
    public Item handleItemToClient(final UserConnection connection, final Item item) {
        if (item == null) {
            return null;
        }
        item.setIdentifier(Protocol1_13_2To1_14.MAPPINGS.getNewItemId(item.identifier()));
        if (item.tag() == null) {
            return item;
        }
        final CompoundTag display = item.tag().getCompoundTag("display");
        if (display != null) {
            final ListTag<StringTag> lore = display.getListTag("Lore", StringTag.class);
            if (lore != null) {
                display.put(this.nbtTagName("Lore"), lore.copy());
                for (final StringTag loreEntry : lore) {
                    final String jsonText = ComponentUtil.legacyToJsonString(loreEntry.getValue(), true);
                    loreEntry.setValue(jsonText);
                }
            }
        }
        return item;
    }
    
    @Override
    public Item handleItemToServer(final UserConnection connection, final Item item) {
        if (item == null) {
            return null;
        }
        item.setIdentifier(Protocol1_13_2To1_14.MAPPINGS.getOldItemId(item.identifier()));
        if (item.tag() == null) {
            return item;
        }
        final CompoundTag display = item.tag().getCompoundTag("display");
        if (display != null) {
            final ListTag<StringTag> lore = display.getListTag("Lore", StringTag.class);
            if (lore != null) {
                final Tag savedLore = display.remove(this.nbtTagName("Lore"));
                if (savedLore instanceof ListTag) {
                    display.put("Lore", savedLore.copy());
                }
                else {
                    for (final StringTag loreEntry : lore) {
                        loreEntry.setValue(ComponentUtil.jsonToLegacy(loreEntry.getValue()));
                    }
                }
            }
        }
        return item;
    }
    
    static {
        REMOVED_RECIPE_TYPES = Sets.newHashSet((Object[])new String[] { "crafting_special_banneraddpattern", "crafting_special_repairitem" });
        COMPONENT_REWRITER = new ComponentRewriter<ClientboundPackets1_13>(ComponentRewriter.ReadType.JSON) {
            @Override
            protected void handleTranslate(final JsonObject object, final String translate) {
                super.handleTranslate(object, translate);
                if (translate.startsWith("block.") && translate.endsWith(".name")) {
                    object.addProperty("translate", translate.substring(0, translate.length() - 5));
                }
            }
        };
    }
}
