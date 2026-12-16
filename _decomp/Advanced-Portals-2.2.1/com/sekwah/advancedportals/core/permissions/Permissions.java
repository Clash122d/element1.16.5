// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.core.permissions;

public class Permissions
{
    public static boolean hasPermissionManager;
    public static final PermissionBuilder ROOT;
    public static final PermissionBuilder BUILD;
    public static final PermissionBuilder DESTI;
    public static final PermissionBuilder CREATE_DESTI;
    public static final PermissionBuilder TELEPORT_DESTI;
    public static final PermissionBuilder REMOVE_DESTI;
    public static final PermissionBuilder LIST_DESTI;
    public static final PermissionBuilder SHOW_DESTI;
    public static final PermissionBuilder PORTAL;
    public static final PermissionBuilder CREATE_PORTAL;
    public static final PermissionBuilder SELECTOR;
    public static final PermissionBuilder REMOVE_PORTAL;
    public static final PermissionBuilder LIST_PORTAL;
    public static final PermissionBuilder LANG_UPDATE;
    public static final PermissionBuilder RELOAD;
    public static final PermissionBuilder DISABLE_BEACON;
    public static final PermissionBuilder IMPORT;
    public static final PermissionBuilder SHOW_PORTAL;
    private static final PermissionBuilder CREATE_COMMAND_LEVEL;
    public static final PermissionBuilder CREATE_COMMAND_OP;
    public static final PermissionBuilder CREATE_COMMAND_CONSOLE;
    public static final PermissionBuilder CREATE_COMMAND_PERMS;
    public static final PermissionBuilder PORTAL_INFO;
    
    static {
        Permissions.hasPermissionManager = false;
        ROOT = new PermissionBuilder("advancedportals").doNotExport();
        BUILD = Permissions.ROOT.createChild("build", PermissionBuilder.PermissionDefault.OP).description("Allows you to build in the portal regions");
        DESTI = Permissions.ROOT.createChild("desti", PermissionBuilder.PermissionDefault.TRUE).description("Allows you to use the destination command");
        CREATE_DESTI = Permissions.DESTI.createChild("create", PermissionBuilder.PermissionDefault.OP).description("Allows you to create destinations");
        TELEPORT_DESTI = Permissions.DESTI.createChild("teleport", PermissionBuilder.PermissionDefault.OP).description("Allows you to teleport to destinations");
        REMOVE_DESTI = Permissions.DESTI.createChild("remove", PermissionBuilder.PermissionDefault.OP).description("Allows you to remove destinations");
        LIST_DESTI = Permissions.DESTI.createChild("list", PermissionBuilder.PermissionDefault.OP).description("Allows you to list all destinations");
        SHOW_DESTI = Permissions.DESTI.createChild("show", PermissionBuilder.PermissionDefault.OP).description("Allows you to visualise the destination locations");
        PORTAL = Permissions.ROOT.createChild("portal", PermissionBuilder.PermissionDefault.TRUE).description("Allows you to use the portal command");
        CREATE_PORTAL = Permissions.PORTAL.createChild("create", PermissionBuilder.PermissionDefault.OP).description("Allows you to create portals");
        SELECTOR = Permissions.PORTAL.createChild("selector", PermissionBuilder.PermissionDefault.OP).description("Allows you to give yourself a portal selector");
        REMOVE_PORTAL = Permissions.PORTAL.createChild("remove", PermissionBuilder.PermissionDefault.OP).description("Allows you to remove portals");
        LIST_PORTAL = Permissions.PORTAL.createChild("list", PermissionBuilder.PermissionDefault.OP).description("Allows you to list all portals");
        LANG_UPDATE = Permissions.PORTAL.createChild("lang_update", PermissionBuilder.PermissionDefault.OP);
        RELOAD = Permissions.PORTAL.createChild("reload", PermissionBuilder.PermissionDefault.OP);
        DISABLE_BEACON = Permissions.PORTAL.createChild("disable_beacon", PermissionBuilder.PermissionDefault.OP);
        IMPORT = Permissions.PORTAL.createChild("import", PermissionBuilder.PermissionDefault.OP);
        SHOW_PORTAL = Permissions.PORTAL.createChild("show", PermissionBuilder.PermissionDefault.OP).description("Allows you to view the portal regions");
        CREATE_COMMAND_LEVEL = Permissions.CREATE_PORTAL.createChild("command_level").doNotExport();
        CREATE_COMMAND_OP = Permissions.CREATE_COMMAND_LEVEL.createChild("op").description("Allows you to increase the users level temporarily to op");
        CREATE_COMMAND_CONSOLE = Permissions.CREATE_COMMAND_LEVEL.createChild("console").description("Allows you to create portals which execute console commands");
        CREATE_COMMAND_PERMS = Permissions.CREATE_COMMAND_LEVEL.createChild("perms_wildcard").description("Allows you to increase the users level temporarily to have all perms");
        PORTAL_INFO = Permissions.PORTAL.createChild("info", PermissionBuilder.PermissionDefault.OP).description("Allows you to view portal information");
        Permissions.ROOT.createChild("*", PermissionBuilder.PermissionDefault.OP).description("Gives access to all portal commands").addGrantChild(Permissions.CREATE_PORTAL).addGrantChild(Permissions.CREATE_DESTI).addGrantChild(Permissions.DESTI).addGrantChild(Permissions.PORTAL).addGrantChild(Permissions.TELEPORT_DESTI).addGrantChild(Permissions.REMOVE_DESTI).addGrantChild(Permissions.LIST_DESTI).addGrantChild(Permissions.SHOW_DESTI).addGrantChild(Permissions.SELECTOR).addGrantChild(Permissions.REMOVE_PORTAL).addGrantChild(Permissions.LIST_PORTAL).addGrantChild(Permissions.LANG_UPDATE).addGrantChild(Permissions.RELOAD).addGrantChild(Permissions.DISABLE_BEACON).addGrantChild(Permissions.IMPORT).addGrantChild(Permissions.SHOW_PORTAL).addGrantChild(Permissions.PORTAL_INFO).addGrantChild(Permissions.BUILD);
        Permissions.CREATE_COMMAND_LEVEL.createChild("*", PermissionBuilder.PermissionDefault.OP).description("Gives access to all command level raisers").addGrantChild(Permissions.CREATE_COMMAND_OP).addGrantChild(Permissions.CREATE_COMMAND_CONSOLE).addGrantChild(Permissions.CREATE_COMMAND_PERMS);
    }
}
