package com.costumemod;

import com.costumemod.init.ModItems;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = CostumeMod.MODID, name = "Costume Mod", version = "1.0.0", acceptedMinecraftVersions = "[1.12.2]")
public class CostumeMod {
    public static final String MODID = "costumemod";

    public static final CreativeTabs TAB = new CreativeTabs(MODID) {
        @Override
        public ItemStack createIcon() {
            Item icon = ModItems.ICON;
            if (icon != null) {
                return new ItemStack(icon);
            }
            return new ItemStack(Items.IRON_CHESTPLATE);
        }
    };
}
