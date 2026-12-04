package net.mcreator.zeiyocraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.*;
class SuitItem extends ArmorItem {
    private final String texture;
    SuitItem(ArmorMaterial material, Type type, String texture){super(material,type,new Item.Properties());this.texture=texture;}
    @Override public String getArmorTexture(ItemStack stack, Entity entity, EquipmentSlot slot, String type){return "zeiyocraft:textures/models/armor/"+texture+"__layer_"+(slot==EquipmentSlot.LEGS?"2":"1")+".png";}
}
