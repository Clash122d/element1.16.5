// 
// Decompiled by Procyon v0.6.0
// 

package splug.experiencebottles.general;

import java.util.HashMap;
import java.util.Map;

public class ExpBottlesManager
{
    private final Map<String, ExperienceBottle> experienceBottles;
    
    public ExpBottlesManager() {
        this.experienceBottles = new HashMap<String, ExperienceBottle>();
    }
    
    public void addExpBottle(final ExperienceBottle bottle) {
        this.experienceBottles.put(bottle.getKey(), bottle);
    }
    
    public ExperienceBottle getByKey(final String key) {
        return this.experienceBottles.get(key);
    }
}
