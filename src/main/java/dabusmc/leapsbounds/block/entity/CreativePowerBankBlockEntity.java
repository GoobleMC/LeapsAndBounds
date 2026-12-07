package dabusmc.leapsbounds.block.entity;

import dabusmc.leapsbounds.registry.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public class CreativePowerBankBlockEntity extends BlockEntity
{
    public CreativePowerBankBlockEntity(BlockPos worldPosition, BlockState blockState)
    {
        super(ModBlockEntities.CREATIVE_POWER_BANK_BE.get(), worldPosition, blockState);
    }
}
