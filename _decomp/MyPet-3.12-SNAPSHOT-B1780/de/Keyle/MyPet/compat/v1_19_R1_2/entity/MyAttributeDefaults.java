// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_19_R1_2.entity;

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
import net.minecraft.world.entity.monster.EntityBlaze;
import net.minecraft.world.entity.animal.EntityBee;
import net.minecraft.world.entity.ambient.EntityBat;
import net.minecraft.world.entity.animal.axolotl.Axolotl;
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
        MyAttributeDefaults.defaultAttribute.putFast((EntityTypes<? extends EntityLiving>)EntityTypes.d, EntityArmorStand.dA().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.b, Allay.n().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.f, Axolotl.fR().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.g, EntityBat.n().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.h, EntityBee.fW().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.i, EntityBlaze.n().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.l, EntityCat.fX().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.m, EntityCaveSpider.q().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.n, EntityChicken.q().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.o, EntityCod.n().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.p, EntityCow.q().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.q, EntityCreeper.n().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.r, EntityDolphin.fJ().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.s, EntityHorseDonkey.q().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.u, EntityDrowned.fP().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.v, EntityGuardianElder.n().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.y, EntityEnderman.n().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.z, EntityEndermite.n().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.x, EntityEnderDragon.n().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.A, EntityEvoker.q().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.G, EntityFox.q().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.H, Frog.fK().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.I, EntityGhast.t().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.J, EntityGiantZombie.n().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.N, EntityGuardian.fJ().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.M, Goat.t().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.L, GlowSquid.fJ().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.O, EntityHoglin.q().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.P, EntityHorse.ge().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.Q, EntityZombieHusk.fP().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.R, EntityIllagerIllusioner.q().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.S, EntityIronGolem.n().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.Y, EntityLlama.gq().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aa, EntityMagmaCube.n().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.ak, EntityMushroomCow.q().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aj, EntityHorseMule.q().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.al, EntityOcelot.q().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.an, EntityPanda.fV().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.ao, EntityParrot.fR().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.ap, EntityPhantom.w().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aq, EntityPig.q().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.ar, EntityPiglin.fQ().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.as, EntityPiglinBrute.t().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.at, EntityPillager.q().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bn, EntityHuman.fn().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.au, EntityPolarBear.q().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aw, EntityPufferFish.n().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.ax, EntityRabbit.t().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.ay, EntityRavager.n().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.az, EntitySalmon.n().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aA, EntitySheep.q().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aB, EntityShulker.n().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aD, EntitySilverfish.n().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aE, EntitySkeleton.n().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aF, EntityHorseSkeleton.q().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aG, EntitySlime.w().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aI, EntitySnowman.n().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aL, EntitySpider.q().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aM, EntitySquid.fJ().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aN, EntitySkeletonStray.n().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aO, EntityStrider.fJ().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aP, Tadpole.fL().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aV, EntityLlamaTrader.gq().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aW, EntityTropicalFish.n().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aX, EntityTurtle.fJ().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aY, EntityVex.n().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aZ, EntityVillager.fT().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.ba, EntityVindicator.q().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bb, EntityVillagerTrader.w().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bc, Warden.w().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bd, EntityWitch.q().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.be, EntityWither.q().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bf, EntitySkeletonWither.n().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bh, EntityWolf.fR().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bi, EntityZoglin.n().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bj, EntityZombie.fP().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bk, EntityHorseZombie.q().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bl, EntityZombieVillager.fP().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bm, EntityPigZombie.fT().a());
    }
    
    static class FastMap<K, V> extends HashMap<K, V>
    {
        public FastMap<K, V> putFast(final K key, final V value) {
            this.put(key, value);
            return this;
        }
    }
}
