// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_19_R1_2.entity.ai.movement;

import de.Keyle.MyPet.api.util.Timer;
import de.Keyle.MyPet.MyPetApi;
import de.Keyle.MyPet.skill.skills.ControlImpl;
import de.Keyle.MyPet.api.entity.MyPetBukkitEntity;
import de.Keyle.MyPet.api.entity.MyPetMinecraftEntity;
import de.Keyle.MyPet.api.entity.ai.navigation.AbstractNavigation;
import org.bukkit.Location;
import de.Keyle.MyPet.api.entity.MyPet;
import de.Keyle.MyPet.api.util.Compat;
import de.Keyle.MyPet.api.util.Scheduler;
import de.Keyle.MyPet.api.entity.ai.AIGoal;

@Compat("v1_19_R1_2")
public class Control implements AIGoal, Scheduler
{
    private final MyPet myPet;
    private final float speedModifier;
    public Location moveTo;
    private int timeToMove;
    private final AbstractNavigation nav;
    private boolean stopControl;
    private boolean isRunning;
    
    public Control(final MyPetMinecraftEntity entity, final float speedModifier) {
        this.moveTo = null;
        this.timeToMove = 0;
        this.stopControl = false;
        this.isRunning = false;
        this.myPet = entity.getMyPet();
        this.speedModifier = speedModifier;
        this.nav = entity.getPetNavigation();
    }
    
    @Override
    public boolean shouldStart() {
        if (!this.myPet.getEntity().isPresent() || !this.myPet.getEntity().get().canMove()) {
            return false;
        }
        final ControlImpl controlSkill = this.myPet.getSkills().get(ControlImpl.class);
        return controlSkill != null && controlSkill.getActive().getValue() && controlSkill.getLocation(false) != null;
    }
    
    @Override
    public boolean shouldFinish() {
        if (!this.myPet.getEntity().get().canMove()) {
            return true;
        }
        final ControlImpl controlSkill = this.myPet.getSkills().get(ControlImpl.class);
        return !controlSkill.getActive().getValue() || this.moveTo == null || MyPetApi.getPlatformHelper().distance(this.myPet.getLocation().get(), this.moveTo) < 1.0 || this.timeToMove <= 0 || this.stopControl;
    }
    
    @Override
    public void start() {
        this.nav.getParameters().addSpeedModifier("Control", this.speedModifier);
        final ControlImpl controlSkill = this.myPet.getSkills().get(ControlImpl.class);
        this.moveTo = controlSkill.getLocation();
        if (this.moveTo.getWorld() != this.myPet.getLocation().get().getWorld()) {
            this.stopControl = true;
            this.moveTo = null;
            return;
        }
        this.timeToMove = (int)MyPetApi.getPlatformHelper().distance(this.myPet.getLocation().get(), this.moveTo) / 3;
        this.timeToMove = ((this.timeToMove < 3) ? 3 : this.timeToMove);
        if (!this.isRunning) {
            Timer.addTask(this);
            this.isRunning = true;
        }
        if (!this.nav.navigateTo(this.moveTo)) {
            this.moveTo = null;
        }
    }
    
    @Override
    public void finish() {
        this.nav.getParameters().removeSpeedModifier("Control");
        this.nav.stop();
        this.moveTo = null;
        this.stopControl = false;
        Timer.removeTask(this);
        this.isRunning = false;
    }
    
    public void stopControl() {
        this.stopControl = true;
    }
    
    @Override
    public void schedule() {
        final ControlImpl controlSkill = this.myPet.getSkills().get(ControlImpl.class);
        if (controlSkill.getLocation(false) != null && this.moveTo != controlSkill.getLocation(false)) {
            this.start();
        }
        --this.timeToMove;
    }
}
