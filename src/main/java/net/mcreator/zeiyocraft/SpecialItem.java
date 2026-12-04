package net.mcreator.zeiyocraft;
import net.minecraft.core.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.*;
import net.minecraft.world.*;
import net.minecraft.world.effect.*;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.registries.ForgeRegistries;
class SpecialItem extends Item {
    private final String id, crop, container; private final boolean drink;
    SpecialItem(Properties props,String id,String crop,String container,boolean drink){super(props);this.id=id;this.crop=crop;this.container=container;this.drink=drink;}
    @Override public InteractionResult useOn(UseOnContext context){
        if(crop==null)return super.useOn(context);
        Level level=context.getLevel(); BlockPos soil=context.getClickedPos(), pos=soil.above();
        if(context.getClickedFace()!=Direction.UP || !level.getBlockState(soil).is(Blocks.FARMLAND) || !level.isEmptyBlock(pos))return InteractionResult.PASS;
        if(!level.isClientSide){level.setBlock(pos,ZeiyocraftMod.block(ZeiyocraftMod.cropId(crop,0)).defaultBlockState(),3);if(context.getPlayer()==null||!context.getPlayer().isCreative())context.getItemInHand().shrink(1);}
        return InteractionResult.sidedSuccess(level.isClientSide);
    }
    @Override public UseAnim getUseAnimation(ItemStack stack){return drink?UseAnim.DRINK:super.getUseAnimation(stack);}
    @Override public SoundEvent getEatingSound(){return drink?SoundEvents.GENERIC_DRINK:super.getEatingSound();}
    @Override public ItemStack finishUsingItem(ItemStack stack,Level level,LivingEntity entity){
        ItemStack result=super.finishUsingItem(stack,level,entity);
        if(!level.isClientSide){
            switch(id){
                case "boccale_birra" -> {effect(entity,MobEffects.CONFUSION,1000,0);effect(entity,MobEffects.DIG_SPEED,1000,0);}
                case "boccale_vino" -> {effect(entity,MobEffects.CONFUSION,1000,0);effect(entity,MobEffects.DAMAGE_BOOST,1000,0);}
                case "boccale_vodka" -> {effect(entity,MobEffects.CONFUSION,1000,0);effect(entity,MobEffects.DAMAGE_RESISTANCE,1000,0);}
                case "pipa_canapa" -> effect(entity,MobEffects.CONFUSION,400,1);
                case "pozione_pepata" -> effect(entity,MobEffects.FIRE_RESISTANCE,1200,0);
                case "peperoncino_item" -> {entity.setSecondsOnFire(10);effect(entity,MobEffects.MOVEMENT_SPEED,200,1);Gameplay.award(entity,"peperoncino_mangia_achievement");}
            }
        }
        if(container!=null && !(entity instanceof Player p && p.isCreative())){
            ItemStack empty=new ItemStack(ForgeRegistries.ITEMS.getValue(new ResourceLocation(container)));
            if(result.isEmpty())return empty;
            if(!level.isClientSide && entity instanceof Player p && !p.getInventory().add(empty))p.drop(empty,false);
        }
        return result;
    }
    private static void effect(LivingEntity entity,MobEffect effect,int duration,int strength){entity.addEffect(new MobEffectInstance(effect,duration,strength));}
}
