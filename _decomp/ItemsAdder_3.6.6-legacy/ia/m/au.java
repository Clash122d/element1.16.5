// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.potion.PotionEffectType;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.block.Biome;
import java.util.Iterator;
import dev.lone.itemsadder.a;
import org.bukkit.ChatColor;
import dev.lone.itemsadder.Main;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import org.bukkit.plugin.Plugin;

public class aU
{
    final Plugin kF;
    final G kG;
    public final HashMap<String, aX> kH;
    private boolean kI;
    public final List<String> kJ;
    
    public aU(final Plugin kf, final G kg) {
        this.kH = new HashMap<String, aX>();
        this.kI = true;
        this.kJ = new ArrayList<String>();
        this.kF = kf;
        this.kG = kg;
    }
    
    public void s(final boolean ki) {
        this.kI = ki;
    }
    
    public boolean isEnabled() {
        return this.kI;
    }
    
    public void dn() {
        for (rd rd : this.kG.p()) {
            final List<String> ci = rd.cI("huds");
            if (ci == null) {
                if (!Main.Aw.cP("debug.items.log-huds-loading")) {
                    continue;
                }
                ru.dT(ChatColor.YELLOW + "    No huds found in file " + rd.oU());
            }
            else {
                final String cm = rd.cM("info.namespace");
                int n = 0;
                for (String s : ci) {
                    if (Main.Aw.cP("debug.items.log-huds-loading")) {
                        ru.dT("    Detected HUD: " + s);
                    }
                    if (!rd.a("huds." + s + ".enabled", Boolean.valueOf(true))) {
                        if (!Main.Aw.cP("debug.items.log-huds-loading")) {
                            continue;
                        }
                        ru.dT("    Skip disabled HUD");
                    }
                    else {
                        K k = null;
                        final int cn = rd.cN("huds." + s + ".value.min");
                        final int cn2 = rd.cN("huds." + s + ".value.max");
                        final String cm2 = rd.cM("huds." + s + ".value.player_stat_name");
                        final String cm3 = rd.cM("huds." + s + ".type");
                        switch (cm3) {
                            case "STATUS": {
                                final aS as = this.kG.aT.ki.get(rd.cM("huds." + s + ".images.positive"));
                                final aS as2 = this.kG.aT.ki.get(rd.cM("huds." + s + ".images.half"));
                                final aS as3 = this.kG.aT.ki.get(rd.cM("huds." + s + ".images.negative"));
                                if (as == null) {
                                    ru.dU("Failed to load positive font_image for hud " + s + ". font_image doesn't exists. " + rd.oV());
                                }
                                if (as2 == null) {
                                    ru.dU("Failed to load half font_image for hud " + s + ". font_image doesn't exists. " + rd.oV());
                                }
                                if (as3 == null) {
                                    ru.dU("Failed to load negative font_image for hud " + s + ". font_image doesn't exists. " + rd.oV());
                                }
                                final ba value = new ba(cm, s, cm2, bb.valueOf(rd.B("huds." + s + ".direction", "RIGHT")), as, as2, as3, rd.cN("huds." + s + ".x_position_pixels"), cn2, rd.a("huds." + s + ".show.auto", Boolean.valueOf(true)), rd.a("huds." + s + ".show.creative", Boolean.valueOf(true)), rd.a("huds." + s + ".show.underwater", Boolean.valueOf(true)), rd.a("huds." + s + ".show.riding", Boolean.valueOf(true)), rd.cN("huds." + s + ".value.start"), cn, cn2, rd.cW("huds." + s + ".worlds"));
                                this.a(rd, s, value);
                                this.kH.put(value.getNamespacedID(), value);
                                k = value;
                                break;
                            }
                            case "FRAMES": {
                                final List<String> cw = rd.cW("huds." + s + ".images.frames");
                                int n3 = 0;
                                for (int i = cn; i <= cn2; ++i) {
                                    ++n3;
                                }
                                if (cw.size() != n3) {
                                    ru.dU("Frames amount " + cw.size() + " is different from total amount of possible values " + n3 + " (" + cn + " to " + cn2 + ") of hud '" + s + "'. File: " + rd.oV());
                                    break;
                                }
                                final HashMap<Integer, aS> hashMap = new HashMap<Integer, aS>();
                                int j = cn;
                                for (String key : cw) {
                                    final aS value2 = this.kG.aT.ki.get(key);
                                    if (value2 == null) {
                                        ru.dU("font_image '" + key + "' not found for frame '" + j + "' of hud '" + s + "'. File: " + rd.oV());
                                    }
                                    else {
                                        hashMap.put(j, value2);
                                    }
                                    ++j;
                                }
                                if (hashMap.size() == 0) {
                                    ru.dU("No frame specified for hud '" + s + "'. File: " + rd.oV());
                                    break;
                                }
                                final aY value3 = new aY(cm, s, cm2, hashMap, rd.cN("huds." + s + ".x_position_pixels"), rd.a("huds." + s + ".show.auto", Boolean.valueOf(true)), rd.a("huds." + s + ".show.creative", Boolean.valueOf(true)), rd.a("huds." + s + ".show.underwater", Boolean.valueOf(true)), rd.a("huds." + s + ".show.riding", Boolean.valueOf(true)), rd.cN("huds." + s + ".value.start"), cn, cn2, rd.cW("huds." + s + ".worlds"));
                                this.a(rd, s, value3);
                                this.kH.put(value3.getNamespacedID(), value3);
                                k = value3;
                                break;
                            }
                            case "CUSTOM": {
                                final ArrayList list = new ArrayList();
                                final aV value4 = new aV(cm, s, rd.B("huds." + s + ".value.player_stat_name", "no_stat"), rd.cN("huds." + s + ".x_position_pixels"), rd.a("huds." + s + ".show.auto", Boolean.valueOf(true)), rd.a("huds." + s + ".show.creative", Boolean.valueOf(true)), rd.a("huds." + s + ".show.underwater", Boolean.valueOf(true)), rd.a("huds." + s + ".show.riding", Boolean.valueOf(true)), rd.cN("huds." + s + ".value.start"), cn, cn2, rd.cW("huds." + s + ".worlds"));
                                this.a(rd, s, value4);
                                this.kH.put(value4.getNamespacedID(), value4);
                                k = value4;
                                break;
                            }
                        }
                        if (k == null) {
                            continue;
                        }
                        a.bz(k.getNamespacedID());
                        if (cm2 == null) {
                            continue;
                        }
                        this.kJ.add(cm2);
                    }
                }
                ++n;
            }
        }
    }
    
