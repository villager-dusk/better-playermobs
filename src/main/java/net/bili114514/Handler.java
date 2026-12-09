package net.bili114514;

import net.bili114514.ai.PlayermobsDead;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import se.gory_moon.player_mobs.entity.PlayerMobEntity;

@Mod.EventBusSubscriber(modid = BetterPlayermobsMain.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class Handler {
    @SubscribeEvent
    public static void onEntityDeath(LivingDeathEvent event) {
        LivingEntity entity = event.getEntity();
        if(entity instanceof PlayerMobEntity){
            System.err.println("success");
            PlayermobsDead.execute(entity.getLevel(), entity.getX(),entity.getY(),entity.getZ(),entity);
        }
    }
}
