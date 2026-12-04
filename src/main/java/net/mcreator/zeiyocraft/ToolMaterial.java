package net.mcreator.zeiyocraft;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
record ToolMaterial(int uses, float speed, float damage, int level, int enchant, String repair) implements Tier {
    public int getUses(){return uses;}
    public float getSpeed(){return speed;}
    public float getAttackDamageBonus(){return damage;}
    public int getLevel(){return level;}
    public int getEnchantmentValue(){return enchant;}
    public Ingredient getRepairIngredient(){return Ingredient.of(ZeiyocraftMod.item(repair));}
}
