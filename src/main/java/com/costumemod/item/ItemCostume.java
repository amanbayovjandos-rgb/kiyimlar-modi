package com.costumemod.item;

import com.costumemod.CostumeInfo;
import com.costumemod.CostumeMod;
import com.costumemod.client.ClientModels;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class ItemCostume extends ItemArmor {

    private final CostumeInfo info;

    public ItemCostume(String name, CostumeInfo info, ItemArmor.ArmorMaterial material, EntityEquipmentSlot slot) {
        super(material, 0, slot);
        this.info = info;
        setRegistryName(CostumeMod.MODID, name);
        setTranslationKey(name);
        setCreativeTab(CostumeMod.TAB);
    }

    public String getCostumeId() {
        return info.id;
    }

    @Override
    public String getArmorTexture(ItemStack stack, Entity entity, EntityEquipmentSlot slot, String type) {
        return CostumeMod.MODID + ":textures/models/armor/" + info.id + ".png";
    }

    @Override
    @SideOnly(Side.CLIENT)
    public ModelBiped getArmorModel(EntityLivingBase entityLiving, ItemStack itemStack, EntityEquipmentSlot armorSlot, ModelBiped defaultModel) {
        ModelBiped model = ClientModels.get(info.id, armorSlot);
        return model != null ? model : defaultModel;
    }

    @Override
    @SideOnly(Side.CLIENT)
    public void addInformation(ItemStack stack, @Nullable World world, List<String> tooltip, ITooltipFlag flag) {
        tooltip.add(TextFormatting.GOLD + info.title + " kostyumi");
        tooltip.add(TextFormatting.GRAY + "To'liq to'plam bonusi:");
        tooltip.add(TextFormatting.GREEN + info.bonus);
    }
}
