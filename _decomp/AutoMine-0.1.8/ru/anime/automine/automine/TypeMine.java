// 
// Decompiled by Procyon v0.6.0
// 

package ru.anime.automine.automine;

import org.bukkit.Material;
import java.util.Map;
import ru.anime.automine.util.Pair;
import java.util.List;

public class TypeMine
{
    private final String id;
    private final String name;
    private final Integer chance;
    private List<Pair<Float, String>> blockList;
    private final List<String> update_message;
    private final Map<Material, String> customDrop;
    
    public TypeMine(final String id, final String name, final Integer chance, final List<Pair<Float, String>> blockList, final List<String> updateMessage, final Map<Material, String> customDrop) {
        this.id = id;
        this.name = name;
        this.chance = chance;
        this.blockList = blockList;
        this.update_message = updateMessage;
        this.customDrop = customDrop;
    }
    
    public String getId() {
        return this.id;
    }
    
    public String getName() {
        return this.name;
    }
    
    public Integer getChance() {
        return this.chance;
    }
    
    public Map<Material, String> getCustomDrop() {
        return this.customDrop;
    }
    
    public List<Pair<Float, String>> getBlockList() {
        return this.blockList;
    }
    
    public List<String> getUpdate_message() {
        return this.update_message;
    }
}