    void a(final rd rd, final String s, final aZ az) {
        if (rd.cG("huds." + s + ".value.triggers")) {
            if (rd.cG("huds." + s + ".value.triggers.decrement")) {
                final ConfigurationSection cy = rd.cY("huds." + s + ".value.triggers.decrement");
                for (String s2 : cy.getKeys(false)) {
                    if (s2.startsWith("generic_over_time")) {
                        az.a(new bm(cy.getInt(s2 + ".every_ticks"), -(float)cy.getDouble(s2 + ".amount"), cy.getInt(s2 + ".min_sky_light", -1), cy.getInt(s2 + ".max_sky_light", -1)));
                    }
                    else if (s2.startsWith("biome_over_time")) {
                        az.a(new bl(Biome.valueOf(cy.getString(s2 + ".biome")), cy.getInt(s2 + ".every_ticks"), -(float)cy.getDouble(s2 + ".amount"), cy.getInt(s2 + ".min_sky_light", -1), cy.getInt(s2 + ".max_sky_light", -1)));
                    }
                    else {
                        if (!s2.startsWith("food_level_change")) {
                            continue;
                        }
                        az.a(new bc((float)cy.getDouble(s2 + ".amount")));
                    }
                }
            }
            if (rd.cG("huds." + s + ".value.triggers.increment")) {
                final ConfigurationSection cy2 = rd.cY("huds." + s + ".value.triggers.increment");
                for (String s3 : cy2.getKeys(false)) {
                    if (s3.startsWith("food_level_change")) {
                        az.a(new be((float)cy2.getDouble(s3 + ".amount")));
                    }
                    else if (s3.startsWith("player_respawn")) {
                        az.a(new bf((float)cy2.getDouble(s3 + ".amount")));
                    }
                    else if (s3.startsWith("generic_over_time")) {
                        az.a(new bm(cy2.getInt(s3 + ".every_ticks"), (float)cy2.getDouble(s3 + ".amount"), cy2.getInt(s3 + ".min_sky_light", -1), cy2.getInt(s3 + ".max_sky_light", -1)));
                    }
                    else {
                        if (!s3.startsWith("biome_over_time")) {
                            continue;
                        }
                        az.a(new bl(Biome.valueOf(cy2.getString(s3 + ".biome")), cy2.getInt(s3 + ".every_ticks"), (float)cy2.getDouble(s3 + ".amount"), cy2.getInt(s3 + ".min_sky_light", -1), cy2.getInt(s3 + ".max_sky_light", -1)));
                    }
                }
            }
            if (rd.cG("huds." + s + ".value.triggers.on_min_value")) {
                for (String s4 : rd.cI("huds." + s + ".value.triggers.on_min_value")) {
                    if (s4.startsWith("damage_player")) {
                        az.a(new bg(rd.cN("huds." + s + ".value.triggers.on_min_value." + s4 + ".every_ticks"), rd.cO("huds." + s + ".value.triggers.on_min_value." + s4 + ".damage"), az.dE(), bi.LESS_EQUAL));
                    }
                    else {
                        if (!s4.startsWith("potion_effect")) {
                            continue;
                        }
                        final PotionEffectType cr = rd.cR("huds." + s + ".value.triggers.on_min_value." + s4 + ".type");
                        if (cr == null) {
                            ru.dU("Invalid 'type' for 'potion_effect' of  HUD '" + s + "'. File: " + rd.oV());
                        }
                        else {
                            az.a(new bj(rd.cN("huds." + s + ".value.triggers.on_min_value." + s4 + ".every_ticks"), rd.cO("huds." + s + ".value.triggers.on_min_value." + s4 + ".damage"), new dX(cr, rd.cN("huds." + s + ".value.triggers.on_min_value." + s4 + ".amplifier"), rd.cN("huds." + s + ".value.triggers.on_min_value." + s4 + ".duration"), rd.cP("huds." + s + ".value.triggers.on_min_value." + s4 + ".ambient")), bi.LESS_EQUAL));
                        }
                    }
                }
            }
        }
    }
}
