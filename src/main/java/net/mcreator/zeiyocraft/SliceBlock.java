package net.mcreator.zeiyocraft;
import net.minecraft.core.BlockPos;
import net.minecraft.world.*;
import net.minecraft.world.effect.*;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.*;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.*;
class SliceBlock extends Block {
    private final String family; private final int slice; private final VoxelShape shape;
    SliceBlock(Properties properties,String family,int slice,VoxelShape shape){super(properties);this.family=family;this.slice=slice;this.shape=shape;}
    @Override public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context){return shape;}
    @Override public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit){
        if(!player.canEat(false))return InteractionResult.PASS;
        if(!level.isClientSide){
            player.getFoodData().setFoodLevel(Math.min(20,player.getFoodData().getFoodLevel()+6));
            if(family.equals("torta_strana"))player.addEffect(new MobEffectInstance(MobEffects.CONFUSION,200,1,false,false));
            if(slice==6)level.removeBlock(pos,false);else level.setBlock(pos,ZeiyocraftMod.block(family+"_fetta_"+(slice+1)).defaultBlockState(),3);
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }
}
