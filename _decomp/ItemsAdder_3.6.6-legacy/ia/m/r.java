// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.configuration.MemorySection;
import java.io.FileNotFoundException;
import org.bukkit.plugin.Plugin;
import lonelibs.dev.lone.fastnbt.nms.Version;
import java.util.Collections;
import net.md_5.bungee.api.ChatColor;
import dev.lone.itemsadder.Main;
import org.bukkit.boss.BarStyle;
import org.bukkit.boss.BarColor;
import java.util.List;

public class R
{
    public static boolean cy;
    public static String cz;
    public static boolean cA;
    public static String cB;
    public static boolean cC;
    public static boolean cD;
    public static boolean cE;
    public static boolean cF;
    public static boolean cG;
    public static boolean cH;
    public static boolean cI;
    public static boolean cJ;
    public static boolean cK;
    @Deprecated
    public static String cL;
    @Deprecated
    public static String cM;
    @Deprecated
    public static String cN;
    @Deprecated
    public static String cO;
    public static boolean cP;
    public static boolean cQ;
    public static S cR;
    public static boolean cS;
    public static boolean cT;
    public static boolean cU;
    public static boolean cV;
    public static boolean cW;
    public static boolean cX;
    public static boolean cY;
    public static boolean cZ;
    public static boolean da;
    public static boolean db;
    public static boolean dc;
    public static int dd;
    public static boolean de;
    public static boolean df;
    public static boolean dg;
    public static boolean dh;
    public static boolean di;
    public static boolean dj;
    public static boolean dk;
    public static boolean dl;
    public static boolean dm;
    public static boolean dn;
    public static boolean do;
    public static boolean dp;
    public static boolean dq;
    public static boolean dr;
    public static boolean ds;
    public static boolean dt;
    public static boolean du;
    public static boolean dv;
    public static boolean dw;
    public static boolean dx;
    public static boolean dy;
    public static boolean dz;
    public static boolean dA;
    public static List<String> dB;
    public static List<String> dC;
    public static boolean dD;
    public static boolean dE;
    public static boolean dF;
    public static boolean dG;
    public static boolean dH;
    public static boolean dI;
    public static boolean dJ;
    public static boolean dK;
    public static boolean dL;
    public static boolean dM;
    public static boolean dN;
    public static boolean dO;
    public static boolean dP;
    public static boolean dQ;
    public static boolean dR;
    public static int dS;
    public static String dT;
    public static boolean dU;
    public static boolean dV;
    public static boolean dW;
    public static boolean dX;
    public static boolean dY;
    public static boolean dZ;
    public static boolean ea;
    public static boolean eb;
    public static boolean ec;
    public static boolean ed;
    public static boolean ee;
    public static boolean ef;
    public static boolean eg;
    public static boolean eh;
    public static boolean ei;
    public static Integer ej;
    public static boolean ek;
    public static int el;
    public static BarColor em;
    public static BarStyle en;
    public static boolean eo;
    public static boolean ep;
    public static boolean eq;
    public static boolean er;
    public static boolean es;
    public static boolean et;
    public static boolean eu;
    public static boolean ev;
    public static boolean ew;
    public static boolean ex;
    public static boolean ey;
    public static boolean ez;
    public static boolean eA;
    public static boolean eB;
    public static boolean eC;
    public static boolean eD;
    public static boolean eE;
    public static boolean eF;
    public static boolean eG;
    public static boolean eH;
    
