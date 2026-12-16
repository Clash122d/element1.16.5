// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.abilitieshud.utils;

import java.util.HashMap;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.BendingPlayer;
import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;
import ru.elementcraft.abilitieshud.BindingGui;
import com.projectkorra.projectkorra.ability.util.MultiAbilityManager;
import com.projectkorra.projectkorra.ability.MultiAbility;
import com.projectkorra.projectkorra.ability.CoreAbility;
import ru.elementcraft.abilitieshud.AbilitiesHud;
import dev.lone.itemsadder.api.FontImages.FontImageWrapper;
import java.util.Map;
import lombok.Generated;
import java.util.logging.Logger;

public final class IAUtils
{
    @Generated
    private static final Logger log;
    static Map<Integer, String> shadows;
    static Map<Character, FontImageWrapper> digits;
    static Map<String, String> abilities;
    static Map<String, String> abilitiesElementImages;
    static String empty;
    static String active;
    static String combo;
    static String defaultAbility;
    
    public static void load(final boolean logError) {
        IAUtils.shadows.clear();
        IAUtils.digits.clear();
        IAUtils.abilities.clear();
        IAUtils.abilitiesElementImages.clear();
        IAUtils.empty = new FontImageWrapper("korra_abilities:empty").getString();
        IAUtils.active = new FontImageWrapper("korra_abilities:active").getString();
        IAUtils.combo = new FontImageWrapper("korra_abilities:combo").getString();
        IAUtils.defaultAbility = new FontImageWrapper("korra_abilities:default_ability").getString();
        for (int i = 0; i < 10; ++i) {
            IAUtils.digits.put(String.valueOf(i).charAt(0), new FontImageWrapper("korra_abilities:digit_" + i));
        }
        for (int i = 1; i <= AbilitiesHud.getSettings().getCooldownFrames(); ++i) {
            IAUtils.shadows.put(i, new FontImageWrapper("korra_abilities:shadow_" + i).applyPixelsOffset(-20));
        }
        for (CoreAbility ability : CoreAbility.getAbilities()) {
            if (ability instanceof final MultiAbility ma) {
                IAUtils.log.info("Loading multiability " + ability.getName() + ", contains " + ma.getMultiAbilities().size() + " multiabilities");
                for (MultiAbilityManager.MultiAbilityInfoSub multiAbility : ma.getMultiAbilities()) {
                    KorraUtils.getMultiAbilities().put(multiAbility.getName(), ability.getName() + " " + multiAbility.getName());
                }
            }
            if (!BindingGui.ABILITY_TO_SETTINGS_MAP.containsKey(ability.getName().toLowerCase())) {
                continue;
            }
            try {
                final FontImageWrapper fi = new FontImageWrapper("korra_abilities:ability_" + ability.getName());
                if (!fi.exists()) {
                    final FontImageWrapper elementAbilityImage = new FontImageWrapper("korra_abilities:ea_" + BindingGui.ABILITY_TO_SETTINGS_MAP.get(ability.getName().toLowerCase()).sectionName());
                    if (elementAbilityImage.exists()) {
                        IAUtils.abilitiesElementImages.putIfAbsent(BindingGui.ABILITY_TO_SETTINGS_MAP.get(ability.getName().toLowerCase()).sectionName(), elementAbilityImage.getString());
                    }
                    IAUtils.abilities.put(ability.getName(), elementAbilityImage.exists() ? elementAbilityImage.getString() : IAUtils.defaultAbility);
                }
                else {
                    IAUtils.abilities.put(ability.getName(), fi.getString());
                }
            }
            catch (final Throwable t) {
                if (!logError) {
                    continue;
                }
                IAUtils.log.info("Error loading icon for ability " + ability.getName());
                t.printStackTrace();
            }
        }
    }
    
    public static String offset(final int i) {
        if (i == 0) {
            return "";
        }
        return ":offset_" + i;
    }
    
    public static List<FontImageWrapper> intToImages(final String amount) {
        final List<FontImageWrapper> images = new ArrayList<FontImageWrapper>();
        for (int i = 0; i < amount.length(); ++i) {
            final char c = amount.charAt(i);
            final FontImageWrapper img = IAUtils.digits.get(c);
            if (img != null) {
                images.add(img);
            }
        }
        return images;
    }
    
    public static String getAbilityString(final BendingPlayer player, final CoreAbility ability) {
        return (ability == null) ? IAUtils.empty : (getAbilityIcon(ability) + getCooldownDisplayString(player, ability, (int)player.getCooldownInSeconds((Ability)ability), AbilitiesHud.getInstance().getCooldowns().getOrDefault(ability.getName(), 0)));
    }
    
    public static String getAbilityIcon(final CoreAbility ability) {
        return IAUtils.abilities.getOrDefault(ability.getName(), IAUtils.abilitiesElementImages.get(ability.getElement().getName().toLowerCase()));
    }
    
    public static String getCooldownDisplayString(final BendingPlayer bPlayer, final CoreAbility ability, final int playerCooldown, final int abilityCooldown) {
        if (playerCooldown > 0) {
            final int frame = Math.min((int)Math.ceil(playerCooldown / (double)abilityCooldown * AbilitiesHud.getSettings().getCooldownFrames()), AbilitiesHud.getSettings().getCooldownFrames());
            final StringBuilder result = new StringBuilder(IAUtils.shadows.get(frame));
            final List<FontImageWrapper> numbers = intToImages(String.valueOf(playerCooldown));
            result.append(offset(-28 - numbers.stream().mapToInt(FontImageWrapper::getWidth).sum() / 2 - numbers.size()));
            for (int i = 0; i < numbers.size(); ++i) {
                result.append(numbers.get(i).getString());
                if (i < numbers.size() - 1) {
                    result.append(offset(2));
                }
            }
            result.append(offset(10 - numbers.stream().mapToInt(FontImageWrapper::getWidth).sum() / 2 - numbers.size() - ((String.valueOf(playerCooldown).length() % 2 != 0) ? 1 : 0)));
            return result.toString();
        }
        final Boolean canBend = bPlayer.canBendCached((Class)ability.getClass());
        if (canBend != null && !canBend) {
            return (String)IAUtils.shadows.get(AbilitiesHud.getSettings().getCooldownFrames()) + offset(-20);
        }
        return "";
    }
    
    @Generated
    private IAUtils() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
    
    static {
        log = Logger.getLogger(IAUtils.class.getName());
        IAUtils.shadows = new HashMap<Integer, String>();
        IAUtils.digits = new HashMap<Character, FontImageWrapper>();
        IAUtils.abilities = new HashMap<String, String>();
        IAUtils.abilitiesElementImages = new HashMap<String, String>();
    }
}
