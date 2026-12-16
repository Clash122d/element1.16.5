// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.listeners;

import de.Keyle.MyPet.api.entity.MyPetBukkitEntity;
import de.Keyle.MyPet.api.event.MyPetLevelEvent;
import de.Keyle.MyPet.api.util.animation.particle.FixedCircleAnimation;
import de.Keyle.MyPet.api.event.MyPetLevelDownEvent;
import org.bukkit.event.EventHandler;
import java.util.Set;
import java.util.Iterator;
import java.util.List;
import de.Keyle.MyPet.api.skill.skilltree.Skilltree;
import org.bukkit.Sound;
import de.Keyle.MyPet.api.compat.SoundCompat;
import de.Keyle.MyPet.api.compat.ParticleCompat;
import de.Keyle.MyPet.MyPetApi;
import org.bukkit.Location;
import de.Keyle.MyPet.api.util.location.LocationHolder;
import de.Keyle.MyPet.api.util.animation.particle.SpiralAnimation;
import org.bukkit.entity.Entity;
import de.Keyle.MyPet.api.util.location.EntityLocationHolder;
import de.Keyle.MyPet.api.entity.MyPet;
import de.Keyle.MyPet.api.skill.SkillName;
import de.Keyle.MyPet.api.skill.Upgrade;
import de.Keyle.MyPet.api.skill.skilltree.Skill;
import java.util.HashSet;
import de.Keyle.MyPet.api.util.Colorizer;
import de.Keyle.MyPet.api.Util;
import de.Keyle.MyPet.api.util.locale.Translation;
import de.Keyle.MyPet.api.event.MyPetLevelUpEvent;
import org.bukkit.event.Listener;

public class LevelListener implements Listener
{
    @EventHandler
    public void on(final MyPetLevelUpEvent event) {
        final MyPet myPet = event.getPet();
        final int lvl = event.getLevel();
        final int fromLvl = event.fromLevel();
        if (!event.isQuiet()) {
            final int maxlevel = (myPet.getSkilltree() != null) ? myPet.getSkilltree().getMaxLevel() : 0;
            if (maxlevel != 0 && lvl >= maxlevel) {
                myPet.getOwner().sendMessage(Util.formatText(Translation.getString("Message.LevelSystem.ReachedMaxLevel", event.getOwner()), myPet.getPetName(), maxlevel));
            }
            else {
                myPet.getOwner().sendMessage(Util.formatText(Translation.getString("Message.LevelSystem.LevelUp", event.getOwner()), myPet.getPetName(), event.getLevel()));
            }
        }
        final Skilltree skilltree = myPet.getSkilltree();
        if (skilltree != null) {
            for (int i = fromLvl + 1; i <= lvl; ++i) {
                if (!event.isQuiet()) {
                    final List<String> notifications = skilltree.getNotifications(i);
                    for (String notification : notifications) {
                        notification = notification.replace("{{owner}}", myPet.getOwner().getName()).replace("{{level}}", "" + lvl).replace("{{pet}}", myPet.getPetName());
                        notification = Colorizer.setColors(notification);
                        final String[] split;
                        final String[] lines = split = notification.split("(<br>|\\\\n|\n|<br\\s?/>)");
                        for (final String line : split) {
                            myPet.getOwner().sendMessage(line);
                        }
                    }
                }
                final Set<Skill> affectedSkills = new HashSet<Skill>();
                final List<Upgrade> upgrades = skilltree.getUpgrades(i);
                for (final Upgrade upgrade : upgrades) {
                    final SkillName sn = Util.getClassAnnotation(upgrade.getClass(), SkillName.class);
                    if (sn != null) {
                        final Skill skill = myPet.getSkills().get(sn.value());
                        if (skill == null) {
                            continue;
                        }
                        upgrade.apply(skill);
                        affectedSkills.add(skill);
                    }
                }
                if (!event.isQuiet()) {
                    for (final Skill skill2 : affectedSkills) {
                        final String[] messages = skill2.getUpgradeMessage();
                        if (messages != null && messages.length > 0) {
                            for (final String message : messages) {
                                myPet.getOwner().sendMessage("  " + message);
                            }
                        }
                    }
                }
            }
        }
        if (myPet.getStatus() == MyPet.PetState.Here) {
            myPet.getEntity().ifPresent(entity -> {
                entity.getHandle().updateNameTag();
                if (!event.isQuiet()) {
                    myPet.setHealth(myPet.getMaxHealth());
                    myPet.setSaturation(100.0);
                    new SpiralAnimation(1.0, entity.getEyeHeight() + 0.5, new EntityLocationHolder((Entity)entity)) {
                        @Override
                        protected void playParticleEffect(final Location location) {
                            MyPetApi.getPlatformHelper().playParticleEffect(location, ParticleCompat.CRIT_MAGIC.get(), 0.0f, 0.0f, 0.0f, 0.0f, 1, 32);
                        }
                    };
                    final SpiralAnimation spiralAnimation;
                    spiralAnimation.loop(2);
                    entity.getWorld().playSound(entity.getLocation(), Sound.valueOf((String)SoundCompat.LEVEL_UP.get()), 1.0f, 0.7f);
                }
            });
        }
    }
    
