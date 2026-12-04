package net.mcreator.zeiyocraft;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementProgress;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.*;
import net.minecraft.world.entity.*;
import net.minecraft.world.item.*;
import net.minecraft.world.level.block.*;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.event.level.BlockEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import static net.mcreator.zeiyocraft.ZeiyocraftMod.*;
public class Gameplay {
    @SubscribeEvent public static void tick(TickEvent.PlayerTickEvent event){
        if(event.phase!=TickEvent.Phase.END || event.player.level().isClientSide)return;
        var p=event.player;
        if(p.tickCount%10!=0)return;
        suit(p,"ametista",MobEffects.DAMAGE_BOOST,0);suit(p,"giada",MobEffects.JUMP,0);suit(p,"madreperla",MobEffects.WATER_BREATHING,0);suit(p,"onice",MobEffects.ABSORPTION,0);suit(p,"rubino",MobEffects.FIRE_RESISTANCE,1);suit(p,"zaffiro",MobEffects.DIG_SPEED,0);
    }
    private static void suit(net.minecraft.world.entity.player.Player p,String name,MobEffect effect,int amp){
        String prefix="armor_"+name+"_";
        if(p.getItemBySlot(EquipmentSlot.HEAD).is(item(prefix+"helmet"))&&p.getItemBySlot(EquipmentSlot.CHEST).is(item(prefix+"chestplate"))&&p.getItemBySlot(EquipmentSlot.LEGS).is(item(prefix+"leggings"))&&p.getItemBySlot(EquipmentSlot.FEET).is(item(prefix+"boots")))p.addEffect(new MobEffectInstance(effect,50,amp));
    }
    @SubscribeEvent public static void broken(BlockEvent.BreakEvent event){
        if(!(event.getLevel() instanceof ServerLevel level))return;
        Block b=event.getState().getBlock();
        if(b==Blocks.GRASS||b==Blocks.TALL_GRASS){int r=level.random.nextInt(100);String drop=r<10?"canapa_semi":r<20?"uva_semi":r<30?"pomodoro_semi":null;if(drop!=null)Block.popResource(level,event.getPos(),new ItemStack(item(drop)));}
        if(!event.getPlayer().isCreative()&&!event.getPlayer().isSpectator()&&(b==block("ametista_grezza")||b==block("zaffiro_grezzo")||b==block("rubino_grezzo")||b==block("onice_grezzo")))event.setExpToDrop(4);
    }
    @SubscribeEvent public static void crafted(PlayerEvent.ItemCraftedEvent event){if(event.getCrafting().is(item("peperoncino_item")))award(event.getEntity(),"peperoncino_craft_achievement");}
    static void award(LivingEntity entity,String id){
        if(entity instanceof ServerPlayer player){Advancement a=player.server.getAdvancements().getAdvancement(new ResourceLocation(ID,id));if(a!=null){AdvancementProgress progress=player.getAdvancements().getOrStartProgress(a);for(String criterion:progress.getRemainingCriteria())player.getAdvancements().award(a,criterion);}}
    }
}
