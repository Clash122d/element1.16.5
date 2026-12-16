// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Entities;

import java.util.ArrayList;
import java.util.List;

public class MobHeadInfo
{
    private String customName;
    private List<CMIEntitySubType> criterias;
    private List<String> lore;
    
    public MobHeadInfo() {
        this.customName = null;
        this.criterias = new ArrayList<CMIEntitySubType>();
        this.lore = new ArrayList<String>();
    }
    
    public String getCustomName() {
        return this.customName;
    }
    
    public void setCustomName(final String customName) {
        this.customName = customName;
    }
    
    public List<CMIEntitySubType> getCriterias() {
        return this.criterias;
    }
    
    public void setCriterias(final List<CMIEntitySubType> criterias) {
        this.criterias = criterias;
    }
    
    public void addCriterias(final CMIEntitySubType criteria) {
        this.criterias.add(criteria);
    }
    
    public List<String> getLore() {
        return this.lore;
    }
    
    public void setLore(final List<String> lore) {
        this.lore = lore;
    }
}
