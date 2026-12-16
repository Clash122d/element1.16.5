// 
// Decompiled by Procyon v0.6.0
// 

package io.github.gonalez.znpcs.npc;

import java.util.HashMap;
import java.util.ArrayList;
import java.util.Collections;
import org.bukkit.inventory.ItemStack;
import java.util.Map;
import java.util.List;
import io.github.gonalez.znpcs.utility.location.ZLocation;
import io.github.gonalez.znpcs.npc.conversation.ConversationModel;

public class NPCModel
{
    private static final String EMPTY_STRING = "";
    private int id;
    private double hologramHeight;
    private String skin;
    private String signature;
    private String skinName;
    private String pathName;
    private String glowName;
    private ConversationModel conversation;
    private ZLocation location;
    private NPCType npcType;
    private List<String> hologramLines;
    private int refreshSkinDuration;
    private List<NPCAction> clickActions;
    private Map<ItemSlot, ItemStack> npcEquip;
    private Map<String, Boolean> npcFunctions;
    private Map<String, String[]> customizationMap;
    
    public NPCModel(final int id) {
        this();
        this.id = id;
        this.skin = "";
        this.signature = "";
        this.npcType = NPCType.PLAYER;
    }
    
    private NPCModel() {
        this.skinName = "Steve";
        this.hologramLines = Collections.singletonList("/znpcs lines");
        this.clickActions = new ArrayList<NPCAction>();
        this.npcEquip = new HashMap<ItemSlot, ItemStack>();
        this.customizationMap = new HashMap<String, String[]>();
        (this.npcFunctions = new HashMap<String, Boolean>()).put("holo", Boolean.TRUE);
    }
    
    public int getId() {
        return this.id;
    }
    
    public void setId(final int id) {
        this.id = id;
    }
    
    public NPCModel withId(final int id) {
        this.setId(id);
        return this;
    }
    
    public double getHologramHeight() {
        return this.hologramHeight;
    }
    
    public void setHologramHeight(final double hologramHeight) {
        this.hologramHeight = hologramHeight;
    }
    
    public NPCModel withHologramHeight(final double hologramHeight) {
        this.setHologramHeight(hologramHeight);
        return this;
    }
    
    public String getSkin() {
        return this.skin;
    }
    
    public void setSkin(final String skin) {
        this.skin = skin;
    }
    
    public NPCModel withSkin(final String skin) {
        this.setSkin(skin);
        return this;
    }
    
    public String getSignature() {
        return this.signature;
    }
    
    public void setSignature(final String signature) {
        this.signature = signature;
    }
    
    public NPCModel withSignature(final String signature) {
        this.setSignature(signature);
        return this;
    }
    
    public String getPathName() {
        return this.pathName;
    }
    
    public void setPathName(final String pathName) {
        this.pathName = pathName;
    }
    
    public NPCModel withPathName(final String pathName) {
        this.setPathName(pathName);
        return this;
    }
    
    public String getGlowName() {
        return this.glowName;
    }
    
    public void setGlowName(final String glowName) {
        this.glowName = glowName;
    }
    
    public NPCModel withGlowName(final String glowName) {
        this.setGlowName(this.pathName);
        return this;
    }
    
    public ConversationModel getConversation() {
        return this.conversation;
    }
    
    public void setConversation(final ConversationModel conversation) {
        this.conversation = conversation;
    }
    
    public NPCModel withConversation(final ConversationModel conversation) {
        this.setConversation(conversation);
        return this;
    }
    
    public List<String> getHologramLines() {
        return this.hologramLines;
    }
    
    public void setHologramLines(final List<String> hologramLines) {
        this.hologramLines = hologramLines;
    }
    
    public NPCModel withHologramLines(final List<String> hologramLines) {
        this.setHologramLines(hologramLines);
        return this;
    }
    
    public ZLocation getLocation() {
        return this.location;
    }
    
    public void setLocation(final ZLocation location) {
        this.location = location;
    }
    
    public NPCModel withLocation(final ZLocation location) {
        this.setLocation(location);
        return this;
    }
    
    public NPCType getNpcType() {
        return this.npcType;
    }
    
    public void setNpcType(final NPCType npcType) {
        this.npcType = npcType;
    }
    
    public NPCModel withNpcType(final NPCType npcType) {
        this.setNpcType(npcType);
        return this;
    }
    
    public int getRefreshSkinDuration() {
        return this.refreshSkinDuration;
    }
    
    public void setRefreshSkinDuration(final int refreshSkinDuration) {
        this.refreshSkinDuration = refreshSkinDuration;
    }
    
    public NPCModel withRefreshSkinDuration(final int refreshSkinDuration) {
        this.setRefreshSkinDuration(refreshSkinDuration);
        return this;
    }
    
    public List<NPCAction> getClickActions() {
        return this.clickActions;
    }
    
    public void setClickActions(final List<NPCAction> clickActions) {
        this.clickActions = clickActions;
    }
    
    public NPCModel withClickActions(final List<NPCAction> clickActions) {
        this.setClickActions(clickActions);
        return this;
    }
    
    public Map<ItemSlot, ItemStack> getNpcEquip() {
        return this.npcEquip;
    }
    
    public void setNpcEquip(final Map<ItemSlot, ItemStack> npcEquip) {
        this.npcEquip = npcEquip;
    }
    
    public NPCModel withNpcEquip(final Map<ItemSlot, ItemStack> npcEquip) {
        this.setNpcEquip(npcEquip);
        return this;
    }
    
    public Map<String, String[]> getCustomizationMap() {
        return this.customizationMap;
    }
    
    public void setCustomizationMap(final Map<String, String[]> customizationMap) {
        this.customizationMap = customizationMap;
    }
    
    public NPCModel withCustomizationMap(final Map<String, String[]> customizationMap) {
        this.setCustomizationMap(customizationMap);
        return this;
    }
    
    public Map<String, Boolean> getFunctions() {
        return this.npcFunctions;
    }
    
    public void setFunctions(final Map<String, Boolean> npcFunctions) {
        this.npcFunctions = npcFunctions;
    }
    
    public NPCModel withFunctionValues(final Map<String, Boolean> npcFunctions) {
        this.setFunctions(npcFunctions);
        return this;
    }
    
    public void setSkinName(final String skinName) {
        this.skinName = skinName;
    }
    
    public String getSkinName() {
        return this.skinName;
    }
}
