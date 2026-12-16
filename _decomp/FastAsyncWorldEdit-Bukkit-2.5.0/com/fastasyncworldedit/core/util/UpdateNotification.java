// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.util;

import com.sk89q.worldedit.internal.util.LogManagerCompat;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.fastasyncworldedit.core.configuration.Caption;
import com.sk89q.worldedit.util.formatting.text.event.ClickEvent;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.extension.platform.Actor;
import com.fastasyncworldedit.core.FaweVersion;
import org.w3c.dom.Document;
import javax.xml.parsers.DocumentBuilder;
import com.fastasyncworldedit.core.Fawe;
import java.net.URL;
import javax.xml.parsers.DocumentBuilderFactory;
import com.fastasyncworldedit.core.configuration.Settings;
import org.apache.logging.log4j.Logger;

public class UpdateNotification
{
    private static final Logger LOGGER;
    private static boolean hasUpdate;
    private static String faweVersion;
    
    public static void doUpdateCheck() {
        if (Settings.settings().ENABLED_COMPONENTS.UPDATE_NOTIFICATIONS) {
            try {
                final DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
                dbf.setFeature("http://javax.xml.XMLConstants/feature/secure-processing", true);
                final DocumentBuilder db = dbf.newDocumentBuilder();
                final Document doc = db.parse(new URL("https://ci.athion.net/job/FastAsyncWorldEdit/api/xml/").openStream());
                UpdateNotification.faweVersion = doc.getElementsByTagName("lastSuccessfulBuild").item(0).getFirstChild().getTextContent();
                final FaweVersion faweVersion = Fawe.instance().getVersion();
                if (faweVersion.build == 0) {
                    UpdateNotification.LOGGER.warn("You are using a snapshot or a custom version of FAWE. This is not an official build distributed via https://www.spigotmc.org/resources/13932/");
                    return;
                }
                if (faweVersion.build < Integer.parseInt(UpdateNotification.faweVersion)) {
                    UpdateNotification.hasUpdate = true;
                    final int versionDifference = Integer.parseInt(UpdateNotification.faweVersion) - faweVersion.build;
                    UpdateNotification.LOGGER.warn("""
                                                   An update for FastAsyncWorldEdit is available. You are {} build(s) out of date.
                                                   You are running build {}, the latest version is build {}.
                                                   Update at https://www.spigotmc.org/resources/13932/""", (Object)versionDifference, (Object)faweVersion.build, (Object)UpdateNotification.faweVersion);
                }
            }
            catch (final Exception e) {
                UpdateNotification.LOGGER.error("Unable to check for updates. Skipping.");
            }
        }
    }
    
    public static void doUpdateNotification(final Actor actor) {
        if (Settings.settings().ENABLED_COMPONENTS.UPDATE_NOTIFICATIONS && actor.hasPermission("fawe.admin") && UpdateNotification.hasUpdate) {
            final FaweVersion faweVersion = Fawe.instance().getVersion();
            final int versionDifference = Integer.parseInt(UpdateNotification.faweVersion) - faweVersion.build;
            actor.print(Caption.of("fawe.info.update-available", versionDifference, faweVersion.build, UpdateNotification.faweVersion, TextComponent.of("https://www.spigotmc.org/resources/13932/").clickEvent(ClickEvent.openUrl("https://www.spigotmc.org/resources/13932/"))));
        }
    }
    
    static {
        LOGGER = LogManagerCompat.getLogger();
        UpdateNotification.faweVersion = "";
    }
}
