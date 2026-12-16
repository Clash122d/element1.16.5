// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_21_R1.entity;

import java.util.HashMap;
import net.minecraft.world.entity.monster.EntityPigZombie;
import net.minecraft.world.entity.monster.EntityZombieVillager;
import net.minecraft.world.entity.animal.horse.EntityHorseZombie;
import net.minecraft.world.entity.monster.EntityZombie;
import net.minecraft.world.entity.monster.EntityZoglin;
import net.minecraft.world.entity.animal.EntityWolf;
import net.minecraft.world.entity.monster.EntitySkeletonWither;
import net.minecraft.world.entity.boss.wither.EntityWither;
import net.minecraft.world.entity.monster.EntityWitch;
import net.minecraft.world.entity.monster.warden.Warden;
import net.minecraft.world.entity.npc.EntityVillagerTrader;
import net.minecraft.world.entity.monster.EntityVindicator;
import net.minecraft.world.entity.npc.EntityVillager;
import net.minecraft.world.entity.monster.EntityVex;
import net.minecraft.world.entity.animal.EntityTurtle;
import net.minecraft.world.entity.animal.EntityTropicalFish;
import net.minecraft.world.entity.animal.horse.EntityLlamaTrader;
import net.minecraft.world.entity.animal.frog.Tadpole;
import net.minecraft.world.entity.monster.EntityStrider;
import net.minecraft.world.entity.monster.EntitySkeletonStray;
import net.minecraft.world.entity.animal.EntitySquid;
import net.minecraft.world.entity.monster.EntitySpider;
import net.minecraft.world.entity.animal.EntitySnowman;
import net.minecraft.world.entity.animal.sniffer.Sniffer;
import net.minecraft.world.entity.monster.EntitySlime;
import net.minecraft.world.entity.animal.horse.EntityHorseSkeleton;
import net.minecraft.world.entity.monster.EntitySkeleton;
import net.minecraft.world.entity.monster.EntitySilverfish;
import net.minecraft.world.entity.monster.EntityShulker;
import net.minecraft.world.entity.animal.EntitySheep;
import net.minecraft.world.entity.animal.EntitySalmon;
import net.minecraft.world.entity.monster.EntityRavager;
import net.minecraft.world.entity.animal.EntityRabbit;
import net.minecraft.world.entity.animal.EntityPufferFish;
import net.minecraft.world.entity.animal.EntityPolarBear;
import net.minecraft.world.entity.player.EntityHuman;
import net.minecraft.world.entity.monster.EntityPillager;
import net.minecraft.world.entity.monster.piglin.EntityPiglinBrute;
import net.minecraft.world.entity.monster.piglin.EntityPiglin;
import net.minecraft.world.entity.animal.EntityPig;
import net.minecraft.world.entity.monster.EntityPhantom;
import net.minecraft.world.entity.animal.EntityParrot;
import net.minecraft.world.entity.animal.EntityPanda;
import net.minecraft.world.entity.animal.EntityOcelot;
import net.minecraft.world.entity.animal.horse.EntityHorseMule;
import net.minecraft.world.entity.animal.EntityMushroomCow;
import net.minecraft.world.entity.monster.EntityMagmaCube;
import net.minecraft.world.entity.animal.horse.EntityLlama;
import net.minecraft.world.entity.animal.EntityIronGolem;
import net.minecraft.world.entity.monster.EntityIllagerIllusioner;
import net.minecraft.world.entity.monster.EntityZombieHusk;
import net.minecraft.world.entity.animal.horse.EntityHorse;
import net.minecraft.world.entity.monster.hoglin.EntityHoglin;
import net.minecraft.world.entity.GlowSquid;
import net.minecraft.world.entity.animal.goat.Goat;
import net.minecraft.world.entity.monster.EntityGuardian;
import net.minecraft.world.entity.monster.EntityGiantZombie;
import net.minecraft.world.entity.monster.EntityGhast;
import net.minecraft.world.entity.animal.frog.Frog;
import net.minecraft.world.entity.animal.EntityFox;
import net.minecraft.world.entity.monster.EntityEvoker;
import net.minecraft.world.entity.boss.enderdragon.EntityEnderDragon;
import net.minecraft.world.entity.monster.EntityEndermite;
import net.minecraft.world.entity.monster.EntityEnderman;
import net.minecraft.world.entity.monster.EntityGuardianElder;
import net.minecraft.world.entity.monster.EntityDrowned;
import net.minecraft.world.entity.animal.horse.EntityHorseDonkey;
import net.minecraft.world.entity.animal.EntityDolphin;
import net.minecraft.world.entity.monster.EntityCreeper;
import net.minecraft.world.entity.animal.EntityCow;
import net.minecraft.world.entity.animal.EntityCod;
import net.minecraft.world.entity.animal.EntityChicken;
import net.minecraft.world.entity.monster.EntityCaveSpider;
import net.minecraft.world.entity.animal.EntityCat;
import net.minecraft.world.entity.animal.camel.Camel;
import net.minecraft.world.entity.monster.breeze.Breeze;
import net.minecraft.world.entity.monster.Bogged;
import net.minecraft.world.entity.monster.EntityBlaze;
import net.minecraft.world.entity.animal.EntityBee;
import net.minecraft.world.entity.ambient.EntityBat;
import net.minecraft.world.entity.animal.axolotl.Axolotl;
import net.minecraft.world.entity.animal.armadillo.Armadillo;
import net.minecraft.world.entity.animal.allay.Allay;
import net.minecraft.world.entity.decoration.EntityArmorStand;
import net.minecraft.world.entity.ai.attributes.AttributeProvider;
import net.minecraft.world.entity.EntityLiving;
import net.minecraft.world.entity.EntityTypes;

