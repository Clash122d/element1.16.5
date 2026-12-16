// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.config;

import net.skinsrestorer.shadow.configme.properties.PropertyInitializer;
import net.skinsrestorer.shadow.configme.configurationdata.CommentsConfiguration;
import java.util.List;
import net.skinsrestorer.shadow.configme.Comment;
import net.skinsrestorer.shadow.configme.properties.Property;
import net.skinsrestorer.shadow.configme.SettingsHolder;

public class CommandConfig implements SettingsHolder
{
    @Comment({ "For all player commands to work by default, you need to give players the permission 'skinsrestorer.player'.", "This option allows you to force the default permission (skinsrestorer.player) to be given to all players.", "A value of 'false' will disable this behaviour, and players will need to be given the permission explicitly.", "This is because some platforms (like BungeeCord) do not have a default permission system.", "If your platform supports default permissions, this option is ignored." })
    public static final Property<Boolean> FORCE_DEFAULT_PERMISSIONS;
    @Comment({ "Players cooldown in seconds when changing skins (set to 0 to disable).", "SkinErrorCooldown is used when an error or invalid url occurs.", "Can be bypassed with 'skinsrestorer.bypasscooldown'." })
    public static final Property<Integer> SKIN_CHANGE_COOLDOWN;
    public static final Property<Integer> SKIN_ERROR_COOLDOWN;
    public static final Property<Boolean> RESTRICT_SKIN_URLS_ENABLED;
    public static final Property<List<String>> RESTRICT_SKIN_URLS_LIST;
    public static final Property<Boolean> DISABLED_SKINS_ENABLED;
    public static final Property<List<String>> DISABLED_SKINS;
    @Comment({ "Allows the usage of per-skin permission.", "Example: skinsrestorer.skin.xknat OR skinsrestorer.skin.Pistonmaster", "with \"skinsrestorer.ownskin\" players can run /skin set %playerusername%.", "[!] Only enable if you have set up permissions properly and know what you are doing." })
    public static final Property<Boolean> PER_SKIN_PERMISSIONS;
    @Comment({ "Removes < > and [ ] encasing from command arguments.", "Example: /skin set <skin> will become /skin set skin if this is enabled.", "This is useful to prevent players from incorrectly using the command, as those brackets are not supposed to be there.", "This will also send a message to the player that they incorrectly use the command, but the command will still run fixed arguments." })
    public static final Property<Boolean> REMOVE_BRACKETS;
    @Comment({ "Override the automatically generated translated help message with a custom one.", "This is useful if you want to have a custom help message for your server.", "This only affects the base help message when running /skin with no parameters, not the error/subcommand help messages." })
    public static final Property<Boolean> CUSTOM_HELP_ENABLED;
    @Comment({ "The custom help message to send to the player when running /skin with no parameters." })
    public static final Property<List<String>> CUSTOM_HELP_MESSAGE;
    @Comment({ "<!! Warning !!>", "This option will disable the /skin command from being registered on the server.", "Do not disable this unless you are overriding the /skin command with a different plugin or you don't want the skin command.", "Requires a server restart to take effect." })
    public static final Property<Boolean> DISABLE_SKIN_COMMAND;
    @Comment({ "<!! Warning !!>", "This option will disable the /skins command from being registered on the server.", "Do not disable this unless you are overriding the /skins command with a different plugin or you don't want the GUI command.", "Requires a server restart to take effect." })
    public static final Property<Boolean> DISABLE_GUI_COMMAND;
    
    @Override
    public void registerComments(final CommentsConfiguration conf) {
        conf.setComment("commands", "\n", "\n############", "\n# Commands #", "\n############", "\n", "Control behaviour of commands.", "To learn more about commands and permissions, visit: https://skinsrestorer.net/docs/configuration/commands-permissions");
        conf.setComment("commands.disabledSkins", "Skins in this list will be disabled, so users can't set them.", "Can be bypassed with 'skinsrestorer.bypassdisabled'.");
        conf.setComment("commands.restrictSkinUrls", "When enabled, only websites from the list below is allowed to be set using /skin url <url>", "[?] this is useful if you host your own image server.");
    }
    
    static {
        FORCE_DEFAULT_PERMISSIONS = PropertyInitializer.newProperty("commands.forceDefaultPermissions", true);
        SKIN_CHANGE_COOLDOWN = PropertyInitializer.newProperty("commands.skinChangeCooldown", 30);
        SKIN_ERROR_COOLDOWN = PropertyInitializer.newProperty("commands.skinErrorCooldown", 5);
        RESTRICT_SKIN_URLS_ENABLED = PropertyInitializer.newProperty("commands.restrictSkinUrls.enabled", false);
        RESTRICT_SKIN_URLS_LIST = PropertyInitializer.newListProperty("commands.restrictSkinUrls.list", "https://i.imgur.com", "http://i.imgur.com", "https://storage.googleapis.com", "http://storage.googleapis.com", "https://cdn.discordapp.com", "http://cdn.discordapp.com", "https://textures.minecraft.net", "http://textures.minecraft.net");
        DISABLED_SKINS_ENABLED = PropertyInitializer.newProperty("commands.disabledSkins.enabled", false);
        DISABLED_SKINS = PropertyInitializer.newListProperty("commands.disabledSkins.list", "steve", "owner");
        PER_SKIN_PERMISSIONS = PropertyInitializer.newProperty("commands.perSkinPermissions", false);
        REMOVE_BRACKETS = PropertyInitializer.newProperty("commands.removeBrackets", true);
        CUSTOM_HELP_ENABLED = PropertyInitializer.newProperty("commands.customHelp.enabled", false);
        CUSTOM_HELP_MESSAGE = PropertyInitializer.newListProperty("commands.customHelp.message", "<yellow>Skin plugin Help", "<gray>---------------------", "<gray>/skin set <skin> - <yellow>Set your skin");
        DISABLE_SKIN_COMMAND = PropertyInitializer.newProperty("commands.disableSkinCommand", false);
        DISABLE_GUI_COMMAND = PropertyInitializer.newProperty("commands.disableGUICommand", false);
    }
}
