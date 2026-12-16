// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.abilitieshud.utils;

import ru.elementcraft.commons.__libraries__.nbtapi.iface.ReadWriteItemNBT;
import com.projectkorra.projectkorra.CanBendResult;
import dev.lone.itemsadder.api.FontImages.FontImageWrapper;
import ru.elementcraft.abilitieshud.BindingGui;
import com.projectkorra.projectkorra.CanBendResultType;
import com.projectkorra.projectkorra.CanBendQuery;
import com.projectkorra.projectkorra.event.HudSlotBuildEvent;
import java.util.HashMap;
import com.projectkorra.projectkorra.BendingPlayer;
import me.clip.placeholderapi.PlaceholderAPI;
import net.kyori.adventure.text.format.TextDecoration;
import net.kyori.adventure.text.Component;
import ru.elementcraft.abilitieshud.AbilitiesHud;
import ru.elementcraft.commons.__libraries__.nbtapi.NBT;
import org.bukkit.Material;
import com.projectkorra.projectkorra.config.skills.SkillConfig;
import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.ability.FakeAbility;
import com.projectkorra.projectkorra.ability.util.MultiAbilityManager;
import com.projectkorra.projectkorra.ability.MultiAbility;
import org.bukkit.ChatColor;
import com.projectkorra.projectkorra.ability.CoreAbility;
import java.util.Map;
import lombok.Generated;
import java.util.logging.Logger;

public final class KorraUtils
{
    @Generated
    private static final Logger log;
    private static final Map<String, String> multiAbilities;
    private static String lastUsedCombo;
    
    public static CoreAbility getAbilityByName(final String name) {
        final CoreAbility ability = CoreAbility.getAbility(name);
        if (ability != null) {
            return ability;
        }
        final String stripName = ChatColor.stripColor(name);
        final String realName = KorraUtils.multiAbilities.get(stripName);
        if (realName != null) {
            final String[] splittedName = realName.split(" ");
            final String multiability = splittedName[0];
            final CoreAbility multiAbility = CoreAbility.getAbility(multiability);
            if (multiAbility instanceof final MultiAbility multiAbilityCasted) {
                final MultiAbilityManager.MultiAbilityInfoSub multiAbilityInfoSub = (MultiAbilityManager.MultiAbilityInfoSub)multiAbilityCasted.getMultiAbilities().stream().filter(x -> x.getName().equals(stripName)).findFirst().orElse(null);
                if (multiAbilityInfoSub != null) {
                    return (CoreAbility)new FakeAbility(stripName, multiAbilityInfoSub.getElement());
                }
            }
        }
        return CoreAbility.getAbility(realName);
    }
    
    public static boolean checkAbilityPermission(final Player player, final CoreAbility ability) {
        final String permission = "bending.ability.".concat(ability.getName());
        if (!player.hasPermission(permission)) {
            player.sendMessage("§c\u0412\u0430\u043c \u043d\u0435\u0434\u043e\u0441\u0442\u0443\u043f\u043d\u0430 \u044d\u0442\u0430 \u0441\u0442\u0438\u0445\u0438\u044f: \u0443\u043b\u0443\u0447\u0448\u0438\u0442\u0435 \u0432\u0430\u0448\u0443 \u043f\u0440\u0438\u0432\u0438\u043b\u0435\u0433\u0438\u044e!");
            return false;
        }
        return true;
    }
    
    public static void giveAbilityToPlayer(final Player player, final CoreAbility ability) {
        final ItemStack abilityItem = createAbilityItem(player, ability);
        final int slot = player.getInventory().firstEmpty();
        if (slot == -1) {
            player.sendMessage("§c\u0418\u043d\u0432\u0435\u043d\u0442\u0430\u0440\u044c \u043f\u043e\u043b\u043e\u043d! \u041e\u0441\u0432\u043e\u0431\u043e\u0434\u0438\u0442\u0435 \u043c\u0435\u0441\u0442\u043e");
            return;
        }
        player.getInventory().setItem(slot, abilityItem);
        player.sendMessage("§a\u0412\u044b \u043f\u043e\u043b\u0443\u0447\u0438\u043b\u0438 \u0441\u043f\u043e\u0441\u043e\u0431\u043d\u043e\u0441\u0442\u044c: §e" + ability.getName());
    }
    
    public static ItemStack createAbilityItem(final Player player, final CoreAbility ability) {
        final SkillConfig<?> skillConfig = (SkillConfig<?>)ability.getSkillConfig();
        final boolean isOldAbility = skillConfig == null;
        return isOldAbility ? createLegacyAbilityItem(player, ability) : skillConfig.getItem(player);
    }
    
    public static ItemStack createLegacyAbilityItem(final Player player, final CoreAbility ability) {
        ItemStack item = new ItemStack(Material.PAPER);
        final String abilityName = ability.getName();
        NBT.modify(item, nbt -> nbt.setString("korra_ability", abilityName));
        final String descriptionKey = abilityName.toLowerCase();
        final String description = AbilitiesHud.getDescriptions().get(descriptionKey).orElse("NO DESCRIPTION");
        final Component itemName = Component.text(abilityName).decoration(TextDecoration.ITALIC, TextDecoration.State.FALSE);
        final String itemLore = PlaceholderAPI.setPlaceholders(player, description);
        item = ItemBuilder.newBuilder(item).setName(itemName).setLore(itemLore).create();
        final int model = AbilitiesHud.getModelsActive().get(abilityName).orElse(0);
        item.setCustomModelData(Integer.valueOf(model));
        return item;
    }
    
