// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.util;

import com.jedk1.jedcore.ability.waterbending.WaterBlast;
import com.projectkorra.projectkorra.earthbending.CollapseWall;
import com.projectkorra.projectkorra.earthbending.Collapse;
import com.projectkorra.projectkorra.earthbending.RaiseEarthWall;
import com.projectkorra.projectkorra.earthbending.RaiseEarth;
import com.projectkorra.projectkorra.earthbending.Ripple;
import com.projectkorra.projectkorra.earthbending.Shockwave;
import com.projectkorra.projectkorra.waterbending.ice.IceSpikePillarField;
import com.projectkorra.projectkorra.waterbending.ice.IceSpikePillar;
import com.projectkorra.projectkorra.waterbending.ice.IceSpikeBlast;
import com.projectkorra.projectkorra.waterbending.SurgeWaveAdm;
import com.projectkorra.projectkorra.waterbending.SurgeWave;
import com.projectkorra.projectkorra.waterbending.SurgeWallAdm;
import com.projectkorra.projectkorra.waterbending.SurgeWall;
import com.projectkorra.projectkorra.waterbending.TorrentWave;
import com.projectkorra.projectkorra.waterbending.Torrent;
import com.projectkorra.projectkorra.waterbending.WaterSpoutWave;
import com.projectkorra.projectkorra.waterbending.WaterSpoutAdm;
import com.projectkorra.projectkorra.waterbending.WaterSpout;
import com.projectkorra.projectkorra.firebending.BlazeRing;
import com.projectkorra.projectkorra.firebending.BlazeArc;
import com.projectkorra.projectkorra.firebending.Blaze;
import com.projectkorra.projectkorra.firebending.FireBlastCharged;
import com.projectkorra.projectkorra.firebending.FireBlast;
import java.util.HashMap;
import com.projectkorra.projectkorra.ability.CoreAbility;
import java.util.Map;

public class AbilitySelector
{
    private static Map<String, CoreAbility> specialAbilities;
    
    public static CoreAbility getAbility(final String abilityName) {
        final CoreAbility ability = AbilitySelector.specialAbilities.get(abilityName);
        if (ability != null) {
            return ability;
        }
        return CoreAbility.getAbility(abilityName);
    }
    
    static {
        (AbilitySelector.specialAbilities = new HashMap<String, CoreAbility>()).put("FireBlast", CoreAbility.getAbility((Class)FireBlast.class));
        AbilitySelector.specialAbilities.put("FireBlastCharged", CoreAbility.getAbility((Class)FireBlastCharged.class));
        AbilitySelector.specialAbilities.put("Blaze", CoreAbility.getAbility((Class)Blaze.class));
        AbilitySelector.specialAbilities.put("BlazeArc", CoreAbility.getAbility((Class)BlazeArc.class));
        AbilitySelector.specialAbilities.put("BlazeRing", CoreAbility.getAbility((Class)BlazeRing.class));
        AbilitySelector.specialAbilities.put("WaterSpout", CoreAbility.getAbility((Class)WaterSpout.class));
        AbilitySelector.specialAbilities.put("WaterSpoutAdm", CoreAbility.getAbility((Class)WaterSpoutAdm.class));
        AbilitySelector.specialAbilities.put("WaterSpoutWave", CoreAbility.getAbility((Class)WaterSpoutWave.class));
        AbilitySelector.specialAbilities.put("Torrent", CoreAbility.getAbility((Class)Torrent.class));
        AbilitySelector.specialAbilities.put("TorrentWave", CoreAbility.getAbility((Class)TorrentWave.class));
        AbilitySelector.specialAbilities.put("SurgeWall", CoreAbility.getAbility((Class)SurgeWall.class));
        AbilitySelector.specialAbilities.put("SurgeWallAdm", CoreAbility.getAbility((Class)SurgeWallAdm.class));
        AbilitySelector.specialAbilities.put("SurgeWave", CoreAbility.getAbility((Class)SurgeWave.class));
        AbilitySelector.specialAbilities.put("SurgeWaveAdm", CoreAbility.getAbility((Class)SurgeWaveAdm.class));
        AbilitySelector.specialAbilities.put("IceSpike", CoreAbility.getAbility((Class)IceSpikeBlast.class));
        AbilitySelector.specialAbilities.put("IceSpikeBlast", CoreAbility.getAbility((Class)IceSpikeBlast.class));
        AbilitySelector.specialAbilities.put("IceSpikePillar", CoreAbility.getAbility((Class)IceSpikePillar.class));
        AbilitySelector.specialAbilities.put("IceSpikePillarField", CoreAbility.getAbility((Class)IceSpikePillarField.class));
        AbilitySelector.specialAbilities.put("Shockwave", CoreAbility.getAbility((Class)Shockwave.class));
        AbilitySelector.specialAbilities.put("Ripple", CoreAbility.getAbility((Class)Ripple.class));
        AbilitySelector.specialAbilities.put("RaiseEarth", CoreAbility.getAbility((Class)RaiseEarth.class));
        AbilitySelector.specialAbilities.put("RaiseEarthWall", CoreAbility.getAbility((Class)RaiseEarthWall.class));
        AbilitySelector.specialAbilities.put("Collapse", CoreAbility.getAbility((Class)Collapse.class));
        AbilitySelector.specialAbilities.put("CollapseWall", CoreAbility.getAbility((Class)CollapseWall.class));
        AbilitySelector.specialAbilities.put("WaterGimbal", CoreAbility.getAbility((Class)WaterBlast.class));
    }
}