    public static void Q() {
        final rd aw = Main.Aw;
        R.cy = aw.a("debug.benchmark", false);
        R.cA = aw.a("config_files.force-sync-loading", false);
        R.cB = aw.cM("config_files.dictionaries-lang");
        R.cC = !aw.a("blocks.disable-REAL-behaviour__DISABLE_AT_YOUR_OWN_RISK", aw.a("blocks.disable-REAL", false));
        R.cD = !aw.a("blocks.disable-REAL_TRANSPARENT-behaviour__DISABLE_AT_YOUR_OWN_RISK", aw.a("blocks.disable-REAL_TRANSPARENT", false));
        R.cE = !aw.a("blocks.disable-REAL_NOTE-behaviour__DISABLE_AT_YOUR_OWN_RISK", aw.a("blocks.disable-REAL_NOTE", false));
        R.cF = !aw.a("blocks.disable-REAL_WIRE-behaviour__DISABLE_AT_YOUR_OWN_RISK", aw.a("blocks.disable-REAL_WIRE", false));
        R.cG = !aw.a("blocks.disable-CUSTOM_FIRE-behaviour", aw.a("blocks.disable-FIRE", false));
        R.cH = !aw.a("mobs.disable-MOB-behaviour__DISABLE_AT_YOUR_OWN_RISK", false);
        R.cI = aw.a("blocks.fix-liquids-flow", true);
        R.cJ = aw.a("blocks.fix-floating-blocks", true);
        R.cP = Main.Ax.cG("attribute-attack-damage");
        R.cL = Main.Ax.D("lore-durability", "&7Durability: {value} / {max}").replace("{value}", "").replace("{max}", "");
        R.cM = Main.Ax.D("attribute-attack-damage", " &2{value} Attack Damage").replace("{value}", "");
        R.cN = Main.Ax.D("attribute-attack-speed", " &2{value} Attack Speed").replace("{value}", "");
        R.cO = ChatColor.stripColor(Main.Ax.b("attribute-when-in-main-hand", "", false));
        R.cK = aw.cP("items.handle-wear-held-actions-on-unexpected-inventory-changes");
        R.cQ = aw.cP("font_images.inventory-title.enabled");
        R.cS = aw.cP("resource-pack.zip.compress-png-files");
        R.cT = aw.cP("resource-pack.zip.compress-json-files");
        c(aw);
        R.cU = aw.a("resource-pack.zip.generate-custom-armors-textures.vanilla_1_17", false);
        R.cV = aw.a("resource-pack.zip.generate-custom-armors-textures.optifine", false);
        R.cW = aw.a("resource-pack.zip.disable-overwrite-leather-armor-layers-textures", false);
        R.cX = aw.a("debug.items.log-armors-loading", false);
        R.cY = aw.a("debug.recipes.log-fix-packet-too-large", false);
        R.cZ = aw.a("debug.blocks.log-convert-vanilla-blocks", false);
        R.da = aw.a("debug.blocks.log-fix-bugged-blocks", false);
        R.db = aw.a("debug.blocks.log-unusual-block-break", false);
        R.dc = Main.Aw.cP("debug.blocks.log-save-load.enabled");
        R.dd = Main.Aw.cN("debug.blocks.log-save-load.min-ms");
        R.de = aw.a("resource-pack.hosting.external-host.skip-url-file-type-check___DONT_ASK_HELP_IF_SET_TRUE", false);
        R.df = aw.a("debug.items.log-files-loading", false);
        R.dg = aw.a("debug.items.log-files-reloading", true);
        R.dh = aw.a("recipes.fix-packet-too-large-kick", false);
        R.di = aw.a("entities.custom-entitites.enabled", true);
        R.dj = (R.di && aw.a("entities.custom-entitites.emotes", true));
        R.dk = aw.a("entities.custom-entitites.expert_users.fast_packets_creation", true);
        R.dl = aw.a("entities.custom-entitites.expert_users.bundle_packets", true);
        R.dm = aw.a("entities.custom-entitites.expert_users.delay_packets", false);
        R.dn = aw.a("entities.custom-entitites.expert_users.extract_emotes_shaders", true);
        if (R.dj && iY.FR < 17) {
            ru.dV("Custom player emotes require Minecraft 1.17+. Feature disabled.");
            R.dj = false;
        }
        R.do = aw.a("loots.allow-loots-drop-from-spawners-using-silk-touch", false);
        R.dp = aw.a("items.fix-show-attack-and-damage-as-lore", true);
        R.dq = aw.a("debug.cave-decorators.log-generation", false);
        R.dr = aw.a("debug.cave-decorators.log-loading", false);
        R.ds = aw.cP("debug.worlds-populators.log-generation");
        R.dt = aw.cP("debug.trees-populators.log-generation");
        R.dv = aw.cP("debug.recipes.log-recipes-unknown-item");
        R.dw = aw.a("font_images.chat.tab-autocompletion_1_19_1_plus", true);
        R.dx = aw.a("blocks.convert-vanilla-blocks.enabled", false);
        R.dy = aw.a("blocks.convert-vanilla-blocks.only-new-chunks", true);
        R.dz = Main.Aw.a("blocks.fix-glitched-blocks.only-new-chunks", false);
        R.dA = Main.Aw.a("blocks.fix-glitched-blocks.enabled", true);
        if (R.dx && R.dA) {
            ru.dU("Can't use both 'fix-glitched-blocks' and 'fix-glitched-blocks'. Decide one of them. Check config.yml");
            R.dx = false;
            R.dA = false;
        }
        Collections.reverse(R.dB = aw.cW("resource-pack.zip.contents-folders-priority"));
        Collections.reverse(R.dC = aw.cW("resource-pack.zip.merge_other_plugins_resourcepacks_folders"));
        if (aw.cP("resource-pack.hosting.self-host.enabled")) {
            if (!aw.a("resource-pack.hosting.self-host.append-port", true)) {
                R.cz = aw.cM("resource-pack.hosting.self-host.server-ip");
            }
            else {
                R.cz = String.format("%s:%s", aw.cM("resource-pack.hosting.self-host.server-ip"), aw.cM("resource-pack.hosting.self-host.pack-port"));
            }
            if (!R.cz.startsWith("http://") && !R.cz.startsWith("https://")) {
                R.cz = "http://" + R.cz;
            }
            R.cz += "/generated.zip";
        }
        else {
            R.cz = null;
        }
        R.dZ = Main.Aw.a("recipes.custom-recipes.unlock.all-on-join", false);
        R.ea = Main.Aw.a("recipes.custom-recipes.unlock.on-pickup.any", false);
        R.eb = Main.Aw.a("recipes.custom-recipes.unlock.on-pickup.ingredients", false);
        R.ec = Main.Aw.a("recipes.custom-recipes.unlock.on-item-click.any", false);
        R.ed = Main.Aw.a("recipes.custom-recipes.unlock.on-item-click.ingredients", false);
        R.dD = aw.a("resource-pack.zip.extract_internal_utility_assets", true);
        R.dE = aw.a("resource-pack.protect-player.black-screen", false);
        R.dF = aw.a("resource-pack.protect-player.lock-player", true);
        R.dG = aw.a("resource-pack.protect-player.cancel-movement", false);
        R.dJ = aw.a("recipes.show-no-permission-popup-in-recipebook", true);
        R.dK = aw.a("recipes.show-no-permission-chat-message", true);
        R.dL = aw.a("font_images.chat.enabled", true);
        R.ey = aw.a("effects.text-effects.enabled", true);
        R.dM = (R.ey && aw.cP("effects.text-effects.chat.enabled"));
        R.dN = (R.ey && aw.cP("effects.text-effects.sign.enabled"));
        R.dO = (R.ey && aw.cP("effects.text-effects.sign.enabled"));
        R.dP = (R.ey && aw.cP("effects.text-effects.anvil.enabled"));
        R.eq = (R.ey && aw.a("effects.text-effects.customitem-name-and-lore.enabled", true));
        R.dQ = aw.a("blocks.convert-legacy-ia-region-files", true);
        R.dR = aw.a("blocks.remove-unused-palettes-on-region-save", true);
        R.dS = aw.l("font_images.iaimage-book.max-line-length", 16);
        R.dT = aw.B("font_images.iaimage-book.placeholder-font", "minecraft:default");
        R.dH = aw.a("resource-pack.fix_force_unicode_font_images", true);
        R.dI = aw.a("resource-pack.expert_users.allow_other_plugins_resourcepacks", false);
        R.dU = aw.a("blocks.campfire_enhancements.enable", true);
        if (R.dU) {
            R.dV = aw.a("blocks.campfire_enhancements.unlit_on_place", true);
            R.dW = aw.a("blocks.campfire_enhancements.allow_any_item", true);
            R.dX = aw.a("blocks.campfire_enhancements.drop_when_broken", true);
        }
        R.dY = aw.a("compatibility.worldguard.show_legacy_furniture_flags", false);
        R.ef = aw.a("recipes.crafting.enabled", true);
        R.eg = aw.a("recipes.cooking.enabled", true);
        R.eh = aw.a("recipes.anvil.enabled", true);
        R.ei = aw.a("recipes.smithing.enabled", true);
        R.ee = (R.ef || R.eg || R.eh || R.ei);
        if (aw.a("huds.enabled", true) && aw.a("huds.force_color.enabled", true)) {
            R.ej = rL.eb(aw.B("huds.force_color.color", "#FFFFFF")).asRGB();
        }
        else {
            R.ej = null;
        }
        R.ek = aw.a("cooldown_bars.enabled", true);
        R.el = aw.l("cooldown_bars.refresh_ticks", 1);
        R.em = aw.a("cooldown_bars.bossbar.color", BarColor.class, BarColor.WHITE, p0 -> ru.dU("Invalid color for cooldown bossbar in config.yml. Using default WHITE."));
        R.en = aw.a("cooldown_bars.bossbar.style", BarStyle.class, BarStyle.SOLID, p0 -> ru.dU("Invalid style for cooldown bossbar in config.yml. Using default SOLID."));
        R.eo = aw.a("resource-pack.1_19_3_atlas_support", true);
        R.ep = aw.a("font_images.replace-in-customitem-name-and-lore", true);
        R.er = aw.a("huds.hide_if_pack_not_accepted", true);
        R.es = aw.a("resource-pack.custom_blocks_sounds_patch.enabled", true);
        R.et = aw.a("resource-pack.custom_blocks_sounds_patch.step.enabled", true);
        R.ev = aw.a("resource-pack.custom_blocks_sounds_patch.step.allow_non_player", true);
        R.eu = aw.a("resource-pack.custom_blocks_sounds_patch.other", true);
        R.ew = aw.a("blocks.cancel-break-wrong-tool.enabled", true);
        R.ex = aw.a("blocks.cancel-break-wrong-tool.send-actionbar", true);
        R.ez = aw.a("effects.hide-scoreboard-numbers-old-clients", false);
        R.eA = aw.a("effects.hide-scoreboard-numbers", false);
        R.eC = aw.a("items.show_item_durability.in_inventory", false);
        R.eB = aw.a("items.show_item_durability.in_ia_menu", true);
        R.du = aw.cP("debug.items.log-font-images-loading");
        if (R.dI) {
            ru.dV("'allow_other_plugins_resourcepacks' enabled. Do not report resourcepack loading issues.");
        }
        final String b = aw.B("player_stats.save_type", "CUSTOM_NBT");
        if (b.equals("CUSTOM_NBT") || b.equals("PLAYER_DAT")) {
            R.eD = b.equals("PLAYER_DAT");
        }
        else {
            R.eD = true;
            ru.dV("'player_stats.save_type' has invalid value. Supported values: 'CUSTOM_NBT', 'PLAYER_DAT'.");
        }
        R.eE = aw.a("items.fix_trades_guis_match_custom_items.itemsadder_trade_machines", true);
        R.eF = aw.a("items.fix_trades_guis_match_custom_items.vanilla_villagers", true);
        R.eG = aw.a("items.fix_trades_guis_match_custom_items.other_plugins", true);
        if ((R.eE || R.eF || R.eG) && Version.isOlderThan(Version.v1_19_R3)) {
            ru.dV("'fix_trades_guis_match_custom_items' is available only on Minecraft 1.19.3 and greater.");
            R.eE = false;
            R.eF = false;
            R.eG = false;
        }
        R.eH = aw.cP("debug.issues.log_font_image_replace_json_syntax_exception");
        T.Q();
    }
    