    public static void sendHud(final Player player, final int activeSlot) {
        if (IAUtils.empty == null || player == null) {
            return;
        }
        final CoreAbility[] abilities = new CoreAbility[9];
        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player.getUniqueId());
        if (bPlayer == null) {
            return;
        }
        final Map<Integer, String> actualAbilities = bPlayer.getActualAbilities();
        if (actualAbilities != null && !actualAbilities.isEmpty()) {
            final int slot;
            final CoreAbility ability;
            new HashMap(actualAbilities).forEach((slot, ability) -> abilities[slot - 1] = getAbilityByName(ability));
        }
        final CoreAbility activeAbility = abilities[activeSlot];
        final StringBuilder hudBuilder = new StringBuilder(IAUtils.offset(-5));
        for (int slot = 0; slot < abilities.length; ++slot) {
            final boolean isActive = slot == activeSlot;
            final CoreAbility ability = abilities[slot];
            final StringBuilder slotBuilder = new StringBuilder(IAUtils.getAbilityString(bPlayer, ability));
            if (isActive) {
                slotBuilder.append(IAUtils.offset(-20)).append(IAUtils.active).append(IAUtils.offset(-1));
            }
            final HudSlotBuildEvent event = new HudSlotBuildEvent(player, slot, ability, isActive, slotBuilder);
            event.callEvent();
            hudBuilder.append(event.getSlotBuilder().toString());
        }
        if (KorraUtils.lastUsedCombo != null) {
            final int cooldown = (int)bPlayer.getCooldownInSeconds(KorraUtils.lastUsedCombo);
            if (cooldown > 0) {
                hudBuilder.append(IAUtils.combo).append(IAUtils.getCooldownDisplayString(bPlayer, null, cooldown, AbilitiesHud.getInstance().getCooldowns().get(KorraUtils.lastUsedCombo))).append(IAUtils.offset(-20));
            }
        }
        if (activeAbility != null) {
            final String abilityName = activeAbility.getName();
            final CanBendResult result = bPlayer.canBendResult(activeAbility, CanBendQuery.builder().ignoreBinds(true).ignoreCooldowns(true).ignoreRegion(false).ignoreGamemode(false).ignoreParalyze(false).build());
            final boolean disabled = !result.isAllowed();
            final String display = abilityName + (disabled ? ((result == CanBendResultType.REGION) ? AbilitiesHud.messages().getAbilityDisabledRegion() : AbilitiesHud.messages().getAbilityDisabled()) : "");
            final BindingGui.ElementSettings settings = BindingGui.ABILITY_TO_SETTINGS_MAP.getOrDefault(activeAbility.getName().toLowerCase(), BindingGui.SETTINGS_MAP.getOrDefault(activeAbility.getElement().getName().toLowerCase(), BindingGui.defaultSettings));
            String colorPrefix;
            if (settings == null) {
                colorPrefix = "!!ERROR!!";
                KorraUtils.log.severe("\u041d\u0435\u0442 \u043d\u0430\u0441\u0442\u0440\u043e\u0435\u043a \u0434\u043b\u044f \u0430\u0431\u0438\u043b\u043a\u0438 " + abilityName);
            }
            else {
                colorPrefix = settings.colorPrefix().replace("§l", "");
            }
            final int wordWidth = DefaultFontInfo.getWidth(display) + 1;
            final int halfOfWordWidth = wordWidth / 2;
            hudBuilder.append(IAUtils.offset(-86 - halfOfWordWidth)).append(colorPrefix).append(disabled ? "§m" : "").append(display).append("§r").append(IAUtils.offset(86 - halfOfWordWidth));
        }
        player.sendActionBar((Component)Component.text(FontImageWrapper.replaceFontImages(hudBuilder.toString())));
    }
    
    public static void sendHud(final Player player) {
        final int activeSlot = player.getInventory().getHeldItemSlot();
        sendHud(player, activeSlot);
    }
    
    public static boolean isEmptyItem(final ItemStack itemStack) {
        return itemStack == null || itemStack.getType().isAir();
    }
    
    public static boolean isGuiItem(final ItemStack itemStack) {
        return !isEmptyItem(itemStack) && NBT.readNbt(itemStack).hasTag("gui_ability");
    }
    
    @Generated
    private KorraUtils() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
    
    @Generated
    public static Map<String, String> getMultiAbilities() {
        return KorraUtils.multiAbilities;
    }
    
    @Generated
    public static void setLastUsedCombo(final String lastUsedCombo) {
        KorraUtils.lastUsedCombo = lastUsedCombo;
    }
    
    static {
        log = Logger.getLogger(KorraUtils.class.getName());
        multiAbilities = new HashMap<String, String>();
        KorraUtils.lastUsedCombo = null;
    }
}
