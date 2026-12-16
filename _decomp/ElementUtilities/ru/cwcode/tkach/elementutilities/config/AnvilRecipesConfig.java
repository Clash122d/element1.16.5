// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.elementutilities.config;

import lombok.Generated;
import ru.cwcode.tkach.elementutilities.data.AnvilRecipe;
import java.util.List;
import ru.cwcode.tkach.minedi.common.cwcode.config.Config;
import ru.cwcode.tkach.minedi.common.cwcode.config.ReloadableYmlConfig;

@Config
public class AnvilRecipesConfig extends ReloadableYmlConfig
{
    List<AnvilRecipe> recipes;
    
    public AnvilRecipesConfig() {
        this.recipes = List.of(new AnvilRecipe());
    }
    
    @Generated
    public List<AnvilRecipe> getRecipes() {
        return this.recipes;
    }
}
