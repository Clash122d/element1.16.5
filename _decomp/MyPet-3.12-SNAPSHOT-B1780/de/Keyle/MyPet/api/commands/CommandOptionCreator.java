// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.commands;

import de.Keyle.MyPet.MyPetApi;
import java.util.ArrayList;
import java.util.List;

public class CommandOptionCreator
{
    protected List<String> options;
    
    public CommandOptionCreator() {
        this.options = new ArrayList<String>();
    }
    
    public CommandOptionCreator add(final String option) {
        this.options.add(option);
        return this;
    }
    
    public CommandOptionCreator add(final String from, final String option) {
        if (MyPetApi.getCompatUtil().isCompatible(from)) {
            this.options.add(option);
        }
        return this;
    }
    
    public CommandOptionCreator add(final String from, final String toExcluding, final String option) {
        if (MyPetApi.getCompatUtil().isCompatible(from) && !MyPetApi.getCompatUtil().isCompatible(toExcluding)) {
            this.options.add(option);
        }
        return this;
    }
    
    public List<String> get() {
        return this.options;
    }
}
