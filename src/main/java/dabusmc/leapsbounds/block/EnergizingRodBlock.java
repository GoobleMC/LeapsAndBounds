package dabusmc.leapsbounds.block;

import dabusmc.leapsbounds.block.entity.EnergizingRodBlockEntity;
import dabusmc.leapsbounds.registry.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.jspecify.annotations.Nullable;

public class EnergizingRodBlock extends BaseEntityBlock
{
    public EnergizingRodBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos blockPos, BlockState blockState)
    {
        return new EnergizingRodBlockEntity(blockPos, blockState);
    }

    @Override
    public <T extends BlockEntity> @Nullable BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type)
    {
        if (level.isClientSide())
        {
            return null;
        }
        return createTickerHelper(type, ModBlockEntities.ENERGIZING_ROD_BE.get(), EnergizingRodBlockEntity::serverTick);
    }
}
