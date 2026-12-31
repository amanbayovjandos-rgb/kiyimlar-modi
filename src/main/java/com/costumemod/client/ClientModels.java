package com.costumemod.client;

import com.costumemod.BoxDef;
import com.costumemod.CostumeData;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class ClientModels {

    private static final Map<String, ModelBiped> CACHE = new HashMap<String, ModelBiped>();

    public static ModelBiped get(String id, EntityEquipmentSlot slot) {
        String key = id + ":" + slot.getName();
        ModelBiped model = CACHE.get(key);
        if (model == null) {
            List<BoxDef> boxes = CostumeData.BOXES.get(id);
            if (boxes == null) {
                return null;
            }
            model = new ModelCostume(boxes, slot);
            CACHE.put(key, model);
        }
        return model;
    }
}
