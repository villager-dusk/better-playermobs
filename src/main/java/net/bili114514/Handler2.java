package net.bili114514;

import net.bili114514.ai.PlayermobsDead;
import net.bili114514.ai.PlayermobsSpawn;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.event.entity.EntityJoinLevelEvent;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.living.LivingSpawnEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import se.gory_moon.player_mobs.entity.PlayerMobEntity;

@Mod.EventBusSubscriber(modid = BetterPlayermobsMain.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class Handler2 {
    @SubscribeEvent
    public static void onEntityDeath(EntityJoinLevelEvent event) {
        Entity entity = event.getEntity();
        if(entity instanceof PlayerMobEntity){
            PlayermobsSpawn.execute(entity.getLevel(),entity);
        }
    }
}
