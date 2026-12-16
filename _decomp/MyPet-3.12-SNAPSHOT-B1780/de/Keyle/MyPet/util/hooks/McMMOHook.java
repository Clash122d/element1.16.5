// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.hooks;

import de.Keyle.MyPet.api.util.locale.Translation;
import java.util.ArrayList;
import java.lang.reflect.InvocationTargetException;
import com.gmail.nossr50.util.player.UserManager;
import de.Keyle.MyPet.api.Util;
import de.Keyle.MyPet.api.util.configuration.settings.Setting;
import de.Keyle.MyPet.api.util.configuration.settings.Settings;
import org.bukkit.entity.LivingEntity;
import de.Keyle.MyPet.api.entity.leashing.LeashFlagName;
import java.util.List;
import com.gmail.nossr50.api.PartyAPI;
import org.bukkit.entity.Player;
import de.Keyle.MyPet.api.entity.leashing.LeashFlag;
import de.Keyle.MyPet.MyPetApi;
import com.gmail.nossr50.datatypes.player.McMMOPlayer;
import de.Keyle.MyPet.api.util.ReflectionUtil;
import java.lang.reflect.Method;
import de.Keyle.MyPet.api.util.hooks.PluginHookName;
import de.Keyle.MyPet.api.util.hooks.types.PartyHook;
import de.Keyle.MyPet.api.util.hooks.types.PlayerVersusPlayerHook;

@PluginHookName("mcMMO")
public class McMMOHook implements PlayerVersusPlayerHook, PartyHook
{
    private static Method METHOD_SkillType_values;
    private static Method METHOD_SkillType_getName;
    private static Method METHOD_McMMOPlayer_getSkillLevel;
    
    @Override
    public boolean onEnable() {
        boolean isV2;
        try {
            Class.forName("com.gmail.nossr50.datatypes.skills.PrimarySkillType");
            isV2 = true;
        }
        catch (final ClassNotFoundException e) {
            isV2 = false;
        }
        Class skillTypeClass;
        if (isV2) {
            skillTypeClass = ReflectionUtil.getClass("com.gmail.nossr50.datatypes.skills.PrimarySkillType");
        }
        else {
            skillTypeClass = ReflectionUtil.getClass("com.gmail.nossr50.datatypes.skills.SkillType");
        }
        McMMOHook.METHOD_SkillType_values = ReflectionUtil.getMethod(skillTypeClass, "values", (Class<?>[])new Class[0]);
        McMMOHook.METHOD_SkillType_getName = ReflectionUtil.getMethod(skillTypeClass, "getName", (Class<?>[])new Class[0]);
        McMMOHook.METHOD_McMMOPlayer_getSkillLevel = ReflectionUtil.getMethod(McMMOPlayer.class, "getSkillLevel", skillTypeClass);
        MyPetApi.getLeashFlagManager().registerLeashFlag(new JobLevelFlag());
        return true;
    }
    
    @Override
    public void onDisable() {
        MyPetApi.getLeashFlagManager().removeFlag("mcMMO");
    }
    
    @Override
    public boolean canHurt(final Player attacker, final Player defender) {
        try {
            return !PartyAPI.inSameParty(attacker, defender);
        }
        catch (final Throwable t) {
            return true;
        }
    }
    
    @Override
    public boolean isInParty(final Player player) {
        try {
            return PartyAPI.inParty(player);
        }
        catch (final Throwable t) {
            return false;
        }
    }
    
    @Override
    public List<Player> getPartyMembers(final Player player) {
        try {
            if (PartyAPI.inParty(player)) {
                final String partyName = PartyAPI.getPartyName(player);
                return PartyAPI.getOnlineMembers(partyName);
            }
        }
        catch (final Throwable t) {}
        return null;
    }
    
    @LeashFlagName("mcMMO")
    class JobLevelFlag implements LeashFlag
    {
        @Override
        public boolean check(final Player player, final LivingEntity entity, final double damage, final Settings settings) {
            try {
                for (final Object skillType : (Object[])McMMOHook.METHOD_SkillType_values.invoke(null, new Object[0])) {
                    final String skillName = McMMOHook.METHOD_SkillType_getName.invoke(skillType, new Object[0]).toString().toLowerCase();
                    if (settings.map().containsKey(skillName)) {
                        final Setting setting = settings.map().get(skillName);
                        if (Util.isInt(setting.getValue())) {
                            final int requiredLevel = Integer.parseInt(setting.getValue());
                            final McMMOPlayer mmoPlayer = UserManager.getPlayer(player);
                            final int skillLevel = (int)McMMOHook.METHOD_McMMOPlayer_getSkillLevel.invoke(mmoPlayer, skillType);
                            if (skillLevel < requiredLevel) {
                                return false;
                            }
                        }
                    }
                }
            }
            catch (final IllegalAccessException | InvocationTargetException e) {
                e.printStackTrace();
            }
            return true;
        }
        
        @Override
        public String getMissingMessage(final Player player, final LivingEntity entity, final double damage, final Settings settings) {
            try {
                final List<String> skills = new ArrayList<String>();
                for (final Object skillType : (Object[])McMMOHook.METHOD_SkillType_values.invoke(null, new Object[0])) {
                    final String skillName = McMMOHook.METHOD_SkillType_getName.invoke(skillType, new Object[0]).toString();
                    if (settings.map().containsKey(skillName.toLowerCase())) {
                        final Setting setting = settings.map().get(skillName.toLowerCase());
                        if (Util.isInt(setting.getValue())) {
                            final int requiredLevel = Integer.parseInt(setting.getValue());
                            skills.add(skillName + ": " + Translation.getString("Name.Level", player) + " " + requiredLevel);
                        }
                    }
                }
                return "mcMMO: " + String.join(", ", skills);
            }
            catch (final IllegalAccessException | InvocationTargetException e) {
                return null;
            }
        }
    }
}
