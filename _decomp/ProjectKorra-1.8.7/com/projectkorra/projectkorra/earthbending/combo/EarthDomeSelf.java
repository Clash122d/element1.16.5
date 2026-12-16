// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.earthbending.combo;

import com.projectkorra.projectkorra.util.ClickType;
import com.projectkorra.projectkorra.ability.util.ComboManager;
import java.util.ArrayList;
import org.bukkit.Location;
import com.projectkorra.projectkorra.earthbending.EarthDome;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.ability.ComboAbility;
import com.projectkorra.projectkorra.ability.EarthAbility;

public class EarthDomeSelf extends EarthAbility implements ComboAbility
{
    public EarthDomeSelf(final Player player) {
        super(player);
        new EarthDome(player);
    }
    
    @Override
    public void progress() {
    }
    
    @Override
    public boolean isSneakAbility() {
        return false;
    }
    
    @Override
    public boolean isHarmlessAbility() {
        return false;
    }
    
    @Override
    public long getCooldown() {
        return 0L;
    }
    
    @Override
    public String getName() {
        return "EarthDome";
    }
    
    @Override
    public Location getLocation() {
        return null;
    }
    
    @Override
    public Object createNewComboInstance(final Player player) {
        return new EarthDomeSelf(player);
    }
    
    @Override
    public ArrayList<ComboManager.AbilityInformation> getCombination() {
        final ArrayList<ComboManager.AbilityInformation> combo = new ArrayList<ComboManager.AbilityInformation>();
        combo.add(new ComboManager.AbilityInformation("RaiseEarth", ClickType.RIGHT_CLICK_BLOCK));
        combo.add(new ComboManager.AbilityInformation("Shockwave", ClickType.RIGHT_CLICK_BLOCK));
        return combo;
    }
    
    @Override
    public String getInstructions() {
        return "\n(Self) RaiseEarth (Right click) > Shockwave (Right click)\n(Projection) RaiseEarth(Right click) > Shockwave (Left click)";
    }
}
