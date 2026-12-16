// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.internal.placeholder;

import org.bukkit.ChatColor;
import org.bukkit.inventory.ItemFlag;
import java.util.List;
import java.util.Collections;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Material;
import org.bukkit.inventory.meta.ItemMeta;
import java.util.function.Consumer;

public class Placeholders
{
    public static final String INACCESSIBLE;
    public static final String HELMET;
    public static final String CHESTPLATE;
    public static final String LEGGINGS;
    public static final String BOOTS;
    public static final String OFFHAND;
    public static final String CURSOR;
    public static final String CRAFTING;
    public static final String ANVIL;
    public static final String MERCHANT;
    public static final String CARTOGRAPHY;
    public static final String ENCHANTING_ITEM;
    public static final String ENCHANTING_FUEL;
    public static final String GRINDSTONE;
    public static final String LOOM;
    public static final String SMITHING_BASE;
    public static final String SMITHING_TEMPLATE;
    public static final String SMITHING_ADDITION;
    public static final String STONECUTTER;
    public static final String GENERIC;
    public static final Consumer<? super ItemMeta> HIDE_ATTRIBUTES;
    
    private Placeholders() {
    }
    
    public static <IM extends ItemMeta> ItemStack makeStack(final Material material, final Consumer<? super IM> itemMetaModifier) {
        final ItemStack stack = new ItemStack(material);
        modifyStack(stack, (Consumer<? super ItemMeta>)itemMetaModifier);
        return stack;
    }
    
    public static <IM extends ItemMeta> ItemStack makeStack(final Material material, final byte dataValue, final Consumer<? super IM> itemMetaModifier) {
        final ItemStack stack = new ItemStack(material, 1, (short)0, Byte.valueOf(dataValue));
        modifyStack(stack, (Consumer<? super ItemMeta>)itemMetaModifier);
        return stack;
    }
    
    public static <IM extends ItemMeta> void modifyStack(final ItemStack itemStack, final Consumer<? super IM> itemMetaModifier) {
        final IM meta = (IM)itemStack.getItemMeta();
        itemMetaModifier.accept(meta);
        List<String> lore = meta.getLore();
        if (lore == null || lore.isEmpty()) {
            lore = Collections.singletonList("InvSee++ placeholder");
        }
        else if (!"InvSee++ placeholder".equals(lore.get(lore.size() - 1))) {
            lore.add("");
            lore.add("InvSee++ placeholder");
        }
        meta.setLore((List)lore);
        itemStack.setItemMeta((ItemMeta)meta);
    }
    
    public static <IM extends ItemMeta> Consumer<IM> name(final String name) {
        return meta -> meta.setDisplayName(name);
    }
    
    public static <IM extends ItemMeta> Consumer<IM> and(final Consumer<? super IM>... modifiers) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokedynamic   BootstrapMethod #1, accept:([Ljava/util/function/Consumer;)Ljava/util/function/Consumer;
        //     6: areturn        
        //    MethodParameters:
        //  Name       Flags  
        //  ---------  -----
        //  modifiers  
        //    Signature:
        //  <IM:Lorg/bukkit/inventory/meta/ItemMeta;>([Ljava/util/function/Consumer<-TIM;>;)Ljava/util/function/Consumer<TIM;>; [from metadata: <IM::Lorg/bukkit/inventory/meta/ItemMeta;>([Ljava/util/function/Consumer<-TIM;>;)Ljava/util/function/Consumer<TIM;>;]
        //  
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException: Cannot invoke "com.strobel.assembler.metadata.TypeReference.containsGenericParameters()" because the return value of "com.strobel.assembler.metadata.WildcardType.getSuperBound()" is null
        //     at com.strobel.assembler.metadata.WildcardType.containsGenericParameters(WildcardType.java:55)
        //     at com.strobel.assembler.metadata.TypeReference.containsGenericParameters(TypeReference.java:52)
        //     at com.strobel.assembler.metadata.MemberReference.containsGenericParameters(MemberReference.java:45)
        //     at com.strobel.assembler.metadata.MethodReference.containsGenericParameters(MethodReference.java:67)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferCall(TypeAnalysis.java:2517)
        //     at com.strobel.decompiler.ast.TypeAnalysis.doInferTypeForExpression(TypeAnalysis.java:1040)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferTypeForExpression(TypeAnalysis.java:815)
        //     at com.strobel.decompiler.ast.TypeAnalysis.runInference(TypeAnalysis.java:684)
        //     at com.strobel.decompiler.ast.TypeAnalysis.runInference(TypeAnalysis.java:667)
        //     at com.strobel.decompiler.ast.TypeAnalysis.runInference(TypeAnalysis.java:373)
        //     at com.strobel.decompiler.ast.TypeAnalysis.run(TypeAnalysis.java:95)
        //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:109)
        //     at com.strobel.decompiler.ast.AstOptimizer$InlineLambdasOptimization.tryInlineLambda(AstOptimizer.java:3643)
        //     at com.strobel.decompiler.ast.AstOptimizer$InlineLambdasOptimization.run(AstOptimizer.java:3510)
        //     at com.strobel.decompiler.ast.AstOptimizer.runOptimization(AstOptimizer.java:3899)
        //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:220)
        //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:42)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:206)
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
    
    static {
        INACCESSIBLE = ChatColor.DARK_RED + "";
        HELMET = ChatColor.AQUA + "Helmet";
        CHESTPLATE = ChatColor.AQUA + "Chestplate";
        LEGGINGS = ChatColor.AQUA + "Leggings";
        BOOTS = ChatColor.AQUA + "Boots";
        OFFHAND = ChatColor.AQUA + "Off-hand";
        CURSOR = ChatColor.AQUA + "Cursor";
        CRAFTING = ChatColor.AQUA + "Crafting ingredient";
        ANVIL = ChatColor.AQUA + "Anvil input";
        MERCHANT = ChatColor.AQUA + "Merchant payment";
        CARTOGRAPHY = ChatColor.AQUA + "Cartography input";
        ENCHANTING_ITEM = ChatColor.AQUA + "Enchanting item";
        ENCHANTING_FUEL = ChatColor.AQUA + "Enchanting lapis lazuli";
        GRINDSTONE = ChatColor.AQUA + "Grindstone input";
        LOOM = ChatColor.AQUA + "Loom input";
        SMITHING_BASE = ChatColor.AQUA + "Smithing item";
        SMITHING_TEMPLATE = ChatColor.AQUA + "Smithing template";
        SMITHING_ADDITION = ChatColor.AQUA + "Smithing addition";
        STONECUTTER = ChatColor.AQUA + "Stonecutter input";
        GENERIC = ChatColor.AQUA + "";
        HIDE_ATTRIBUTES = (meta -> meta.addItemFlags(new ItemFlag[] { ItemFlag.HIDE_ATTRIBUTES }));
    }
}
