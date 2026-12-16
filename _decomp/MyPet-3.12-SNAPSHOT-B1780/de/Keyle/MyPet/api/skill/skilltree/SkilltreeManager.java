// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.skill.skilltree;

import de.Keyle.MyPet.api.skill.skilltree.requirements.RequirementName;
import java.util.Iterator;
import de.Keyle.MyPet.api.Util;
import java.util.ArrayList;
import de.Keyle.MyPet.MyPetApi;
import java.util.TreeMap;
import de.Keyle.MyPet.api.entity.MyPet;
import java.util.Comparator;
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.HashMap;
import de.Keyle.MyPet.api.skill.skilltree.requirements.Requirement;
import java.util.Map;
import de.Keyle.MyPet.api.util.service.ServiceName;
import de.Keyle.MyPet.api.util.service.Load;
import de.Keyle.MyPet.api.util.service.ServiceContainer;

@Load(Load.State.OnLoad)
@ServiceName("SkilltreeManager")
public class SkilltreeManager implements ServiceContainer
{
    Map<String, Skilltree> skilltrees;
    Map<String, Requirement> requirements;
    
    public SkilltreeManager() {
        this.skilltrees = new HashMap<String, Skilltree>();
        this.requirements = new HashMap<String, Requirement>();
    }
    
    @Override
    public void onDisable() {
        this.clearSkilltrees();
    }
    
    public void registerSkilltree(final Skilltree skilltree) {
        this.skilltrees.put(skilltree.getName(), skilltree);
    }
    
    public Skilltree getSkilltree(final String name) {
        return this.skilltrees.get(name);
    }
    
    public Set<String> getSkilltreeNames() {
        return this.skilltrees.keySet();
    }
    
    public List<String> getOrderedSkilltreeNames() {
        final List<String> names = new LinkedList<String>(this.skilltrees.keySet());
        names.sort(Comparator.comparingInt(o -> this.skilltrees.get(o).getOrder()));
        return names;
    }
    
    public Collection<Skilltree> getSkilltrees() {
        return this.skilltrees.values();
    }
    
    public List<Skilltree> getOrderedSkilltrees() {
        final List<Skilltree> skilltrees = new LinkedList<Skilltree>(this.skilltrees.values());
        skilltrees.sort(Comparator.comparingInt(Skilltree::getOrder));
        return skilltrees;
    }
    
    public Skilltree getRandomSkilltree(final MyPet pet) {
        final TreeMap<Double, Skilltree> skilltreeMap = new TreeMap<Double, Skilltree>();
        final List<Skilltree> skilltrees = new ArrayList<Skilltree>(MyPetApi.getSkilltreeManager().getSkilltrees());
        if (skilltrees.size() == 0) {
            return null;
        }
        double totalWeight = 0.0;
        for (final Skilltree skilltree : skilltrees) {
            if (skilltree.getMobTypes().contains(pet.getPetType()) && skilltree.checkRequirements(pet) && skilltree.getWeight() > 0.0) {
                skilltreeMap.put(totalWeight, skilltree);
                totalWeight += skilltree.getWeight();
            }
        }
        double num = (1.0 - Util.getRandom().nextDouble()) * totalWeight;
        try {
            num = skilltreeMap.floorKey(num);
            return skilltreeMap.get(num);
        }
        catch (final NullPointerException e) {
            return null;
        }
    }
    
    public boolean hasSkilltree(final String name) {
        return this.skilltrees.containsKey(name);
    }
    
    public void clearSkilltrees() {
        this.skilltrees.clear();
    }
    
    public void registerRequirement(final Requirement Requirement) {
        final String requirementName = this.getRequirementName(Requirement.getClass());
        this.requirements.put(requirementName.toLowerCase(), Requirement);
    }
    
    public Requirement getRequirement(final String requirementName) {
        return this.requirements.get(requirementName.toLowerCase());
    }
    
    public String getRequirementName(final Class clazz) {
        if (clazz == Object.class) {
            return null;
        }
        if (Requirement.class.isAssignableFrom(clazz)) {
            final RequirementName requirementName = clazz.getAnnotation(RequirementName.class);
            if (requirementName != null) {
                return requirementName.value();
            }
        }
        String requirementName2 = this.getRequirementName(clazz.getSuperclass());
        if (requirementName2 != null) {
            return requirementName2;
        }
        for (final Class c : clazz.getInterfaces()) {
            requirementName2 = this.getRequirementName(c);
            if (requirementName2 != null) {
                return requirementName2;
            }
        }
        return null;
    }
    
    public void removeRequirement(final String requirementName) {
        this.requirements.remove(requirementName);
    }
    
    public void removeRequirement(final Requirement requirement) {
        final String requirementName = this.getRequirementName(requirement.getClass());
        this.removeRequirement(requirementName);
    }
}
