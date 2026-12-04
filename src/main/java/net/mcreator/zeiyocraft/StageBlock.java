package net.mcreator.zeiyocraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.*;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.level.*;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.*;
import static net.mcreator.zeiyocraft.ZeiyocraftMod.*;

class StageBlock extends Block implements BonemealableBlock {
    private final String family;
    private final int age, max;
    private final VoxelShape shape;
    StageBlock(Properties properties, String family, int age, int max, VoxelShape shape) {
        super(properties); this.family=family;this.age=age;this.max=max;this.shape=shape;
    }
    @Override public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context){return shape;}
    @Override public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos){return level.getBlockState(pos.below()).is(Blocks.FARMLAND);}
    @Override public BlockState updateShape(BlockState state, Direction direction, BlockState neighbor, LevelAccessor level, BlockPos pos, BlockPos neighborPos) {
        if (direction==Direction.DOWN && !canSurvive(state,level,pos)) return Blocks.AIR.defaultBlockState();
        return super.updateShape(state,direction,neighbor,level,pos,neighborPos);
    }
    @Override public void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if(age<max && canSurvive(state,level,pos) && (level.isDay() || level.getMaxLocalRawBrightness(pos)>=9) && random.nextBoolean()) advance(level,pos);
    }
    private void advance(Level level, BlockPos pos){level.setBlock(pos,block(cropId(family,age+1)).defaultBlockState(),3);}
    @Override public boolean isValidBonemealTarget(LevelReader level, BlockPos pos, BlockState state, boolean client){return true;}
    @Override public boolean isBonemealSuccess(Level level, RandomSource random, BlockPos pos, BlockState state){return true;}
    @Override public void performBonemeal(ServerLevel level, RandomSource random, BlockPos pos, BlockState state){
        if(age<max) advance(level,pos);
        else {
            level.setBlock(pos,block(cropId(family,0)).defaultBlockState(),3);
            String produce=family+"_item";
            if(family.equals("peperoncino")) {
                popResource(level,pos,new ItemStack(item(produce),1+(random.nextBoolean()?1:0)+(random.nextBoolean()?1:0)));
            } else {
                popResource(level,pos,new ItemStack(item(produce)));
                popResource(level,pos,new ItemStack(item(family+"_semi"),1+(random.nextBoolean()?1:0)));
            }
        }
    }
}
