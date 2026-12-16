// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.ability.util;

import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.map.FastMap;
import java.util.HashSet;
import java.util.Set;
import com.projectkorra.projectkorra.Element;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import com.projectkorra.projectkorra.BendingPlayer;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.ability.PassiveAbility;
import com.projectkorra.projectkorra.ability.CoreAbility;
import java.util.Map;

public class PassiveManager
{
    private static final Map<String, CoreAbility> PASSIVES;
    private static final Map<PassiveAbility, Class<? extends CoreAbility>> PASSIVE_CLASSES;
    
    public static void registerPassives(final Player player) {
        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
        if (bPlayer == null) {
            return;
        }
        for (final CoreAbility ability : PassiveManager.PASSIVES.values()) {
            if (ability instanceof final PassiveAbility passiveAbility) {
                if (!hasPassive(player, ability)) {
                    continue;
                }
                if (CoreAbility.hasAbility(player, ability.getClass())) {
                    continue;
                }
                if (!passiveAbility.isInstantiable()) {
                    continue;
                }
                final Class<? extends CoreAbility> clazz = PassiveManager.PASSIVE_CLASSES.get(passiveAbility);
                constructAndStartPassiveAbility(player, clazz);
            }
        }
    }
    
    private static void constructAndStartPassiveAbility(final Player player, final Class<? extends CoreAbility> passiveAbility) {
        try {
            final Constructor<?> constructor = passiveAbility.getConstructor(Player.class);
            final Object object = constructor.newInstance(player);
            ((CoreAbility)object).start();
        }
        catch (final InstantiationException | IllegalAccessException | IllegalArgumentException | InvocationTargetException | NoSuchMethodException | SecurityException e) {
            e.printStackTrace();
        }
    }
    
    public static void togglePassive(final Player player, final Class<? extends CoreAbility> ability, final boolean toggled) {
        if (player == null || ability == null) {
            return;
        }
        final CoreAbility coreAbility = CoreAbility.getAbility(player, ability);
        if (toggled) {
            if (coreAbility == null) {
                final CoreAbility registeredAbility = CoreAbility.getAbility(ability);
                if (registeredAbility instanceof final PassiveAbility passiveAbility) {
                    if (!passiveAbility.isInstantiable()) {
                        return;
                    }
                }
                constructAndStartPassiveAbility(player, ability);
            }
            return;
        }
        if (coreAbility != null) {
            coreAbility.remove();
        }
    }
    
    public static boolean hasPassive(final Player player, final CoreAbility passive) {
        if (player == null) {
            return false;
        }
        if (passive == null) {
            return false;
        }
        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
        Element element = passive.getElement();
        if (passive.getElement() instanceof final Element.SubElement subElement) {
            element = subElement.getParentElement(player);
        }
        return bPlayer != null && passive instanceof PassiveAbility && passive.isEnabled() && bPlayer.canBendPassive(passive) && bPlayer.isToggled() && bPlayer.isElementToggled(element);
    }
    
    public static Set<String> getPassivesForElement(final Element element) {
        final Set<String> passives = new HashSet<String>();
        for (final CoreAbility passive : PassiveManager.PASSIVES.values()) {
            if (passive.getElement() == element) {
                passives.add(passive.getName());
            }
            else {
                if (!(passive.getElement() instanceof Element.SubElement)) {
                    continue;
                }
                final Element check = ((Element.SubElement)passive.getElement()).getParentElement();
                if (check != element) {
                    continue;
                }
                passives.add(passive.getName());
            }
        }
        return passives;
    }
    
    public static Map<String, CoreAbility> getPassives() {
        return PassiveManager.PASSIVES;
    }
    
    public static Map<PassiveAbility, Class<? extends CoreAbility>> getPassiveClasses() {
        return PassiveManager.PASSIVE_CLASSES;
    }
    
    static {
        PASSIVES = (Map)FastMap.newMap();
        PASSIVE_CLASSES = (Map)FastMap.newMap();
    }
}
