package com.costumemod;

import com.costumemod.item.ItemCostume;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.MobEffects;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraftforge.event.entity.living.LivingFallEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;

@Mod.EventBusSubscriber(modid = CostumeMod.MODID)
public class SetBonusHandler {

    private static final EntityEquipmentSlot[] ARMOR = {
            EntityEquipmentSlot.HEAD, EntityEquipmentSlot.CHEST, EntityEquipmentSlot.LEGS, EntityEquipmentSlot.FEET};
    private static final String FLY_TAG = "costumemod_fly";

    /** Returns the costume id when all four pieces of one costume are worn, otherwise null. */
    public static String fullSet(EntityPlayer player) {
        String id = null;
        for (EntityEquipmentSlot slot : ARMOR) {
            ItemStack stack = player.getItemStackFromSlot(slot);
            if (stack.isEmpty() || !(stack.getItem() instanceof ItemCostume)) {
                return null;
            }
            String cid = ((ItemCostume) stack.getItem()).getCostumeId();
            if (id == null) {
                id = cid;
            } else if (!id.equals(cid)) {
                return null;
            }
        }
        return id;
    }

    private static void add(EntityPlayer p, Potion potion, int amplifier) {
        p.addPotionEffect(new PotionEffect(potion, 260, amplifier, true, false));
    }

    private static void applyEffects(EntityPlayer p, String id) {
        switch (id) {
            case "police": add(p, MobEffects.SPEED, 0); break;
            case "doctor": add(p, MobEffects.REGENERATION, 0); break;
            case "firefighter": add(p, MobEffects.FIRE_RESISTANCE, 0); add(p, MobEffects.RESISTANCE, 0); break;
            case "taxi": add(p, MobEffects.SPEED, 1); break;
            case "mechanic": add(p, MobEffects.HASTE, 0); break;
            case "builder": add(p, MobEffects.HASTE, 1); break;
            case "farmer": add(p, MobEffects.SATURATION, 0); break;
            case "soldier": add(p, MobEffects.RESISTANCE, 0); break;
            case "sniper": add(p, MobEffects.NIGHT_VISION, 0); break;
            case "commander": add(p, MobEffects.STRENGTH, 0); break;
            case "general": add(p, MobEffects.STRENGTH, 0); add(p, MobEffects.RESISTANCE, 0); break;
            case "courier": add(p, MobEffects.SPEED, 1); add(p, MobEffects.JUMP_BOOST, 0); break;
            case "bandit": add(p, MobEffects.STRENGTH, 0); add(p, MobEffects.SPEED, 0); break;
            case "thief": add(p, MobEffects.SPEED, 0); add(p, MobEffects.NIGHT_VISION, 0); break;
            case "millionaire": add(p, MobEffects.LUCK, 2); break;
            case "reaper": add(p, MobEffects.STRENGTH, 1); add(p, MobEffects.NIGHT_VISION, 0); add(p, MobEffects.RESISTANCE, 0); break;
            case "spiderman": add(p, MobEffects.JUMP_BOOST, 2); add(p, MobEffects.SPEED, 0); break;
            case "superman": add(p, MobEffects.STRENGTH, 1); add(p, MobEffects.RESISTANCE, 0); break;
            case "venom": add(p, MobEffects.STRENGTH, 2); add(p, MobEffects.RESISTANCE, 1); add(p, MobEffects.REGENERATION, 0); break;
            case "chef": add(p, MobEffects.SATURATION, 0); break;
            case "pilot": add(p, MobEffects.JUMP_BOOST, 0); add(p, MobEffects.SPEED, 0); break;
            case "astronaut": add(p, MobEffects.JUMP_BOOST, 1); add(p, MobEffects.WATER_BREATHING, 0); break;
            case "judge": add(p, MobEffects.LUCK, 0); add(p, MobEffects.RESISTANCE, 0); break;
            case "miner": add(p, MobEffects.HASTE, 0); add(p, MobEffects.NIGHT_VISION, 0); break;
            default: break;
        }
    }

    private static void handleFlight(EntityPlayer p, boolean wearing) {
        NBTTagCompound data = p.getEntityData();
        boolean flagged = data.getBoolean(FLY_TAG);
        if (wearing) {
            if (!flagged) {
                data.setBoolean(FLY_TAG, true);
                p.capabilities.allowFlying = true;
                p.capabilities.setFlySpeed(0.12F);
                p.sendPlayerAbilities();
            }
        } else if (flagged) {
            data.setBoolean(FLY_TAG, false);
            p.capabilities.setFlySpeed(0.05F);
            if (!p.isCreative() && !p.isSpectator()) {
                p.capabilities.allowFlying = false;
                p.capabilities.isFlying = false;
            }
            p.sendPlayerAbilities();
        }
    }

    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END) {
            return;
        }
        EntityPlayer p = event.player;
        String id = fullSet(p);
        boolean server = !p.world.isRemote;
        if (server) {
            if (id != null && p.ticksExisted % 20 == 0) {
                applyEffects(p, id);
            }
            handleFlight(p, "superman".equals(id));
        } else if ("spiderman".equals(id) || "venom".equals(id)) {
            if (p.collidedHorizontally && p.moveForward > 0.0F && !p.isSneaking()) {
                p.motionY = 0.2D;
                p.fallDistance = 0.0F;
            }
        }
    }

    @SubscribeEvent
    public static void onFall(LivingFallEvent event) {
        if (event.getEntityLiving() instanceof EntityPlayer) {
            String id = fullSet((EntityPlayer) event.getEntityLiving());
            if ("spiderman".equals(id) || "superman".equals(id) || "venom".equals(id)) {
                event.setDistance(0.0F);
            }
        }
    }
}