    public static void d(final Plugin plugin) {
        rr rr;
        try {
            rr = new rr(plugin, true, "config.yml", true, null);
        }
        catch (final FileNotFoundException ex) {
            return;
        }
        rr.cH("config_files.legacy_pack");
        rr.cH("config_files.extract-default-items");
        rr.cH("config_files.extract-default-configs");
        a(rr, "blocks.disable-REAL-behaviour__DISABLE_AT_YOUR_OWN_RISK", "blocks.disable-REAL", false);
        a(rr, "blocks.disable-REAL_TRANSPARENT-behaviour__DISABLE_AT_YOUR_OWN_RISK", "blocks.disable-REAL_TRANSPARENT", false);
        a(rr, "blocks.disable-REAL_NOTE-behaviour__DISABLE_AT_YOUR_OWN_RISK", "blocks.disable-REAL_NOTE", false);
        a(rr, "blocks.disable-REAL_WIRE-behaviour__DISABLE_AT_YOUR_OWN_RISK", "blocks.disable-REAL_WIRE", true);
        a(rr, "blocks.disable-CUSTOM_FIRE-behaviour", "blocks.disable-FIRE", false);
        a(rr, "resource-pack.no-host.enabled", "resource-pack.hosting.no-host.enabled", false);
        a(rr, "resource-pack.auto-external-host.enabled", "resource-pack.hosting.auto-external-host.enabled", false);
        a(rr, "resource-pack.self-host.enabled", "resource-pack.hosting.self-host.enabled", false);
        a(rr, "resource-pack.self-host.server-ip", "resource-pack.hosting.self-host.server-ip", "127.0.0.1");
        a(rr, "resource-pack.self-host.pack-port", "resource-pack.hosting.self-host.pack-port", 8163);
        a(rr, "resource-pack.external-host.enabled", "resource-pack.hosting.external-host.enabled", false);
        a(rr, "resource-pack.external-host.url", "resource-pack.hosting.external-host.url", "");
        a(rr, "resource-pack.zip.protect-file-from-unzip__DISABLE_IF_ANY_PROBLEM", "resource-pack.zip.protect-file-from-unzip.enabled", true);
        a(rr, "resource-pack.zip.protect-file-from-unzip.enabled", "resource-pack.zip.protect-file-from-unzip.protection_1", true);
        a(rr, "resource-pack.zip.protect-file-from-unzip.extreme", "resource-pack.zip.protect-file-from-unzip.protection_2", true);
        if (rr.d("resource-pack.zip.protect-file-from-unzip", null) instanceof Boolean) {
            a(rr, "resource-pack.zip.protect-file-from-unzip", "resource-pack.zip.protect-file-from-unzip.enabled", true);
        }
        a(rr, "resource-pack.zip.overwrite-vanilla-lang-json__DISABLE_AT_YOUR_OWN_RISK", "resource-pack.zip.overwrite-vanilla-lang-json", false);
        rr.cH("resource-pack.zip.overwrite-vanilla-lang-json");
        a(rr, "font_images.chat.add-hover-suggestion_PAPER_ONLY", "font_images.chat.add-hover-suggestion", true);
        a(rr, "font_images.chat.replace-in-customitems-name-and-lore", "font_images.replace-in-customitems-name-and-lore", true);
        a(rr, "config_files.minify-json", "resource-pack.zip.compress-json-files", true);
        rr.cH("font_images.chat.reset-color-to-white");
        if (rr.cG("resource-pack.zip.generate-custom-armors-textures.enabled")) {
            if (rr.a("resource-pack.zip.generate-custom-armors-textures.enabled", true)) {
                final String b = rr.B("resource-pack.zip.generate-custom-armors-textures.mode", "VANILLA_1_17");
                rr.c("resource-pack.zip.generate-custom-armors-textures.vanilla_1_17", b.equals("VANILLA_1_17"));
                rr.c("resource-pack.zip.generate-custom-armors-textures.optifine", b.equals("OPTIFINE"));
            }
            else {
                rr.c("resource-pack.zip.generate-custom-armors-textures.vanilla_1_17", false);
                rr.c("resource-pack.zip.generate-custom-armors-textures.optifine", false);
            }
        }
        rr.cH("resource-pack.zip.fix_transparent_noteblocks__disable-for-more-performance");
        rr.cH("resource-pack.zip.generate-custom-armors-textures.enabled");
        rr.cH("resource-pack.zip.generate-custom-armors-textures.mode");
        rr.cH("resource-pack.zip.generate-custom-armors-textures._");
        rr.cH("font_images.tab-header-footer");
        rr.cH("effects.text-effects.tab-header-footer");
        rr.cH("blocks.fix-glitched-blocks.search-also-in-these-biomes");
        rr.cH("resource-pack.zip.overwrite-vanilla-models__DISABLE_AT_YOUR_OWN_RISK");
        rr.cH("resource-pack.zip.overwrite-vanilla-models");
        rr.cH("debug.blocks.log-save-on-unload");
        if (rr.cG("debug.blocks.log-save")) {
            rr.c("debug.blocks.log-save-load.enabled", rr.a("debug.blocks.log-save", false));
            rr.cH("debug.blocks.log-save");
        }
        a(rr, "blocks.campfire.unlit-on-place", "blocks.campfire_enhancements.unlit_on_place", true);
        a(rr, "blocks.campfire.allow-any-item", "blocks.campfire_enhancements.allow_any_item", true);
        a(rr, "blocks.campfire.drop_when_broken", "blocks.campfire_enhancements.drop_when_broken", true);
        if (!rr.cG("compatibility.worldguard.show_legacy_furniture_flags")) {
            rr.c("compatibility.worldguard.show_legacy_furniture_flags", true);
        }
        a(rr, "entities.custom-entitites.optimized-packets", "entities.custom-entitites.expert_users.fast_packets_creation", true);
        if (!rr.cG("resource-pack.custom_blocks_sounds_patch.enabled")) {
            rr.c("resource-pack.custom_blocks_sounds_patch.enabled", false);
        }
        if (!rr.cG("effects.hide-scoreboard-numbers") && !rr.cG("effects.hide-scoreboard-numbers-old-clients")) {
            rr.c("effects.hide-scoreboard-numbers-old-clients", rr.cG("effects.hide-scoreboard-numbers"));
        }
        if (rr.cG("items.hide-custom-durability-lore")) {
            rr.c("items.show_item_durability.in_inventory", !rr.cP("items.hide-custom-durability-lore"));
        }
        a(rr, "effects.text-effects.replace-in-customitems-name-and-lore", "effects.text-effects.customitems-name-and-lore.enabled", true);
        if (rr.cG("items.fix_trades_guis_match_custom_items") && !(rr.d("items.fix_trades_guis_match_custom_items", null) instanceof MemorySection)) {
            rr.cH("items.fix_trades_guis_match_custom_items");
        }
        if (rr.cG("items.fix_trades_guis_match_custom_items.itemsadder_trade_machines.itemsadder_trade_machines")) {
            rr.cH("items.fix_trades_guis_match_custom_items.itemsadder_trade_machines.itemsadder_trade_machines");
        }
        rr.fT();
    }
    
