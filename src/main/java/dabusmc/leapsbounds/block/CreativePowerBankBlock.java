package dabusmc.leapsbounds.block;

import dabusmc.leapsbounds.block.entity.CreativePowerBankBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.jspecify.annotations.Nullable;

public class CreativePowerBankBlock extends BaseEntityBlock
{
    public CreativePowerBankBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos blockPos, BlockState blockState)
    {
        return new CreativePowerBankBlockEntity(blockPos, blockState);
    }
}
