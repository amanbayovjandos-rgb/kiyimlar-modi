package com.costumemod.init;

import com.costumemod.CostumeInfo;
import com.costumemod.CostumeMod;
import com.costumemod.Costumes;
import com.costumemod.item.ItemCostume;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.init.SoundEvents;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;
import net.minecraftforge.common.util.EnumHelper;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

@Mod.EventBusSubscriber(modid = CostumeMod.MODID)
public class ModItems {

    public static final List<Item> ALL = new ArrayList<Item>();
    public static Item ICON;

    private static final EntityEquipmentSlot[] SLOTS = {
            EntityEquipmentSlot.HEAD, EntityEquipmentSlot.CHEST, EntityEquipmentSlot.LEGS, EntityEquipmentSlot.FEET};
    private static final String[] SUFFIX = {"helmet", "chestplate", "leggings", "boots"};

    @SubscribeEvent
    public static void registerItems(RegistryEvent.Register<Item> event) {
        for (CostumeInfo info : Costumes.ALL) {
            float toughness = info.durability >= 34 ? 2.0F : 0.0F;
            ItemArmor.ArmorMaterial material = EnumHelper.addArmorMaterial("COSTUME_" + info.id.toUpperCase(),
                    CostumeMod.MODID + ":" + info.id, info.durability, info.armor, 10,
                    SoundEvents.ITEM_ARMOR_EQUIP_LEATHER, toughness);
            Item repair = Item.getByNameOrId(info.material);
            if (material != null && repair != null) {
                material.setRepairItem(new ItemStack(repair));
            }
            for (int i = 0; i < 4; i++) {
                ItemCostume item = new ItemCostume(info.id + "_" + SUFFIX[i], info, material, SLOTS[i]);
                ALL.add(item);
                event.getRegistry().register(item);
                if (info.id.equals("superman") && i == 1) {
                    ICON = item;
                }
            }
        }
    }
}
