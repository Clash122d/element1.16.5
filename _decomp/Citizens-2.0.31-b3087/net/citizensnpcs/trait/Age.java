// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.trait;

import org.bukkit.entity.Tadpole;
import org.bukkit.entity.Zombie;
import net.citizensnpcs.api.util.Messaging;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Ageable;
import net.citizensnpcs.api.persistence.Persist;
import net.citizensnpcs.api.trait.TraitName;
import net.citizensnpcs.api.trait.Trait;

@TraitName("age")
public class Age extends Trait implements Toggleable
{
    @Persist
    private int age;
    private Ageable ageable;
    @Persist
    private boolean locked;
    
    public Age() {
        super("age");
        this.age = 0;
        this.locked = true;
    }
    
    public void describe(final CommandSender sender) {
        Messaging.sendTr(sender, "citizens.traits.age-description", this.npc.getName(), this.age, this.locked);
    }
    
    public int getAge() {
        return this.age;
    }
    
    private boolean isAgeable() {
        return this.ageable != null;
    }
    
    @Override
    public void onSpawn() {
        if (this.npc.getEntity() instanceof Ageable) {
            final Ageable entity = (Ageable)this.npc.getEntity();
            entity.setAge(this.age);
            entity.setAgeLock(this.locked);
            this.ageable = entity;
        }
        else if (this.npc.getEntity() instanceof Zombie) {
            ((Zombie)this.npc.getEntity()).setBaby(this.age < 0);
            this.ageable = null;
        }
        else if (this.npc.isSpawned() && this.npc.getEntity().getType().name().equals("TADPOLE")) {
            ((Tadpole)this.npc.getEntity()).setAge(this.age);
            this.ageable = null;
        }
        else {
            this.ageable = null;
        }
    }
    
    @Override
    public void run() {
        if (!this.locked && this.isAgeable()) {
            this.age = this.ageable.getAge();
        }
    }
    
    public void setAge(final int age) {
        this.age = age;
        this.onSpawn();
    }
    
    public void setLocked(final boolean locked) {
        this.locked = locked;
        if (this.isAgeable()) {
            this.ageable.setAgeLock(locked);
        }
    }
    
    @Override
    public boolean toggle() {
        this.locked = !this.locked;
        if (this.isAgeable()) {
            this.ageable.setAgeLock(this.locked);
        }
        return this.locked;
    }
    
    @Override
    public String toString() {
        return "Age{age=" + this.age + ",locked=" + this.locked + "}";
    }
}
