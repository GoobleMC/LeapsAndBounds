package dabusmc.leapsbounds.block.entity;

import dabusmc.leapsbounds.registry.ModBlockEntities;
import dabusmc.leapsbounds.registry.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.jspecify.annotations.Nullable;

public class GatewayBlockEntity extends BlockEntity
{
    public static boolean isValidGateway(Level level, BlockPos pos)
    {
        if (level.getBlockEntity(pos) instanceof GatewayBlockEntity gateway)
        {
            return gateway.isStructureValid();
        }

        return false;
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, GatewayBlockEntity blockEntity)
    {
        if (level.getGameTime() % 20 == 0)
        {
            blockEntity.structureValid = hasValidStructure(level, pos);
        }
    }

    public static void clientTick(Level level, BlockPos pos, BlockState state, GatewayBlockEntity blockEntity)
    {
        if (level.getGameTime() % 20 == 0)
        {
            blockEntity.structureValid = hasValidStructure(level, pos);
        }

        if (level.getGameTime() % 2 != 0)
        {
            return;
        }

        if (!blockEntity.structureValid)
        {
            return;
        }

        RandomSource random = level.getRandom();

        double x = pos.getX() + 0.2 + random.nextDouble() * 0.6;
        double y = pos.getY() + 1.05;
        double z = pos.getZ() + 0.2 + random.nextDouble() * 0.6;

        level.addParticle(ParticleTypes.HAPPY_VILLAGER, x, y, z, 0.2, 0.2, 0.2);
    }

    private static boolean hasValidStructure(Level level, BlockPos gatewayPos)
    {
        int rodCount = 0;

        for (Direction direction : Direction.values())
        {
            BlockPos airPos = gatewayPos.relative(direction);
            BlockPos rodPos = gatewayPos.relative(direction, 2);

            boolean hasAirspace = level.getBlockState(airPos).isAir();
            boolean hasRod = level.getBlockState(rodPos).is(ModBlocks.ENERGIZING_ROD.get());

            if (hasAirspace && hasRod)
                rodCount++;
        }

        return rodCount == 4;
    }

    private boolean structureValid = false;

    public GatewayBlockEntity(BlockPos worldPosition, BlockState blockState)
    {
        super(ModBlockEntities.GATEWAY_BE.get(), worldPosition, blockState);
    }

    public boolean isStructureValid()
    {
        return structureValid;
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
