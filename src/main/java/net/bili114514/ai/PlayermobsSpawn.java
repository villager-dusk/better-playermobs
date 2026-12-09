package net.bili114514.ai;

import com.mojang.authlib.GameProfile;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundPlayerInfoPacket;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.LevelAccessor;
import net.minecraftforge.common.util.FakePlayerFactory;
import net.minecraftforge.server.ServerLifecycleHooks;

import java.util.Random;

public class PlayermobsSpawn {
    public static void execute(LevelAccessor world, Entity entity) {
        Random random = new Random();
        int byd = random.nextInt(11);
        if (entity == null)
            return;
        entity.setCustomName(Component.literal(entity.getDisplayName().getString()));
        entity.setCustomNameVisible(true);
        /*----------------------------------*/
        MinecraftServer server = ServerLifecycleHooks.getCurrentServer();
        ServerLevel overworld = server.getLevel(ServerLevel.OVERWORLD);
        GameProfile profile = new GameProfile(entity.getUUID(), entity.getDisplayName().getString());
        ServerPlayer fakePlayer = FakePlayerFactory.get(overworld, profile);
        ClientboundPlayerInfoPacket addPacket = new ClientboundPlayerInfoPacket(ClientboundPlayerInfoPacket.Action.ADD_PLAYER, new ServerPlayer[]{fakePlayer});
        server.getPlayerList().broadcastAll(addPacket);
        /*----------------------------------*/
        if (!world.isClientSide() && world.getServer() != null)
            world.getServer().getPlayerList().broadcastSystemMessage(Component.literal(entity.getDisplayName().getString() + " joined the game").withStyle(ChatFormatting.YELLOW), false);
        if(byd == 1){
            ((entity instanceof LivingEntity _entGetArmor ? _entGetArmor.getItemBySlot(EquipmentSlot.FEET) : ItemStack.EMPTY)).enchant(Enchantments.ALL_DAMAGE_PROTECTION, 1);
        }
        if(byd == 10) {
            ((entity instanceof LivingEntity _entGetArmor ? _entGetArmor.getItemBySlot(EquipmentSlot.LEGS) : ItemStack.EMPTY)).enchant(Enchantments.ALL_DAMAGE_PROTECTION, 1);
        }

        if(byd == 8) {
            ((entity instanceof LivingEntity _entGetArmor ? _entGetArmor.getItemBySlot(EquipmentSlot.CHEST) : ItemStack.EMPTY)).enchant(Enchantments.ALL_DAMAGE_PROTECTION, 1);
        }
        if(byd == 6) {
            ((entity instanceof LivingEntity _entGetArmor ? _entGetArmor.getItemBySlot(EquipmentSlot.HEAD) : ItemStack.EMPTY)).enchant(Enchantments.ALL_DAMAGE_PROTECTION, 1);
        }
    }
}