public class MyAttributeDefaults
{
    private static final FastMap<EntityTypes<? extends EntityLiving>, AttributeProvider> defaultAttribute;
    
    public static AttributeProvider getAttribute(final EntityTypes<?> types) {
        return MyAttributeDefaults.defaultAttribute.get(types);
    }
    
    public static void registerCustomEntityType(final EntityTypes<? extends EntityLiving> customType, final EntityTypes<? extends EntityLiving> rootType) {
        MyAttributeDefaults.defaultAttribute.put(customType, getAttribute(rootType));
    }
    
    static {
        defaultAttribute = new FastMap<EntityTypes<? extends EntityLiving>, AttributeProvider>();
        MyAttributeDefaults.defaultAttribute.putFast((EntityTypes<? extends EntityLiving>)EntityTypes.d, EntityArmorStand.dV().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.a, Allay.s().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.c, Armadillo.s().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.f, Axolotl.gm().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.g, EntityBat.s().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.h, EntityBee.gw().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.i, EntityBlaze.s().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.l, Bogged.gn().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.m, Breeze.s().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.o, Camel.s().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.p, EntityCat.gz().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.q, EntityCaveSpider.t().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.t, EntityChicken.s().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.u, EntityCod.s().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.w, EntityCow.s().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.x, EntityCreeper.s().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.y, EntityDolphin.gk().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.z, EntityHorseDonkey.s().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.B, EntityDrowned.s().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.D, EntityGuardianElder.s().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.H, EntityEnderman.s().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.I, EntityEndermite.s().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.F, EntityEnderDragon.t().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.J, EntityEvoker.t().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.Q, EntityFox.s().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.R, Frog.gk().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.T, EntityGhast.x().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.U, EntityGiantZombie.s().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.Y, EntityGuardian.gk().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.X, Goat.t().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.W, GlowSquid.gk().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.Z, EntityHoglin.s().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.ab, EntityHorse.gK().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.ac, EntityZombieHusk.go().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.ad, EntityIllagerIllusioner.t().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.af, EntityIronGolem.s().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.an, EntityLlama.gu().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.ap, EntityMagmaCube.s().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.as, EntityMushroomCow.s().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.at, EntityHorseMule.s().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.au, EntityOcelot.s().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aw, EntityPanda.gv().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.ax, EntityParrot.gu().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.ay, EntityPhantom.C().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.az, EntityPig.s().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aA, EntityPiglin.gr().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aB, EntityPiglinBrute.x().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aC, EntityPillager.t().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.by, EntityHuman.fM().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aD, EntityPolarBear.s().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aF, EntityPufferFish.s().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aG, EntityRabbit.t().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aH, EntityRavager.s().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aI, EntitySalmon.s().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aJ, EntitySheep.s().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aK, EntityShulker.s().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aM, EntitySilverfish.s().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aN, EntitySkeleton.s().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aO, EntityHorseSkeleton.s().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aP, EntitySlime.C().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aR, Sniffer.s().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aS, EntitySnowman.s().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aW, EntitySpider.t().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aX, EntitySquid.gk().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aY, EntitySkeletonStray.s().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aZ, EntityStrider.t().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.ba, Tadpole.gm().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.be, EntityLlamaTrader.gu().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bg, EntityTropicalFish.s().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bh, EntityTurtle.x().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bi, EntityVex.t().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bj, EntityVillager.gt().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bk, EntityVindicator.t().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bl, EntityVillagerTrader.C().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bm, Warden.C().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bo, EntityWitch.t().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bp, EntityWither.t().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bq, EntitySkeletonWither.s().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bs, EntityWolf.gw().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bt, EntityZoglin.s().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bu, EntityZombie.go().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bv, EntityHorseZombie.s().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bw, EntityZombieVillager.go().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bx, EntityPigZombie.gu().a());
    }
    
    static class FastMap<K, V> extends HashMap<K, V>
    {
        public FastMap<K, V> putFast(final K key, final V value) {
            this.put(key, value);
            return this;
        }
    }
}
