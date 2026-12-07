package dabusmc.leapsbounds.block.entity;

import dabusmc.leapsbounds.registry.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.transfer.energy.EnergyHandler;
import net.neoforged.neoforge.transfer.energy.LimitingEnergyHandler;
import net.neoforged.neoforge.transfer.energy.SimpleEnergyHandler;
import net.neoforged.neoforge.transfer.transaction.Transaction;
import org.jspecify.annotations.Nullable;

public class EnergizingRodBlockEntity extends BlockEntity
{
    private final SimpleEnergyHandler energy = new SimpleEnergyHandler(10_000)
    {
        @Override
        protected void onEnergyChanged(int previousAmount)
        {
            setChanged();
        }
    };

    private final EnergyHandler exposedEnergy = new LimitingEnergyHandler(energy, Integer.MAX_VALUE, 0);
    private final EnergyHandler gatewayEnergy = new LimitingEnergyHandler(energy, 0, Integer.MAX_VALUE);

    public EnergizingRodBlockEntity(BlockPos worldPosition, BlockState blockState)
    {
        super(ModBlockEntities.ENERGIZING_ROD_BE.get(), worldPosition, blockState);
    }

    public EnergyHandler getEnergy()
    {
        return exposedEnergy;
    }

    public EnergyHandler getGatewayEnergy()
    {
        return gatewayEnergy;
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, EnergizingRodBlockEntity blockEntity)
    {
        blockEntity.transferEnergy(level);
    }

    private void transferEnergy(Level level)
    {
        int availableSpace = (int) (energy.getCapacityAsLong() - energy.getAmountAsLong());
        if (availableSpace <= 0)
            return;

        int transferAmount = Math.min(100, availableSpace);
        for (Direction direction : Direction.values())
        {
            BlockPos neighbourPos = worldPosition.relative(direction);

            EnergyHandler neighbourEnergy = level.getCapability(Capabilities.Energy.BLOCK, neighbourPos, direction.getOpposite());
            if (neighbourEnergy == null)
                continue;

            try (Transaction transaction = Transaction.openRoot())
            {
                int extracted = neighbourEnergy.extract(transferAmount, transaction);
                if (extracted <= 0)
                    continue;

                int inserted = energy.insert(extracted, transaction);
                if (inserted == extracted)
                {
                    transaction.commit();
                    return;
                }
            }
        }
    }

    @Override
    protected void saveAdditional(ValueOutput output)
    {
        super.saveAdditional(output);
        output.putInt("energy", (int) energy.getAmountAsLong());
    }

    @Override
    protected void loadAdditional(ValueInput input)
    {
        super.loadAdditional(input);
        energy.set(input.getIntOr("energy", 0));
    }

    @Override
    public @Nullable Packet<ClientGamePacketListener> getUpdatePacket()
    {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registries)
    {
        return saveWithoutMetadata(registries);
    }
}
