// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.skill.skilltree;

import de.Keyle.MyPet.api.skill.skilltree.requirements.Requirement;
import de.Keyle.MyPet.api.entity.MyPet;
import java.util.Iterator;
import java.util.Comparator;
import java.util.Collection;
import de.Keyle.MyPet.MyPetApi;
import de.Keyle.MyPet.api.Configuration;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.ArrayList;
import de.Keyle.MyPet.api.util.configuration.settings.Settings;
import de.Keyle.MyPet.api.skill.Upgrade;
import de.Keyle.MyPet.api.skill.skilltree.levelrule.LevelRule;
import java.util.Map;
import de.Keyle.MyPet.api.entity.MyPetType;
import java.util.Set;
import java.util.List;

public class Skilltree
{
    protected String skilltreeName;
    protected String inheritedSkilltreeName;
    protected List<String> description;
    protected SkilltreeIcon icon;
    protected String displayName;
    protected int maxLevel;
    protected int requiredLevel;
    protected int order;
    protected double weight;
    protected Set<MyPetType> mobTypes;
    protected Map<LevelRule, Upgrade> upgrades;
    protected Map<LevelRule, String> notifications;
    protected List<Settings> requirementSettings;
    
    public Skilltree(final String name) {
        this.description = new ArrayList<String>();
        this.icon = null;
        this.displayName = null;
        this.maxLevel = 0;
        this.requiredLevel = 0;
        this.order = 0;
        this.weight = 1.0;
        this.mobTypes = new HashSet<MyPetType>();
        this.upgrades = new HashMap<LevelRule, Upgrade>();
        this.notifications = new HashMap<LevelRule, String>();
        this.requirementSettings = new ArrayList<Settings>();
        this.skilltreeName = name;
    }
    
    public String getName() {
        return this.skilltreeName;
    }
    
    public List<String> getDescription() {
        return Collections.unmodifiableList((List<? extends String>)this.description);
    }
    
    public void addDescriptionLine(final String line) {
        this.description.add(line);
    }
    
    public void addDescription(final String[] lines) {
        for (final String line : lines) {
            this.addDescriptionLine(line);
        }
    }
    
    public void removeDescriptionLine(final int index) {
        this.description.remove(index);
    }
    
    public void clearDescription() {
        this.description.clear();
    }
    
    public void setIcon(final SkilltreeIcon icon) {
        this.icon = icon;
    }
    
    public SkilltreeIcon getIcon() {
        if (this.icon == null) {
            this.icon = new SkilltreeIcon();
        }
        return this.icon;
    }
    
    public int getMaxLevel() {
        return (this.maxLevel == 0) ? Configuration.LevelSystem.Experience.LEVEL_CAP : this.maxLevel;
    }
    
    public void setMaxLevel(final int maxLevel) {
        this.maxLevel = ((maxLevel < 0) ? 0 : Math.min(maxLevel, Configuration.LevelSystem.Experience.LEVEL_CAP));
    }
    
    public int getRequiredLevel() {
        return this.requiredLevel;
    }
    
    public void setRequiredLevel(final int requiredLevel) {
        this.requiredLevel = ((requiredLevel < 1) ? 1 : requiredLevel);
    }
    
    public String getDisplayName() {
        if (this.displayName == null) {
            return this.skilltreeName;
        }
        return this.displayName;
    }
    
    public boolean hasDisplayName() {
        return this.displayName != null;
    }
    
    public void setDisplayName(final String displayName) {
        this.displayName = displayName;
    }
    
    public boolean hasInheritance() {
        return this.inheritedSkilltreeName != null && !this.inheritedSkilltreeName.isEmpty() && MyPetApi.getSkilltreeManager().hasSkilltree(this.inheritedSkilltreeName);
    }
    
    public int getOrder() {
        return this.order;
    }
    
    public void setOrder(final int order) {
        this.order = order;
    }
    
    public List<Upgrade> getUpgrades(final int level) {
        return this.getUpgrades(level, new HashSet<String>());
    }
    
    protected List<Upgrade> getUpgrades(final int level, final Set<String> computedSkilltrees) {
        final List<Upgrade> upgrades = new ArrayList<Upgrade>();
        computedSkilltrees.add(this.skilltreeName);
        if (this.inheritedSkilltreeName != null && !this.inheritedSkilltreeName.isEmpty() && !computedSkilltrees.contains(this.inheritedSkilltreeName) && MyPetApi.getSkilltreeManager().hasSkilltree(this.inheritedSkilltreeName)) {
            upgrades.addAll(MyPetApi.getSkilltreeManager().getSkilltree(this.inheritedSkilltreeName).getUpgrades(level, computedSkilltrees));
        }
        final List<LevelRule> rules = new ArrayList<LevelRule>(this.upgrades.keySet());
        rules.sort(Comparator.comparingInt(LevelRule::getPriority));
        for (final LevelRule rule : rules) {
            if (rule.check(level)) {
                upgrades.add(this.upgrades.get(rule));
            }
        }
        return upgrades;
    }
    
    public void addUpgrade(final LevelRule levelRule, final Upgrade upgrade) {
        this.upgrades.put(levelRule, upgrade);
    }
    
    public List<String> getNotifications(final int level) {
        final List<String> notifications = new ArrayList<String>();
        final List<LevelRule> rules = new ArrayList<LevelRule>(this.notifications.keySet());
        rules.sort(Comparator.comparingInt(LevelRule::getPriority));
        for (final LevelRule rule : rules) {
            if (rule.check(level)) {
                notifications.add(this.notifications.get(rule));
            }
        }
        return notifications;
    }
    
    public void addNotification(final LevelRule levelRule, final String notification) {
        this.notifications.put(levelRule, notification);
    }
    
    public Set<MyPetType> getMobTypes() {
        return this.mobTypes;
    }
    
    public void setMobTypes(final Collection<MyPetType> mobTypes) {
        this.mobTypes.clear();
        this.mobTypes.addAll(mobTypes);
    }
    
    public void addRequirementSettings(final Settings settings) {
        this.requirementSettings.add(settings);
    }
    
    public boolean checkRequirements(final MyPet pet) {
        boolean usable = true;
        for (final Settings flagSettings : this.requirementSettings) {
            final String reqName = flagSettings.getName();
            final Requirement requirement = MyPetApi.getSkilltreeManager().getRequirement(reqName);
            if (requirement == null) {
                MyPetApi.getLogger().warning("\"" + reqName + "\" is not a valid skilltree requirement!");
            }
            else {
                if (!requirement.check(this, pet, flagSettings)) {
                    usable = false;
                }
                if (!usable) {
                    break;
                }
                continue;
            }
        }
        return usable;
    }
    
    @Override
    public String toString() {
        return "Skilltree{skilltreeName='" + this.skilltreeName + '\'' + ", displayName='" + this.displayName + '\'' + ((this.maxLevel > 0) ? (", maxLevel=" + this.maxLevel) : "") + ((this.requiredLevel > 0) ? (", requiredLevel=" + this.requiredLevel) : "") + '}';
    }
    
    public String getInheritedSkilltreeName() {
        return this.inheritedSkilltreeName;
    }
    
    public void setInheritedSkilltreeName(final String inheritedSkilltreeName) {
        this.inheritedSkilltreeName = inheritedSkilltreeName;
    }
    
    public double getWeight() {
        return this.weight;
    }
    
    public void setWeight(final double weight) {
        this.weight = weight;
    }
    
    public List<Settings> getRequirementSettings() {
        return this.requirementSettings;
    }
}
