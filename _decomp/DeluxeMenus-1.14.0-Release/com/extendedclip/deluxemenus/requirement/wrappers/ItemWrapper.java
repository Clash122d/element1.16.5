// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.requirement.wrappers;

import java.util.List;

public class ItemWrapper
{
    private String material;
    private String name;
    private String lore;
    private List<String> loreList;
    private short data;
    private boolean hasData;
    private int customData;
    private int amount;
    private boolean strict;
    private boolean armor;
    private boolean offhand;
    private boolean nameContains;
    private boolean nameIgnoreCase;
    private boolean loreContains;
    private boolean loreIgnoreCase;
    
    public ItemWrapper() {
        this.material = null;
        this.name = null;
        this.lore = null;
        this.loreList = null;
        this.data = 0;
        this.hasData = false;
        this.customData = 0;
        this.amount = 1;
        this.strict = false;
        this.armor = false;
        this.offhand = false;
        this.nameContains = false;
        this.nameIgnoreCase = false;
        this.loreContains = false;
        this.loreIgnoreCase = false;
    }
    
    public String getMaterial() {
        return this.material;
    }
    
    public void setMaterial(final String material) {
        this.material = material;
    }
    
    public String getName() {
        return this.name;
    }
    
    public void setName(final String name) {
        this.name = name;
    }
    
    public String getLore() {
        return this.lore;
    }
    
    public void setLore(final String lore) {
        this.lore = lore;
    }
    
    public List<String> getLoreList() {
        return this.loreList;
    }
    
    public void setLoreList(final List<String> loreList) {
        this.loreList = loreList;
    }
    
    public short getData() {
        return this.data;
    }
    
    public void setData(final short data) {
        this.data = data;
    }
    
    public boolean hasData() {
        return this.hasData;
    }
    
    public void hasData(final boolean hasData) {
        this.hasData = hasData;
    }
    
    public int getCustomData() {
        return this.customData;
    }
    
    public void setCustomData(final int customData) {
        this.customData = customData;
    }
    
    public int getAmount() {
        return this.amount;
    }
    
    public void setAmount(final int amount) {
        this.amount = amount;
    }
    
    public boolean isStrict() {
        return this.strict;
    }
    
    public void setStrict(final boolean strict) {
        this.strict = strict;
    }
    
    public boolean checkArmor() {
        return this.armor;
    }
    
    public void setArmor(final boolean armor) {
        this.armor = armor;
    }
    
    public boolean checkOffhand() {
        return this.offhand;
    }
    
    public void setOffhand(final boolean offhand) {
        this.offhand = offhand;
    }
    
    public boolean checkNameContains() {
        return this.nameContains;
    }
    
    public void setNameContains(final boolean nameContains) {
        this.nameContains = nameContains;
    }
    
    public boolean checkNameIgnoreCase() {
        return this.nameIgnoreCase;
    }
    
    public void setNameIgnoreCase(final boolean nameIgnoreCase) {
        this.nameIgnoreCase = nameIgnoreCase;
    }
    
    public boolean checkLoreContains() {
        return this.loreContains;
    }
    
    public void setLoreContains(final boolean loreContains) {
        this.loreContains = loreContains;
    }
    
    public boolean checkLoreIgnoreCase() {
        return this.loreIgnoreCase;
    }
    
    public void setLoreIgnoreCase(final boolean loreIgnoreCase) {
        this.loreIgnoreCase = loreIgnoreCase;
    }
}
