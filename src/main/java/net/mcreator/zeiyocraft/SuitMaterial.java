package net.mcreator.zeiyocraft;
import net.minecraft.world.item.*;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.sounds.*;
record SuitMaterial(String name, int durability, int[] defense, int enchant, float toughness, float knockback, String repair) implements ArmorMaterial {
    private int index(ArmorItem.Type type) { return switch(type) { case BOOTS -> 0; case LEGGINGS -> 1; case CHESTPLATE -> 2; case HELMET -> 3; }; }
    public int getDurabilityForType(ArmorItem.Type type){return new int[]{13,15,16,11}[index(type)]*durability;}
    public int getDefenseForType(ArmorItem.Type type){return defense[index(type)];}
    public int getEnchantmentValue(){return enchant;}
    public SoundEvent getEquipSound(){return SoundEvents.ARMOR_EQUIP_GENERIC;}
    public Ingredient getRepairIngredient(){return Ingredient.of(ZeiyocraftMod.item(repair));}
    public String getName(){return "zeiyocraft:"+name;}
    public float getToughness(){return toughness;}
    public float getKnockbackResistance(){return knockback;}
}
