package dabusmc.leapsbounds.block;

import dabusmc.leapsbounds.block.entity.GatewayBlockEntity;
import dabusmc.leapsbounds.registry.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.jspecify.annotations.Nullable;

public class GatewayBlock extends BaseEntityBlock
{
    public GatewayBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos blockPos, BlockState blockState)
    {
        return new GatewayBlockEntity(blockPos, blockState);
    }

    @Override
    public @Nullable <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState blockState, BlockEntityType<T> type)
    {
        if(!level.isClientSide())
        {
            return null;
        }

        return createTickerHelper(type, ModBlockEntities.GATEWAY_BE.get(), GatewayBlockEntity::clientTick);
    }
}
