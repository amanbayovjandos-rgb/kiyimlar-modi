package com.costumemod.client;

import com.costumemod.BoxDef;
import java.util.List;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

/** Biped model made only of the 3D boxes defined for one costume piece (128x128 texture). */
@SideOnly(Side.CLIENT)
public class ModelCostume extends ModelBiped {

    public ModelCostume(List<BoxDef> boxes, EntityEquipmentSlot slot) {
        super(0.0F, 0.0F, 128, 128);
        bipedHead.cubeList.clear();
        bipedHeadwear.cubeList.clear();
        bipedBody.cubeList.clear();
        bipedRightArm.cubeList.clear();
        bipedLeftArm.cubeList.clear();
        bipedRightLeg.cubeList.clear();
        bipedLeftLeg.cubeList.clear();
        int s = slotIndex(slot);
        for (BoxDef b : boxes) {
            if (b.slot == s) {
                addBox(b);
            }
        }
    }

    private static int slotIndex(EntityEquipmentSlot slot) {
        switch (slot) {
            case HEAD: return 0;
            case CHEST: return 1;
            case LEGS: return 2;
            default: return 3;
        }
    }

    private void addBox(BoxDef b) {
        switch (b.part) {
            case 0: attach(bipedHead, b, false); break;
            case 1: attach(bipedBody, b, false); break;
            case 2: attach(bipedRightArm, b, false); attach(bipedLeftArm, b, true); break;
            case 3: attach(bipedRightLeg, b, false); attach(bipedLeftLeg, b, true); break;
            case 4: attach(bipedRightArm, b, false); break;
            case 5: attach(bipedLeftArm, b, true); break;
            case 6: attach(bipedRightLeg, b, false); break;
            case 7: attach(bipedLeftLeg, b, true); break;
            default: break;
        }
    }

    private void attach(ModelRenderer parent, BoxDef b, boolean mirror) {
        ModelRenderer r = new ModelRenderer(this, b.u, b.v);
        float x = mirror ? -(b.x + b.w) : b.x;
        r.mirror = mirror;
        r.addBox(x, b.y, b.z, b.w, b.h, b.d, b.infl);
        r.setRotationPoint(mirror ? -b.rpx : b.rpx, b.rpy, b.rpz);
        r.rotateAngleX = b.rx;
        r.rotateAngleY = mirror ? -b.ry : b.ry;
        r.rotateAngleZ = mirror ? -b.rz : b.rz;
        parent.addChild(r);
    }
}