    @EventHandler
    public void on(final MyPetLevelDownEvent event) {
        final MyPet myPet = event.getPet();
        final int lvl = event.getLevel();
        final int fromLvl = event.fromLevel();
        if (!event.isQuiet()) {
            myPet.getOwner().sendMessage(Util.formatText(Translation.getString("Message.LevelSystem.LevelDown", event.getOwner()), myPet.getPetName(), event.getLevel()));
        }
        final Skilltree skilltree = myPet.getSkilltree();
        if (skilltree != null) {
            for (int i = fromLvl; i > lvl; --i) {
                final List<Upgrade> upgrades = skilltree.getUpgrades(i);
                for (final Upgrade upgrade : upgrades) {
                    final SkillName sn = Util.getClassAnnotation(upgrade.getClass(), SkillName.class);
                    if (sn != null) {
                        final Skill skill = myPet.getSkills().get(sn.value());
                        if (skill == null) {
                            continue;
                        }
                        upgrade.invert(skill);
                    }
                }
            }
        }
        if (myPet.getStatus() == MyPet.PetState.Here) {
            myPet.getEntity().ifPresent(entity -> {
                entity.getHandle().updateNameTag();
                if (!event.isQuiet()) {
                    myPet.setHealth(myPet.getMaxHealth());
                    myPet.setSaturation(100.0);
                    new FixedCircleAnimation(1.0, entity.getEyeHeight() + 0.5, 10, new EntityLocationHolder((Entity)entity)) {
                        @Override
                        protected void playParticleEffect(final Location location) {
                            MyPetApi.getPlatformHelper().playParticleEffect(location, ParticleCompat.BLOCK_CRACK.get(), 0.0f, 0.0f, 0.0f, 0.0f, 1, 32, ParticleCompat.REDSTONE_BLOCK_DATA);
                        }
                    };
                    final FixedCircleAnimation fixedCircleAnimation;
                    fixedCircleAnimation.once();
                    entity.getWorld().playSound(entity.getLocation(), Sound.valueOf((String)SoundCompat.LEVEL_DOWN.get()), 1.0f, 0.7f);
                }
            });
        }
    }
    
    @EventHandler
    public void on(final MyPetLevelEvent event) {
        if (event instanceof MyPetLevelUpEvent || event instanceof MyPetLevelDownEvent) {
            return;
        }
        final MyPet myPet = event.getPet();
        final int lvl = event.getLevel();
        myPet.getSkills().all().forEach(Skill::reset);
        final Skilltree skilltree = myPet.getSkilltree();
        if (skilltree != null) {
            for (int i = 1; i <= lvl; ++i) {
                final List<Upgrade> upgrades = skilltree.getUpgrades(i);
                for (final Upgrade upgrade : upgrades) {
                    final SkillName sn = Util.getClassAnnotation(upgrade.getClass(), SkillName.class);
                    if (sn != null) {
                        final Skill skill = myPet.getSkills().get(sn.value());
                        if (skill == null) {
                            continue;
                        }
                        upgrade.apply(skill);
                    }
                }
            }
        }
    }
}
