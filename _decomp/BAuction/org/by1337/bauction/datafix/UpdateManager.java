// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.datafix;

import java.util.UUID;
import java.util.Iterator;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.nio.file.CopyOption;
import java.io.File;
import org.by1337.bauction.datafix.db.mysql.MySqlDBUpdater2;
import org.by1337.bauction.datafix.db.DBUpdate110;
import org.by1337.bauction.datafix.db.mysql.MySqlDBUpdater1;
import org.by1337.bauction.datafix.config.DbCfg109;
import java.util.List;
import org.by1337.bauction.datafix.config.MessagesUpdater;
import org.by1337.bauction.datafix.config.TagUtil107;
import org.by1337.bauction.datafix.config.Messages107;
import org.by1337.blib.configuration.YamlConfig;
import org.bukkit.plugin.Plugin;
import java.io.IOException;
import org.by1337.blib.configuration.YamlContext;
import org.by1337.bauction.util.config.ConfigUtil;
import org.by1337.bauction.Main;

public class UpdateManager
{
    private static final int CURRENT_VERSION = 12;
    
    public static void checkUpdate() {
        final Plugin plugin = Main.getInstance();
        final YamlConfig config = ConfigUtil.load("config.yml");
        final int version = config.getAsInteger("version", Integer.valueOf(0));
        if (12 != version) {
            Main.getMessage().warning("detected deprecated config!");
            Main.getMessage().log("start update...");
            try {
                run(version, (YamlContext)config);
            }
            catch (final Exception e) {
                Main.getMessage().error((Throwable)e);
            }
            config.set("version", (Object)12);
            try {
                config.save();
            }
            catch (final IOException e2) {
                Main.getMessage().error((Throwable)e2);
            }
        }
    }
    
    private static void run(int version, final YamlContext config) throws Exception {
        if (version == 0) {
            Main.getMessage().error("It is impossible to update files with such an old version!");
            run(++version, config);
        }
        else if (version == 1) {
            config.set("offer-min-price", (Object)10);
            config.set("offer-max-price", (Object)100000000);
            run(++version, config);
        }
        else if (version == 2) {
            Main.getMessage().error("It is impossible to update files with such an old version!");
            makeDataFolderAsOld();
            new Messages107().update();
            new TagUtil107().update();
            run(++version, config);
        }
        else if (version == 3) {
            Main.getMessage().error("It is impossible to update files with such an old version!");
            makeDataFolderAsOld();
            new MessagesUpdater().update();
            config.set("allow-buy-count", (Object)true);
            config.set("black-list", (Object)List.of("debug_stick"));
            run(++version, config);
        }
        else if (version == 4) {
            new DbCfg109().run();
            Main.getMessage().error("It is impossible to update files with such an old version!");
            makeDataFolderAsOld();
            new MySqlDBUpdater1().update();
            new MessagesUpdater().update();
            run(++version, config);
        }
        else if (version == 5) {
            config.set("item-max-size", (Object)70000);
            config.set("compress-if-more-than", (Object)30000);
            config.set("maximum-uncompressed-item-size", (Object)350000);
            new MessagesUpdater().update();
            new DBUpdate110().update();
            new MySqlDBUpdater2().update();
            run(++version, config);
        }
        else if (version == 6) {
            config.set("economy", (Object)"Vault");
            run(++version, config);
        }
        else if (version == 7) {
            new MySqlDBUpdater2().update();
            new MessagesUpdater().update();
            config.set("logging", (Object)false);
            config.set("default-slots", (Object)config.getAsInteger("max-slots", Integer.valueOf(10)));
            config.set("max-slots", (Object)null);
            run(++version, config);
        }
        else if (version == 8) {
            new MySqlDBUpdater2().update();
            config.set("home-menu", (Object)"home");
            config.set("player-items-view-menu", (Object)"playerItemsView");
            try {
                final File home = Main.getInstance().getDataFolder();
                final File folder = new File(home, "_old");
                folder.mkdirs();
                for (final String file : List.of("buyCount.yml", "confirm.yml", "itemsForSale.yml", "main.yml", "playerItemsView.yml", "unsoldItemList.yml")) {
                    final File cfg = new File(home, file);
                    if (cfg.exists()) {
                        Files.move(cfg.toPath(), new File(folder, file).toPath(), StandardCopyOption.REPLACE_EXISTING);
                    }
                }
            }
            catch (final Throwable throwable) {
                Main.getMessage().error(throwable);
            }
        }
        else if (version == 9) {
            config.set("lang", (Object)"en_us");
            run(++version, config);
        }
        else if (version == 10) {
            config.set("BVault-setting.current-bank", (Object)"vault");
            run(++version, config);
        }
        else if (version == 11) {
            new MessagesUpdater().update();
            run(++version, config);
        }
    }
    
    private static void makeDataFolderAsOld() {
        final File home = new File(String.valueOf(Main.getInstance().getDataFolder()) + "/data");
        if (home.exists()) {
            File moveTo = new File(String.valueOf(Main.getInstance().getDataFolder()) + "/data_old");
            if (moveTo.exists()) {
                moveTo = new File(String.valueOf(Main.getInstance().getDataFolder()) + "/data_old" + String.valueOf(UUID.randomUUID()));
            }
            moveTo.mkdirs();
            try {
                Files.move(home.toPath(), moveTo.toPath(), StandardCopyOption.REPLACE_EXISTING);
            }
            catch (final IOException e) {
                Main.getMessage().error((Throwable)e);
            }
        }
    }
}
