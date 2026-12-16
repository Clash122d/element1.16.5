// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.trait;

import net.citizensnpcs.api.npc.NPC;
import java.util.Collection;
import net.citizensnpcs.api.scripting.Script;
import org.bukkit.Bukkit;
import net.citizensnpcs.api.scripting.ScriptFactory;
import net.citizensnpcs.api.scripting.CompileCallback;
import net.citizensnpcs.api.CitizensAPI;
import java.io.File;
import org.bukkit.plugin.java.JavaPlugin;
import net.citizensnpcs.Citizens;
import net.citizensnpcs.api.util.DataKey;
import java.util.Iterator;
import java.util.ArrayList;
import net.citizensnpcs.api.persistence.Persist;
import java.util.List;
import net.citizensnpcs.api.trait.TraitName;
import net.citizensnpcs.api.trait.Trait;

@TraitName("scripttrait")
public class ScriptTrait extends Trait
{
    @Persist
    private final List<String> files;
    private final List<RunnableScript> runnableScripts;
    
    public ScriptTrait() {
        super("scripttrait");
        this.files = new ArrayList<String>();
        this.runnableScripts = new ArrayList<RunnableScript>();
    }
    
    public void addScripts(final List<String> scripts) {
        for (final String f : scripts) {
            if (!this.files.contains(f) && this.validateFile(f)) {
                this.loadScript(f);
                this.files.add(f);
            }
        }
    }
    
    public List<String> getScripts() {
        return this.files;
    }
    
    @Override
    public void load(final DataKey key) {
        for (final String file : this.files) {
            if (this.validateFile(file)) {
                this.loadScript(file);
            }
        }
    }
    
    public void loadScript(final String file) {
        final File f = new File(((Citizens)JavaPlugin.getPlugin((Class)Citizens.class)).getScriptFolder(), file);
        CitizensAPI.getScriptCompiler().compile(f).cache(true).withCallback(new CompileCallback() {
            @Override
            public void onScriptCompiled(final String sourceDescriptor, final ScriptFactory compiled) {
                final Script newInstance = compiled.newInstance();
                Bukkit.getScheduler().scheduleSyncDelayedTask(CitizensAPI.getPlugin(), (Runnable)new Runnable() {
                    @Override
                    public void run() {
                        try {
                            newInstance.invoke("onLoad", ScriptTrait.this.npc);
                        }
                        catch (final RuntimeException e) {
                            if (!(e.getCause() instanceof NoSuchMethodException)) {
                                throw e;
                            }
                        }
                        ScriptTrait.this.runnableScripts.add(new RunnableScript(newInstance, file));
                    }
                });
            }
        }).beginWithFuture();
    }
    
    public void removeScripts(final List<String> scripts) {
        this.files.removeAll(scripts);
        final Iterator<RunnableScript> itr = this.runnableScripts.iterator();
        while (itr.hasNext()) {
            if (scripts.remove(itr.next().file)) {
                itr.remove();
            }
        }
    }
    
    @Override
    public void run() {
        final Iterator<RunnableScript> itr = this.runnableScripts.iterator();
        while (itr.hasNext()) {
            try {
                itr.next().script.invoke("run", this.npc);
            }
            catch (final RuntimeException e) {
                if (!(e.getCause() instanceof NoSuchMethodException)) {
                    throw e;
                }
                itr.remove();
            }
        }
    }
    
    public boolean validateFile(final String file) {
        final File f = new File(((Citizens)JavaPlugin.getPlugin((Class)Citizens.class)).getScriptFolder(), file);
        return f.exists() && f.getParentFile().equals(((Citizens)JavaPlugin.getPlugin((Class)Citizens.class)).getScriptFolder()) && CitizensAPI.getScriptCompiler().canCompile(f);
    }
    
    private static class RunnableScript
    {
        String file;
        Script script;
        
        public RunnableScript(final Script script, final String file) {
            this.script = script;
            this.file = file;
        }
    }
}
