// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_17_R1.entity;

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
import net.minecraft.world.entity.npc.EntityVillagerTrader;
import net.minecraft.world.entity.monster.EntityVindicator;
import net.minecraft.world.entity.npc.EntityVillager;
import net.minecraft.world.entity.monster.EntityVex;
import net.minecraft.world.entity.animal.EntityTurtle;
import net.minecraft.world.entity.animal.EntityTropicalFish;
import net.minecraft.world.entity.animal.horse.EntityLlamaTrader;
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
        MyAttributeDefaults.defaultAttribute.putFast((EntityTypes<? extends EntityLiving>)EntityTypes.c, EntityArmorStand.dq().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.e, Axolotl.fE().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.f, EntityBat.n().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.g, EntityBee.fJ().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.h, EntityBlaze.n().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.j, EntityCat.fK().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.k, EntityCaveSpider.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.l, EntityChicken.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.m, EntityCod.n().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.n, EntityCow.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.o, EntityCreeper.n().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.p, EntityDolphin.fw().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.q, EntityHorseDonkey.t().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.s, EntityDrowned.fC().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.t, EntityGuardianElder.n().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.w, EntityEnderman.n().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.x, EntityEndermite.n().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.v, EntityEnderDragon.n().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.y, EntityEvoker.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.E, EntityFox.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.F, EntityGhast.t().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.G, EntityGiantZombie.n().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.K, EntityGuardian.fw().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.J, Goat.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.I, GlowSquid.fw().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.L, EntityHoglin.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.M, EntityHorse.fS().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.N, EntityZombieHusk.fC().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.O, EntityIllagerIllusioner.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.P, EntityIronGolem.n().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.V, EntityLlama.gg().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.X, EntityMagmaCube.n().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.ah, EntityMushroomCow.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.ag, EntityHorseMule.t().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.ai, EntityOcelot.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.ak, EntityPanda.fI().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.al, EntityParrot.fE().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.am, EntityPhantom.w().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.an, EntityPig.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.ao, EntityPiglin.fC().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.ap, EntityPiglinBrute.fC().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aq, EntityPillager.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bi, EntityHuman.eY().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.ar, EntityPolarBear.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.at, EntityPufferFish.n().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.au, EntityRabbit.t().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.av, EntityRavager.n().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aw, EntitySalmon.n().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.ax, EntitySheep.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.ay, EntityShulker.n().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aA, EntitySilverfish.n().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aB, EntitySkeleton.n().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aC, EntityHorseSkeleton.t().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aD, EntitySlime.w().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aF, EntitySnowman.n().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aI, EntitySpider.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aJ, EntitySquid.fw().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aK, EntitySkeletonStray.n().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aL, EntityStrider.fw().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aR, EntityLlamaTrader.gg().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aS, EntityTropicalFish.n().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aT, EntityTurtle.fw().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aU, EntityVex.n().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aV, EntityVillager.fI().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aW, EntityVindicator.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aX, EntityVillagerTrader.w().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aY, EntityWitch.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aZ, EntityWither.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.ba, EntitySkeletonWither.n().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bc, EntityWolf.fE().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bd, EntityZoglin.n().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.be, EntityZombie.fC().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bf, EntityHorseZombie.t().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bg, EntityZombieVillager.fC().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bh, EntityPigZombie.fG().a());
    }
    
    static class FastMap<K, V> extends HashMap<K, V>
    {
        public FastMap<K, V> putFast(final K key, final V value) {
            this.put(key, value);
            return this;
        }
    }
}
