// 
// Decompiled by Procyon v0.6.0
// 

package buscript;

import java.util.Iterator;
import java.io.IOException;
import java.io.File;
import java.util.List;
import java.util.Map;
import org.bukkit.plugin.Plugin;

class ScriptTask implements Runnable
{
    private Buscript buscript;
    private Plugin plugin;
    private int id;
    
    ScriptTask(final Buscript buscript) {
        this.id = -1;
        this.plugin = buscript.getPlugin();
        this.buscript = buscript;
    }
    
    void start() {
        this.id = this.plugin.getServer().getScheduler().scheduleSyncRepeatingTask(this.plugin, (Runnable)this, 20L, 20L);
    }
    
    void kill() {
        this.plugin.getServer().getScheduler().cancelTask(this.id);
    }
    
    @Override
    public void run() {
        if (!this.buscript.runTasks) {
            this.kill();
            return;
        }
        final long time = System.currentTimeMillis();
        for (final Map.Entry<String, List<Map<String, Object>>> entry : this.buscript.delayedScripts.entrySet()) {
            boolean removed = false;
            final Iterator<Map<String, Object>> scriptsIt = entry.getValue().iterator();
            while (scriptsIt.hasNext()) {
                final Map<String, Object> script = scriptsIt.next();
                if (script.get("time") != null) {
                    try {
                        final long scriptTime = script.get("time");
                        if (time < scriptTime) {
                            continue;
                        }
                        if (script.get("file") != null) {
                            final File scriptFile = new File(script.get("file").toString());
                            if (scriptFile.exists()) {
                                try {
                                    final List<Map<String, Object>> replacements = script.get("replacements");
                                    final Map<String, Object> metaData = script.get("metaData");
                                    this.buscript.getPlugin().getServer().getScheduler().scheduleSyncDelayedTask(this.plugin, (Runnable)new Runnable() {
                                        @Override
                                        public void run() {
                                            ScriptTask.this.buscript.executeDelayedScript(scriptFile, replacements, metaData);
                                        }
                                    });
                                    scriptsIt.remove();
                                    removed = true;
                                }
                                catch (final ClassCastException e) {
                                    this.plugin.getLogger().warning("Invalid delayed script entry");
                                    scriptsIt.remove();
                                    removed = true;
                                }
                            }
                            else {
                                try {
                                    scriptFile.createNewFile();
                                }
                                catch (final IOException ex) {}
                                if (scriptFile.exists()) {
                                    try {
                                        final List<Map<String, Object>> replacements = script.get("replacements");
                                        final Map<String, Object> metaData = script.get("metaData");
                                        this.buscript.getPlugin().getServer().getScheduler().scheduleSyncDelayedTask(this.plugin, (Runnable)new Runnable() {
                                            @Override
                                            public void run() {
                                                ScriptTask.this.buscript.executeDelayedScript(scriptFile, replacements, metaData);
                                            }
                                        });
                                        scriptsIt.remove();
                                        removed = true;
                                    }
                                    catch (final ClassCastException e) {
                                        scriptsIt.remove();
                                        removed = true;
                                        System.out.println("could not cast");
                                    }
                                }
                                else {
                                    this.plugin.getLogger().warning("Missing script file: " + scriptFile);
                                    scriptsIt.remove();
                                    removed = true;
                                }
                            }
                        }
                        else {
                            this.plugin.getLogger().warning("Invalid delayed script entry");
                            scriptsIt.remove();
                            removed = true;
                        }
                    }
                    catch (final NumberFormatException ignore) {
                        this.plugin.getLogger().warning("Invalid delayed script entry");
                        scriptsIt.remove();
                        removed = true;
                    }
                }
                else {
                    this.plugin.getLogger().warning("Invalid delayed script entry");
                    scriptsIt.remove();
                    removed = true;
                }
            }
            if (removed) {
                this.buscript.saveData();
            }
        }
    }
}
