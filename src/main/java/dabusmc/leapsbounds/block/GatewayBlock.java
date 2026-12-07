package dabusmc.leapsbounds.block;

import dabusmc.leapsbounds.block.entity.GatewayBlockEntity;
import dabusmc.leapsbounds.registry.ModBlockEntities;
import dabusmc.leapsbounds.registry.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Prediction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.jspecify.annotations.Nullable;

public class GatewayBlock extends BaseEntityBlock
{
    public GatewayBlock(Properties properties)
    {
        super(properties);
    }

    private boolean consumePower(Level level, BlockPos pos, int amount)
    {
        if (level.getBlockEntity(pos) instanceof GatewayBlockEntity gateway)
        {
            return gateway.consumeFromRods(amount);
        }

        return false;
    }

    @Override
    protected InteractionResult useItemOn(ItemStack itemStack, BlockState state, Level level, BlockPos pos,
                                          Player player, InteractionHand hand, BlockHitResult hitResult)
    {
        if (!GatewayBlockEntity.isValidGateway(level, pos))
            return InteractionResult.FAIL;

        if (!itemStack.is(Items.STICK))
            return InteractionResult.FAIL;

        if (level.isClientSide())
            return InteractionResult.SUCCESS;

        if (!consumePower(level, pos, EnergyCosts.CONVERT_LINKER))
            return InteractionResult.FAIL;

        itemStack.shrink(1);

        ItemStack linker = ModItems.LINKER.toStack();
        if (!player.getInventory().add(linker))
        {
            player.drop(linker, false, Prediction.PREDICTED);
        }

        return InteractionResult.SUCCESS;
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
            return createTickerHelper(type, ModBlockEntities.GATEWAY_BE.get(), GatewayBlockEntity::serverTick);
        }

        return createTickerHelper(type, ModBlockEntities.GATEWAY_BE.get(), GatewayBlockEntity::clientTick);
    }

    private static class EnergyCosts
    {
        // FIXME: This is higher than it will be for testing purposes
        public static final int CONVERT_LINKER = 5000;
    }
}