    private static void a(final rr rr, final String s, final String s2, final Object o) {
        if (rr.cG(s)) {
            final Object d = rr.d(s, o);
            rr.c(s, null);
            rr.c(s2, d);
        }
    }
    
    private static void c(final rd rd) {
        int n = 0;
        R.cR = null;
        if (rd.cP("resource-pack.hosting.lobfile.enabled")) {
            if (!Version.isAtLeast(Version.v1_17_R1)) {
                ru.dU(" ");
                ru.dU(" ");
                ru.dU("Error: lobfile hosting is only supported on Spigot 1.17+.");
                ru.dU(" ");
                ru.dU(" ");
                R.cR = S.NO_HOST;
            }
            else {
                R.cR = S.LOBFILE;
            }
            ++n;
        }
        if (rd.cP("resource-pack.hosting.catbox.enabled")) {
            R.cR = S.CATBOX;
            ++n;
        }
        if (rd.cP("resource-pack.hosting.auto-external-host.enabled")) {
            R.cR = S.AUTO_EXTERNAL_LEGACY;
            ++n;
        }
        if (rd.cP("resource-pack.hosting.self-host.enabled")) {
            R.cR = S.SELF_HOST;
            ++n;
        }
        if (rd.cP("resource-pack.hosting.external-host.enabled")) {
            R.cR = S.EXTERNAL;
            ++n;
        }
        if (rd.cP("resource-pack.hosting.no-host.enabled")) {
            R.cR = S.NO_HOST;
            ++n;
        }
        if (R.cR == null) {
            R.cR = S.UNKNOWN;
            ++n;
        }
        if (n > 1) {
            ru.dU(" ");
            ru.dU(" ");
            ru.dU("Error: Please check your config.yml and see if you have enabled multiple host types.\nYou must enable one of them not all or none.");
            ru.dU(" ");
            ru.dV("Enabled 'no-host' option temporarily.");
            ru.dU(" ");
            ru.dU(" ");
        }
    }
    
    public static boolean R() {
        return R.dL || (R.ey && R.dM);
    }
    
    static {
        R.ej = null;
    }
}
